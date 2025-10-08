package com.tencent.mm.ui;

import android.app.Activity;
import android.content.DialogInterface;

/* loaded from: classes.dex */
public class m8 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f195952d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f195953e;

    public m8(o8 o8Var, int i16, Activity activity) {
        this.f195952d = i16;
        this.f195953e = activity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = this.f195952d;
        if (i17 == 33) {
            ql3.f.INSTANCE.idkeyStat(462L, 12L, 1L, true);
        } else if (i17 == 97) {
            ql3.f.INSTANCE.idkeyStat(462L, 13L, 1L, true);
        } else {
            ql3.f.INSTANCE.idkeyStat(462L, 14L, 1L, true);
        }
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        pp4.u.g(this.f195953e);
        dialogInterface.dismiss();
    }
}
