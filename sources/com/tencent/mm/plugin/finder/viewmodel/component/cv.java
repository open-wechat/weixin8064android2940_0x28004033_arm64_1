package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class cv extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f126030d;

    /* renamed from: e */
    public final /* synthetic */ kv f126031e;

    /* renamed from: f */
    public final /* synthetic */ u70 f126032f;

    /* renamed from: g */
    public final /* synthetic */ int f126033g;

    /* renamed from: h */
    public final /* synthetic */ StringBuilder f126034h;

    /* renamed from: i */
    public final /* synthetic */ sf2.l4 f126035i;

    /* renamed from: m */
    public final /* synthetic */ sf2.j5 f126036m;

    /* renamed from: n */
    public final /* synthetic */ int f126037n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cv(kv kvVar, u70 u70Var, int i16, StringBuilder sb6, sf2.l4 l4Var, sf2.j5 j5Var, int i17, Continuation continuation) {
        super(2, continuation);
        this.f126031e = kvVar;
        this.f126032f = u70Var;
        this.f126033g = i16;
        this.f126034h = sb6;
        this.f126035i = l4Var;
        this.f126036m = j5Var;
        this.f126037n = i17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new cv(this.f126031e, this.f126032f, this.f126033g, this.f126034h, this.f126035i, this.f126036m, this.f126037n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((cv) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objI;
        androidx.recyclerview.widget.h3 h3VarO0;
        View view;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f126030d;
        kv kvVar = this.f126031e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            u70 uic = this.f126032f;
            kotlin.jvm.internal.o.f(uic, "$uic");
            int i17 = this.f126033g;
            this.f126030d = 1;
            Integer[] numArr = kv.f126932r;
            kvVar.getClass();
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            us4.n nVar = new us4.n(rVar);
            RecyclerView recyclerViewF3 = uic.F3();
            FinderVideoLayout finderVideoLayout = (recyclerViewF3 == null || (h3VarO0 = recyclerViewF3.o0(uic.C3())) == null || (view = h3VarO0.itemView) == null) ? null : (FinderVideoLayout) view.findViewById(R.id.e_k);
            if (!(finderVideoLayout instanceof FinderVideoLayout)) {
                finderVideoLayout = null;
            }
            if (finderVideoLayout == null) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPopupUIC", "waitBeforeFinWatchInterval but finder_banner_video_layout is null!", null);
                nVar.a(Boolean.FALSE);
            } else {
                long videoDurationMs = finderVideoLayout.getVideoDurationMs();
                long currentPosMs = finderVideoLayout.getCurrentPosMs();
                if ((videoDurationMs - currentPosMs) / 1000 <= i17) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPopupUIC", "waitBeforeFinWatchInterval suc, totalPlayMs=" + videoDurationMs + " curPlayMs=" + currentPosMs + " beforeFinWatchInterval=" + i17 + '!', null);
                    nVar.a(Boolean.TRUE);
                } else {
                    jv jvVar = new jv(videoDurationMs, i17, nVar, finderVideoLayout);
                    finderVideoLayout.s(jvVar);
                    rVar.l(new iv(nVar, finderVideoLayout, jvVar));
                }
            }
            objI = rVar.i();
            if (objI == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objI = obj;
        }
        boolean zBooleanValue = ((Boolean) objI).booleanValue();
        StringBuilder sb6 = this.f126034h;
        if (zBooleanValue) {
            sb6.append("waitBeforeFinWatchInterval suc,");
            kv.D3(kvVar, this.f126037n, sb6, this.f126035i, this.f126036m);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPopupUIC", sb6.toString(), null);
        } else {
            sb6.append("waitBeforeFinWatchInterval fail!");
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPopupUIC", sb6.toString(), null);
        }
        return oh5.f0.f319900a;
    }
}
