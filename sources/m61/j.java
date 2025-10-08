package m61;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.page.ua;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.we;
import com.tencent.mm.plugin.appbrand.widget.input.g1;
import com.tencent.mm.plugin.appbrand.widget.input.k2;
import com.tencent.mm.plugin.appbrand.widget.k0;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;
import wd1.g2;

/* loaded from: classes6.dex */
public class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ t8 f302795d;

    /* renamed from: e */
    public final /* synthetic */ p5 f302796e;

    /* renamed from: f */
    public final /* synthetic */ boolean f302797f;

    /* renamed from: g */
    public final /* synthetic */ String f302798g;

    /* renamed from: h */
    public final /* synthetic */ String f302799h;

    /* renamed from: i */
    public final /* synthetic */ boolean f302800i;

    /* renamed from: m */
    public final /* synthetic */ String f302801m;

    /* renamed from: n */
    public final /* synthetic */ int f302802n;

    /* renamed from: o */
    public final /* synthetic */ int f302803o;

    /* renamed from: p */
    public final /* synthetic */ boolean f302804p;

    /* renamed from: q */
    public final /* synthetic */ String f302805q;

    /* renamed from: r */
    public final /* synthetic */ int f302806r;

    /* renamed from: s */
    public final /* synthetic */ int f302807s;

    /* renamed from: t */
    public final /* synthetic */ JSONObject f302808t;

    /* renamed from: u */
    public final /* synthetic */ p f302809u;

    public j(p pVar, t8 t8Var, p5 p5Var, boolean z16, String str, String str2, boolean z17, String str3, int i16, int i17, boolean z18, String str4, int i18, int i19, JSONObject jSONObject) {
        this.f302809u = pVar;
        this.f302795d = t8Var;
        this.f302796e = p5Var;
        this.f302797f = z16;
        this.f302798g = str;
        this.f302799h = str2;
        this.f302800i = z17;
        this.f302801m = str3;
        this.f302802n = i16;
        this.f302803o = i17;
        this.f302804p = z18;
        this.f302805q = str4;
        this.f302806r = i18;
        this.f302807s = i19;
        this.f302808t = jSONObject;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        g2 g2VarW;
        InputMethodManager inputMethodManager;
        View currentFocus;
        t8 t8Var = this.f302795d;
        if (t8Var.isRunning()) {
            k0 k0VarC0 = t8Var.getRuntime().c0();
            p5 p5Var = this.f302796e;
            p5Var.K.a(ua.MODAL);
            if (this.f302797f) {
                AppBrandRuntime runtime = t8Var.getRuntime();
                if (runtime.f70486v == null) {
                    wd1.c0 c0Var = new wd1.c0(runtime.f70463d, ((wd1.c0) runtime.W()).getShareContext());
                    runtime.f70486v = c0Var;
                    c0Var.setShouldBringSelfToFrontWhenDialogShown(false);
                    we.UpperDialogContainer.a(runtime, runtime.f70486v);
                }
                g2VarW = runtime.f70486v;
            } else {
                g2VarW = t8Var.getRuntime().W();
            }
            final wd1.b bVar = new wd1.b(t8Var.getF139119d());
            String str = this.f302798g;
            boolean zK0 = x8.K0(str);
            boolean z16 = this.f302800i;
            String str2 = this.f302799h;
            if (!zK0) {
                if (!x8.K0(str2) || z16) {
                    bVar.setTitle(str);
                } else {
                    bVar.s(str);
                }
            }
            if (!x8.K0(str2) && !z16) {
                bVar.s(str2);
            }
            bVar.x(this.f302801m, true, new k(this, bVar, k0VarC0));
            boolean z17 = this.f302804p;
            if (z17) {
                bVar.u(this.f302805q, false, new l(this, k0VarC0));
            }
            bVar.setOnCancelListener(new m(this, k0VarC0));
            bVar.y(this.f302806r);
            if (z17) {
                bVar.v(this.f302807s);
            }
            if (z16) {
                bVar.f198412r.setVisibility(0);
                if (x8.K0(str2)) {
                    String strOptString = this.f302808t.optString("placeholderText");
                    if (!x8.K0(strOptString)) {
                        bVar.f198412r.setVisibility(0);
                        bVar.f198412r.setHint(strOptString);
                    }
                } else {
                    bVar.f198412r.setVisibility(0);
                    bVar.f198412r.setText(str2);
                }
                k2 k2VarE = g1.e(p5Var.F);
                o oVar = new o(bVar, t8Var, null);
                k2VarE.a(oVar);
                bVar.setOnDismissListener(new n(this, k0VarC0, k2VarE, oVar));
            }
            ((wd1.c0) g2VarW).b(bVar);
            int i16 = this.f302802n;
            if (i16 != -1) {
                k0VarC0.getClass();
                k0VarC0.f86489b.put(i16, bVar);
            }
            if (z16) {
                bVar.f198412r.requestFocus();
                Context f139119d = p5Var.getF139119d();
                Activity activity = f139119d instanceof Activity ? (Activity) f139119d : null;
                if (activity != null && (inputMethodManager = (InputMethodManager) activity.getSystemService("input_method")) != null && (currentFocus = activity.getCurrentFocus()) != null && currentFocus.getWindowToken() != null) {
                    inputMethodManager.toggleSoftInput(0, 2);
                }
                t8Var.k(new Runnable() { // from class: m61.j$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        bVar.f198412r.requestFocus();
                    }
                }, 500L);
            }
        }
    }
}
