package wd1;

import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class j0 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f390678a;

    public j0(c1 c1Var) {
        this.f390678a = c1Var;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        String str = (String) obj;
        c1 c1Var = this.f390678a;
        m2.j("MicroMsg.AppBrand.Evaluate.AppBrandEvaluateDialogHelper", "onReceiveValue, value:%s", str);
        if (x8.K0(str)) {
            return;
        }
        try {
            String strOptString = new JSONObject(str).optString("type", "");
            if (x8.K0(strOptString) || !strOptString.equalsIgnoreCase("ok")) {
                return;
            }
            m2.j("MicroMsg.AppBrand.Evaluate.AppBrandEvaluateDialogHelper", "onReceiveValue, type:ok", null);
            c1Var.c(5, 1);
            c1Var.a();
        } catch (JSONException e16) {
            m2.n("MicroMsg.AppBrand.Evaluate.AppBrandEvaluateDialogHelper", e16, "launchCommentApplication exception:%s", e16);
        }
    }
}
