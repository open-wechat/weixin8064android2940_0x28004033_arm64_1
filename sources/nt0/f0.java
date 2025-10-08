package nt0;

import android.database.Cursor;

/* loaded from: classes7.dex */
public class f0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f314206d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f314207e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n9 f314208f;

    public f0(String str, long j16, n9 n9Var) {
        this.f314206d = str;
        this.f314207e = j16;
        this.f314208f = n9Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        n9 n9Var;
        com.tencent.mm.storage.v vVarFa = ((bu0.b1) ((bu0.e2) bv4.n0.c(bu0.e2.class))).fa(null);
        xu4.a0 a0VarD = vVarFa.d();
        String str = this.f314206d;
        String strE = vVarFa.e(str);
        long j16 = this.f314207e;
        Cursor cursorL = a0VarD.l(strE, null, vVarFa.n(str, j16), null, null, null, "createTime ASC ");
        if (cursorL.moveToFirst()) {
            while (!cursorL.isAfterLast() && ((n9Var = this.f314208f) == null || !n9Var.a())) {
                com.tencent.mm.storage.i8 i8Var = new com.tencent.mm.storage.i8();
                i8Var.convertFrom(cursorL);
                g9.e(i8Var, true);
                cursorL.moveToNext();
            }
        }
        cursorL.close();
        com.tencent.mm.storage.v vVarFa2 = ((bu0.b1) ((bu0.e2) bv4.n0.c(bu0.e2.class))).fa(null);
        String str2 = this.f314206d;
        vVarFa2.getClass();
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BizChatMessageStorage", "deleteByTalker :%s  stack:%s", str2, com.tencent.mm.sdk.platformtools.c4.b(true));
        String strE2 = vVarFa2.e(str2);
        String strN = vVarFa2.n(str2, j16);
        Object obj = vVarFa2.f183377a;
        com.tencent.mm.storage.k8 k8Var = (com.tencent.mm.storage.k8) obj;
        k8Var.t0(strE2, strN, null);
        int iDelete = vVarFa2.d().delete(vVarFa2.e(str2), vVarFa2.n(str2, j16), null);
        if (iDelete != 0) {
            ((ht4.q0) obj).doNotify("delete_talker " + str2);
            s53.d0 d0Var = new s53.d0(str2, "delete", null, 0, iDelete);
            d0Var.f351950g = -1L;
            k8Var.e0(d0Var);
        }
        com.tencent.mm.sdk.platformtools.x3.h(new e0(this));
    }

    public String toString() {
        return super.toString() + "|deleteMsgByTalker";
    }
}
