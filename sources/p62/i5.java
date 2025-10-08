package p62;

import android.widget.ScrollView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class i5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f324831d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l8 f324832e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i5(l8 l8Var, Continuation continuation) {
        super(2, continuation);
        this.f324832e = l8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i5(this.f324832e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f324831d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f324831d = 1;
            if (kotlinx.coroutines.j1.b(10L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        l8 l8Var = this.f324832e;
        int height = ((ScrollView) ((oh5.n) l8Var.f324922h).getValue()).getHeight();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveNoticeQRCodeUIC", "#fixContentLayoutSize realSpace=" + height + " mQrCodeRootView.height=" + l8Var.T3().getHeight(), null);
        if (height > 0 && l8Var.T3().getHeight() > 0) {
            if (height < l8Var.T3().getHeight()) {
                float height2 = height / l8Var.T3().getHeight();
                l8Var.T3().setPivotY(0.0f);
                l8Var.T3().setScaleX(height2);
                l8Var.T3().setScaleY(height2);
            } else {
                l8Var.T3().setScaleX(1.0f);
                l8Var.T3().setScaleY(1.0f);
            }
        }
        l8Var.Q3().setVisibility(0);
        return oh5.f0.f319900a;
    }
}
