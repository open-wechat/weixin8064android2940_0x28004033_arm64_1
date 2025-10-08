package com.tencent.mm.ui.widget.picker;

import java.util.List;

/* loaded from: classes6.dex */
public class p implements wy0.c {

    /* renamed from: a */
    public final /* synthetic */ b0 f198917a;

    public p(b0 b0Var) {
        this.f198917a = b0Var;
    }

    @Override // wy0.c
    public void a(int i16) {
        b0 b0Var = this.f198917a;
        x xVar = b0Var.B;
        if (xVar != null) {
            xVar.a(i16);
        }
        if (b0Var.A) {
            return;
        }
        b0Var.f198848r.setOptionsArray(b0Var.a(i16));
        if (b0Var.f198846p == null || b0Var.f198849s == null) {
            return;
        }
        int size = 0;
        for (int i17 = 0; i17 < i16; i17++) {
            size += ((List) b0Var.f198845o.get(i17)).size();
        }
        b0Var.f198849s.setOptionsArray(b0Var.c(size + b0Var.f198848r.getValue()));
    }
}
