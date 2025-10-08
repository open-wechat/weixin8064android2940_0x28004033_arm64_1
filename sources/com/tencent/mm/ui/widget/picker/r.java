package com.tencent.mm.ui.widget.picker;

import com.tencent.mm.plugin.webview.ui.tools.newjsapi.rb;
import java.util.List;

/* loaded from: classes6.dex */
public class r implements wy0.c {

    /* renamed from: a */
    public final /* synthetic */ b0 f198923a;

    public r(b0 b0Var) {
        this.f198923a = b0Var;
    }

    @Override // wy0.c
    public void a(int i16) {
        b0 b0Var = this.f198923a;
        a0 a0Var = b0Var.C;
        if (a0Var != null) {
            ((rb) a0Var).a(i16);
        }
        if (b0Var.A) {
            return;
        }
        int value = b0Var.f198847q.getValue();
        int size = 0;
        for (int i17 = 0; i17 < value; i17++) {
            size += ((List) b0Var.f198845o.get(i17)).size();
        }
        b0Var.f198849s.setOptionsArray(b0Var.c(size + i16));
    }
}
