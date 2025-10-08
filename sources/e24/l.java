package e24;

import ah0.v;
import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import ht4.e0;
import ht4.i0;
import ht4.l0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import rg0.j1;
import v14.w;

/* loaded from: classes4.dex */
public final class l extends l0 {

    /* renamed from: m */
    public static final k f218051m = new k(null);

    /* renamed from: n */
    public static final String f218052n = " order by MMStoryInfo.createTime desc";

    /* renamed from: o */
    public static final String f218053o = " (storyID != 0  ) ";

    /* renamed from: p */
    public static String f218054p;

    /* renamed from: q */
    public static String f218055q;

    /* renamed from: r */
    public static String f218056r;

    /* renamed from: s */
    public static String f218057s;

    /* renamed from: t */
    public static String f218058t;

    /* renamed from: u */
    public static final String[] f218059u;

    /* renamed from: v */
    public static final String[] f218060v;

    /* renamed from: d */
    public final i0 f218061d;

    /* renamed from: e */
    public final ArrayList f218062e;

    /* renamed from: f */
    public final ArrayList f218063f;

    /* renamed from: g */
    public final ArrayList f218064g;

    /* renamed from: h */
    public final i0 f218065h;

    /* renamed from: i */
    public final List f218066i;

    static {
        StringBuilder sb6 = new StringBuilder("CREATE INDEX IF NOT EXISTS ");
        e0 e0Var = j.M;
        sb6.append(j.P);
        sb6.append(" ON ");
        sb6.append("MMStoryInfo");
        sb6.append(" ( storyID )");
        f218059u = new String[]{sb6.toString(), "CREATE INDEX IF NOT EXISTS " + j.Q + " ON MMStoryInfo (userName,storyID, createTime)", "CREATE INDEX IF NOT EXISTS " + j.R + " ON MMStoryInfo (userName, createTime)"};
        f218060v = new String[]{l0.getCreateSQLs(j.M, "MMStoryInfo")};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(i0 vdb) {
        super(vdb, j.M, "MMStoryInfo", f218059u);
        kotlin.jvm.internal.o.g(vdb, "vdb");
        this.f218061d = vdb;
        k kVar = f218051m;
        List listAsList = Arrays.asList(2, 4, 8);
        kotlin.jvm.internal.o.f(listAsList, "asList(...)");
        ArrayList arrayListC = kVar.c(listAsList);
        this.f218062e = arrayListC;
        List listAsList2 = Arrays.asList(4, 8, 16);
        kotlin.jvm.internal.o.f(listAsList2, "asList(...)");
        this.f218063f = kVar.c(listAsList2);
        List listAsList3 = Arrays.asList(4, 8);
        kotlin.jvm.internal.o.f(listAsList3, "asList(...)");
        this.f218064g = kVar.c(listAsList3);
        this.f218065h = vdb;
        this.f218066i = Collections.synchronizedList(new ArrayList());
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayListC.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if ((num.intValue() & 2) != 0 && (num.intValue() & 4) == 0) {
                arrayList.add(num);
            }
        }
        kVar.a(arrayList, "localFlag");
        arrayList.clear();
        Iterator it5 = this.f218063f.iterator();
        while (it5.hasNext()) {
            Integer num2 = (Integer) it5.next();
            if ((num2.intValue() & 4) != 0) {
                arrayList.add(num2);
            }
        }
        f218055q = kVar.a(arrayList, "sourceType");
        arrayList.clear();
        Iterator it6 = this.f218063f.iterator();
        while (it6.hasNext()) {
            Integer num3 = (Integer) it6.next();
            if ((num3.intValue() & 8) != 0) {
                arrayList.add(num3);
            }
        }
        f218056r = kVar.a(arrayList, "sourceType");
        arrayList.clear();
        Iterator it7 = this.f218062e.iterator();
        while (it7.hasNext()) {
            Integer num4 = (Integer) it7.next();
            if ((num4.intValue() & 4) != 0) {
                arrayList.add(num4);
            }
        }
        kVar.a(arrayList, "localFlag");
        arrayList.clear();
        Iterator it8 = this.f218063f.iterator();
        while (it8.hasNext()) {
            Integer num5 = (Integer) it8.next();
            if ((num5.intValue() & 16) != 0) {
                arrayList.add(num5);
            }
        }
        f218057s = kVar.a(arrayList, "sourceType");
        arrayList.clear();
        Iterator it9 = this.f218064g.iterator();
        while (it9.hasNext()) {
            Integer num6 = (Integer) it9.next();
            if ((num6.intValue() & 4) != 0) {
                arrayList.add(num6);
            }
        }
        f218054p = kVar.b(arrayList, "itemStoryFlag", true);
        arrayList.clear();
        Iterator it10 = this.f218064g.iterator();
        while (it10.hasNext()) {
            Integer num7 = (Integer) it10.next();
            if ((num7.intValue() & 8) != 0) {
                arrayList.add(num7);
            }
        }
        f218058t = kVar.a(arrayList, "itemStoryFlag");
    }

    public void G0() {
        m2.j("MicroMsg.StoryInfoStorage", "dropTable " + this.f218065h.delete("MMStoryInfo", null, null), null);
    }

    public final j O0(long j16) {
        j jVar = new j();
        Cursor cursorA = this.f218065h.a("select *,rowid from MMStoryInfo  where MMStoryInfo.storyID=" + j16 + " limit 1", null, 2);
        if (!cursorA.moveToFirst()) {
            cursorA.close();
            return null;
        }
        jVar.convertFrom(cursorA);
        cursorA.close();
        return jVar;
    }

