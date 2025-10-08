package p62;

import android.graphics.Rect;
import android.view.View;
import android.widget.ScrollView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class s9 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f325127d;

    /* renamed from: e */
    public final /* synthetic */ gb f325128e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s9(gb gbVar, Continuation continuation) {
        super(2, continuation);
        this.f325128e = gbVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s9(this.f325128e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f325127d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f325127d = 1;
            if (kotlinx.coroutines.j1.b(10L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Rect rect = new Rect();
        gb gbVar = this.f325128e;
        ((View) ((oh5.n) gbVar.f324791u).getValue()).getGlobalVisibleRect(rect);
        ((View) ((oh5.n) gbVar.B).getValue()).getGlobalVisibleRect(new Rect());
        int height = ((ScrollView) ((oh5.n) gbVar.f324777d).getValue()).getHeight();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveNoticeQRCodeUIC", "#fixContentLayoutSize realSpace=" + height + " mQrCodeRootView.height=" + gbVar.E3().getHeight(), null);
        if (height > 0 && gbVar.E3().getHeight() > 0) {
            if (height < gbVar.E3().getHeight()) {
                float height2 = height / gbVar.E3().getHeight();
                gbVar.E3().setScaleX(height2);
                gbVar.E3().setScaleY(height2);
            } else {
                gbVar.E3().setScaleX(1.0f);
                gbVar.E3().setScaleY(1.0f);
            }
        }
        gbVar.D3().setVisibility(0);
        return oh5.f0.f319900a;
    }
}
