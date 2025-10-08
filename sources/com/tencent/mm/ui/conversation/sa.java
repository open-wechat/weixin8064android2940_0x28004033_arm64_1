package com.tencent.mm.ui.conversation;

import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import tq4.rf;

/* loaded from: classes.dex */
public class sa implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SharedPreferences f195204d;

    /* renamed from: e */
    public final /* synthetic */ Context f195205e;

    /* renamed from: f */
    public final /* synthetic */ int f195206f;

    /* renamed from: g */
    public final /* synthetic */ int f195207g;

    public sa(SharedPreferences sharedPreferences, Context context, int i16, int i17) {
        this.f195204d = sharedPreferences;
        this.f195205e = context;
        this.f195206f = i16;
        this.f195207g = i17;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f195204d.edit().putInt("show_rating_flag", 4).commit();
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        qo4.x.n(this.f195205e, "weixin://dl/feedback", null, 0, null, rf.a(), new byte[0], null);
        ua.f195245a = null;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11216, 2, Integer.valueOf(this.f195206f), Integer.valueOf(this.f195207g));
    }
}
