package com.tencent.mm.ui.conversation;

import android.content.DialogInterface;
import android.content.SharedPreferences;

/* loaded from: classes.dex */
public class ra implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SharedPreferences f195187d;

    /* renamed from: e */
    public final /* synthetic */ boolean f195188e;

    /* renamed from: f */
    public final /* synthetic */ int f195189f;

    /* renamed from: g */
    public final /* synthetic */ int f195190g;

    public ra(SharedPreferences sharedPreferences, boolean z16, int i16, int i17) {
        this.f195187d = sharedPreferences;
        this.f195188e = z16;
        this.f195189f = i16;
        this.f195190g = i17;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SharedPreferences sharedPreferences = this.f195187d;
        sharedPreferences.edit().putInt("show_rating_flag", 4).commit();
        boolean z16 = this.f195188e;
        int i17 = this.f195190g;
        int i18 = this.f195189f;
        if (z16) {
            sharedPreferences.edit().putBoolean("show_rating_again", false).commit();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11216, 3, Integer.valueOf(i18), Integer.valueOf(i17));
        } else {
            sharedPreferences.edit().putBoolean("show_rating_again", true).commit();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11216, 6, Integer.valueOf(i18), Integer.valueOf(i17));
        }
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        ua.f195245a = null;
    }
}
