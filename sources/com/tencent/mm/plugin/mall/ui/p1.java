package com.tencent.mm.plugin.mall.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class p1 implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ MallIndexUIv2 f139689d;

    public p1(MallIndexUIv2 mallIndexUIv2) {
        this.f139689d = mallIndexUIv2;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f139689d.G = null;
    }
}