    public final j R0(int i16) {
        j jVar = new j();
        StringBuilder sb6 = new StringBuilder("select *,rowid from MMStoryInfo  where MMStoryInfo.");
        e0 e0Var = j.M;
        sb6.append(j.N);
        sb6.append('=');
        sb6.append(i16);
        Cursor cursorA = this.f218065h.a(sb6.toString(), null, 2);
        if (!cursorA.moveToFirst()) {
            cursorA.close();
            return null;
        }
        jVar.convertFrom(cursorA);
        cursorA.close();
        return jVar;
    }

    public final j S0(long j16) {
        j jVar = new j();
        Cursor cursorA = this.f218065h.a("select *,rowid from MMStoryInfo  WHERE MMStoryInfo.storyID=" + j16, null, 2);
        if (!cursorA.moveToFirst()) {
            cursorA.close();
            return null;
        }
        jVar.convertFrom(cursorA);
        cursorA.close();
        return jVar;
    }

    public final List d1(String userName, boolean z16, int i16, boolean z17) {
        kotlin.jvm.internal.o.g(userName, "userName");
        ArrayList arrayList = new ArrayList();
        String str = "select *,rowid from MMStoryInfo " + x0(userName, z16) + ' ';
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append(" AND ");
        sb6.append("MMStoryInfo.createTime>" + i16);
        String string = sb6.toString();
        StringBuilder sb7 = new StringBuilder();
        sb7.append(string);
        String str2 = f218052n;
        if (!z16) {
            str2 = " AND " + f218053o + " AND " + f218054p + ' ' + str2;
        }
        sb7.append(str2);
        Cursor cursorA = this.f218065h.a(sb7.toString(), null, 2);
        if (cursorA != null) {
            while (cursorA.moveToNext()) {
                j jVar = new j();
                jVar.convertFrom(cursorA);
                arrayList.add(jVar);
            }
            cursorA.close();
        }
        if (z16) {
            int i17 = v14.k.f377866a;
            j1.u().d().x(y2.USERINFO_STORY_ONE_DAY_POST_COUNT_INT_SYNC, Integer.valueOf(Math.min(arrayList.size(), ((Number) s14.g.f351464b.a()).intValue())));
        }
        if (!z17) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!v.y(((j) next).field_itemStoryFlag, 4)) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    public final List e1(String userName, boolean z16, int i16) {
        kotlin.jvm.internal.o.g(userName, "userName");
        List listD1 = d1(userName, z16, i16, false);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD1) {
            if (((j) obj).G0().f403699n == 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final long g1(long j16, int i16) {
        String baseSql = "select *,rowid from MMStoryInfo  WHERE " + f218057s;
        kotlin.jvm.internal.o.g(baseSql, "baseSql");
        if (j16 != 0) {
            baseSql = baseSql + " AND MMStoryInfo.storyID < '" + j16 + '\'';
        }
        Cursor cursorJ = this.f218065h.j(baseSql + f218052n + " limit " + i16, null);
        if (!cursorJ.moveToLast()) {
            cursorJ.close();
            return 0L;
        }
        j jVar = new j();
        jVar.convertFrom(cursorJ);
        cursorJ.close();
        return jVar.field_storyID;
    }

    public final List m1(String userName, int i16) {
        kotlin.jvm.internal.o.g(userName, "userName");
        ArrayList arrayList = new ArrayList();
        Cursor cursorA = this.f218065h.a((("select *,rowid from MMStoryInfo " + x0(userName, true)) + " AND createTime BETWEEN " + i16 + " AND " + ((i16 + 86400) - 1)) + f218052n, null, 2);
        while (cursorA.moveToNext()) {
            j jVar = new j();
            jVar.convertFrom(cursorA);
            arrayList.add(jVar);
        }
        cursorA.close();
        return arrayList;
    }

    @Override // ht4.l0
    /* renamed from: r1 */
    public boolean update(long j16, j storyInfo) {
        kotlin.jvm.internal.o.g(storyInfo, "storyInfo");
        return replace(storyInfo);
    }

    public final int v1(int i16, j storyinfo) {
        boolean z16;
        kotlin.jvm.internal.o.g(storyinfo, "storyinfo");
        l lVarI = w.f377876t.i();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(i16);
        sb6.append('_');
        sb6.append(storyinfo.field_createTime);
        String localId = sb6.toString();
        kotlin.jvm.internal.o.g(localId, "localId");
        List delList = lVarI.f218066i;
        kotlin.jvm.internal.o.f(delList, "delList");
        synchronized (delList) {
            Iterator it = delList.iterator();
            z16 = false;
            while (it.hasNext()) {
                if (kotlin.jvm.internal.o.b((String) it.next(), localId)) {
                    m2.j("MicroMsg.StoryInfoStorage", "wo wo wo " + localId, null);
                    z16 = true;
                }
            }
        }
        if (z16) {
            return -1;
        }
        ContentValues contentValuesConvertTo = storyinfo.convertTo();
        contentValuesConvertTo.remove("rowid");
        i0 i0Var = this.f218065h;
        StringBuilder sb7 = new StringBuilder();
        e0 e0Var = j.M;
        sb7.append(j.N);
        sb7.append("=?");
        return i0Var.e("MMStoryInfo", contentValuesConvertTo, sb7.toString(), new String[]{"" + i16});
    }

    public final String x0(String str, boolean z16) {
        if (z16) {
            return " WHERE " + f218055q;
        }
        StringBuilder sb6 = new StringBuilder(" WHERE MMStoryInfo.userName='");
        x8.n(str);
        sb6.append(str);
        sb6.append("' AND ");
        sb6.append(f218056r);
        return sb6.toString();
    }
}
