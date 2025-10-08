package cf3;

import android.database.Cursor;
import android.util.Pair;
import bf3.h;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.database.SQLiteStatement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import qp4.m1;
import wq4.if5;

/* loaded from: classes7.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public final h f23402a;

    /* renamed from: b, reason: collision with root package name */
    public final SQLiteStatement f23403b;

    /* renamed from: c, reason: collision with root package name */
    public final SQLiteStatement f23404c;

    /* renamed from: d, reason: collision with root package name */
    public final SQLiteStatement f23405d;

    /* renamed from: e, reason: collision with root package name */
    public final SQLiteStatement f23406e;

    public c(h hVar) {
        this.f23402a = hVar;
        if (hVar.e(f(), 0L) != e()) {
            if (hVar.g(d())) {
                hVar.b(d());
            }
            hVar.c(String.format("CREATE TABLE IF NOT EXISTS %s (chat TEXT, talker TEXT, date INTEGER, dayreceivecount INTEGER, dayclickcount INTEGER, weekreceivecount INTEGER, weekclickcount INTEGER, monthreceivecount INTEGER, monthclickcount INTEGER, dayclickrate FLOAT, weekclickrate FLOAT, monthclickrate FLOAT, PRIMARY KEY(chat, talker, date));", d()));
            hVar.i(f(), e());
        } else {
            m2.j("MicroMsg.Priority.C2CMsgBaseUsageStorage", "Exist Table %s %d", d(), Integer.valueOf(hVar.f(d())));
        }
        this.f23403b = hVar.a(String.format("INSERT OR REPLACE INTO %s (chat, talker, date, dayreceivecount, dayclickcount, weekreceivecount, weekclickcount, monthreceivecount, monthclickcount, dayclickrate, weekclickrate, monthclickrate) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)", d()));
        this.f23404c = hVar.a(String.format("UPDATE %s SET dayreceivecount = ?, weekreceivecount = ?, monthreceivecount = ?, dayclickrate = ?, weekclickrate = ?, monthclickrate = ? WHERE chat = ? AND talker = ? AND date = ?", d()));
        this.f23405d = hVar.a(String.format("UPDATE %s SET dayclickcount = ?, weekclickcount = ?, monthclickcount = ?, dayclickrate = ?, weekclickrate = ?, monthclickrate = ? WHERE chat = ? AND talker = ? AND date = ?", d()));
        this.f23406e = hVar.a(String.format("DELETE FROM %s WHERE chat = ?;", d()));
    }

    public final float a(int i16, int i17) {
        if (i17 == 0 && i16 > 0) {
            return 1.0f;
        }
        if (i17 == 0 && i16 == 0) {
            return 0.0f;
        }
        return Math.min(i16 / i17, 1.0f);
    }

    public final if5 b(Cursor cursor) {
        if5 if5Var = new if5();
        if5Var.f401542d = cursor.getString(0);
        if5Var.f401543e = cursor.getString(1);
        if5Var.f401544f = cursor.getLong(2);
        if5Var.f401545g = cursor.getInt(3);
        if5Var.f401546h = cursor.getInt(4);
        if5Var.f401547i = cursor.getInt(5);
        if5Var.f401548m = cursor.getInt(6);
        if5Var.f401549n = cursor.getInt(7);
        if5Var.f401550o = cursor.getInt(8);
        if5Var.f401551p = cursor.getFloat(9);
        if5Var.f401552q = cursor.getFloat(10);
        if5Var.f401553r = cursor.getFloat(11);
        return if5Var;
    }

    public double[] c(String str, String str2) {
        float fA;
        long jA = ye3.a.a();
        String str3 = String.format("SELECT dayclickrate, weekclickrate, monthclickrate FROM %s WHERE chat = ? AND talker = ? AND date = ?", d());
        String[] strArr = {str, str2, String.valueOf(jA)};
        h hVar = this.f23402a;
        Cursor cursorH = hVar.h(str3, strArr);
        double[] dArr = new double[3];
        if (cursorH.moveToNext()) {
            dArr[0] = cursorH.getDouble(0);
            dArr[1] = cursorH.getDouble(1);
            dArr[2] = cursorH.getDouble(2);
        } else {
            cursorH.close();
            dArr[0] = 0.0d;
            cursorH = hVar.h(String.format("SELECT sum(dayreceivecount), sum(dayclickcount) FROM %s WHERE chat = ? AND talker = ? AND date >= ?", d()), new String[]{str, str2, String.valueOf(jA - 518400000)});
            try {
                float fA2 = 0.0f;
                if (cursorH.moveToNext()) {
                    fA = a(cursorH.getInt(1), cursorH.getInt(0));
                } else {
                    cursorH.close();
                    fA = 0.0f;
                }
                dArr[1] = fA;
                cursorH = hVar.h(String.format("SELECT sum(dayreceivecount), sum(dayclickcount) FROM %s WHERE chat = ? AND talker = ? AND date >= ?", d()), new String[]{str, str2, String.valueOf(jA - 2505600000L)});
                try {
                    if (cursorH.moveToNext()) {
                        fA2 = a(cursorH.getInt(1), cursorH.getInt(0));
                    }
                    cursorH.close();
                    dArr[2] = fA2;
                } finally {
                }
            } finally {
            }
        }
        return dArr;
    }

    public abstract String d();

    public abstract long e();

    public abstract long f();

    public int g(String str, String str2) {
        Cursor cursorH = this.f23402a.h(String.format("SELECT dayreceivecount FROM %s WHERE chat = ? AND talker = ? AND date = ?", d()), new String[]{str, str2, String.valueOf(ye3.a.a())});
        int i16 = cursorH.moveToNext() ? cursorH.getInt(0) : 0;
        cursorH.close();
        return i16;
    }

    public List h(long j16) {
        HashMap map = new HashMap();
        String str = String.format("SELECT chat, MMSumDivision(dayreceivecount, dayclickcount, 0) FROM %s WHERE date = ? AND ((chat like '%%@chatroom' AND talker = '@all') OR (chat = talker)) GROUP BY chat", d());
        String[] strArr = {String.valueOf(j16)};
        h hVar = this.f23402a;
        Cursor cursorH = hVar.h(str, strArr);
        while (cursorH.moveToNext()) {
            map.put(cursorH.getString(0), Double.valueOf(cursorH.getDouble(1)));
        }
        cursorH.close();
        HashMap map2 = new HashMap();
        Cursor cursorH2 = hVar.h(String.format("SELECT chat, MMSumDivision(dayreceivecount, dayclickcount, 0) FROM %s WHERE date >= ? AND ((chat like '%%@chatroom' AND talker = '@all') OR (chat = talker)) GROUP BY chat", d()), new String[]{String.valueOf(j16 - 518400000)});
        while (cursorH2.moveToNext()) {
            map2.put(cursorH2.getString(0), Double.valueOf(cursorH2.getDouble(1)));
        }
        cursorH2.close();
        HashMap map3 = new HashMap();
        Cursor cursorH3 = hVar.h(String.format("SELECT chat, MMSumDivision(dayreceivecount, dayclickcount, 0) FROM %s WHERE date >= ? AND ((chat like '%%@chatroom' AND talker = '@all') OR (chat = talker)) GROUP BY chat", d()), new String[]{String.valueOf(j16 - 2505600000L)});
        while (cursorH3.moveToNext()) {
            map3.put(cursorH3.getString(0), Double.valueOf(cursorH3.getDouble(1)));
        }
        cursorH3.close();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(map3.entrySet());
        Collections.sort(arrayList, new b(this));
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            double dDoubleValue = 0.0d;
            double dDoubleValue2 = map.containsKey(entry.getKey()) ? ((Double) map.get(entry.getKey())).doubleValue() : 0.0d;
            if (map.containsKey(entry.getKey())) {
                dDoubleValue = ((Double) map2.get(entry.getKey())).doubleValue();
            }
            arrayList2.add(new Pair((String) entry.getKey(), String.format("%.2f,%.2f,%.2f", Double.valueOf(dDoubleValue2), Double.valueOf(dDoubleValue), entry.getValue())));
        }
        return arrayList2;
    }

    public int i(String str, String str2) {
        Cursor cursorH = this.f23402a.h(String.format("SELECT sum(dayreceivecount) FROM %s WHERE chat = ? AND talker = ? AND date >= ?", d()), new String[]{str, str2, String.valueOf(ye3.a.a() - 518400000)});
        int i16 = cursorH.moveToNext() ? cursorH.getInt(0) : 0;
        cursorH.close();
        return i16;
    }

    public final void j(String str, String str2, long j16, boolean z16) {
        if5 if5Var = new if5();
        if5Var.f401542d = str;
        if5Var.f401543e = str2;
        if5Var.f401544f = j16;
        String str3 = String.format("SELECT sum(dayreceivecount), sum(dayclickcount) FROM %s WHERE chat = ? AND talker = ? AND date >= ?", d());
        String[] strArr = {str, str2, String.valueOf(j16 - 2505600000L)};
        h hVar = this.f23402a;
        Cursor cursorH = hVar.h(str3, strArr);
        if (cursorH.moveToNext()) {
            if5Var.f401549n = cursorH.getInt(0);
            if5Var.f401550o = cursorH.getInt(1);
        }
        cursorH.close();
        Cursor cursorH2 = hVar.h(String.format("SELECT sum(dayreceivecount), sum(dayclickcount) FROM %s WHERE chat = ? AND talker = ? AND date >= ?", d()), new String[]{str, str2, String.valueOf(j16 - 518400000)});
        if (cursorH2.moveToNext()) {
            if5Var.f401547i = cursorH2.getInt(0);
            if5Var.f401548m = cursorH2.getInt(1);
        }
        cursorH2.close();
        if (z16) {
            if5Var.f401546h++;
            if5Var.f401550o++;
            if5Var.f401548m++;
        } else {
            if5Var.f401545g++;
            if5Var.f401549n++;
            if5Var.f401547i++;
        }
        if5Var.f401551p = a(if5Var.f401546h, if5Var.f401545g);
        if5Var.f401552q = a(if5Var.f401548m, if5Var.f401547i);
        if5Var.f401553r = a(if5Var.f401550o, if5Var.f401549n);
        String str4 = if5Var.f401542d;
        SQLiteStatement sQLiteStatement = this.f23403b;
        sQLiteStatement.bindString(1, str4);
        sQLiteStatement.bindString(2, if5Var.f401543e);
        sQLiteStatement.bindLong(3, if5Var.f401544f);
        sQLiteStatement.bindLong(4, if5Var.f401545g);
        sQLiteStatement.bindLong(5, if5Var.f401546h);
        sQLiteStatement.bindLong(6, if5Var.f401547i);
        sQLiteStatement.bindLong(7, if5Var.f401548m);
        sQLiteStatement.bindLong(8, if5Var.f401549n);
        sQLiteStatement.bindLong(9, if5Var.f401550o);
        sQLiteStatement.bindDouble(10, if5Var.f401551p);
        sQLiteStatement.bindDouble(11, if5Var.f401552q);
        sQLiteStatement.bindDouble(12, if5Var.f401553r);
        m2.j("MicroMsg.Priority.C2CMsgBaseUsageStorage", "insert %d usage %s %s %s %d %d %d %d %.2f %.2f", Long.valueOf(sQLiteStatement.executeInsert()), str, str2, m1.d("yyyy-MM-dd", j16 / 1000), Integer.valueOf(if5Var.f401547i), Integer.valueOf(if5Var.f401548m), Integer.valueOf(if5Var.f401549n), Integer.valueOf(if5Var.f401550o), Float.valueOf(if5Var.f401552q), Float.valueOf(if5Var.f401553r));
    }

    public void k(String str, String str2) {
        long jA = ye3.a.a();
        if (m(str, str2, jA, false)) {
            return;
        }
        j(str, str2, jA, false);
    }

    public void l(String str, String str2) {
        long jA = ye3.a.a();
        if (m(str, str2, jA, true)) {
            return;
        }
        j(str, str2, jA, true);
    }

    public final boolean m(String str, String str2, long j16, boolean z16) {
        if5 if5VarB;
        SQLiteStatement sQLiteStatement;
        Cursor cursorH = this.f23402a.h(String.format("SELECT * FROM %s WHERE chat = ? AND talker = ? AND date = ?", d()), new String[]{str, str2, String.valueOf(j16)});
        try {
            if (cursorH.moveToNext()) {
                if5VarB = b(cursorH);
            } else {
                cursorH.close();
                if5VarB = null;
            }
            if (if5VarB == null) {
                return false;
            }
            if (z16) {
                if5VarB.f401546h++;
                if5VarB.f401548m++;
                if5VarB.f401550o++;
            } else {
                if5VarB.f401545g++;
                if5VarB.f401547i++;
                if5VarB.f401549n++;
            }
            if5VarB.f401551p = a(if5VarB.f401546h, if5VarB.f401545g);
            if5VarB.f401552q = a(if5VarB.f401548m, if5VarB.f401547i);
            if5VarB.f401553r = a(if5VarB.f401550o, if5VarB.f401549n);
            if (z16) {
                long j17 = if5VarB.f401546h;
                sQLiteStatement = this.f23405d;
                sQLiteStatement.bindLong(1, j17);
                sQLiteStatement.bindLong(2, if5VarB.f401548m);
                sQLiteStatement.bindLong(3, if5VarB.f401550o);
            } else {
                long j18 = if5VarB.f401545g;
                sQLiteStatement = this.f23404c;
                sQLiteStatement.bindLong(1, j18);
                sQLiteStatement.bindLong(2, if5VarB.f401547i);
                sQLiteStatement.bindLong(3, if5VarB.f401549n);
            }
            sQLiteStatement.bindDouble(4, if5VarB.f401551p);
            sQLiteStatement.bindDouble(5, if5VarB.f401552q);
            sQLiteStatement.bindDouble(6, if5VarB.f401553r);
            sQLiteStatement.bindString(7, if5VarB.f401542d);
            sQLiteStatement.bindString(8, if5VarB.f401543e);
            sQLiteStatement.bindLong(9, if5VarB.f401544f);
            int iExecuteUpdateDelete = sQLiteStatement.executeUpdateDelete();
            Object[] objArr = new Object[14];
            objArr[0] = d();
            objArr[1] = z16 ? "Open" : "Receive";
            objArr[2] = str;
            objArr[3] = str2;
            objArr[4] = Integer.valueOf(iExecuteUpdateDelete);
            objArr[5] = Integer.valueOf(if5VarB.f401546h);
            objArr[6] = Integer.valueOf(if5VarB.f401548m);
            objArr[7] = Integer.valueOf(if5VarB.f401550o);
            objArr[8] = Integer.valueOf(if5VarB.f401545g);
            objArr[9] = Integer.valueOf(if5VarB.f401547i);
            objArr[10] = Integer.valueOf(if5VarB.f401549n);
            objArr[11] = Float.valueOf(if5VarB.f401551p);
            objArr[12] = Float.valueOf(if5VarB.f401552q);
            objArr[13] = Float.valueOf(if5VarB.f401553r);
            m2.j("MicroMsg.Priority.C2CMsgBaseUsageStorage", "%s Update %s Res %s %s %d %d %d %d %d %d %d DayClickRate %.2f WeekClickRate %.2f MonthClickRate %.2f", objArr);
            return iExecuteUpdateDelete > 0;
        } finally {
            cursorH.close();
        }
    }
}
