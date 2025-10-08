package com.tencent.mm.plugin.mv.ui.uic;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public final class u3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h4 f142658d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f142659e;

    public u3(h4 h4Var, int i16, int i17) {
        this.f142658d = h4Var;
        this.f142659e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h4 h4Var = this.f142658d;
        androidx.recyclerview.widget.h3 h3VarO0 = h4Var.F3().o0(h4Var.f142354p);
        if (h3VarO0 == null) {
            return;
        }
        ((TextView) h3VarO0.itemView.findViewById(R.id.k1k)).setText(((xa3.q) h4Var.f142346e.get(h4Var.f142354p)).c(this.f142659e));
    }
}
