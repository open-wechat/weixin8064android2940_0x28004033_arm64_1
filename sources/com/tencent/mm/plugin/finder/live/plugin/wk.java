package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.view.MMPAGView;
import com.tencent.tav.core.AssetExtension;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class wk extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ll f108888d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.g0 f108889e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f108890f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ LinkedList f108891g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f108892h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.x0 f108893i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f108894m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wk(ll llVar, kotlin.jvm.internal.g0 g0Var, kotlin.jvm.internal.h0 h0Var, LinkedList linkedList, kotlin.jvm.internal.h0 h0Var2, kotlinx.coroutines.x0 x0Var, Object obj, Continuation continuation) {
        super(2, continuation);
        this.f108888d = llVar;
        this.f108889e = g0Var;
        this.f108890f = h0Var;
        this.f108891g = linkedList;
        this.f108892h = h0Var2;
        this.f108893i = x0Var;
        this.f108894m = obj;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new wk(this.f108888d, this.f108889e, this.f108890f, this.f108891g, this.f108892h, this.f108893i, this.f108894m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        wk wkVar = (wk) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        wkVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ll llVar = this.f108888d;
        int visibility = llVar.f107352p.getVisibility();
        MMPAGView mMPAGView = llVar.f107352p;
        if (visibility != 0) {
            mMPAGView.setVisibility(0);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftPlayPlugin", "playFundingTaskAnim start", null);
        long jC = nt0.kc.c();
        kotlin.jvm.internal.g0 g0Var = this.f108889e;
        g0Var.f292780d = jC;
        mMPAGView.g();
        kc2.c cVar = (kc2.c) this.f108890f.f292782d;
        if (cVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveBgmPlayer", AssetExtension.SCENE_PLAY, null);
            ((y64.f0) cVar.f288378a).start();
        }
        LinkedList linkedList = this.f108891g;
        if (!(linkedList == null || linkedList.isEmpty())) {
            this.f108892h.f292782d = kotlinx.coroutines.l.d(this.f108893i, null, kotlinx.coroutines.z0.UNDISPATCHED, new uk(this.f108891g, g0Var.f292780d, this.f108894m, null), 1, null);
        }
        return oh5.f0.f319900a;
    }
}
