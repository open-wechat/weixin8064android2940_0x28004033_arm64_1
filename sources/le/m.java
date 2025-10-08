package le;

import android.app.Activity;
import android.content.Context;
import android.graphics.Insets;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import com.tencent.mm.plugin.appbrand.widget.input.j2;
import com.tencent.mm.plugin.appbrand.widget.input.k2;
import com.tencent.mm.plugin.appbrand.widget.input.o3;
import com.tencent.mm.plugin.appbrand.widget.input.q1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ck;
import com.tencent.mm.ui.nk;
import com.tencent.skyline.SkylineRuntime;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.util.Iterator;
import ke.r1;
import ke.w0;
import ke.z0;
import ke.z1;
import rd5.t0;
import rd5.u0;

/* loaded from: classes12.dex */
public final class m implements d {

    /* renamed from: a */
    public b f297902a;

    /* renamed from: b */
    public k2 f297903b;

    /* renamed from: c */
    public e f297904c;

    /* renamed from: d */
    public EditText f297905d;

    /* renamed from: e */
    public int f297906e;

    /* renamed from: f */
    public boolean f297907f;

    /* renamed from: g */
    public int f297908g;

    /* renamed from: h */
    public int f297909h;

    /* renamed from: i */
    public boolean f297910i;

    /* renamed from: j */
    public Integer f297911j;

    /* renamed from: k */
    public Integer f297912k;

    /* renamed from: l */
    public String f297913l;

    /* renamed from: m */
    public String f297914m;

    /* renamed from: n */
    public int f297915n;

    /* renamed from: o */
    public boolean f297916o;

    /* renamed from: p */
    public final o3 f297917p;

    /* renamed from: q */
    public final c f297918q;

    /* renamed from: r */
    public final Runnable f297919r;

    /* renamed from: s */
    public final j2 f297920s;

    public m() {
        ke.h hVar = ke.h.f288610a;
        this.f297917p = new h(this);
        this.f297918q = new i(this);
        this.f297919r = new j(this);
        this.f297920s = new g(this);
    }

    public final e a(InputConnection inputConnection) {
        Context context;
        synchronized ("WebViewExtendInputClient") {
            e eVar = this.f297904c;
            if (eVar != null && kotlin.jvm.internal.o.b(this.f297913l, this.f297914m)) {
                return eVar;
            }
            String str = this.f297913l;
            e eVar2 = null;
            if (str == null) {
                return null;
            }
            if (!this.f297907f) {
                return null;
            }
            if ((q1.e(str) || kotlin.jvm.internal.o.b(this.f297913l, "safe-password") || q1.g(this.f297913l)) && inputConnection == null) {
                return null;
            }
            b bVar = this.f297902a;
            if (bVar != null && bVar.a() != null) {
                String str2 = this.f297913l;
                kotlin.jvm.internal.o.d(str2);
                this.f297904c = b(str2, inputConnection);
                b bVar2 = this.f297902a;
                kotlin.jvm.internal.o.d(bVar2);
                View viewA = bVar2.a();
                if (viewA != null) {
                    viewA.setOnApplyWindowInsetsListener(f.f297894d);
                }
                e eVar3 = this.f297904c;
                if (eVar3 != null) {
                    View view = eVar3.getView();
                    this.f297905d = new EditText((view == null || (context = view.getContext()) == null) ? a3.f181960a : com.tencent.mm.plugin.appbrand.jsapi.coverview.d.a(context));
                    eVar3.k(this.f297917p);
                }
                this.f297914m = this.f297913l;
                eVar2 = this.f297904c;
            } else if (!kotlin.jvm.internal.o.b(this.f297913l, this.f297914m)) {
                String str3 = this.f297913l;
                if (!(MimeTypes.BASE_TYPE_TEXT.equalsIgnoreCase(str3) || "encrypt-text".equalsIgnoreCase(str3))) {
                    e eVar4 = this.f297904c;
                    if (eVar4 != null) {
                        eVar4.setXMode(this.f297915n);
                        eVar4.b();
                    }
                    this.f297914m = this.f297913l;
                }
            }
            return eVar2;
        }
    }

