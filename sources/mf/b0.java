package mf;

import android.os.Build;
import android.os.ResultReceiver;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import com.tencent.mm.plugin.appbrand.page.ha;
import com.tencent.mm.plugin.appbrand.widget.input.g1;
import com.tencent.mm.plugin.appbrand.widget.input.g6;
import com.tencent.mm.plugin.appbrand.widget.input.j2;
import com.tencent.mm.plugin.appbrand.widget.input.j4;
import com.tencent.mm.plugin.appbrand.widget.input.k2;
import com.tencent.mm.plugin.appbrand.widget.input.k4;
import com.tencent.mm.plugin.appbrand.widget.input.q1;
import com.tencent.mm.plugin.appbrand.widget.input.u4;
import com.tencent.mm.plugin.appbrand.widget.input.v5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.xweb.XWebExtendInputClient;
import com.tencent.xweb.i2;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class b0 extends XWebExtendInputClient {

    /* renamed from: a, reason: collision with root package name */
    public final String f304623a;

    /* renamed from: b, reason: collision with root package name */
    public final long f304624b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f304625c;

    /* renamed from: d, reason: collision with root package name */
    public ha f304626d;

    /* renamed from: e, reason: collision with root package name */
    public k2 f304627e;

    /* renamed from: f, reason: collision with root package name */
    public g f304628f;

    /* renamed from: g, reason: collision with root package name */
    public EditText f304629g;

    /* renamed from: h, reason: collision with root package name */
    public int f304630h;

    /* renamed from: i, reason: collision with root package name */
    public int f304631i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f304632j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f304633k;

    /* renamed from: l, reason: collision with root package name */
    public Integer f304634l;

    /* renamed from: m, reason: collision with root package name */
    public String f304635m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f304636n;

    /* renamed from: o, reason: collision with root package name */
    public int f304637o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f304638p;

    /* renamed from: q, reason: collision with root package name */
    public String f304639q;

    /* renamed from: r, reason: collision with root package name */
    public int f304640r;

    /* renamed from: s, reason: collision with root package name */
    public final v5 f304641s;

    /* renamed from: t, reason: collision with root package name */
    public final j2 f304642t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(i2 view) {
        super(view);
        kotlin.jvm.internal.o.g(view, "view");
        this.f304623a = "WebViewExtendInputClient";
        this.f304624b = 250L;
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        this.f304625c = vs4.c.a();
        this.f304641s = new v5(new t(this));
        this.f304642t = new s(this);
    }

    public final void a(boolean z16, g gVar) throws JSONException {
        String string;
        u4 u4VarI;
        String message;
        String strB = null;
        if (!this.f304632j) {
            m2.s(this.f304623a, "send confirm after keyboard hide", null);
            return;
        }
        ge1.f params = gVar != null ? gVar.getParams() : null;
        String str = params != null ? params.R : null;
        Map map = q1.f86370d;
        if ("encrypt-text".equalsIgnoreCase(str) || q1.d(str)) {
            m2.j(this.f304623a, "onKeyboardComplete, do encrypt", null);
            if (gVar != null) {
                try {
                    u4VarI = gVar.i();
                } catch (j4 e16) {
                    m2.e(this.f304623a, "onKeyboardComplete, encrypt fail since " + e16, null);
                    message = e16.getMessage();
                }
            } else {
                u4VarI = null;
            }
            ha haVar = this.f304626d;
            strB = k4.b(u4VarI, haVar != null ? haVar.a() : null, params);
            message = null;
            JSONObject jSONObject = new JSONObject();
            if (strB != null) {
                jSONObject.put("encryptedValue", strB);
            }
            if (message != null) {
                jSONObject.put("encryptError", message);
            }
            string = jSONObject.toString();
        } else {
            string = "";
        }
        kotlin.jvm.internal.o.d(string);
        StringBuilder sb6 = new StringBuilder("(function(){    var focusElement = document.activeElement;    if(focusElement){        if(focusElement.onkeyboardconfirm){            focusElement.onkeyboardconfirm(");
        sb6.append(string);
        sb6.append(");        }");
        sb6.append(z16 ? "" : "        focusElement.blur();");
        sb6.append("    }})();");
        evaluateJavascript(sb6.toString(), j.f304678a);
    }

    public final g b(InputConnection inputConnection) {
        synchronized (this.f304623a) {
            g gVar = this.f304628f;
            if (gVar != null) {
                return gVar;
            }
            String str = this.f304639q;
            g gVar2 = null;
            if (str == null) {
                return null;
            }
            if (e(str) && inputConnection == null) {
                return null;
            }
            ha haVar = this.f304626d;
            if (haVar != null) {
                if ((haVar != null ? haVar.a() : null) != null) {
                    String str2 = this.f304639q;
                    kotlin.jvm.internal.o.d(str2);
                    g gVarC = c(str2, inputConnection);
                    this.f304628f = gVarC;
                    this.f304629g = new EditText(gVarC.getView().getContext());
                    gVarC.k(new m(gVarC, this));
                    gVar2 = this.f304628f;
                }
            }
            return gVar2;
        }
    }

    public final g c(String str, InputConnection inputConnection) {
        if (q1.e(str)) {
            ha haVar = this.f304626d;
            kotlin.jvm.internal.o.d(haVar);
            com.tencent.mm.plugin.appbrand.jsapi.t tVarA = haVar.a();
            kotlin.jvm.internal.o.f(tVarA, "getAppBrandPage(...)");
            kotlin.jvm.internal.o.d(inputConnection);
            return new e0(tVarA, inputConnection, this.f304640r);
        }
        if (kotlin.jvm.internal.o.b(str, "safe-password")) {
            ha haVar2 = this.f304626d;
            kotlin.jvm.internal.o.d(haVar2);
            com.tencent.mm.plugin.appbrand.jsapi.t tVarA2 = haVar2.a();
            kotlin.jvm.internal.o.f(tVarA2, "getAppBrandPage(...)");
            kotlin.jvm.internal.o.d(inputConnection);
            i0 i0Var = new i0(tVarA2, inputConnection);
            i0Var.f304670b = new o(this);
            return i0Var;
        }
        if (!q1.g(str)) {
            ha haVar3 = this.f304626d;
            kotlin.jvm.internal.o.d(haVar3);
            com.tencent.mm.plugin.appbrand.jsapi.t tVarA3 = haVar3.a();
            kotlin.jvm.internal.o.f(tVarA3, "getAppBrandPage(...)");
            return new l0(tVarA3, inputConnection);
        }
        ha haVar4 = this.f304626d;
        kotlin.jvm.internal.o.d(haVar4);
        com.tencent.mm.plugin.appbrand.jsapi.t tVarA4 = haVar4.a();
        kotlin.jvm.internal.o.f(tVarA4, "getAppBrandPage(...)");
        kotlin.jvm.internal.o.d(inputConnection);
        return new o0(tVarA4, inputConnection, this.f304640r);
    }

    public final int d(int i16) {
        g gVarB = b(null);
        if (gVarB == null || !this.f304633k) {
            return i16;
        }
        int iE = gVarB.e();
        if (iE != 0 && iE != this.f304630h) {
            this.f304630h = iE;
        }
        return i16 + this.f304630h;
    }

    public final boolean e(String str) {
        return q1.e(str) || kotlin.jvm.internal.o.b(str, "safe-password") || q1.g(str);
    }

    @Override // com.tencent.xweb.XWebExtendInputClient
    public int getToolBarHeight(int i16) {
        ha haVar = this.f304626d;
        if (haVar != null) {
            kotlin.jvm.internal.o.d(haVar);
            if (haVar.a() != null) {
                ha haVar2 = this.f304626d;
                kotlin.jvm.internal.o.d(haVar2);
                if (com.tencent.mm.plugin.appbrand.utils.u4.c(haVar2.a().getContentView())) {
                    return 0;
                }
                return d(i16);
            }
        }
        return 0;
    }

    @Override // com.tencent.xweb.XWebExtendInputClient
    public void onExtraInfoChanged(String str) throws JSONException {
        JSONObject jSONObject;
        if (str != null) {
            ge1.f fVar = new ge1.f();
            m2.j("TextAreaInfo", "totalInfo:".concat(str), null);
            try {
                jSONObject = new JSONObject(str);
            } catch (Exception unused) {
                m2.e("TextAreaInfo", "TextAreaInfo convert to json error", null);
                jSONObject = new JSONObject();
            }
            try {
                if (jSONObject.has("element-tag")) {
                    jSONObject.getString("element-tag");
                }
            } catch (JSONException unused2) {
                m2.e("TextAreaInfo", "TextAreaInfo add elementTag error", null);
            }
            try {
                if (jSONObject.has("keyboard-type")) {
                    String string = jSONObject.getString("keyboard-type");
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                    fVar.R = string;
                }
            } catch (JSONException unused3) {
                m2.e("TextAreaInfo", "TextAreaInfo add keyboardType error", null);
            }
            try {
                if (jSONObject.has("cursor-spacing")) {
                    fVar.f237724y = Integer.valueOf(zc1.z.k(jSONObject, "cursor-spacing"));
                }
            } catch (NumberFormatException unused4) {
                m2.e("TextAreaInfo", "TextAreaInfo get cursor-spacing parseInt error", null);
            } catch (JSONException unused5) {
                m2.e("TextAreaInfo", "TextAreaInfo get cursor-spacing error", null);
            } catch (Exception unused6) {
                m2.e("TextAreaInfo", "TextAreaInfo get cursor-spacing parseInt error", null);
            }
            try {
                if (jSONObject.has("adjust-position")) {
                    fVar.B = Boolean.valueOf(x8.y(jSONObject.getString("adjust-position"), true));
                }
            } catch (JSONException unused7) {
                m2.e("TextAreaInfo", "TextAreaInfo get adjust-position error", null);
            } catch (Exception unused8) {
                m2.e("TextAreaInfo", "TextAreaInfo get adjust-position error", null);
            }
            try {
                if (jSONObject.has("show-confirm-bar")) {
                    x8.y(jSONObject.getString("show-confirm-bar"), false);
                }
            } catch (JSONException unused9) {
                m2.e("TextAreaInfo", "TextAreaInfo get show-confirm-bar error", null);
            } catch (Exception unused10) {
                m2.e("TextAreaInfo", "TextAreaInfo get show-confirm-bar error", null);
            }
            try {
                if (jSONObject.has("password")) {
                    x8.y(jSONObject.getString("password"), false);
                }
            } catch (JSONException unused11) {
                m2.e("TextAreaInfo", "TextAreaInfo get password error", null);
            } catch (Exception unused12) {
                m2.e("TextAreaInfo", "TextAreaInfo get password error", null);
            }
            try {
                if (jSONObject.has("show-cover-view")) {
                    x8.y(jSONObject.getString("show-cover-view"), false);
                }
            } catch (JSONException unused13) {
                m2.e("TextAreaInfo", "TextAreaInfo get show-cover-view error", null);
            } catch (Exception unused14) {
                m2.e("TextAreaInfo", "TextAreaInfo get show-cover-view error", null);
            }
            try {
                if (jSONObject.has("confirm-hold")) {
                    x8.y(jSONObject.getString("confirm-hold"), false);
                }
            } catch (JSONException unused15) {
                m2.e("TextAreaInfo", "TextAreaInfo get confirm-hold error", null);
            } catch (Exception unused16) {
                m2.e("TextAreaInfo", "TextAreaInfo get confirm-hold error", null);
            }
            g6.d(jSONObject, fVar);
            k4.d(jSONObject, fVar);
            g gVarB = b(null);
            if (gVarB != null) {
                gVarB.c(fVar);
            }
        }
    }

    @Override // com.tencent.xweb.XWebExtendInputClient
    public boolean onHideKeyboard(String str, InputConnection inputConnection) {
        View contentView;
        ViewTreeObserver viewTreeObserver;
        g gVarB;
        if (this.f304625c && inputConnection != null) {
            boolean z16 = inputConnection instanceof BaseInputConnection;
        }
        this.f304632j = false;
        if (this.f304626d != null && (gVarB = b(null)) != null) {
            gVarB.hideKeyboard();
            gVarB.a(false);
        }
        if (Build.VERSION.SDK_INT >= 33) {
            v5 v5Var = this.f304641s;
            v5Var.a();
            ha haVar = this.f304626d;
            kotlin.jvm.internal.o.d(haVar);
            com.tencent.mm.plugin.appbrand.jsapi.t tVarA = haVar.a();
            if (tVarA != null && (contentView = tVarA.getContentView()) != null && (viewTreeObserver = contentView.getViewTreeObserver()) != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(v5Var);
            }
        } else {
            k2 k2Var = this.f304627e;
            if (k2Var != null) {
                k2Var.g(this.f304642t);
            }
        }
        p0.f304700a.a(true);
        this.f304639q = null;
        this.f304628f = null;
        this.f304633k = false;
        this.f304634l = null;
        this.f304635m = null;
        return false;
    }

    @Override // com.tencent.xweb.XWebExtendInputClient
    public boolean onShowKeyboard(String str, String extendInfo, InputConnection inputConnection, ResultReceiver resultReceiver) {
        View contentView;
        ViewTreeObserver viewTreeObserver;
        kotlin.jvm.internal.o.g(extendInfo, "extendInfo");
        if (this.f304625c && inputConnection != null) {
            boolean z16 = inputConnection instanceof BaseInputConnection;
        }
        this.f304632j = true;
        i iVar = new i(extendInfo);
        ze.c cVar = ze.c.f444400a;
        ge1.f fVar = iVar.f304667d;
        Integer num = fVar.X;
        if (num == null) {
            num = -1;
        }
        cVar.c(new ze.a(0, num.intValue()));
        k2 k2VarE = this.f304627e;
        if (k2VarE == null) {
            ha haVar = this.f304626d;
            kotlin.jvm.internal.o.d(haVar);
            k2VarE = g1.e(haVar.a().getContentView());
        }
        this.f304627e = k2VarE;
        if (Build.VERSION.SDK_INT >= 33) {
            ha haVar2 = this.f304626d;
            kotlin.jvm.internal.o.d(haVar2);
            com.tencent.mm.plugin.appbrand.jsapi.t tVarA = haVar2.a();
            if (tVarA != null && (contentView = tVarA.getContentView()) != null && (viewTreeObserver = contentView.getViewTreeObserver()) != null) {
                v5 v5Var = this.f304641s;
                viewTreeObserver.removeOnGlobalLayoutListener(v5Var);
                viewTreeObserver.addOnGlobalLayoutListener(v5Var);
            }
        } else if (k2VarE != null) {
            k2VarE.a(this.f304642t);
        }
        p0.f304700a.a(false);
        this.f304638p = iVar.f304668e;
        String str2 = iVar.f304664a;
        this.f304639q = str2;
        this.f304640r = x8.j1((Integer) q1.f86370d.get(str2), 0);
        boolean z17 = iVar.f304665b;
        this.f304633k = z17;
        this.f304634l = fVar.X;
        this.f304635m = str;
        boolean zE = e(this.f304639q);
        if (this.f304626d == null) {
            return false;
        }
        g gVarB = b(inputConnection);
        if (gVarB != null) {
            if (z17) {
                gVarB.j(iVar.f304666c);
            }
            gVarB.g(new v(this, gVarB));
            gVarB.l(fVar);
            gVarB.setText(this.f304635m);
            gVarB.b();
            if (z17) {
                gVarB.getView().postDelayed(new y(this, gVarB, iVar, zE), 200L);
            } else if (zE) {
                gVarB.a(z17);
                gVarB.getView().post(new a0(gVarB, this));
            }
        }
        return zE;
    }

    @Override // com.tencent.xweb.XWebExtendInputClient
    public boolean onShowKeyboardConfig(String str, int i16, int i17, String str2, int i18, int i19, EditorInfo outAttrs) {
        ge1.c cVar;
        String str3 = this.f304623a;
        kotlin.jvm.internal.o.g(outAttrs, "outAttrs");
        try {
            cVar = (ge1.c) ge1.e.a(new JSONObject(str2).optString("confirm-type", null), ge1.c.class);
        } catch (Exception unused) {
            m2.s(str3, "onShowKeyboardConfig, get confirm-type error", null);
            cVar = null;
        }
        if (cVar == null) {
            return false;
        }
        m2.j(str3, "onShowKeyboardConfig, confirmType: " + cVar, null);
        if (ge1.c.RETURN != cVar) {
            outAttrs.imeOptions &= -1073741825;
        }
        int i26 = outAttrs.imeOptions;
        int i27 = cVar.f237696d;
        outAttrs.imeOptions = i26 | i27;
        this.f304637o = i27;
        return false;
    }

    @Override // com.tencent.xweb.XWebExtendInputClient
    public boolean performEditorAction(int i16) throws JSONException {
        if (i16 == 0 || i16 != this.f304637o) {
            return true;
        }
        m2.j(this.f304623a, "performEditorAction, confirmHold: " + this.f304638p, null);
        a(this.f304638p, this.f304628f);
        return false;
    }
}
