package iv3;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.vfs.w6;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class v1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f273049d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zx3.p f273050e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d4 f273051f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(zx3.p pVar, d4 d4Var, Continuation continuation) {
        super(2, continuation);
        this.f273050e = pVar;
        this.f273051f = d4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$3");
        v1 v1Var = new v1(this.f273050e, this.f273051f, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$3");
        return v1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$3");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$3");
        Object objInvokeSuspend = ((v1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$3");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$3");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String strA;
        WeImageView weImageViewO;
        zx3.r rVarC;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$3");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f273049d;
        d4 d4Var = this.f273051f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            zx3.p pVar = this.f273050e;
            if (pVar == null || (rVarC = pVar.c()) == null || (strA = rVarC.a()) == null) {
                strA = "";
            }
            String strE = bv3.m.e(strA);
            if (!TextUtils.isEmpty(strE) && w6.k(strE) && (weImageViewO = d4Var.O()) != null) {
                weImageViewO.setImageDrawable(null);
            }
            qu3.r rVar = qu3.r.f340370a;
            this.f273049d = 1;
            obj = rVar.a(strA, 10000L, this);
            if (obj == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$3");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$3");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        Bitmap bitmap = (Bitmap) obj;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (bitmap == null) {
            SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$3");
            return f0Var;
        }
        d4Var.getClass();
        SnsMethodCalculate.markStartTimeMs("setLikeIconBitmap", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        SnsMethodCalculate.markEndTimeMs("setLikeIconBitmap", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        WeImageView weImageViewO2 = d4Var.O();
        if (weImageViewO2 != null) {
            weImageViewO2.setImageBitmap(bitmap);
        }
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$3");
        return f0Var;
    }
}
