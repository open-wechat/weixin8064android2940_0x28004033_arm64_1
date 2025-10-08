package iv3;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class k1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f272854d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zx3.n f272855e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f272856f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q1 f272857g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ImageView f272858h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(zx3.n nVar, int i16, q1 q1Var, ImageView imageView, Continuation continuation) {
        super(2, continuation);
        this.f272855e = nVar;
        this.f272856f = i16;
        this.f272857g = q1Var;
        this.f272858h = imageView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$triggerBarAnim$1$1");
        k1 k1Var = new k1(this.f272855e, this.f272856f, this.f272857g, this.f272858h, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$triggerBarAnim$1$1");
        return k1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$triggerBarAnim$1$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$triggerBarAnim$1$1");
        Object objInvokeSuspend = ((k1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$triggerBarAnim$1$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$triggerBarAnim$1$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String str;
        List listA;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$triggerBarAnim$1$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f272854d;
        int i17 = this.f272856f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            zx3.g gVarA = this.f272855e.a();
            if (gVarA == null || (listA = gVarA.a()) == null || (str = (String) listA.get(i17)) == null) {
                str = "";
            }
            qu3.r rVar = qu3.r.f340370a;
            this.f272854d = 1;
            obj = rVar.a(str, 20000L, this);
            if (obj == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$triggerBarAnim$1$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$triggerBarAnim$1$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        Bitmap bitmap = (Bitmap) obj;
        q1.x(this.f272857g).put(new Integer(i17), bitmap);
        if (bitmap != null) {
            this.f272858h.setImageBitmap(bitmap);
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$triggerBarAnim$1$1");
        return f0Var;
    }
}
