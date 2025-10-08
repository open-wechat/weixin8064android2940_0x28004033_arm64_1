package iv3;

import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class c3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f272733d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f272734e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d4 f272735f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f272736g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(kotlin.jvm.internal.h0 h0Var, d4 d4Var, kotlin.jvm.internal.h0 h0Var2, Continuation continuation) {
        super(2, continuation);
        this.f272734e = h0Var;
        this.f272735f = d4Var;
        this.f272736g = h0Var2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$setLikedAttitudeView$2");
        c3 c3Var = new c3(this.f272734e, this.f272735f, this.f272736g, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$setLikedAttitudeView$2");
        return c3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$setLikedAttitudeView$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$setLikedAttitudeView$2");
        Object objInvokeSuspend = ((c3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$setLikedAttitudeView$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$setLikedAttitudeView$2");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$setLikedAttitudeView$2");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f272733d;
        d4 d4Var = this.f272735f;
        qu3.r rVar = qu3.r.f340370a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            String str = (String) this.f272734e.f292782d;
            ImageView imageViewF = d4Var.F();
            this.f272733d = 1;
            if (rVar.e(str, imageViewF, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$setLikedAttitudeView$2");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$setLikedAttitudeView$2");
                    throw illegalStateException;
                }
                ResultKt.throwOnFailure(obj);
                oh5.f0 f0Var = oh5.f0.f319900a;
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$setLikedAttitudeView$2");
                return f0Var;
            }
            ResultKt.throwOnFailure(obj);
        }
        String str2 = (String) this.f272736g.f292782d;
        WeImageView weImageViewN = d4Var.N();
        this.f272733d = 2;
        if (rVar.e(str2, weImageViewN, this) == aVar) {
            SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$setLikedAttitudeView$2");
            return aVar;
        }
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$setLikedAttitudeView$2");
        return f0Var2;
    }
}
