package com.tencent.mm.plugin.mv.ui.uic;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.tencent.mm.R;
import com.tencent.mm.plugin.thumbplayer.view.MMTPVideoLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class b4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f142234d;

    /* renamed from: e, reason: collision with root package name */
    public Object f142235e;

    /* renamed from: f, reason: collision with root package name */
    public long f142236f;

    /* renamed from: g, reason: collision with root package name */
    public int f142237g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f142238h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h4 f142239i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4(int i16, h4 h4Var, Continuation continuation) {
        super(2, continuation);
        this.f142238h = i16;
        this.f142239i = h4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b4(this.f142238h, this.f142239i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        xa3.q qVar;
        Object objG;
        androidx.recyclerview.widget.h3 h3Var;
        long j16;
        u64.b effector;
        y64.b player;
        y64.b player2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f142237g;
        oh5.f0 f0Var = oh5.f0.f319900a;
        h4 h4Var = this.f142239i;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb6 = new StringBuilder("refreshVideo: ");
            int i17 = this.f142238h;
            sb6.append(i17);
            sb6.append(' ');
            sb6.append(h4Var.f142354p);
            com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.Mv.MusicMvMakerFixEditUIC", sb6.toString(), new Object[0]);
            if (h4Var.f142354p >= 0) {
                y64.d dVar = h4Var.f142361w;
                if ((dVar == null || (player2 = dVar.getPlayer()) == null || !((y64.v) player2).s()) ? false : true) {
                    Object obj2 = h4Var.f142346e.get(h4Var.f142354p);
                    kotlin.jvm.internal.o.f(obj2, "get(...)");
                    xa3.q qVar2 = (xa3.q) obj2;
                    y64.d dVar2 = h4Var.f142361w;
                    x64.a aVar2 = (dVar2 == null || (player = dVar2.getPlayer()) == null) ? null : ((y64.v) player).M;
                    y64.d dVar3 = h4Var.f142361w;
                    xa3.j0.f421921a.j(h4Var.getActivity(), h4Var.f142357s, h4Var.f142354p, qVar2, aVar2, (dVar3 == null || (effector = dVar3.getEffector()) == null) ? null : ((u64.h0) effector).f370308c);
                }
            }
            androidx.recyclerview.widget.h3 h3VarO0 = h4Var.F3().o0(i17);
            if (h3VarO0 == null) {
                return f0Var;
            }
            Object obj3 = h4Var.f142346e.get(i17);
            kotlin.jvm.internal.o.f(obj3, "get(...)");
            qVar = (xa3.q) obj3;
            h4Var.f142354p = i17;
            if (qVar.f421954i) {
                ca3.t.g().a().c(qVar.f421950e);
            }
            xa3.o oVar = qVar.f421956n;
            long jD = oVar != null ? oVar.d() : 0L;
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293216c;
            a4 a4Var = new a4(qVar, null);
            this.f142234d = h3VarO0;
            this.f142235e = qVar;
            this.f142236f = jD;
            this.f142237g = 1;
            objG = kotlinx.coroutines.l.g(o0Var, a4Var, this);
            if (objG == aVar) {
                return aVar;
            }
            long j17 = jD;
            h3Var = h3VarO0;
            j16 = j17;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j16 = this.f142236f;
            xa3.q qVar3 = (xa3.q) this.f142235e;
            androidx.recyclerview.widget.h3 h3Var2 = (androidx.recyclerview.widget.h3) this.f142234d;
            ResultKt.throwOnFailure(obj);
            h3Var = h3Var2;
            qVar = qVar3;
            objG = obj;
        }
        r64.a aVar3 = (r64.a) objG;
        if (aVar3 == null) {
            return f0Var;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMvMakerFixEditUIC", "refreshVideo mediaInfo:" + aVar3, null);
        FrameLayout frameLayout = (FrameLayout) h3Var.itemView.findViewById(R.id.oy7);
        Object obj4 = h4Var.f142361w;
        View view = obj4 instanceof View ? (View) obj4 : null;
        if ((view != null ? view.getParent() : null) != null) {
            Object obj5 = h4Var.f142361w;
            View view2 = obj5 instanceof View ? (View) obj5 : null;
            ViewParent parent = view2 != null ? view2.getParent() : null;
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                Object obj6 = h4Var.f142361w;
                kotlin.jvm.internal.o.e(obj6, "null cannot be cast to non-null type android.view.View");
                viewGroup.removeView((View) obj6);
            }
        }
        frameLayout.removeAllViews();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        Object obj7 = h4Var.f142361w;
        View view3 = obj7 instanceof View ? (View) obj7 : null;
        if (view3 != null) {
            frameLayout.addView(view3, layoutParams);
        }
        ((ProgressBar) h3Var.itemView.findViewById(R.id.kp6)).setProgress(0);
        y64.d dVar4 = h4Var.f142361w;
        if (dVar4 != 0) {
            ((MMTPVideoLayout) dVar4).d();
            View view4 = dVar4 instanceof View ? (View) dVar4 : null;
            if (view4 != null) {
                view4.setKeepScreenOn(true);
            }
            y64.b player3 = dVar4.getPlayer();
            if (player3 != null) {
                ((y64.v) player3).R();
            }
            dVar4.setMediaInfo(aVar3);
            y64.b player4 = dVar4.getPlayer();
            if (player4 != null) {
                ((y64.v) player4).f432468k = true;
            }
            y64.b player5 = dVar4.getPlayer();
            if (player5 != null) {
                ((y64.v) player5).C(true);
            }
            y64.b player6 = dVar4.getPlayer();
            if (player6 != null) {
                ((y64.v) player6).A(true);
            }
            u64.b.a(dVar4.getEffector(), 0.0f, 1, null);
            y64.b player7 = dVar4.getPlayer();
            if (player7 != null) {
                ((y64.v) player7).H(j16, (qVar.f421951f - qVar.f421950e) + j16);
            }
            y64.b player8 = dVar4.getPlayer();
            if (player8 != null) {
                ((y64.v) player8).O();
            }
            y64.b player9 = dVar4.getPlayer();
            if (player9 != null) {
                ((y64.v) player9).I(new z3(qVar, j16, h3Var), 30L);
            }
        }
        return f0Var;
    }
}
