package m61;

import android.content.res.Resources;
import android.text.TextUtils;
import android.widget.Button;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.widget.k0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;
import wd1.b2;

/* loaded from: classes6.dex */
public final class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t8 f302759d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f302760e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f302761f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c0 f302762g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f302763h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f302764i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f302765m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f302766n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f302767o;

    public b0(t8 t8Var, int i16, int i17, c0 c0Var, String str, String str2, String str3, String str4, String str5) {
        this.f302759d = t8Var;
        this.f302760e = i16;
        this.f302761f = i17;
        this.f302762g = c0Var;
        this.f302763h = str;
        this.f302764i = str2;
        this.f302765m = str3;
        this.f302766n = str4;
        this.f302767o = str5;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException, Resources.NotFoundException {
        String str;
        String str2;
        t8 t8Var = this.f302759d;
        k0 k0VarC0 = t8Var.getRuntime().c0();
        kotlin.jvm.internal.o.f(k0VarC0, "getNativeWidgetManager(...)");
        b2 b2Var = (b2) k0VarC0.f86489b.get(this.f302760e);
        c0 c0Var = this.f302762g;
        int i16 = this.f302761f;
        if (b2Var == null) {
            m2.s("Luggage.JsApiUpdateModal", "dialog is not exist, return", null);
            c0Var.getClass();
            str = TextUtils.isEmpty(null) ? "ok" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 0);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            t8Var.a(i16, c0Var.u(str2, jSONObject));
            return;
        }
        wd1.b bVar = b2Var instanceof wd1.b ? (wd1.b) b2Var : null;
        if (bVar == null) {
            m2.s("Luggage.JsApiUpdateModal", "appbrandDialog is not AppBrandAlertDialog, return", null);
            c0Var.getClass();
            String str4 = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str4 != null ? str4 : "";
            String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 4);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            t8Var.a(i16, c0Var.u(str2, jSONObject2));
            return;
        }
        boolean z16 = bVar.f198412r.getVisibility() == 0;
        String str6 = this.f302763h;
        boolean zK0 = x8.K0(str6);
        String str7 = this.f302764i;
        if (!zK0) {
            if (!x8.K0(str7) || z16) {
                bVar.setTitle(str6);
            } else {
                bVar.s(str6);
            }
        }
        if (!x8.K0(str7) && !z16) {
            bVar.s(str7);
        }
        if (z16) {
            if (x8.K0(str7)) {
                String str8 = this.f302765m;
                if (!x8.K0(str8)) {
                    bVar.f198412r.setVisibility(0);
                    bVar.f198412r.setHint(str8);
                }
            } else {
                bVar.f198412r.setVisibility(0);
                bVar.f198412r.setText(str7);
            }
        }
        Button button = bVar.f198404g;
        if (button != null) {
            button.setText(this.f302766n);
        }
        Button button2 = bVar.f198405h;
        if (button2 != null) {
            button2.setText(this.f302767o);
        }
        c0Var.getClass();
        str = TextUtils.isEmpty(null) ? "ok" : null;
        str2 = str != null ? str : "";
        String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("errno", 0);
        } catch (Exception e18) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
        }
        t8Var.a(i16, c0Var.u(str2, jSONObject3));
    }
}
