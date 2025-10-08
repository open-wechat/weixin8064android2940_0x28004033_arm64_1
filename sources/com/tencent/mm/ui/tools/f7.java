package com.tencent.mm.ui.tools;

/* loaded from: classes12.dex */
public class f7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k7 f197120d;

    public f7(k7 k7Var) {
        this.f197120d = k7Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        k7 k7Var = this.f197120d;
        if (k7Var.f197213f == null) {
            com.tencent.mm.sdk.platformtools.m2.s(k7Var.f197208a, "post do expand search menu, but search menu item is null", null);
            return;
        }
        if (k7Var.f197209b) {
            h7 h7Var = k7Var.f197224q;
            if (h7Var != null) {
                h7Var.expandActionView();
                return;
            }
            return;
        }
        h7 h7Var2 = k7Var.f197224q;
        if (h7Var2 != null) {
            h7Var2.expandActionView();
        }
    }
}
