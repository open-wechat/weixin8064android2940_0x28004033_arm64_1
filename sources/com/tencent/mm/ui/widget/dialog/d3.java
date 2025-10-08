package com.tencent.mm.ui.widget.dialog;

import android.text.Layout;
import com.tencent.mm.ui.kk;

/* loaded from: classes10.dex */
public class d3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CharSequence f198376d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CharSequence f198377e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o3 f198378f;

    public d3(o3 o3Var, CharSequence charSequence, CharSequence charSequence2) {
        this.f198378f = o3Var;
        this.f198376d = charSequence;
        this.f198377e = charSequence2;
    }

    @Override // java.lang.Runnable
    public void run() {
        o3 o3Var = this.f198378f;
        Layout layout = o3Var.f198549u.getLayout();
        if (layout == null || layout.getEllipsisCount(0) <= 0) {
            return;
        }
        kk.c("MicroMsg.MMHalfBottomDialog", "RightButton text too long, show updown mode!!", new Object[0]);
        o3.a(o3Var, this.f198376d, this.f198377e);
    }
}
