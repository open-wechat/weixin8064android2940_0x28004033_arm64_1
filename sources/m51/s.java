package m51;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.widget.input.d1;
import com.tencent.mm.plugin.appbrand.widget.input.d2;
import com.tencent.mm.plugin.appbrand.widget.input.d4;
import com.tencent.mm.plugin.appbrand.widget.input.i0;
import com.tencent.mm.plugin.appbrand.widget.input.j0;
import com.tencent.mm.plugin.appbrand.widget.input.k0;
import com.tencent.mm.plugin.appbrand.widget.input.l0;
import com.tencent.mm.plugin.appbrand.widget.input.l5;
import com.tencent.mm.plugin.appbrand.widget.input.p0;
import com.tencent.mm.plugin.appbrand.widget.input.q1;
import com.tencent.mm.plugin.appbrand.widget.input.z1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.lang.ref.WeakReference;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes12.dex */
public class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f302655d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p0 f302656e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ge1.f f302657f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f302658g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f302659h;

    public s(v vVar, WeakReference weakReference, p0 p0Var, ge1.f fVar, int i16, int i17) {
        this.f302655d = weakReference;
        this.f302656e = p0Var;
        this.f302657f = fVar;
        this.f302658g = i16;
        this.f302659h = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        p5 p5Var = (p5) this.f302655d.get();
        if (p5Var == null || p5Var.L == null) {
            return;
        }
        p0 p0Var = this.f302656e;
        ge1.f fVar = this.f302657f;
        int i16 = this.f302658g;
        int i17 = this.f302659h;
        p0Var.f86338n = fVar;
        p5 p5Var2 = (p5) fVar.W.get();
        if (p5Var2 != null) {
            new d1(p5Var2);
        }
        WeakReference weakReference = p0Var.f86338n.W;
        p0Var.f86339o = weakReference;
        p5 p5Var3 = weakReference == null ? null : (p5) weakReference.get();
        if (p5Var3 == null || p5Var3.L == null) {
            m2.e("MicroMsg.AppBrandInputInvokeHandler", "insertInputImpl, view not ready, return fail", null);
            p0Var.y();
            return;
        }
        d4 z1Var = l5.c(p0Var.f86338n.f237720u) ? new z1(p5Var3.getF139119d()) : new d2(p5Var3.getF139119d());
        p0Var.f86341q = z1Var;
        int i18 = p0Var.f86338n.Q;
        p0Var.f86340p = i18;
        z1Var.setInputId(i18);
        Map map = q1.f86370d;
        com.tencent.mm.plugin.appbrand.widget.input.m.f86280a.d(p5Var3, p0Var);
        p0Var.A();
        d4 d4Var = p0Var.f86341q;
        String str = p0Var.f86338n.f237700a;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        d4Var.setText(str);
        if (l5.c(p0Var.f86338n.f237722w)) {
            p0Var.r();
        }
        p0Var.f86341q.addTextChangedListener(new i0(p0Var));
        p0Var.f86341q.setOnComposingDismissedListener(new j0(p0Var));
        p0Var.f86341q.setOnKeyUpPostImeListener(new k0(p0Var));
        if (!p0Var.k(p0Var.f86341q, p0Var.f86338n)) {
            m2.e("MicroMsg.AppBrandInputInvokeHandler", "add custom view into webView failed", null);
            p0Var.y();
            return;
        }
        ge1.a aVar = p0Var.f86338n.V;
        if (aVar != null && !x8.L0(aVar.f237689b)) {
            com.tencent.mm.plugin.appbrand.widget.input.autofill.r.a(p5Var3, p0Var.f86341q, p0Var.f86338n.V);
        }
        if (!l5.c(p0Var.f86338n.f237720u)) {
            com.tencent.mm.plugin.appbrand.widget.input.b.b(p0Var.f86341q, i16, i17);
        }
        if (l5.c(p0Var.f86338n.f237720u)) {
            p0Var.f86341q.post(new l0(p0Var));
        }
        if (l5.c(p0Var.f86338n.f237720u)) {
            ((z1) p0Var.f86341q).setAdjustKeyboardTo(p0Var.f86338n.C);
        }
        String str2 = p0Var.f86338n.R;
        if ((MimeTypes.BASE_TYPE_TEXT.equalsIgnoreCase(str2) || "encrypt-text".equalsIgnoreCase(str2)) || "textarea".equalsIgnoreCase(p0Var.f86338n.R)) {
            p0Var.q(false);
        } else {
            if (!"emoji".equalsIgnoreCase(p0Var.f86338n.R)) {
                nh5.a.h(String.format(Locale.US, "Unrecognized type(%s) implementation removed from here", p0Var.f86338n.R));
                throw null;
            }
            p0Var.q(true);
        }
        p0Var.f86341q.setOnClickListener(new com.tencent.mm.plugin.appbrand.widget.input.s(p0Var));
        p0Var.x();
    }
}
