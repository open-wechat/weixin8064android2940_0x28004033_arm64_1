package com.tencent.mm.ui.tools;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;

/* loaded from: classes12.dex */
public class b7 implements n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k7 f197046a;

    public b7(k7 k7Var) {
        this.f197046a = k7Var;
    }

    public void a() {
        ViewGroup viewGroup;
        k7 k7Var = this.f197046a;
        if (!k7Var.f197209b) {
            h7 h7Var = k7Var.f197224q;
            if (h7Var != null) {
                h7Var.collapseActionView();
                return;
            }
            return;
        }
        if (k7Var.f197213f != null) {
            try {
                if (qt4.b.c() && oj.s0() && (viewGroup = (ViewGroup) k7Var.f197213f.getActionView().getParent()) != null) {
                    viewGroup.removeView(viewGroup.findViewById(R.id.cob));
                }
            } catch (Exception unused) {
            }
        }
        h7 h7Var2 = k7Var.f197224q;
        if (h7Var2 != null) {
            h7Var2.collapseActionView();
        }
    }
}
