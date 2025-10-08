package m61;

import android.text.TextUtils;
import android.util.SparseArray;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.widget.k0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t8 f302847d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f302848e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f302849f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a0 f302850g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f302851h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ArrayList f302852i;

    public z(t8 t8Var, int i16, int i17, a0 a0Var, String str, ArrayList arrayList) {
        this.f302847d = t8Var;
        this.f302848e = i16;
        this.f302849f = i17;
        this.f302850g = a0Var;
        this.f302851h = str;
        this.f302852i = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        String str;
        String str2;
        t8 t8Var = this.f302847d;
        k0 k0VarC0 = t8Var.getRuntime().c0();
        kotlin.jvm.internal.o.f(k0VarC0, "getNativeWidgetManager(...)");
        SparseArray sparseArray = k0VarC0.f86488a;
        int i16 = this.f302848e;
        i1 i1Var = (i1) sparseArray.get(i16);
        a0 a0Var = this.f302850g;
        int i17 = this.f302849f;
        if (i1Var == null) {
            m2.s("Luggage.JsApiUpdateActionSheet", "bottomSheet is null, id:" + i16 + " return", null);
            a0Var.getClass();
            str = TextUtils.isEmpty(null) ? "ok" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 0);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            t8Var.a(i17, a0Var.u(str2, jSONObject));
            return;
        }
        String str4 = this.f302851h;
        if (str4 != null) {
            if (str4.length() > 0) {
                h.C(t8Var.getF139119d(), i1Var, str4);
            }
        }
        i1Var.f198461i = new y(this.f302852i);
        i1Var.u();
        a0Var.getClass();
        str = TextUtils.isEmpty(null) ? "ok" : null;
        str2 = str != null ? str : "";
        String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 0);
        } catch (Exception e17) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
        }
        t8Var.a(i17, a0Var.u(str2, jSONObject2));
    }
}
