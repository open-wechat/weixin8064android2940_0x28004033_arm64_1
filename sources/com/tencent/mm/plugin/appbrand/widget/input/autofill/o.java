package com.tencent.mm.plugin.appbrand.widget.input.autofill;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.widget.input.a1;
import com.tencent.mm.plugin.appbrand.widget.input.d4;
import com.tencent.mm.plugin.appbrand.widget.input.s4;

/* loaded from: classes12.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final s4 f86084a;

    /* renamed from: b, reason: collision with root package name */
    public final s f86085b;

    /* renamed from: d, reason: collision with root package name */
    public p5 f86087d;

    /* renamed from: c, reason: collision with root package name */
    public final a1 f86086c = new l(this);

    /* renamed from: e, reason: collision with root package name */
    public int f86088e = Integer.MIN_VALUE;

    /* renamed from: f, reason: collision with root package name */
    public boolean f86089f = false;

    public o(s4 s4Var, s sVar) {
        this.f86084a = s4Var;
        this.f86085b = sVar;
    }

    public final void a(int i16, int i17, int i18, int i19, int i26) {
        int i27 = this.f86088e;
        s4 s4Var = this.f86084a;
        s sVar = this.f86085b;
        if ((i27 == Integer.MIN_VALUE || i27 >= 0 - i26) && i17 - i16 >= i19 + i26) {
            sVar.f86037m = ((d4) s4Var).getView();
            sVar.f86029e = i19 + (i26 * 2);
            sVar.f86031g = 0 - i26;
            sVar.f86032h = true;
            return;
        }
        d4 d4Var = (d4) s4Var;
        if (i16 - d4Var.getView().getHeight() >= i19) {
            sVar.f86037m = d4Var.getView();
            sVar.f86029e = (i26 * 2) + i19;
            sVar.f86031g = (-(i19 + i26)) - d4Var.getView().getHeight();
            sVar.f86032h = true;
            return;
        }
        if (i19 > i18) {
            a(i16, i17, i18, i19 - i18, i26);
            return;
        }
        sVar.f86029e = i18;
        sVar.f86037m = d4Var.getView();
        int i28 = 0 - i26;
        if (this.f86088e < i28) {
            sVar.f86031g = (-(i19 + i26)) - d4Var.getView().getHeight();
            sVar.f86032h = true;
        } else {
            sVar.f86031g = i28;
            sVar.f86032h = true;
        }
    }

    public final void b(int i16) {
        s sVar = this.f86085b;
        v vVar = sVar.f86028d;
        if (vVar != null && sVar.b()) {
            if (1 == i16 && this.f86089f) {
                this.f86088e = Integer.MIN_VALUE;
                this.f86089f = false;
            }
            vVar.getViewTreeObserver().addOnPreDrawListener(new n(this, vVar, i16));
        }
    }
}
