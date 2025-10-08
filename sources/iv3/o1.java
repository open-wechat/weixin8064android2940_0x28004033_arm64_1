package iv3;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class o1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f272919d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f272920e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q1 f272921f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f272922g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(String str, q1 q1Var, int i16, Continuation continuation) {
        super(2, continuation);
        this.f272920e = str;
        this.f272921f = q1Var;
        this.f272922g = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$triggerDownloadBitmap$1$1");
        o1 o1Var = new o1(this.f272920e, this.f272921f, this.f272922g, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$triggerDownloadBitmap$1$1");
        return o1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$triggerDownloadBitmap$1$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$triggerDownloadBitmap$1$1");
        Object objInvokeSuspend = ((o1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$triggerDownloadBitmap$1$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$triggerDownloadBitmap$1$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$triggerDownloadBitmap$1$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f272919d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            qu3.r rVar = qu3.r.f340370a;
            this.f272919d = 1;
            obj = rVar.a(this.f272920e, 20000L, this);
            if (obj == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$triggerDownloadBitmap$1$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$triggerDownloadBitmap$1$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        Bitmap bitmap = (Bitmap) obj;
        q1 q1Var = this.f272921f;
        Map mapX = q1.x(q1Var);
        int i17 = this.f272922g;
        mapX.put(new Integer(i17), bitmap);
        com.tencent.mm.sdk.platformtools.m2.j(q1Var.j(), "banner bitmap " + i17 + " downloaded! " + bitmap, null);
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$triggerDownloadBitmap$1$1");
        return f0Var;
    }
}
