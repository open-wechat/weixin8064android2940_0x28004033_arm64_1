package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.view.MMPAGView;
import com.tencent.tav.core.AssetExtension;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class jj extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ uj f112212d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.g0 f112213e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f112214f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ LinkedList f112215g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f112216h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.x0 f112217i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f112218m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jj(uj ujVar, kotlin.jvm.internal.g0 g0Var, kotlin.jvm.internal.h0 h0Var, LinkedList linkedList, kotlin.jvm.internal.h0 h0Var2, kotlinx.coroutines.x0 x0Var, Object obj, Continuation continuation) {
        super(2, continuation);
        this.f112212d = ujVar;
        this.f112213e = g0Var;
        this.f112214f = h0Var;
        this.f112215g = linkedList;
        this.f112216h = h0Var2;
        this.f112217i = x0Var;
        this.f112218m = obj;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new jj(this.f112212d, this.f112213e, this.f112214f, this.f112215g, this.f112216h, this.f112217i, this.f112218m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        jj jjVar = (jj) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        jjVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        uj ujVar = this.f112212d;
        int visibility = ujVar.f113318a.getVisibility();
        MMPAGView mMPAGView = ujVar.f113318a;
        if (visibility != 0) {
            mMPAGView.setVisibility(0);
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGiftPlayPagWidget", "playFundingTaskAnim start", null);
        long jC = nt0.kc.c();
        kotlin.jvm.internal.g0 g0Var = this.f112213e;
        g0Var.f292780d = jC;
        mMPAGView.g();
        kc2.c cVar = (kc2.c) this.f112214f.f292782d;
        if (cVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveBgmPlayer", AssetExtension.SCENE_PLAY, null);
            ((y64.f0) cVar.f288378a).start();
        }
        LinkedList linkedList = this.f112215g;
        if (!(linkedList == null || linkedList.isEmpty())) {
            this.f112216h.f292782d = kotlinx.coroutines.l.d(this.f112217i, null, kotlinx.coroutines.z0.UNDISPATCHED, new fj(this.f112215g, g0Var.f292780d, this.f112218m, null), 1, null);
        }
        return oh5.f0.f319900a;
    }
}
