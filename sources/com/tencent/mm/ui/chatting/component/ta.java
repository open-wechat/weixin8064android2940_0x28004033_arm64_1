package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class ta implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pb f188105d;

    public ta(pb pbVar) {
        this.f188105d = pbVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        pb pbVar = this.f188105d;
        Thread thread = pbVar.f187942x;
        if (thread == null || !thread.isAlive()) {
            return;
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var = pbVar.f187939u;
        if (r3Var == null) {
            pbVar.f187939u = tw4.e1.P(pbVar.f186947d.g(), pbVar.f186947d.g().getString(R.string.f46545yv), pbVar.f186947d.g().getString(R.string.f46439vx), true, true, new hb(pbVar));
        } else {
            if (r3Var.isShowing()) {
                return;
            }
            pbVar.f187939u.show();
        }
    }
}
