package com.tencent.mm.ui.tools;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class z8 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f197569a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ShowImageUI f197570b;

    public z8(ShowImageUI showImageUI, String str) {
        this.f197570b = showImageUI;
        this.f197569a = str;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public void a(boolean z16, String str, int i16) {
        if (z16) {
            lq4.b.f299301a.a(this.f197569a, str, 0);
            p53.z0 z0VarA = p53.s1.a();
            ShowImageUI showImageUI = this.f197570b;
            ((b45.u5) z0VarA).ya(showImageUI.getContext(), this.f197569a, showImageUI.f196950m, 1, "", "", null);
            com.tencent.mm.ui.widget.snackbar.j.b(showImageUI.getContext().getString(R.string.fw6), null, showImageUI.getContext(), null, null);
        }
    }
}
