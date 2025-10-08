package iv3;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class a1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f272693d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f272694e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f272695f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f272696g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List f272697h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ List f272698i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ q1 f272699m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ List f272700n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ List f272701o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ List f272702p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ zx3.n f272703q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(List list, Context context, int i16, List list2, List list3, q1 q1Var, List list4, List list5, List list6, zx3.n nVar, Continuation continuation) {
        super(2, continuation);
        this.f272694e = list;
        this.f272695f = context;
        this.f272696g = i16;
        this.f272697h = list2;
        this.f272698i = list3;
        this.f272699m = q1Var;
        this.f272700n = list4;
        this.f272701o = list5;
        this.f272702p = list6;
        this.f272703q = nVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$startFirstLikeBannerAnim$1");
        a1 a1Var = new a1(this.f272694e, this.f272695f, this.f272696g, this.f272697h, this.f272698i, this.f272699m, this.f272700n, this.f272701o, this.f272702p, this.f272703q, continuation);
        a1Var.f272693d = obj;
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$startFirstLikeBannerAnim$1");
        return a1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$startFirstLikeBannerAnim$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$startFirstLikeBannerAnim$1");
        a1 a1Var = (a1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        a1Var.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$startFirstLikeBannerAnim$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$startFirstLikeBannerAnim$1");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        String str;
        q1 q1Var;
        a1 a1Var = this;
        String str2 = "invokeSuspend";
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$startFirstLikeBannerAnim$1");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) a1Var.f272693d;
        Iterator it5 = a1Var.f272694e.iterator();
        while (it5.hasNext()) {
            int iIntValue = ((Number) it5.next()).intValue();
            ImageView imageView = new ImageView(a1Var.f272695f);
            imageView.setPivotX(0.0f);
            imageView.setPivotY(0.0f);
            imageView.setRotation(15.0f);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            double d16 = a1Var.f272696g;
            l lVar = q1.Y;
            float fB = (float) (d16 + lVar.b() + ((Number) a1Var.f272697h.get(iIntValue)).doubleValue());
            imageView.setTranslationX(fB);
            double dDoubleValue = ((Number) a1Var.f272698i.get(iIntValue)).doubleValue() + (fB * lVar.c());
            imageView.setTranslationY((float) dDoubleValue);
            q1 q1Var2 = a1Var.f272699m;
            com.tencent.mm.sdk.platformtools.m2.j(q1Var2.j(), "triggerNumAnim add view " + imageView.getTranslationX() + ' ' + imageView.getTranslationY(), null);
            AdAttitudePlayView adAttitudePlayViewJ = q1Var2.J();
            if (adAttitudePlayViewJ != null) {
                SnsMethodCalculate.markStartTimeMs("getBarW", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$Companion");
                SnsMethodCalculate.markStartTimeMs("access$getBarW$cp", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
                SnsMethodCalculate.markEndTimeMs("access$getBarW$cp", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
                int i16 = q1.Z;
                SnsMethodCalculate.markEndTimeMs("getBarW", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$Companion");
                SnsMethodCalculate.markStartTimeMs("getBarH", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$Companion");
                it = it5;
                SnsMethodCalculate.markStartTimeMs("access$getBarH$cp", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
                SnsMethodCalculate.markEndTimeMs("access$getBarH$cp", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
                int i17 = q1.f272950a0;
                SnsMethodCalculate.markEndTimeMs("getBarH", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$Companion");
                adAttitudePlayViewJ.addView(imageView, i16, i17);
            } else {
                it = it5;
            }
            int iIntValue2 = ((Number) a1Var.f272700n.get(iIntValue)).intValue();
            if (((LinkedHashMap) q1.x(q1Var2)).get(new Integer(iIntValue2)) != null) {
                imageView.setImageBitmap((Bitmap) ((LinkedHashMap) q1.x(q1Var2)).get(new Integer(iIntValue2)));
                str = str2;
                q1Var = q1Var2;
            } else {
                SnsMethodCalculate.markStartTimeMs("access$getExceptionHandler$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
                kotlinx.coroutines.q0 q0Var = q1Var2.f272963t;
                SnsMethodCalculate.markEndTimeMs("access$getExceptionHandler$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent");
                kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
                str = str2;
                q1Var = q1Var2;
                kotlinx.coroutines.l.d(x0Var, q0Var.plus(((yk5.a) kotlinx.coroutines.internal.b0.f293133a).f437514h), null, new x0(a1Var.f272703q, iIntValue2, a1Var.f272699m, imageView, null), 2, null);
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setStartDelay(((Number) a1Var.f272701o.get(iIntValue)).longValue());
            valueAnimatorOfFloat.setDuration(((Number) a1Var.f272702p.get(iIntValue)).longValue());
            valueAnimatorOfFloat.addUpdateListener(new y0(a1Var.f272702p, iIntValue, imageView, a1Var.f272696g, a1Var.f272697h, fB, dDoubleValue));
            valueAnimatorOfFloat.addListener(new z0(q1Var, imageView));
            q1.A(q1Var, q1.z(q1Var) + 1);
            valueAnimatorOfFloat.start();
            a1Var = this;
            it5 = it;
            str2 = str;
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs(str2, "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$startFirstLikeBannerAnim$1");
        return f0Var;
    }
}
