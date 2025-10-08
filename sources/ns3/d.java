package ns3;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaContainerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import qu3.r;
import vh5.l;

/* loaded from: classes4.dex */
public final class d extends l implements p {

    /* renamed from: d */
    public int f314048d;

    /* renamed from: e */
    public final /* synthetic */ f f314049e;

    /* renamed from: f */
    public final /* synthetic */ PanoramaContainerView f314050f;

    /* renamed from: g */
    public final /* synthetic */ String f314051g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar, PanoramaContainerView panoramaContainerView, String str, Continuation continuation) {
        super(2, continuation);
        this.f314049e = fVar;
        this.f314050f = panoramaContainerView;
        this.f314051g = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaViewController$setImageViewRes$2");
        d dVar = new d(this.f314049e, this.f314050f, this.f314051g, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaViewController$setImageViewRes$2");
        return dVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaViewController$setImageViewRes$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaViewController$setImageViewRes$2");
        Object objInvokeSuspend = ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaViewController$setImageViewRes$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaViewController$setImageViewRes$2");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaViewController$setImageViewRes$2");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f314048d;
        PanoramaContainerView panoramaContainerView = this.f314050f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            SnsMethodCalculate.markStartTimeMs("access$getData$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaViewController");
            b bVar = this.f314049e.f314053a;
            SnsMethodCalculate.markEndTimeMs("access$getData$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaViewController");
            bVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getShowLoading", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaData");
            SnsMethodCalculate.markEndTimeMs("getShowLoading", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaData");
            if (bVar.f314043b) {
                panoramaContainerView.b(true);
            }
            r rVar = r.f340370a;
            this.f314048d = 1;
            obj = rVar.a(this.f314051g, 10000L, this);
            if (obj == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaViewController$setImageViewRes$2");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaViewController$setImageViewRes$2");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            panoramaContainerView.setImageBitmap(bitmap);
        }
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.panorama.PanoramaViewController$setImageViewRes$2");
        return f0Var;
    }
}
