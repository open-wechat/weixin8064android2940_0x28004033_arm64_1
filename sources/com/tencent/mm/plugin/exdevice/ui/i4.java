package com.tencent.mm.plugin.exdevice.ui;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class i4 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q4 f93958d;

    public i4(q4 q4Var) {
        this.f93958d = q4Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        q4 q4Var = this.f93958d;
        g4Var.g(0, q4Var.f94085d.getString(R.string.f47092c44), R.raw.bottomsheet_icon_transmit);
        g4Var.g(1, q4Var.f94085d.getString(R.string.c46), R.raw.bottomsheet_icon_moment);
    }
}
