package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public class s3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f140980d;

    /* renamed from: e */
    public final /* synthetic */ i4 f140981e;

    public s3(i4 i4Var, String str) {
        this.f140981e = i4Var;
        this.f140980d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        i4 i4Var = this.f140981e;
        w wVarB = i4Var.f140822f.b(i4Var.f140855y0);
        String str = wVarB != null ? wVarB.f141040b : null;
        com.tencent.mm.ipcinvoker.wx_extension.x xVar = (com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class);
        v vVar = i4Var.f140828i;
        int i16 = (int) i4Var.f140830l1;
        c0 c0Var = i4Var.f140822f;
        ((z30.i) xVar).aa(vVar.a(i16, c0Var.f140719d, c0Var.f140723h, c0Var.f140717b, i4Var.f140855y0, str, this.f140980d), new r3(this));
        long j16 = i4Var.f140822f.f140717b;
    }
}
