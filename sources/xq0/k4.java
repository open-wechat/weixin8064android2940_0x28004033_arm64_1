package xq0;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.RecordButton;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class k4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f426467d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426468e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4(ShootComposingPluginLayout shootComposingPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f426468e = shootComposingPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k4(this.f426468e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f426467d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f426468e.f65475w1.dismiss();
            long showShootGuideDelay = this.f426468e.getShowShootGuideDelay();
            this.f426467d = 1;
            if (kotlinx.coroutines.j1.b(showShootGuideDelay, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        RecordButton recordButton = this.f426468e.getRecordPlugin().f426373g;
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426468e;
        ir0.n nVar = shootComposingPluginLayout.D1;
        boolean z16 = nVar != null && nVar.f272136j;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (z16) {
            return f0Var;
        }
        if (shootComposingPluginLayout.f65472v.G() == null) {
            if (shootComposingPluginLayout.f65475w1.isShowing()) {
                shootComposingPluginLayout.f65475w1.dismiss();
            }
            return f0Var;
        }
        if (recordButton.getVisibility() == 0) {
            Context context = shootComposingPluginLayout.getContext();
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity == null || activity.isFinishing()) {
                return f0Var;
            }
            js0.m7 m7Var = (js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
            kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.k6(m7Var, null), 3, null);
            br0.e eVar = shootComposingPluginLayout.f65475w1;
            eVar.getClass();
            eVar.getContentView().measure(0, 0);
            int measuredWidth = eVar.getContentView().getMeasuredWidth();
            int measuredHeight = eVar.getContentView().getMeasuredHeight();
            int height = recordButton.getHeight();
            int[] iArr = new int[2];
            recordButton.getLocationInWindow(iArr);
            int i17 = (iArr[1] - 0) - measuredHeight;
            int i18 = eVar.f17487e ? (iArr[0] + (height / 2)) - (measuredWidth / 2) : iArr[0];
            eVar.setAnimationStyle(R.style.f50134rl);
            eVar.showAtLocation(recordButton, 0, i18, i17);
            shootComposingPluginLayout.f65483z1++;
        }
        return f0Var;
    }
}
