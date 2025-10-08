package com.tencent.mm.ui.widget.dialog;

import android.text.Layout;
import com.tencent.mm.ui.kk;

/* loaded from: classes7.dex */
public class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f198641d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g0 f198642e;

    public w(g0 g0Var, a aVar) {
        this.f198642e = g0Var;
        this.f198641d = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        g0 g0Var = this.f198642e;
        Layout layout = g0Var.f198405h.getLayout();
        if (layout == null || layout.getEllipsisCount(0) <= 0) {
            return;
        }
        kk.c("MicroMsg.MMAlertDialog", "NegativeButton text too long, show updown mode!!", new Object[0]);
        g0.d(g0Var, this.f198641d);
    }
}
