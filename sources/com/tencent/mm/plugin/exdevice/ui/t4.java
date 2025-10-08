package com.tencent.mm.plugin.exdevice.ui;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class t4 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u4 f94133d;

    public t4(u4 u4Var) {
        this.f94133d = u4Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        u4 u4Var = this.f94133d;
        if (!x8.K0(u4Var.f94146d.C)) {
            g4Var.f(5, u4Var.f94146d.getString(R.string.c4b));
        }
        g4Var.f(3, u4Var.f94146d.getString(R.string.c48));
    }
}
