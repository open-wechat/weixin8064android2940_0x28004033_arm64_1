package bu3;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y3;
import oh5.f0;
import tw4.e1;
import wk5.n0;
import wq4.g70;
import wq4.h70;

/* loaded from: classes4.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f18150d;

    /* renamed from: e */
    public int f18151e;

    /* renamed from: f */
    public final /* synthetic */ Context f18152f;

    /* renamed from: g */
    public final /* synthetic */ String f18153g;

    /* renamed from: h */
    public final /* synthetic */ String f18154h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(Context context, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f18152f = context;
        this.f18153g = str;
        this.f18154h = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdJumpWxKefuClick$jumpWxKefu$1");
        t tVar = new t(this.f18152f, this.f18153g, this.f18154h, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdJumpWxKefuClick$jumpWxKefu$1");
        return tVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdJumpWxKefuClick$jumpWxKefu$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdJumpWxKefuClick$jumpWxKefu$1");
        Object objInvokeSuspend = ((t) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdJumpWxKefuClick$jumpWxKefu$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdJumpWxKefuClick$jumpWxKefu$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objC;
        r3 r3Var;
        String str;
        h70 h70Var;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdJumpWxKefuClick$jumpWxKefu$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f18151e;
        String str2 = this.f18153g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Context context = this.f18152f;
            r3 r3VarP = context instanceof Activity ? e1.P(context, "", ((Activity) context).getString(R.string.vx), false, true, p.f18139d) : null;
            g70 g70Var = new g70();
            String str3 = this.f18154h;
            g70Var.f399666e = str3;
            g70Var.f399665d = str2;
            g70Var.f399667f = 3;
            SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdJumpWxKefuClick");
            SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdJumpWxKefuClick");
            m2.j("AdJumpWxKefuClick", "CustomerServiceSignReq start url=" + str2 + " uxInfo=" + str3 + " type=" + g70Var.f399667f, null);
            s sVar = new s(g70Var, 2634, "/cgi-bin/mmoc-bin/adplayinfo/customer_service_sign", null);
            this.f18150d = r3VarP;
            this.f18151e = 1;
            objC = y3.c(20000L, sVar, this);
            if (objC == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdJumpWxKefuClick$jumpWxKefu$1");
                return aVar;
            }
            r3Var = r3VarP;
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdJumpWxKefuClick$jumpWxKefu$1");
                throw illegalStateException;
            }
            r3Var = (r3) this.f18150d;
            ResultKt.throwOnFailure(obj);
            objC = obj;
        }
        ot3.b bVar = (ot3.b) objC;
        String str4 = (bVar == null || (h70Var = (h70) bVar.c()) == null) ? null : h70Var.f400588d;
        if (str4 == null) {
            str4 = "";
        }
        u uVar = u.f18155a;
        SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdJumpWxKefuClick");
        SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdJumpWxKefuClick");
        m2.j("AdJumpWxKefuClick", "CustomerServiceSignResp end url=".concat(str4), null);
        if (n0.K(str4)) {
            g0.INSTANCE.y(1903, 7);
            str = str2;
        } else {
            g0.INSTANCE.y(1903, 6);
            str = str4;
        }
        if (r3Var != null) {
            r3Var.dismiss();
        }
        uVar.b(this.f18152f, str, this.f18154h, 23, false);
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdJumpWxKefuClick$jumpWxKefu$1");
        return f0Var;
    }
}
