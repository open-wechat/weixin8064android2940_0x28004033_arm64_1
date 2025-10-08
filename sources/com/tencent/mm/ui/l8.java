package com.tencent.mm.ui;

import android.app.Activity;
import android.content.DialogInterface;

/* loaded from: classes.dex */
public class l8 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f195916d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f195917e;

    public l8(o8 o8Var, int i16, Activity activity) {
        this.f195916d = i16;
        this.f195917e = activity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = this.f195916d;
        if (i17 == 32) {
            ql3.f.INSTANCE.idkeyStat(462L, 6L, 1L, true);
        } else if (i17 == 96) {
            ql3.f.INSTANCE.idkeyStat(462L, 7L, 1L, true);
        } else {
            ql3.f.INSTANCE.idkeyStat(462L, 8L, 1L, true);
        }
        dialogInterface.dismiss();
        this.f195917e.finish();
    }
}
