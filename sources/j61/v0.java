package j61;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.page.u2;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class v0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ u2 f277590d;

    /* renamed from: e */
    public final /* synthetic */ t8 f277591e;

    /* renamed from: f */
    public final /* synthetic */ kotlin.jvm.internal.c0 f277592f;

    /* renamed from: g */
    public final /* synthetic */ ArrayList f277593g;

    /* renamed from: h */
    public final /* synthetic */ int f277594h;

    /* renamed from: i */
    public final /* synthetic */ w0 f277595i;

    public v0(u2 u2Var, t8 t8Var, kotlin.jvm.internal.c0 c0Var, ArrayList arrayList, int i16, w0 w0Var) {
        this.f277590d = u2Var;
        this.f277591e = t8Var;
        this.f277592f = c0Var;
        this.f277593g = arrayList;
        this.f277594h = i16;
        this.f277595i = w0Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        u2 u2Var = this.f277590d;
        String currentUrl = u2Var != null ? u2Var.getCurrentUrl() : null;
        t8 t8Var = this.f277591e;
        u2 currentPage = t8Var.getRuntime().d0().getCurrentPage();
        if (TextUtils.equals(currentUrl, currentPage != null ? currentPage.getCurrentUrl() : null)) {
            u2 currentPage2 = t8Var.getRuntime().d0().getCurrentPage();
            if (currentPage2 != null) {
                currentPage2.J(eb1.n.f220066d, this.f277592f.f292771d ? new eb1.l("", this.f277593g) : null);
            }
            w0 w0Var = this.f277595i;
            w0Var.getClass();
            String str = TextUtils.isEmpty(null) ? "ok" : null;
            String str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 0);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            t8Var.a(this.f277594h, w0Var.u(str2, jSONObject));
        }
    }
}
