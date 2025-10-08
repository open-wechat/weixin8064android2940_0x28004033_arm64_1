package bv3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.r3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class h0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f18271d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f18272e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MMActivity f18273f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f18274g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f18275h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f18276i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f18277m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ mx3.a f18278n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f18279o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ di5.l f18280p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ di5.l f18281q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(kotlin.jvm.internal.h0 h0Var, MMActivity mMActivity, long j16, int i16, String str, String str2, mx3.a aVar, String str3, di5.l lVar, di5.l lVar2, Continuation continuation) {
        super(2, continuation);
        this.f18272e = h0Var;
        this.f18273f = mMActivity;
        this.f18274g = j16;
        this.f18275h = i16;
        this.f18276i = str;
        this.f18277m = str2;
        this.f18278n = aVar;
        this.f18279o = str3;
        this.f18280p = lVar;
        this.f18281q = lVar2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper$commonFetchDynamicAdCanvas$1");
        h0 h0Var = new h0(this.f18272e, this.f18273f, this.f18274g, this.f18275h, this.f18276i, this.f18277m, this.f18278n, this.f18279o, this.f18280p, this.f18281q, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper$commonFetchDynamicAdCanvas$1");
        return h0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper$commonFetchDynamicAdCanvas$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper$commonFetchDynamicAdCanvas$1");
        Object objInvokeSuspend = ((h0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper$commonFetchDynamicAdCanvas$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper$commonFetchDynamicAdCanvas$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objJ;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper$commonFetchDynamicAdCanvas$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f18271d;
        kotlin.jvm.internal.h0 h0Var = this.f18272e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            MMActivity mMActivity = this.f18273f;
            h0Var.f292782d = tw4.e1.P(mMActivity, "", mMActivity.getString(R.string.f46439vx), false, false, null);
            r3 r3Var = (r3) h0Var.f292782d;
            if (r3Var != null) {
                r3Var.show();
            }
            o0 o0Var = o0.f18326a;
            long j16 = this.f18274g;
            int i17 = this.f18275h;
            String str = this.f18276i;
            String str2 = this.f18277m;
            mx3.a aVar2 = this.f18278n;
            MMActivity mMActivity2 = this.f18273f;
            this.f18271d = 1;
            objJ = o0Var.j(j16, 0, 0, i17, str, str2, aVar2, mMActivity2, this);
            if (objJ == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper$commonFetchDynamicAdCanvas$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper$commonFetchDynamicAdCanvas$1");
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
        r3 r3Var2 = (r3) h0Var.f292782d;
        if (r3Var2 != null) {
            r3Var2.dismiss();
        }
        String str4 = this.f18279o;
        String strH = o0.h(str3, str4);
        if (strH == null) {
            strH = str4;
        }
        if (mx3.z0.u(strH)) {
            this.f18280p.invoke(strH != null ? strH : "");
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1967, 1);
        } else {
            this.f18281q.invoke(str4 != null ? str4 : "");
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1967, 2);
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper$commonFetchDynamicAdCanvas$1");
        return f0Var;
    }
}
