package com.tencent.mm.plugin.aa.ui;

import android.content.DialogInterface;
import android.content.res.Resources;

/* loaded from: classes7.dex */
public class g2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i2 f68465d;

    public g2(i2 i2Var) {
        this.f68465d = i2Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) throws Resources.NotFoundException {
        LaunchAAByPersonAmountSelectUI.X6(this.f68465d.f68487d);
    }
}
