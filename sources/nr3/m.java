package nr3;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f313749d;

    /* renamed from: e, reason: collision with root package name */
    public int f313750e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f313751f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ js3.w f313752g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f313753h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(View view, js3.w wVar, Context context, Continuation continuation) {
        super(2, continuation);
        this.f313751f = view;
        this.f313752g = wVar;
        this.f313753h = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$1");
        m mVar = new m(this.f313751f, this.f313752g, this.f313753h, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$1");
        return mVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$1");
        Object objInvokeSuspend = ((m) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ImageView imageView;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f313750e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            View view = this.f313751f;
            ImageView imageView2 = view != null ? (ImageView) view.findViewById(R.id.n3x) : null;
            js3.w wVar = this.f313752g;
            wVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getHeadImageUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHfScreenCombineFollowInfo$CombineFollowInfo");
            SnsMethodCalculate.markEndTimeMs("getHeadImageUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingHfScreenCombineFollowInfo$CombineFollowInfo");
            String str = wVar.f284003b;
            if (str == null) {
                str = "";
            }
            this.f313749d = imageView2;
            this.f313750e = 1;
            SnsMethodCalculate.markStartTimeMs("downloadImg", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper2");
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            mx3.s0.f307636a.a(str, new mx3.q0(rVar));
            Object objI = rVar.i();
            uh5.a aVar2 = uh5.a.f373049d;
            SnsMethodCalculate.markEndTimeMs("downloadImg", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesDownloadResourceHelper2");
            if (objI == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$1");
                return aVar;
            }
            imageView = imageView2;
            obj = objI;
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$1");
                throw illegalStateException;
            }
            imageView = (ImageView) this.f313749d;
            ResultKt.throwOnFailure(obj);
        }
        Bitmap bitmap = (Bitmap) obj;
        if (imageView != null) {
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        if (imageView != null) {
            imageView.setImageDrawable(new BitmapDrawable(this.f313753h.getResources(), bitmap));
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$1");
        return f0Var;
    }
}
