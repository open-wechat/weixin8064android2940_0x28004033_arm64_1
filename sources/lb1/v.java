package lb1;

import android.content.Context;
import android.content.Intent;
import android.text.SpannableString;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.phonenumber.PhoneItem;
import com.tencent.mm.plugin.appbrand.phonenumber.PhoneNumberAddUI;
import com.tencent.mm.plugin.appbrand.phonenumber.PhoneNumberManagerUI;
import com.tencent.mm.ui.BaseActivity;
import java.util.Arrays;

/* loaded from: classes8.dex */
public class v implements g0 {
    @Override // lb1.g0
    public void B3(Context context, String appId, String pagePath, di5.p callback) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(pagePath, "pagePath");
        kotlin.jvm.internal.o.g(callback, "callback");
        ue.h hVarA = ue.h.a(context);
        Intent intent = new Intent(context, (Class<?>) PhoneNumberManagerUI.class);
        intent.putExtra("APPID", appId);
        intent.putExtra("PAGEPATH", pagePath);
        hVarA.j(intent, new u(callback));
    }

    @Override // lb1.g0
    public void Bb(Context context, di5.l callback) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(callback, "callback");
        callback.invoke(0);
    }

    @Override // lb1.g0
    public boolean C7() {
        return true;
    }

    @Override // lb1.g0
    public void D5(j2 report) {
        kotlin.jvm.internal.o.g(report, "report");
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.FULL.DefaultPhoneNumberLogic", "report:" + report, null);
    }

    @Override // lb1.g0
    public d0 Eb(Context context, String appId, di5.a onDone) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(onDone, "onDone");
        return new b1(context, appId, onDone);
    }

    @Override // lb1.g0
    public h0 I1(Context context, String appId, String pagePath) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(pagePath, "pagePath");
        return new b2(context, appId, pagePath);
    }

    @Override // lb1.g0
    public void Z3(Context context, String appId, String extDesc, j2 j2Var, PhoneItem phoneItem, f0 f0Var) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(extDesc, "extDesc");
        kotlin.jvm.internal.o.g(phoneItem, "phoneItem");
        new k3(context, appId, j2Var, extDesc, phoneItem, f0Var).e(true);
    }

    @Override // lb1.g0
    public void g5(Context context, String appId, di5.p callback) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(callback, "callback");
        ue.h hVarA = ue.h.a(context);
        Intent intent = new Intent(context, (Class<?>) PhoneNumberAddUI.class);
        intent.putExtra("APPID", appId);
        hVarA.j(intent, new t(callback));
    }

    @Override // lb1.g0
    public void h6(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        boolean z16 = context instanceof BaseActivity;
    }

    @Override // lb1.g0
    public SpannableString k9(Context context, String appId, String pagePath) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(pagePath, "pagePath");
        String string = context.getString(R.string.a3i);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String string2 = context.getString(R.string.a3j);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        String str = String.format(string2, Arrays.copyOf(new Object[]{string}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        return new SpannableString(str);
    }
}
