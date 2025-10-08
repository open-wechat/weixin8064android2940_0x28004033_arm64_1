package m51;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.page.za;
import com.tencent.mm.plugin.appbrand.utils.s0;
import com.tencent.mm.plugin.appbrand.widget.input.p0;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class t extends p0 {
    public final /* synthetic */ WeakReference G;
    public final /* synthetic */ int H;
    public final /* synthetic */ String I;

    /* renamed from: J, reason: collision with root package name */
    public final /* synthetic */ v f302660J;

    public t(v vVar, WeakReference weakReference, int i16, String str) {
        this.f302660J = vVar;
        this.G = weakReference;
        this.H = i16;
        this.I = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.p0
    public void u(String str) {
        p5 p5Var = (p5) this.G.get();
        if (p5Var == null) {
            return;
        }
        try {
            int i16 = this.f86340p;
            u uVar = new u();
            uVar.f76779f = new JSONObject().put("value", s0.d(str)).put("data", this.f302660J.F(i16)).put("cursor", 0).put("inputId", i16).put("keyCode", 8).toString();
            p5Var.j(uVar, null);
        } catch (Exception e16) {
            m2.e("MicroMsg.JsApiShowKeyboard", "onBackspacePressedWhileValueNoChange, e = %s", e16);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.p0
    public void v(String str, int i16, boolean z16, boolean z17) {
        String string;
        p5 p5Var;
        za zaVar;
        WeakReference weakReference = this.G;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = (com.tencent.mm.plugin.appbrand.jsapi.l) weakReference.get();
        if (lVar == null) {
            return;
        }
        try {
            string = new JSONObject().put("value", s0.d(str)).put("inputId", this.f86340p).put("cursor", i16).toString();
        } catch (JSONException e16) {
            boolean z18 = x8.f182599a;
            m2.e("MicroMsg.JsApiShowKeyboard", "dispatch input done, exp = %s", c4.c(e16));
            string = null;
        }
        if (!TextUtils.isEmpty(string)) {
            if (z16) {
                lVar.g("onKeyboardConfirm", string);
            }
            if (!z17) {
                lVar.g("onKeyboardComplete", string);
            }
        }
        if (z17 || (p5Var = (p5) weakReference.get()) == null || (zaVar = p5Var.L) == null) {
            return;
        }
        com.tencent.mm.plugin.appbrand.widget.input.r.f86375b.c(zaVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.p0
    public void w(String str, int i16, boolean z16, boolean z17, String str2, String str3) throws JSONException {
        p5 p5Var;
        za zaVar;
        WeakReference weakReference = this.G;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = (com.tencent.mm.plugin.appbrand.jsapi.l) weakReference.get();
        if (lVar == null) {
            return;
        }
        String string = null;
        try {
            JSONObject jSONObjectPut = new JSONObject().put("value", s0.d(str)).put("inputId", this.f86340p).put("cursor", i16);
            if (str2 != null) {
                jSONObjectPut.put("encryptValue", str2);
            }
            if (str3 != null) {
                jSONObjectPut.put("encryptError", str3);
            }
            string = jSONObjectPut.toString();
            m2.j("MicroMsg.JsApiShowKeyboard", "onInputDoneWithEncryptedValue, eventData: %s", string);
        } catch (JSONException e16) {
            boolean z18 = x8.f182599a;
            m2.e("MicroMsg.JsApiShowKeyboard", "dispatch input done, exp = %s", c4.c(e16));
        }
        if (!TextUtils.isEmpty(string)) {
            if (z16) {
                lVar.g("onKeyboardConfirm", string);
            }
            if (!z17) {
                lVar.g("onKeyboardComplete", string);
            }
        }
        if (z17 || (p5Var = (p5) weakReference.get()) == null || (zaVar = p5Var.L) == null) {
            return;
        }
        com.tencent.mm.plugin.appbrand.widget.input.r.f86375b.c(zaVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.p0
    public void x() {
        WeakReference weakReference = this.G;
        if (weakReference.get() != null) {
            int i16 = this.f86340p;
            HashMap map = new HashMap(1);
            map.put("inputId", Integer.valueOf(i16));
            p5 p5Var = (p5) weakReference.get();
            v vVar = this.f302660J;
            p5Var.a(this.H, vVar.r("ok", map));
            vVar.E(i16, this.I);
            vVar.D(i16, (p5) weakReference.get());
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.p0
    public void y() {
        za zaVar;
        WeakReference weakReference = this.G;
        if (weakReference.get() != null) {
            ((p5) weakReference.get()).a(this.H, this.f302660J.o("fail"));
            p5 p5Var = (p5) weakReference.get();
            if (p5Var == null || (zaVar = p5Var.L) == null) {
                return;
            }
            com.tencent.mm.plugin.appbrand.widget.input.r.f86375b.c(zaVar);
        }
    }
}
