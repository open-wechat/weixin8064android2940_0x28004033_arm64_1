package com.tencent.mm.ui.widget.dialog;

import android.text.Layout;
import com.tencent.mm.ui.kk;

/* loaded from: classes7.dex */
public class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f198605d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g0 f198606e;

    public u(g0 g0Var, a aVar) {
        this.f198606e = g0Var;
        this.f198605d = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        g0 g0Var = this.f198606e;
        Layout layout = g0Var.f198404g.getLayout();
        if (layout == null || layout.getEllipsisCount(0) <= 0) {
            return;
        }
        kk.c("MicroMsg.MMAlertDialog", "PositiveButton text too long, show updown mode!!", new Object[0]);
        g0.d(g0Var, this.f198605d);
    }
}
