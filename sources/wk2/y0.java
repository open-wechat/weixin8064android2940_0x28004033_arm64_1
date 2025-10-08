package wk2;

import android.content.Context;
import com.tencent.mm.R;
import java.lang.ref.WeakReference;
import org.json.JSONObject;
import tw4.u7;

/* loaded from: classes3.dex */
public final class y0 extends uk2.g2 {

    /* renamed from: d */
    public final WeakReference f393144d;

    /* renamed from: e */
    public final qd2.m0 f393145e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(WeakReference holderRef, qd2.m0 item, com.tencent.mm.plugin.finder.live.view.k0 k0Var, String appId) {
        super(k0Var, appId);
        kotlin.jvm.internal.o.g(holderRef, "holderRef");
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(appId, "appId");
        this.f393144d = holderRef;
        this.f393145e = item;
    }

    @Override // uk2.g2, android.webkit.ValueCallback
    /* renamed from: a */
    public void onReceiveValue(String data) {
        kotlin.jvm.internal.o.g(data, "data");
        super.onReceiveValue(data);
        try {
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            JSONObject jSONObject = new JSONObject(data);
            jSONObject.optString("img_url");
            String strOptString = jSONObject.optString("result");
            String strOptString2 = jSONObject.optString("msg");
            if (strOptString2.length() == 0) {
                strOptString2 = context.getString(R.string.d36);
            }
            if (!kotlin.jvm.internal.o.b(strOptString, oa.b.SUCCESS)) {
                if (kotlin.jvm.internal.o.b(strOptString, "failure")) {
                    u7.g(context, strOptString2);
                }
            } else {
                b4 b4Var = (b4) this.f393144d.get();
                if (b4Var != null) {
                    b4Var.M(this.f393145e);
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n(this.f373686a, e16, "parse data " + data + " failed", new Object[0]);
        }
    }
}
