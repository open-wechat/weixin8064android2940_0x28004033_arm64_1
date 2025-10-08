package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.view.MMPAGView;
import kotlin.Result;

/* loaded from: classes3.dex */
public final class sj implements s65.v1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f113137d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ uj f113138e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f113139f;

    public sj(kotlin.jvm.internal.c0 c0Var, uj ujVar, kotlinx.coroutines.q qVar) {
        this.f113137d = c0Var;
        this.f113138e = ujVar;
        this.f113139f = qVar;
    }

    @Override // s65.v1
    public void a(MMPAGView mMPAGView) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGiftPlayPagWidget", "start random gift animation, onAnimationCancel", null);
        kotlin.jvm.internal.c0 c0Var = this.f113137d;
        if (c0Var.f292771d) {
            return;
        }
        c0Var.f292771d = true;
        this.f113138e.f113318a.i(this);
        Result.Companion companion = Result.INSTANCE;
        this.f113139f.resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
    }

    @Override // s65.v1
    public void b(MMPAGView mMPAGView) {
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGiftPlayPagWidget", "start random gift animation, onAnimationEnd", null);
        kotlin.jvm.internal.c0 c0Var = this.f113137d;
        if (c0Var.f292771d) {
            return;
        }
        c0Var.f292771d = true;
        this.f113138e.f113318a.i(this);
        Result.Companion companion = Result.INSTANCE;
        this.f113139f.resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
    }

    @Override // s65.v1
    public void d(MMPAGView mMPAGView) {
    }

    @Override // s65.v1
    public void e(MMPAGView mMPAGView) {
    }
}
