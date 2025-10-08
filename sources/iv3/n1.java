package iv3;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class n1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f272904d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f272905e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f272906f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f272907g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ q1 f272908h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f272909i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ zx3.n f272910m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(Context context, int i16, kotlin.jvm.internal.f0 f0Var, q1 q1Var, int i17, zx3.n nVar, Continuation continuation) {
        super(2, continuation);
        this.f272905e = context;
        this.f272906f = i16;
        this.f272907g = f0Var;
        this.f272908h = q1Var;
        this.f272909i = i17;
        this.f272910m = nVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$triggerBarAnim$1");
        n1 n1Var = new n1(this.f272905e, this.f272906f, this.f272907g, this.f272908h, this.f272909i, this.f272910m, continuation);
        n1Var.f272904d = obj;
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$triggerBarAnim$1");
        return n1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$triggerBarAnim$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$triggerBarAnim$1");
        n1 n1Var = (n1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        n1Var.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$triggerBarAnim$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$triggerBarAnim$1");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$triggerBarAnim$1");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f272904d;
        ImageView imageView = new ImageView(this.f272905e);
        imageView.setPivotX(0.0f);
        imageView.setPivotY(0.0f);
        imageView.setRotation(15.0f);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        int i16 = this.f272906f;
        imageView.setTranslationX((float) (i16 + q1.Y.b()));
        kotlin.jvm.internal.f0 f0Var = this.f272907g;
        imageView.setTranslationY(f0Var.f292775d);
        q1 q1Var = this.f272908h;
        com.tencent.mm.sdk.platformtools.m2.j(q1Var.j(), "triggerNumAnim add view " + imageView.getTranslationX() + ' ' + imageView.getTranslationY(), null);
        AdAttitudePlayView adAttitudePlayViewJ = q1Var.J();
        if (adAttitudePlayViewJ != null) {
            SnsMethodCalculate.markStartTimeMs("getBarW", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$Companion");
            SnsMethodCalculate.markStartTimeMs("access$getBarW$cp", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
            SnsMethodCalculate.markEndTimeMs("access$getBarW$cp", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
            int i17 = q1.Z;
            SnsMethodCalculate.markEndTimeMs("getBarW", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$Companion");
            SnsMethodCalculate.markStartTimeMs("getBarH", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$Companion");
            SnsMethodCalculate.markStartTimeMs("access$getBarH$cp", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
            SnsMethodCalculate.markEndTimeMs("access$getBarH$cp", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
            int i18 = q1.f272950a0;
            SnsMethodCalculate.markEndTimeMs("getBarH", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$Companion");
            adAttitudePlayViewJ.addView(imageView, i17, i18);
        }
        Map mapX = q1.x(q1Var);
        int i19 = this.f272909i;
        if (((LinkedHashMap) mapX).get(new Integer(i19)) != null) {
            imageView.setImageBitmap((Bitmap) ((LinkedHashMap) q1.x(q1Var)).get(new Integer(i19)));
        } else {
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.l.d(x0Var, ((yk5.a) kotlinx.coroutines.internal.b0.f293133a).f437514h, null, new k1(this.f272910m, this.f272909i, this.f272908h, imageView, null), 2, null);
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(2000L);
        valueAnimatorOfFloat.addUpdateListener(new l1(imageView, i16, f0Var));
        valueAnimatorOfFloat.addListener(new m1(q1Var, imageView));
        q1.A(q1Var, q1.z(q1Var) + 1);
        valueAnimatorOfFloat.start();
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$triggerBarAnim$1");
        return f0Var2;
    }
}
