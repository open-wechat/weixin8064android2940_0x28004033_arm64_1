package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.view.MMPAGView;
import kotlin.Result;

/* loaded from: classes3.dex */
public final class fl implements s65.v1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f106652d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ll f106653e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f106654f;

    public fl(kotlin.jvm.internal.c0 c0Var, ll llVar, kotlinx.coroutines.q qVar) {
        this.f106652d = c0Var;
        this.f106653e = llVar;
        this.f106654f = qVar;
    }

    @Override // s65.v1
    public void a(MMPAGView mMPAGView) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftPlayPlugin", "start random gift animation, onAnimationCancel", null);
        kotlin.jvm.internal.c0 c0Var = this.f106652d;
        if (c0Var.f292771d) {
            return;
        }
        c0Var.f292771d = true;
        this.f106653e.f107352p.i(this);
        Result.Companion companion = Result.INSTANCE;
        this.f106654f.resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
    }

    @Override // s65.v1
    public void b(MMPAGView mMPAGView) {
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftPlayPlugin", "start random gift animation, onAnimationEnd", null);
        kotlin.jvm.internal.c0 c0Var = this.f106652d;
        if (c0Var.f292771d) {
            return;
        }
        c0Var.f292771d = true;
        this.f106653e.f107352p.i(this);
        Result.Companion companion = Result.INSTANCE;
        this.f106654f.resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
    }

    @Override // s65.v1
    public void e(MMPAGView mMPAGView) {
    }
}
