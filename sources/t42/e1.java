package t42;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class e1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public long f360863d;

    /* renamed from: e, reason: collision with root package name */
    public Object f360864e;

    /* renamed from: f, reason: collision with root package name */
    public int f360865f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f1 f360866g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f360867h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ View f360868i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ y42.l0 f360869m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(f1 f1Var, c75.s0 s0Var, View view, y42.l0 l0Var, Continuation continuation) {
        super(2, continuation);
        this.f360866g = f1Var;
        this.f360867h = s0Var;
        this.f360868i = view;
        this.f360869m = l0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e1(this.f360866g, this.f360867h, this.f360868i, this.f360869m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        long j16;
        e1 e1Var;
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f360865f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            j16 = this.f360866g.B;
            Context context = this.f360867h.f20431e;
            Activity activity = context instanceof Activity ? (Activity) context : null;
            RefreshLoadMoreLayout refreshLoadMoreLayout2 = activity != null ? (RefreshLoadMoreLayout) activity.findViewById(R.id.m6e) : null;
            e1Var = this;
            refreshLoadMoreLayout = refreshLoadMoreLayout2;
        } else if (i16 == 1) {
            long j17 = this.f360863d;
            refreshLoadMoreLayout = (RefreshLoadMoreLayout) this.f360864e;
            ResultKt.throwOnFailure(obj);
            e1Var = this;
            j16 = j17 - 100;
            e1Var.f360866g.B = j16;
        } else {
            if (i16 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j16 = this.f360863d;
            refreshLoadMoreLayout = (RefreshLoadMoreLayout) this.f360864e;
            ResultKt.throwOnFailure(obj);
            e1Var = this;
        }
        while (true) {
            oh5.f0 f0Var = oh5.f0.f319900a;
            c75.s0 s0Var = e1Var.f360867h;
            f1 f1Var = e1Var.f360866g;
            if (j16 <= 0) {
                ViewGroup viewGroup = f1Var.G;
                if (viewGroup != null) {
                    f1Var.J(viewGroup, 8);
                }
                f1Var.R(s0Var, e1Var.f360868i, e1Var.f360869m);
                f1Var.Q(s0Var);
                return f0Var;
            }
            boolean z16 = false;
            if (refreshLoadMoreLayout != null && refreshLoadMoreLayout.isRefreshing) {
                z16 = true;
            }
            if (z16) {
                f1Var.I(s0Var);
                return f0Var;
            }
            if (f1Var.C) {
                e1Var.f360864e = refreshLoadMoreLayout;
                e1Var.f360863d = j16;
                e1Var.f360865f = 2;
                if (kotlinx.coroutines.j1.b(100L, e1Var) == aVar) {
                    return aVar;
                }
            } else {
                e1Var.f360864e = refreshLoadMoreLayout;
                e1Var.f360863d = j16;
                e1Var.f360865f = 1;
                if (kotlinx.coroutines.j1.b(100L, e1Var) == aVar) {
                    return aVar;
                }
                j16 -= 100;
                e1Var.f360866g.B = j16;
            }
        }
    }
}
