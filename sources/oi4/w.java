package oi4;

import android.graphics.RectF;
import android.view.View;
import com.tencent.mm.plugin.websearch.ui.MMFTSImageRecognitionUI;
import com.tencent.mm.ui.nk;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class w extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFTSImageRecognitionUI f320070d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f320071e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RectF f320072f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f320073g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f320074h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(MMFTSImageRecognitionUI mMFTSImageRecognitionUI, String str, RectF rectF, String str2, kotlin.jvm.internal.h0 h0Var, Continuation continuation) {
        super(2, continuation);
        this.f320070d = mMFTSImageRecognitionUI;
        this.f320071e = str;
        this.f320072f = rectF;
        this.f320073g = str2;
        this.f320074h = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w(this.f320070d, this.f320071e, this.f320072f, this.f320073g, this.f320074h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        w wVar = (w) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        wVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        int i16 = MMFTSImageRecognitionUI.G;
        MMFTSImageRecognitionUI mMFTSImageRecognitionUI = this.f320070d;
        ri4.k kVarR6 = mMFTSImageRecognitionUI.R6();
        String str = mMFTSImageRecognitionUI.f171629n;
        if (str == null) {
            kotlin.jvm.internal.o.o("imgPath");
            throw null;
        }
        ah0.v.V(new ri4.g(str, kVarR6));
        View view = (View) ((oh5.n) mMFTSImageRecognitionUI.f171628m).getValue();
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop() + nk.h(view.getContext()), view.getPaddingRight(), view.getPaddingBottom());
        view.setOnClickListener(new q(mMFTSImageRecognitionUI));
        mMFTSImageRecognitionUI.getContentView().setOnClickListener(new r(mMFTSImageRecognitionUI));
        mMFTSImageRecognitionUI.getContentView().postDelayed(new v(this.f320070d, this.f320071e, this.f320072f, this.f320073g, this.f320074h), 100L);
        return oh5.f0.f319900a;
    }
}
