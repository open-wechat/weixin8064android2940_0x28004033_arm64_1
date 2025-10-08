package bu3;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.openim.api.OpenIMKefuStartConversationRequest;
import com.tencent.mm.openim.model.OpenImKefuStartChattingResultReceiver;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.widget.dialog.r3;
import java.lang.ref.WeakReference;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import mx0.f0;
import mx0.h0;
import mx0.y;
import mx0.z;
import nx0.g1;
import ox0.r1;
import ox0.t1;
import ox0.y1;
import tw4.e1;
import wq4.k4;
import wq4.ro4;

/* loaded from: classes7.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public static final u f18155a = new u();

    /* renamed from: b, reason: collision with root package name */
    public static x0 f18156b;

    public final void a(View view, AdClickActionInfo adClickActionInfo, Context context, SnsInfo snsInfo, int i16, int i17, String str, int i18) {
        String str2;
        SnsMethodCalculate.markStartTimeMs("fetchContact", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdJumpWxKefuClick");
        if (adClickActionInfo == null) {
            SnsMethodCalculate.markEndTimeMs("fetchContact", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdJumpWxKefuClick");
            return;
        }
        String str3 = adClickActionInfo.f152848o0;
        if (str3 == null || str3.length() == 0) {
            str2 = null;
        } else {
            str2 = "ADKEFU_" + adClickActionInfo.f152848o0;
        }
        if (str2 == null) {
            SnsMethodCalculate.markEndTimeMs("fetchContact", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdJumpWxKefuClick");
            return;
        }
        m2.j("AdJumpWxKefuClick", "fetchContact, kefuUrl is ".concat(str2), null);
        h0 h0Var = new h0(i18, "", str2);
        h0Var.f307445e = true;
        h0Var.f307446f = null;
        h0Var.f307447g = null;
        r3 r3VarP = context instanceof Activity ? e1.P(context, "", ((Activity) context).getString(R.string.f46439vx), false, true, null) : null;
        g0.INSTANCE.y(1903, 14);
        y yVar = (y) n0.c(y.class);
        n nVar = new n(new WeakReference(context), new WeakReference(r3VarP), new WeakReference(view), adClickActionInfo, snsInfo, i17, i16, str);
        ((t1) yVar).getClass();
        g1.b(h0Var, new r1(h0Var, nVar));
        SnsMethodCalculate.markEndTimeMs("fetchContact", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdJumpWxKefuClick");
    }

    public final void b(Context adContext, String jumpKefuUrl, String uxInfo, int i16, boolean z16) {
        String string;
        SnsMethodCalculate.markStartTimeMs("jumpToWxKefuPage", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdJumpWxKefuClick");
        kotlin.jvm.internal.o.g(adContext, "adContext");
        kotlin.jvm.internal.o.g(jumpKefuUrl, "jumpKefuUrl");
        kotlin.jvm.internal.o.g(uxInfo, "uxInfo");
        m2.j("AdJumpWxKefuClick", "jumpToWxKefuPage() called with: jumpKefuUrl = " + jumpKefuUrl + ", isFromLandingPage = " + z16, null);
        OpenIMKefuStartConversationRequest openIMKefuStartConversationRequest = new OpenIMKefuStartConversationRequest();
        openIMKefuStartConversationRequest.f68085d = adContext;
        openIMKefuStartConversationRequest.f68087f = i16;
        k4 k4Var = new k4();
        k4Var.f402867d = jumpKefuUrl;
        k4Var.f402868e = jumpKefuUrl;
        ro4 ro4Var = new ro4();
        ro4Var.f409205f = jumpKefuUrl;
        ro4Var.f409203d = i16;
        ro4Var.f409204e = uxInfo;
        k4Var.f402870g = ro4Var;
        openIMKefuStartConversationRequest.f68090i = k4Var;
        openIMKefuStartConversationRequest.f68086e = System.currentTimeMillis();
        openIMKefuStartConversationRequest.f68089h = f0.a(i16);
        openIMKefuStartConversationRequest.f68094p = true;
        Resources resources = adContext.getResources();
        if (resources == null || (string = resources.getString(R.string.hez)) == null) {
            string = "";
        }
        openIMKefuStartConversationRequest.f68095q = string;
        Intent intent = new Intent();
        openIMKefuStartConversationRequest.f68101w = intent;
        Handler handlerCreateFreeHandler = q3.createFreeHandler(Looper.getMainLooper());
        kotlin.jvm.internal.o.f(handlerCreateFreeHandler, "createFreeHandler(...)");
        intent.putExtra("key_result_receiver", new OpenImKefuStartChattingResultReceiver(handlerCreateFreeHandler, new o(new WeakReference(adContext), z16)));
        z zVar = (z) n0.c(z.class);
        if (zVar != null) {
            ((y1) zVar).da(openIMKefuStartConversationRequest);
        }
        SnsMethodCalculate.markEndTimeMs("jumpToWxKefuPage", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdJumpWxKefuClick");
    }

    public final void c(AdClickActionInfo adClickActionInfo, SnsInfo snsInfo, Context context) {
        SnsMethodCalculate.markStartTimeMs("jumpWxKefu", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdJumpWxKefuClick");
        g0.INSTANCE.y(1903, 5);
        d(adClickActionInfo != null ? adClickActionInfo.f152848o0 : null, snsInfo != null ? snsInfo.getUxinfo() : null, context);
        SnsMethodCalculate.markEndTimeMs("jumpWxKefu", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdJumpWxKefuClick");
    }

    public final void d(String str, String str2, Context context) {
        SnsMethodCalculate.markStartTimeMs("jumpWxKefu", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdJumpWxKefuClick");
        if (!(str == null || str.length() == 0)) {
            if (!(str2 == null || str2.length() == 0) && context != null) {
                x0 x0Var = f18156b;
                if (x0Var != null) {
                    y0.c(x0Var, null);
                }
                x0 x0VarB = y0.b();
                f18156b = x0VarB;
                o0 o0Var = p1.f293214a;
                kotlinx.coroutines.l.d(x0VarB, b0.f293133a, null, new t(context, str, str2, null), 2, null);
                SnsMethodCalculate.markEndTimeMs("jumpWxKefu", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdJumpWxKefuClick");
                return;
            }
        }
        m2.j("AdJumpWxKefuClick", "jumpkefu param is null!", null);
        SnsMethodCalculate.markEndTimeMs("jumpWxKefu", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdJumpWxKefuClick");
    }
}