    public final e b(String str, InputConnection inputConnection) {
        b bVar = this.f297902a;
        if ((bVar != null ? bVar.a() : null) == null) {
            return new a();
        }
        boolean zE = q1.e(str);
        c cVar = this.f297918q;
        if (zE) {
            b bVar2 = this.f297902a;
            kotlin.jvm.internal.o.d(bVar2);
            View viewA = bVar2.a();
            kotlin.jvm.internal.o.d(viewA);
            kotlin.jvm.internal.o.d(inputConnection);
            q qVar = new q(viewA, inputConnection, cVar);
            qVar.setXMode(this.f297915n);
            return qVar;
        }
        if (!q1.g(str)) {
            b bVar3 = this.f297902a;
            kotlin.jvm.internal.o.d(bVar3);
            return new s(bVar3, cVar);
        }
        b bVar4 = this.f297902a;
        kotlin.jvm.internal.o.d(bVar4);
        View viewA2 = bVar4.a();
        kotlin.jvm.internal.o.d(viewA2);
        kotlin.jvm.internal.o.d(inputConnection);
        return new w(viewA2, inputConnection, cVar);
    }

    public boolean c(String str, InputConnection inputConnection) {
        e eVarA;
        m2.j("WebViewExtendInputClient", "onHideKeyboard", null);
        if (this.f297902a != null && (eVarA = a(null)) != null) {
            eVarA.hideKeyboard();
            eVarA.a(false);
        }
        e(0);
        k2 k2Var = this.f297903b;
        if (k2Var != null) {
            k2Var.g(this.f297920s);
        }
        this.f297913l = null;
        this.f297911j = null;
        this.f297912k = null;
        this.f297907f = false;
        e eVar = this.f297904c;
        if (eVar != null) {
            eVar.m(this.f297917p);
        }
        this.f297904c = null;
        return false;
    }

    public final void d() {
        View viewA;
        View viewA2;
        int i16 = this.f297909h;
        Runnable runnable = this.f297919r;
        if (i16 == 0) {
            b bVar = this.f297902a;
            if (bVar == null || (viewA2 = bVar.a()) == null) {
                return;
            }
            viewA2.post(runnable);
            return;
        }
        b bVar2 = this.f297902a;
        if (bVar2 == null || (viewA = bVar2.a()) == null) {
            return;
        }
        viewA.postOnAnimationDelayed(runnable, 100L);
    }

    public final void e(Integer num) {
        int systemWindowInsetBottom;
        int iIntValue;
        Insets insets;
        b bVar = this.f297902a;
        Activity activityA = mt4.a.a(bVar != null ? bVar.b() : null);
        if (activityA == null) {
            m2.s("WebViewExtendInputClient", "send keyboard height, but activity is null", null);
            return;
        }
        b bVar2 = this.f297902a;
        if (bVar2 == null || bVar2.a() == null) {
            return;
        }
        WindowInsets windowInsetsB = ck.b(activityA);
        int i16 = Build.VERSION.SDK_INT;
        int iC = i16 >= 30 ? (windowInsetsB == null || (insets = windowInsetsB.getInsets(WindowInsets.Type.navigationBars())) == null) ? nk.c(activityA) : insets.bottom : !this.f297916o ? 0 : nk.c(activityA);
        if (windowInsetsB != null) {
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                if (i16 >= 30) {
                    Insets insets2 = windowInsetsB.getInsets(WindowInsets.Type.ime());
                    kotlin.jvm.internal.o.f(insets2, "getInsets(...)");
                    systemWindowInsetBottom = insets2.bottom;
                } else {
                    systemWindowInsetBottom = windowInsetsB.getSystemWindowInsetBottom();
                }
                iIntValue = systemWindowInsetBottom - iC;
            }
            if (i16 < 30 && (iIntValue == 0 || iIntValue == nk.c(activityA))) {
                u0 u0Var = t0.f344539d;
                l lVar = new l(this, activityA);
                t0 t0Var = (t0) u0Var;
                t0Var.getClass();
                t0Var.z(lVar, 250L, false);
            }
            z0 z0Var = z0.f288735a;
            Integer num2 = this.f297912k;
            int iIntValue2 = num2 != null ? num2.intValue() : -1;
            Iterator it = z0.f288744j.iterator();
            while (it.hasNext()) {
                z1 z1Var = ((r1) ((w0) it.next())).f288685a;
                SkylineRuntime skylineRuntime = z1Var.f288747e;
                if (skylineRuntime == null) {
                    kotlin.jvm.internal.o.o("mSkylineRuntime");
                    throw null;
                }
                skylineRuntime.updateKeyboardStatus(z1Var.f288746d, iIntValue2, 0.0d, iIntValue * 1.0d, 250, System.currentTimeMillis());
            }
        }
    }
}
