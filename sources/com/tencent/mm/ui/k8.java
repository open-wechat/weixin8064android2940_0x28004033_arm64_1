package com.tencent.mm.ui;

import android.app.Activity;
import android.content.DialogInterface;

/* loaded from: classes.dex */
public class k8 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f195864d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f195865e;

    public k8(o8 o8Var, int i16, Activity activity) {
        this.f195864d = i16;
        this.f195865e = activity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = this.f195864d;
        if (i17 == 32) {
            ql3.f.INSTANCE.idkeyStat(462L, 3L, 1L, true);
        } else if (i17 == 96) {
            ql3.f.INSTANCE.idkeyStat(462L, 4L, 1L, true);
        } else {
            ql3.f.INSTANCE.idkeyStat(462L, 5L, 1L, true);
        }
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        Activity activity = this.f195865e;
        pp4.u.g(activity);
        dialogInterface.dismiss();
        activity.finish();
    }
}
