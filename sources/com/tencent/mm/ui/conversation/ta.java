package com.tencent.mm.ui.conversation;

import android.content.DialogInterface;
import android.content.SharedPreferences;

/* loaded from: classes.dex */
public class ta implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SharedPreferences f195228d;

    /* renamed from: e */
    public final /* synthetic */ int f195229e;

    /* renamed from: f */
    public final /* synthetic */ int f195230f;

    public ta(SharedPreferences sharedPreferences, int i16, int i17) {
        this.f195228d = sharedPreferences;
        this.f195229e = i16;
        this.f195230f = i17;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f195228d.edit().putInt("show_rating_flag", 4).commit();
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        ua.f195245a = null;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11216, 1, Integer.valueOf(this.f195229e), Integer.valueOf(this.f195230f));
    }
}
