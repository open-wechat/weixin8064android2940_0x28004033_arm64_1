package xu4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.wcdb.Cursor;
import com.tencent.wcdb.database.SQLiteDatabase;
import com.tencent.wcdb.database.SQLiteDirectCursor;
import com.tencent.wcdb.database.SQLiteException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public class a {

    /* renamed from: h, reason: collision with root package name */
    public static final Pattern f427736h = Pattern.compile("^[\\s]*CREATE[\\s]+TABLE[\\s]*", 2);

    /* renamed from: a, reason: collision with root package name */
    public f f427737a;

    /* renamed from: b, reason: collision with root package name */
    public String f427738b;

    /* renamed from: c, reason: collision with root package name */
    public String f427739c = "";

    /* renamed from: d, reason: collision with root package name */
    public boolean f427740d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f427741e = false;

    /* renamed from: f, reason: collision with root package name */
    public String f427742f = "";

    /* renamed from: g, reason: collision with root package name */
    public boolean f427743g = false;

    public final void a(f fVar) {
        SQLiteDatabase sQLiteDatabase = fVar.f427814a;
        if (sQLiteDatabase == null) {
            sQLiteDatabase = fVar.f427815b;
        }
        Cursor cursorRawQueryWithFactory = sQLiteDatabase.rawQueryWithFactory(SQLiteDirectCursor.FACTORY, "SELECT count(*) FROM sqlite_master;", null, null);
        if (!cursorRawQueryWithFactory.moveToFirst()) {
            throw new SQLiteException("Cannot get count for sqlite_master");
        }
        cursorRawQueryWithFactory.close();
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b(java.lang.String r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 460
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xu4.a.b(java.lang.String, java.lang.String):boolean");
    }

    public final boolean c(HashMap map, boolean z16, boolean z17) throws NoSuchAlgorithmException {
        String strG;
        int i16;
        int i17 = 0;
        if (this.f427737a == null) {
            return false;
        }
        if (map != null) {
            map.size();
        }
        if (z16) {
            this.f427739c = this.f427737a.j() + ".ini";
            StringBuilder sb6 = new StringBuilder();
            if (map != null) {
                for (c0 c0Var : map.values()) {
                    if (c0Var.a() == null) {
                        m2.e("MicroMsg.DBInit", "factory.getSQLs() is null: %s", c0Var.getClass().toString());
                        nh5.a.g("factory.getSQLs() is null:" + c0Var.getClass().toString(), false);
                    }
                    for (String str : c0Var.a()) {
                        sb6.append(str.hashCode());
                    }
                }
            }
            strG = rj.k.g(sb6.toString().getBytes());
            if (!z17) {
                String strC = new ht4.a(this.f427739c).c("createmd5");
                if (!x8.K0(strC) && strG.equals(strC)) {
                    m2.j("MicroMsg.DBInit", "Create table factories not changed , no need create !  %s", this.f427737a.j());
                    return true;
                }
            }
        } else {
            strG = "";
        }
        String str2 = strG;
        this.f427737a.e("pragma auto_vacuum = 0 ");
        eo.j jVar = new eo.j();
        this.f427737a.a();
        if (map != null) {
            Iterator it = map.values().iterator();
            int i18 = 0;
            while (it.hasNext()) {
                String[] strArrA = ((c0) it.next()).a();
                int length = strArrA.length;
                int i19 = i18;
                int i26 = i17;
                while (i26 < length) {
                    String str3 = strArrA[i26];
                    try {
                        this.f427737a.e(str3);
                        i19++;
                    } catch (Exception e16) {
                        Matcher matcher = f427736h.matcher(str3);
                        if (matcher == null || !matcher.matches()) {
                            m2.s("MicroMsg.DBInit", "CreateTable failed:[" + str3 + "][" + e16.getMessage() + "]", null);
                        } else {
                            nh5.a.g("CreateTable failed:[" + str3 + "][" + e16.getMessage() + "]", false);
                        }
                    }
                    i26++;
                    i17 = 0;
                }
                i18 = i19;
            }
            i16 = i18;
        } else {
            i16 = 0;
        }
        long jA = jVar.a();
        this.f427737a.d();
        m2.j("MicroMsg.DBInit", "createtables end sql:%d trans:%d sqlCount:%d", Long.valueOf(jA), Long.valueOf(jVar.a()), Integer.valueOf(i16));
        if (!z16) {
            return true;
        }
        new ht4.a(this.f427739c).d("createmd5", str2);
        return true;
    }

    public final List d(String str, String str2) {
        android.database.Cursor cursorT;
        ArrayList arrayList = new ArrayList();
        f fVar = this.f427737a;
        if (fVar == null || (cursorT = fVar.t(String.format("PRAGMA table_info( %s )", str), null, 0, false)) == null) {
            return arrayList;
        }
        HashMap map = new HashMap();
        int columnIndex = cursorT.getColumnIndex(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
        int columnIndex2 = cursorT.getColumnIndex("type");
        while (cursorT.moveToNext()) {
            map.put(cursorT.getString(columnIndex), cursorT.getString(columnIndex2));
        }
        cursorT.close();
        android.database.Cursor cursorT2 = this.f427737a.t(String.format("PRAGMA table_info( %s )", str2), null, 0, false);
        if (cursorT2 == null) {
            return arrayList;
        }
        HashMap map2 = new HashMap();
        int columnIndex3 = cursorT2.getColumnIndex(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
        int columnIndex4 = cursorT2.getColumnIndex("type");
        while (cursorT2.moveToNext()) {
            map.put(cursorT2.getString(columnIndex3), cursorT2.getString(columnIndex4));
        }
        cursorT2.close();
        Iterator it = new HashSet(map.entrySet()).iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str3 = (String) entry.getKey();
            String str4 = (String) entry.getValue();
            if (str4 != null && str4.length() > 0) {
                String str5 = (String) map2.get(str3);
                if (str5 == null) {
                    arrayList.add("ALTER TABLE " + str2 + " ADD COLUMN " + str3 + " " + str4 + ";");
                    map.remove(str3);
                } else if (!str4.toLowerCase().startsWith(str5.toLowerCase())) {
                    m2.e("MicroMsg.DBInit", "conflicting alter table on column: " + str3 + ", " + str5 + "<o-n>" + str4, null);
                    map.remove(str3);
                }
            }
        }
        return arrayList;
    }

    public String e() {
        if (x8.K0("") || x8.K0(this.f427742f) || !x8.K0(new ht4.a(this.f427742f).c("Reported"))) {
            return "";
        }
        new ht4.a(this.f427742f).d("Reported", "true");
        return "";
    }

    public final void f(String str, String str2) {
        HashSet hashSet = new HashSet();
        android.database.Cursor cursorT = this.f427737a.t(String.format("select * from %s limit 1 ", str), null, 0, false);
        if (cursorT.getCount() == 0) {
            cursorT.close();
            return;
        }
        cursorT.moveToFirst();
        for (int i16 = 0; i16 < cursorT.getColumnCount(); i16++) {
            hashSet.add(cursorT.getColumnName(i16));
        }
        cursorT.close();
        android.database.Cursor cursorT2 = this.f427737a.t(String.format("PRAGMA table_info( %s )", str2), null, 0, false);
        String str3 = "";
        while (cursorT2.moveToNext()) {
            String string = cursorT2.getString(cursorT2.getColumnIndex(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME));
            if (hashSet.contains(string)) {
                str3 = (str3 + string) + ",";
            }
        }
        cursorT2.close();
        String strSubstring = str3.substring(0, str3.length() - 1);
        this.f427737a.e("insert into " + str2 + "(" + strSubstring + ") select " + strSubstring + " from " + str + ";");
    }
}
