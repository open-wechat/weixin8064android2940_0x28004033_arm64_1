package com.tencent.mm.ui.widget.dialog;

import android.text.Layout;
import com.tencent.mm.ui.kk;

/* loaded from: classes10.dex */
public class c3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CharSequence f198363d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CharSequence f198364e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o3 f198365f;

    public c3(o3 o3Var, CharSequence charSequence, CharSequence charSequence2) {
        this.f198365f = o3Var;
        this.f198363d = charSequence;
        this.f198364e = charSequence2;
    }

    @Override // java.lang.Runnable
    public void run() {
        o3 o3Var = this.f198365f;
        Layout layout = o3Var.f198548t.getLayout();
        if (layout == null || layout.getEllipsisCount(0) <= 0) {
            return;
        }
        kk.c("MicroMsg.MMHalfBottomDialog", "RightButton text too long, show updown mode!!", new Object[0]);
        o3.a(o3Var, this.f198363d, this.f198364e);
    }
}
