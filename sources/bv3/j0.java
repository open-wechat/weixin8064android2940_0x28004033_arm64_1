package bv3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.model.k4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.r3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class j0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f18288d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f18289e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MMActivity f18290f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f18291g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f18292h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f18293i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f18294m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ mx3.a f18295n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f18296o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ mt3.a1 f18297p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f18298q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ View f18299r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ k4 f18300s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f18301t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ int f18302u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ SnsAdClick f18303v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ au3.x f18304w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(kotlin.jvm.internal.h0 h0Var, MMActivity mMActivity, long j16, int i16, String str, String str2, mx3.a aVar, SnsInfo snsInfo, mt3.a1 a1Var, int i17, View view, k4 k4Var, int i18, int i19, SnsAdClick snsAdClick, au3.x xVar, Continuation continuation) {
        super(2, continuation);
        this.f18289e = h0Var;
        this.f18290f = mMActivity;
        this.f18291g = j16;
        this.f18292h = i16;
        this.f18293i = str;
        this.f18294m = str2;
        this.f18295n = aVar;
        this.f18296o = snsInfo;
        this.f18297p = a1Var;
        this.f18298q = i17;
        this.f18299r = view;
        this.f18300s = k4Var;
        this.f18301t = i18;
        this.f18302u = i19;
        this.f18303v = snsAdClick;
        this.f18304w = xVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper$requestAdCanvasXml$1");
        j0 j0Var = new j0(this.f18289e, this.f18290f, this.f18291g, this.f18292h, this.f18293i, this.f18294m, this.f18295n, this.f18296o, this.f18297p, this.f18298q, this.f18299r, this.f18300s, this.f18301t, this.f18302u, this.f18303v, this.f18304w, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper$requestAdCanvasXml$1");
        return j0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper$requestAdCanvasXml$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper$requestAdCanvasXml$1");
        Object objInvokeSuspend = ((j0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper$requestAdCanvasXml$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper$requestAdCanvasXml$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objJ;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper$requestAdCanvasXml$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f18288d;
        kotlin.jvm.internal.h0 h0Var = this.f18289e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            MMActivity mMActivity = this.f18290f;
            r3 r3VarP = tw4.e1.P(mMActivity, "", mMActivity.getString(R.string.f46439vx), false, false, null);
            h0Var.f292782d = r3VarP;
            if (r3VarP != null) {
                r3VarP.show();
            }
            o0 o0Var = o0.f18326a;
            long j16 = this.f18291g;
            SnsMethodCalculate.markStartTimeMs("access$toFromSource", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper");
            SnsMethodCalculate.markStartTimeMs("toFromSource", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper");
            int i17 = this.f18292h;
            int i18 = i17 != 1 ? i17 != 2 ? 1 : 16 : 2;
            SnsMethodCalculate.markEndTimeMs("toFromSource", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper");
            SnsMethodCalculate.markEndTimeMs("access$toFromSource", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper");
            String str = this.f18293i;
            String str2 = this.f18294m;
            mx3.a aVar2 = this.f18295n;
            MMActivity mMActivity2 = this.f18290f;
            this.f18288d = 1;
            objJ = o0Var.j(j16, 0, 0, i18, str, str2, aVar2, mMActivity2, this);
            if (objJ == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper$requestAdCanvasXml$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper$requestAdCanvasXml$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
            objJ = obj;
        }
        oh5.l lVar = (oh5.l) objJ;
        if (lVar == null) {
            lVar = new oh5.l(Boolean.FALSE, "");
        }
        boolean zBooleanValue = ((Boolean) lVar.f319907d).booleanValue();
        String str3 = (String) lVar.f319908e;
        StringBuilder sb6 = new StringBuilder("requestAdCanvasXml() end ");
        sb6.append(zBooleanValue);
        sb6.append(' ');
        sb6.append(str3 != null ? new Integer(str3.length()) : null);
        sb6.append(' ');
        m2.j("OpenAdCanvasHelper", sb6.toString(), null);
        r3 r3Var = (r3) h0Var.f292782d;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        o0.e(str3 == null ? "" : str3, this.f18292h, this.f18296o, this.f18297p, this.f18298q, this.f18290f, this.f18299r, this.f18300s, this.f18301t, this.f18302u, this.f18303v, this.f18304w);
        if (zBooleanValue) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1967, 4);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1967, 5);
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper$requestAdCanvasXml$1");
        return f0Var;
    }
}
