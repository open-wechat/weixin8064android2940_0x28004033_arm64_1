package of;

import android.os.Build;
import android.os.ResultReceiver;
import android.view.ViewTreeObserver;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import com.tencent.mm.plugin.appbrand.page.ha;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.utils.u4;
import com.tencent.mm.plugin.appbrand.widget.input.g1;
import com.tencent.mm.plugin.appbrand.widget.input.j2;
import com.tencent.mm.plugin.appbrand.widget.input.k2;
import com.tencent.mm.plugin.appbrand.widget.input.o3;
import com.tencent.mm.plugin.appbrand.widget.input.t3;
import com.tencent.mm.plugin.appbrand.widget.input.v5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.XWebExtendTextAreaClient;
import com.tencent.xweb.i2;
import mf.p0;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class h extends XWebExtendTextAreaClient {

    /* renamed from: a, reason: collision with root package name */
    public ha f319246a;

    /* renamed from: b, reason: collision with root package name */
    public k2 f319247b;

    /* renamed from: c, reason: collision with root package name */
    public t3 f319248c;

    /* renamed from: d, reason: collision with root package name */
    public EditText f319249d;

    /* renamed from: e, reason: collision with root package name */
    public int f319250e;

    /* renamed from: f, reason: collision with root package name */
    public int f319251f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f319252g;

    /* renamed from: h, reason: collision with root package name */
    public int f319253h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f319254i;

    /* renamed from: j, reason: collision with root package name */
    public int f319255j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f319256k;

    /* renamed from: l, reason: collision with root package name */
    public final v5 f319257l;

    /* renamed from: m, reason: collision with root package name */
    public final o3 f319258m;

    /* renamed from: n, reason: collision with root package name */
    public final j2 f319259n;

    public h(i2 i2Var) {
        super(i2Var);
        this.f319250e = 0;
        this.f319251f = 0;
        this.f319252g = false;
        this.f319253h = -1;
        this.f319254i = false;
        this.f319255j = 0;
        this.f319256k = false;
        this.f319257l = new v5(new a(this));
        this.f319258m = new b(this);
        this.f319259n = new c(this);
    }

    public final void a(boolean z16) {
        StringBuilder sb6 = new StringBuilder("(function(){    var focusElement = document.activeElement;    if(focusElement){        if(focusElement.onkeyboardconfirm){            focusElement.onkeyboardconfirm();        }");
        sb6.append(!z16 ? "        focusElement.blur();" : "");
        sb6.append("    }})();");
        evaluateJavascript(sb6.toString(), new f(this));
    }

    public final t3 b() {
        synchronized ("WebViewExtendTextAreaClient") {
            t3 t3Var = this.f319248c;
            if (t3Var != null) {
                return t3Var;
            }
            if (!this.f319252g) {
                return null;
            }
            ha haVar = this.f319246a;
            if (haVar == null || haVar.a() == null) {
                return null;
            }
            t3 t3VarG = t3.G(this.f319246a.a().getContentView(), null, (this.f319246a.a() == null || !(this.f319246a.a() instanceof p5)) ? null : ((p5) this.f319246a.a()).d1());
            this.f319248c = t3VarG;
            if (t3VarG != null) {
                this.f319249d = new EditText(com.tencent.mm.plugin.appbrand.jsapi.coverview.d.a(this.f319248c.getContext()));
                this.f319248c.k(this.f319258m);
            }
            return this.f319248c;
        }
    }

    public final int c(int i16) {
        if (b() == null) {
            return 0;
        }
        int minimumHeight = this.f319248c.getMinimumHeight();
        if (minimumHeight != 0 && minimumHeight != this.f319250e) {
            this.f319250e = minimumHeight;
        }
        return i16 + this.f319250e;
    }

    @Override // com.tencent.xweb.XWebExtendTextAreaClient
    public int getToolBarHeight(int i16) {
        ha haVar = this.f319246a;
        if (haVar == null || haVar.a() == null || u4.c(this.f319246a.a().getContentView())) {
            return 0;
        }
        return c(i16);
    }

    @Override // com.tencent.xweb.XWebExtendTextAreaClient
    public boolean onHideKeyboard(String str, InputConnection inputConnection) {
        t3 t3VarB;
        if (this.f319246a != null && (t3VarB = b()) != null) {
            t3VarB.a(false);
        }
        if (Build.VERSION.SDK_INT >= 33) {
            v5 v5Var = this.f319257l;
            v5Var.a();
            if (this.f319246a.a() != null && this.f319246a.a().getContentView() != null && this.f319246a.a().getContentView().getViewTreeObserver() != null) {
                this.f319246a.a().getContentView().getViewTreeObserver().removeOnGlobalLayoutListener(v5Var);
            }
        } else {
            k2 k2Var = this.f319247b;
            if (k2Var != null) {
                k2Var.g(this.f319259n);
            }
        }
        p0.f304700a.a(true);
        this.f319252g = false;
        t3 t3Var = this.f319248c;
        if (t3Var != null) {
            t3Var.m(this.f319258m);
        }
        this.f319248c = null;
        this.f319253h = -1;
        return false;
    }

    @Override // com.tencent.xweb.XWebExtendTextAreaClient
    public boolean onShowKeyboard(String str, InputConnection inputConnection, ResultReceiver resultReceiver) {
        t3 t3VarB;
        boolean z16;
        this.f319252g = true;
        g gVar = new g(this, str);
        ze.c cVar = ze.c.f444400a;
        int i16 = gVar.f319245f;
        cVar.c(new ze.a(1, i16));
        if (this.f319247b == null) {
            this.f319247b = g1.e(this.f319246a.a().getContentView());
        }
        if (Build.VERSION.SDK_INT < 33) {
            k2 k2Var = this.f319247b;
            if (k2Var != null) {
                k2Var.a(this.f319259n);
            }
        } else if (this.f319246a.a() != null && this.f319246a.a().getContentView() != null && this.f319246a.a().getContentView().getViewTreeObserver() != null) {
            ViewTreeObserver viewTreeObserver = this.f319246a.a().getContentView().getViewTreeObserver();
            v5 v5Var = this.f319257l;
            viewTreeObserver.removeOnGlobalLayoutListener(v5Var);
            viewTreeObserver.addOnGlobalLayoutListener(v5Var);
        }
        p0.f304700a.a(false);
        this.f319256k = gVar.f319244e;
        this.f319253h = i16;
        if (this.f319246a != null && (t3VarB = b()) != null && (z16 = gVar.f319241b)) {
            t3VarB.setComponentView(gVar.f319243d);
            t3VarB.M();
            t3VarB.setCanSmileyInput(!gVar.f319242c && "emoji".equals(gVar.f319240a));
            t3VarB.setShowDoneButton(z16);
            t3VarB.setOnDoneListener(new d(this));
            t3VarB.postDelayed(new e(this, t3VarB, gVar), 200L);
        }
        return false;
    }

    @Override // com.tencent.xweb.XWebExtendTextAreaClient
    public boolean onShowKeyboardConfig(int i16, int i17, String str, int i18, int i19, EditorInfo editorInfo) {
        ge1.c cVar;
        try {
            cVar = (ge1.c) ge1.e.a(new JSONObject(str).optString("confirm-type", null), ge1.c.class);
        } catch (Exception unused) {
            m2.s("WebViewExtendTextAreaClient", "onShowKeyboardConfig, get confirm-type error", null);
            cVar = null;
        }
        if (cVar == null) {
            return false;
        }
        m2.j("WebViewExtendTextAreaClient", "onShowKeyboardConfig, confirmType: " + cVar, null);
        if (ge1.c.RETURN != cVar) {
            editorInfo.imeOptions &= -1073741825;
        }
        int i26 = editorInfo.imeOptions;
        int i27 = cVar.f237696d;
        editorInfo.imeOptions = i26 | i27;
        this.f319255j = i27;
        return false;
    }

    @Override // com.tencent.xweb.XWebExtendTextAreaClient
    public boolean performEditorAction(int i16) {
        if (i16 == 0 || i16 != this.f319255j) {
            return true;
        }
        m2.j("WebViewExtendTextAreaClient", "performEditorAction, confirmHold: " + this.f319256k, null);
        a(this.f319256k);
        return false;
    }
}
