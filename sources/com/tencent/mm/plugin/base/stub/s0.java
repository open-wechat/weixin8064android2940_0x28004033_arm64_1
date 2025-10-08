package com.tencent.mm.plugin.base.stub;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class s0 implements qo4.i0, qo4.j0 {

    /* renamed from: a, reason: collision with root package name */
    public final qo4.i0 f88370a;

    /* renamed from: b, reason: collision with root package name */
    public final Runnable f88371b;

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f88372c = false;

    public s0(qo4.i0 i0Var, Runnable runnable) {
        this.f88370a = i0Var;
        this.f88371b = runnable;
    }

    @Override // qo4.j0
    public void a() {
        m2.j("MicroMsg.CustomSchemeDeepLinkCallBack", "markDeepLinkDoneWillBeCallback", null);
        this.f88372c = true;
    }

    @Override // qo4.i0
    public void b(int i16, int i17, String str, n1 n1Var, boolean z16) {
        m2.j("MicroMsg.CustomSchemeDeepLinkCallBack", "onSceneEndCallback", null);
        this.f88370a.b(i16, i17, str, n1Var, z16);
        if (this.f88372c) {
            return;
        }
        m2.j("MicroMsg.CustomSchemeDeepLinkCallBack", "onDeepLinkDone#onSceneEndCallback", null);
        this.f88371b.run();
    }

    @Override // qo4.j0
    public void c() {
        m2.j("MicroMsg.CustomSchemeDeepLinkCallBack", "onDeepLinkDone", null);
        this.f88371b.run();
    }
}
