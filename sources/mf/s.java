package mf;

import android.view.View;
import android.widget.EditText;
import com.tencent.mm.plugin.appbrand.page.ha;
import com.tencent.mm.plugin.appbrand.widget.input.j2;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class s implements j2 {

    /* renamed from: d */
    public boolean f304706d;

    /* renamed from: e */
    public final /* synthetic */ b0 f304707e;

    public s(b0 b0Var) {
        this.f304707e = b0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.j2
    public void a(boolean z16) {
        com.tencent.mm.plugin.appbrand.jsapi.t tVarA;
        View contentView;
        com.tencent.mm.plugin.appbrand.jsapi.t tVarA2;
        b0 b0Var = this.f304707e;
        View contentView2 = null;
        if (b0Var.e(b0Var.f304639q)) {
            m2.s(b0Var.f304623a, "is keyboard showing: " + b0Var.f304632j + ", state change: " + z16, null);
            return;
        }
        this.f304706d = z16;
        ha haVar = b0Var.f304626d;
        if (haVar != null && (tVarA2 = haVar.a()) != null) {
            contentView2 = tVarA2.getContentView();
        }
        if (contentView2 == null || ze.c.f444400a.b()) {
            b(z16);
            return;
        }
        if (b0Var.f304636n) {
            return;
        }
        b0Var.f304636n = true;
        ha haVar2 = b0Var.f304626d;
        if (haVar2 == null || (tVarA = haVar2.a()) == null || (contentView = tVarA.getContentView()) == null) {
            return;
        }
        contentView.postDelayed(new q(b0Var, this), b0Var.f304624b);
    }

    public final void b(boolean z16) {
        b0 b0Var = this.f304707e;
        g gVarB = b0Var.b(null);
        if (gVarB != null) {
            EditText editText = b0Var.f304629g;
            if (editText != null) {
                if (z16) {
                    gVarB.h(editText);
                } else {
                    gVarB.f(editText);
                }
            }
            gVarB.d(z16 ? b0Var.f304631i : 0);
        }
        ze.c cVar = ze.c.f444400a;
        ha haVar = b0Var.f304626d;
        kotlin.jvm.internal.o.d(haVar);
        com.tencent.mm.plugin.appbrand.jsapi.t tVarA = haVar.a();
        ha haVar2 = b0Var.f304626d;
        kotlin.jvm.internal.o.d(haVar2);
        cVar.a(tVarA, haVar2.b(), new ze.b(z16 ? b0Var.f304631i : 0, b0Var.d(b0Var.f304631i), b0Var.f304634l, new p(b0Var, z16)));
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.j2
    public void d(int i16) {
        int i17;
        b0 b0Var = this.f304707e;
        boolean z16 = (i16 == 0 || (i17 = b0Var.f304631i) == 0 || i16 == i17) ? false : true;
        b0Var.f304631i = i16;
        if (z16) {
            ze.c cVar = ze.c.f444400a;
            ha haVar = b0Var.f304626d;
            kotlin.jvm.internal.o.d(haVar);
            com.tencent.mm.plugin.appbrand.jsapi.t tVarA = haVar.a();
            ha haVar2 = b0Var.f304626d;
            kotlin.jvm.internal.o.d(haVar2);
            cVar.a(tVarA, haVar2.b(), new ze.b(i16, b0Var.d(i16), b0Var.f304634l, new r(b0Var, i16)));
        }
        g gVarB = b0Var.b(null);
        if (gVarB != null) {
            gVarB.d(i16);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.j2
    public int getHeight() {
        return this.f304707e.f304631i;
    }
}
