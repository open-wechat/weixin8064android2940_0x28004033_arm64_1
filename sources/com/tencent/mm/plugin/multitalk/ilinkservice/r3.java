package com.tencent.mm.plugin.multitalk.ilinkservice;

import wq4.kn6;

/* loaded from: classes13.dex */
public class r3 implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s3 f140957a;

    public r3(s3 s3Var) {
        this.f140957a = s3Var;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        kn6 kn6Var = (kn6) oVar.f66621b.f66604a;
        s3 s3Var = this.f140957a;
        c cVar = s3Var.f140981e.Y;
        String str2 = s3Var.f140980d;
        int i18 = kn6Var.f403294e;
        com.tencent.mm.plugin.multitalk.model.v0 v0Var = cVar.f140713a;
        v0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkManager", "onDoScreenSharingSecurityCheck filemd5:%s ret:%d checkRet:%d", str2, Integer.valueOf(i17), Integer.valueOf(i18));
        ((rd5.t0) rd5.t0.f344539d).A("delayChecking");
        com.tencent.mm.plugin.multitalk.model.c3 c3Var = v0Var.f141363p1;
        if (c3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MT.MultiTalkManager", "mFileSecurity is null", null);
            return;
        }
        c3Var.f141101b = Boolean.valueOf(i18 == 0);
        c3Var.f141100a = str2;
        androidx.lifecycle.j0 j0Var = v0Var.f141365q1;
        if (j0Var != null) {
            j0Var.postValue(c3Var);
        }
    }
}
