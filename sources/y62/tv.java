package y62;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.crit.LiveCritBuffAnimView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class tv extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f431862d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ cw f431863e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ld2.g1 f431864f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f431865g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tv(cw cwVar, ld2.g1 g1Var, Object obj, Continuation continuation) {
        super(2, continuation);
        this.f431863e = cwVar;
        this.f431864f = g1Var;
        this.f431865g = obj;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new tv(this.f431863e, this.f431864f, this.f431865g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((tv) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        LiveCritBuffAnimView liveCritBuffAnimView;
        wa2.l0 l0VarE;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f431862d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f431862d = 1;
            if (kotlinx.coroutines.j1.b(1000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        String str = this.f431864f.f297641s;
        cw cwVar = this.f431863e;
        ka2.w wVar = (ka2.w) cwVar.E3(ka2.w.class);
        FrameLayout criticalGiftLayout = (wVar == null || (l0VarE = ((q92.a) wVar.x1()).e(str)) == null) ? null : l0VarE.getCriticalGiftLayout();
        if (criticalGiftLayout != null) {
            View childAt = criticalGiftLayout.getChildAt(0);
            if (childAt == null || !(childAt instanceof LiveCritBuffAnimView)) {
                criticalGiftLayout.removeAllViews();
                Context context = criticalGiftLayout.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                liveCritBuffAnimView = new LiveCritBuffAnimView(context);
                criticalGiftLayout.addView(liveCritBuffAnimView, new ViewGroup.LayoutParams(-2, -2));
            } else {
                liveCritBuffAnimView = (LiveCritBuffAnimView) childAt;
            }
            criticalGiftLayout.setVisibility(0);
            String string = liveCritBuffAnimView.getContext().getString(R.string.e49, cwVar.f430418t.format(this.f431865g));
            kotlin.jvm.internal.o.f(string, "getString(...)");
            liveCritBuffAnimView.a(string);
        }
        return oh5.f0.f319900a;
    }
}
