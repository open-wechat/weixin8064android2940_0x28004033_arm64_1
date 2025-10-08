package com.tencent.mm.ui.conversation;

import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;

/* loaded from: classes.dex */
public class pa implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f195090d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f195091e;

    public pa(SharedPreferences sharedPreferences, Context context) {
        this.f195090d = sharedPreferences;
        this.f195091e = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f195090d.edit().putInt("show_rating_flag", 2).commit();
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        ua.f195245a = null;
        ua.a(this.f195091e);
    }
}
