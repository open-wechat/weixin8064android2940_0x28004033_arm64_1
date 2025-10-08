package nr3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class k3 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f313719d;

    /* renamed from: e */
    public final /* synthetic */ uq3.j1 f313720e;

    /* renamed from: f */
    public final /* synthetic */ MMActivity f313721f;

    /* renamed from: g */
    public final /* synthetic */ kotlin.jvm.internal.h0 f313722g;

    /* renamed from: h */
    public final /* synthetic */ String f313723h;

    /* renamed from: i */
    public final /* synthetic */ String f313724i;

    /* renamed from: m */
    public final /* synthetic */ String f313725m;

    /* renamed from: n */
    public final /* synthetic */ int f313726n;

    /* renamed from: o */
    public final /* synthetic */ String f313727o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3(uq3.j1 j1Var, MMActivity mMActivity, kotlin.jvm.internal.h0 h0Var, String str, String str2, String str3, int i16, String str4, Continuation continuation) {
        super(2, continuation);
        this.f313720e = j1Var;
        this.f313721f = mMActivity;
        this.f313722g = h0Var;
        this.f313723h = str;
        this.f313724i = str2;
        this.f313725m = str3;
        this.f313726n = i16;
        this.f313727o = str4;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper$openQr$1");
        k3 k3Var = new k3(this.f313720e, this.f313721f, this.f313722g, this.f313723h, this.f313724i, this.f313725m, this.f313726n, this.f313727o, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper$openQr$1");
        return k3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper$openQr$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper$openQr$1");
        Object objInvokeSuspend = ((k3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper$openQr$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper$openQr$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objI;
        com.tencent.mm.ui.widget.dialog.r3 r3Var;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper$openQr$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f313719d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            n3 n3Var = n3.f313769a;
            String strA = this.f313720e.a();
            if (strA == null) {
                strA = "";
            }
            this.f313719d = 1;
            SnsMethodCalculate.markStartTimeMs("downloadImgWithPath", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper");
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            bv3.m.d(strA, new i3(strA, rVar));
            objI = rVar.i();
            SnsMethodCalculate.markEndTimeMs("downloadImgWithPath", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper");
            if (objI == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper$openQr$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper$openQr$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
            objI = obj;
        }
        String str = (String) objI;
        boolean z16 = str == null || wk5.n0.K(str);
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (z16) {
            n3.f313769a.c();
            com.tencent.mm.sdk.platformtools.m2.e("AdQrClickHelper", "downloadImgWithPath is null!", null);
            SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper$openQr$1");
            return f0Var;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        MMActivity mMActivity = this.f313721f;
        boolean zIsFinishing = mMActivity.isFinishing();
        kotlin.jvm.internal.h0 h0Var = this.f313722g;
        if (!zIsFinishing) {
            h0Var.f292782d = ps3.a.h(mMActivity, R.string.j7v, null);
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var2 = (com.tencent.mm.ui.widget.dialog.r3) h0Var.f292782d;
        if (!(r3Var2 != null && r3Var2.isShowing()) && (r3Var = (com.tencent.mm.ui.widget.dialog.r3) h0Var.f292782d) != null) {
            r3Var.show();
        }
        ((v80.u1) ((w80.z1) bv4.n0.c(w80.z1.class))).getClass();
        gc5.r0 r0Var = gc5.r0.f237424h;
        MMActivity mMActivity2 = this.f313721f;
        r0Var.b(mMActivity2, jCurrentTimeMillis, str, new j3(this.f313723h, this.f313724i, this.f313725m, this.f313726n, this.f313720e, this.f313727o, this.f313722g, mMActivity2));
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdQrClickHelper$openQr$1");
        return f0Var;
    }
}
