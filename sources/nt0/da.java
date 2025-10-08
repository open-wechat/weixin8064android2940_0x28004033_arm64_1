package nt0;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class da extends ht4.q0 {

    /* renamed from: e */
    public static final String[] f314176e = {"CREATE TABLE IF NOT EXISTS readerappnews1 ( tweetid text  PRIMARY KEY , time long  , type int  , name text  , title text  , url text  , shorturl text  , longurl text  , pubtime long  , sourcename text  , sourceicon text  , istop int  , cover text  , digest text  , reserved1 int  , reserved2 long  , reserved3 text  , reserved4 text  ) ", "CREATE TABLE IF NOT EXISTS readerappweibo ( tweetid text  PRIMARY KEY , time long  , type int  , name text  , title text  , url text  , shorturl text  , longurl text  , pubtime long  , sourcename text  , sourceicon text  , istop int  , cover text  , digest text  , reserved1 int  , reserved2 long  , reserved3 text  , reserved4 text  ) ", "CREATE INDEX IF NOT EXISTS  readerapptime ON readerappnews1 ( time )", "CREATE INDEX IF NOT EXISTS  readerappfunctionId ON readerappnews1 ( reserved3 )", "CREATE INDEX IF NOT EXISTS readerappweiboreaderapptime ON readerappweibo ( time )"};

    /* renamed from: f */
    public static boolean f314177f = false;

    /* renamed from: d */
    public final xu4.a0 f314178d;

    public da(xu4.a0 a0Var) {
        this.f314178d = a0Var;
    }

    public static String G0(String str) {
        return "select tweetid,time,type,name,title,url,shorturl,longurl,pubtime,sourcename,sourceicon,istop,cover,digest,reserved1,reserved2,reserved3,reserved4 from " + str + "  ";
    }

    public final String O0(int i16) {
        if (i16 == 20) {
            return "readerappnews1";
        }
        if (i16 == 11) {
            return "readerappweibo";
        }
        nh5.a.g("INFO TYPE NEITHER NEWS NOR WEIBO", false);
        return null;
    }

    public final void R0(int i16) {
        String str = G0(O0(i16)) + " where istop = 1  group by reserved3 ORDER BY time DESC  limit 2";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ReaderAppInfoStorage", "reset conversation, sql is %s", str);
        Cursor cursorA = this.f314178d.a(str, null, 2);
        if (!cursorA.moveToFirst()) {
            cursorA.close();
            com.tencent.mm.storage.p3 p3Var = new com.tencent.mm.storage.p3();
            p3Var.e2(ba.e(i16));
            p3Var.t1("");
            p3Var.u1(0L);
            p3Var.P1(0);
            p3Var.b2(0);
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().Y(p3Var, ba.e(i16));
            return;
        }
        ba baVar = new ba();
        baVar.a(cursorA);
        cursorA.close();
        com.tencent.mm.storage.p3 p3Var2 = new com.tencent.mm.storage.p3();
        p3Var2.e2(ba.e(i16));
        p3Var2.t1(baVar.f());
        p3Var2.u1(baVar.f314123b);
        p3Var2.P1(0);
        p3Var2.b2(0);
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().Y(p3Var2, ba.e(i16));
    }

    public void e0(int i16) {
        com.tencent.mm.storage.p3 p3VarP = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().p(ba.e(i16));
        if (p3VarP == null || !p3VarP.l1().equals(ba.e(i16))) {
            return;
        }
        p3VarP.e2(ba.e(i16));
        p3VarP.t1("");
        p3VarP.P1(0);
        p3VarP.b2(0);
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().Y(p3VarP, ba.e(i16));
        if (this.f314178d.i(O0(i16), "delete from " + O0(i16))) {
            doNotify();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0058 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q0(java.lang.String r10, int r11, boolean r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 383
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nt0.da.q0(java.lang.String, int, boolean, boolean):void");
    }

    public int s0(int i16) {
        Cursor cursorA = this.f314178d.a("select count(*) from (SELECT count(*) FROM " + O0(i16) + " group by reserved3)", null, 2);
        int i17 = cursorA.moveToFirst() ? cursorA.getInt(0) : 0;
        cursorA.close();
        return i17;
    }

    public List t0(String str, int i16) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorA = this.f314178d.a(G0(O0(i16)) + "where reserved3 = " + xu4.a0.q(str) + " order by istop desc , tweetid asc ", null, 2);
        while (cursorA.moveToNext()) {
            ba baVar = new ba();
            baVar.a(cursorA);
            arrayList.add(baVar);
        }
        cursorA.close();
        return arrayList;
    }

    public List x0(long j16, int i16) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorA = this.f314178d.a(G0(O0(i16)) + " where reserved2 = " + j16, null, 2);
        while (cursorA.moveToNext()) {
            ba baVar = new ba();
            baVar.a(cursorA);
            arrayList.add(baVar);
        }
        cursorA.close();
        return arrayList;
    }
}
