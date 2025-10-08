package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class v2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f153236d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ js3.a0 f153237e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k3 f153238f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2(js3.a0 a0Var, k3 k3Var, Continuation continuation) {
        super(2, continuation);
        this.f153237e = a0Var;
        this.f153238f = k3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initBlurBG$1");
        v2 v2Var = new v2(this.f153237e, this.f153238f, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initBlurBG$1");
        return v2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initBlurBG$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initBlurBG$1");
        Object objInvokeSuspend = ((v2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initBlurBG$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initBlurBG$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objI;
        Object objG;
        Bitmap bitmap;
        RoundCornerRelativeLayout roundCornerRelativeLayoutV;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initBlurBG$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f153236d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        k3 k3Var = this.f153238f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            String coverUrl = this.f153237e.coverUrl;
            kotlin.jvm.internal.o.f(coverUrl, "coverUrl");
            this.f153236d = 1;
            SnsMethodCalculate.markStartTimeMs("downloadImg", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper2");
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            mx3.q0 q0Var = new mx3.q0(rVar);
            SnsMethodCalculate.markStartTimeMs("downloadImgForAdLandingPages", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper2");
            mx3.t0.b("adId", coverUrl, false, 0, 0, q0Var);
            SnsMethodCalculate.markEndTimeMs("downloadImgForAdLandingPages", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper2");
            objI = rVar.i();
            SnsMethodCalculate.markEndTimeMs("downloadImg", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper2");
            if (objI == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initBlurBG$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initBlurBG$1");
                    throw illegalStateException;
                }
                ResultKt.throwOnFailure(obj);
                objG = obj;
                bitmap = (Bitmap) objG;
                if (bitmap != null && (roundCornerRelativeLayoutV = k3Var.V()) != null) {
                    roundCornerRelativeLayoutV.setBackground(new BitmapDrawable(k3.N(k3Var).getResources(), bitmap));
                }
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initBlurBG$1");
                return f0Var;
            }
            ResultKt.throwOnFailure(obj);
            objI = obj;
        }
        Bitmap bitmap2 = (Bitmap) objI;
        if (bitmap2 == null) {
            SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initBlurBG$1");
            return f0Var;
        }
        if (bitmap2.getHeight() == 0) {
            SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initBlurBG$1");
            return f0Var;
        }
        k3Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getCoverImageView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        SnsMethodCalculate.markEndTimeMs("getCoverImageView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        k3Var.f153148w.setScaleType(ImageView.ScaleType.CENTER_CROP);
        SnsMethodCalculate.markStartTimeMs("getCoverImageView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        SnsMethodCalculate.markEndTimeMs("getCoverImageView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent");
        k3Var.f153148w.setImageDrawable(new BitmapDrawable(k3.N(k3Var).getResources(), bitmap2));
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293216c;
        u2 u2Var = new u2(k3Var, bitmap2, null);
        this.f153236d = 2;
        objG = kotlinx.coroutines.l.g(o0Var, u2Var, this);
        if (objG == aVar) {
            SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initBlurBG$1");
            return aVar;
        }
        bitmap = (Bitmap) objG;
        if (bitmap != null) {
            roundCornerRelativeLayoutV.setBackground(new BitmapDrawable(k3.N(k3Var).getResources(), bitmap));
        }
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingMusicComponent$initBlurBG$1");
        return f0Var;
    }
}
