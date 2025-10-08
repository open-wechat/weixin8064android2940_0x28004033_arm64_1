package com.tencent.mm.ui.conversation;

import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;

/* loaded from: classes.dex */
public class oa implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f195065d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f195066e;

    public oa(SharedPreferences sharedPreferences, Context context) {
        this.f195065d = sharedPreferences;
        this.f195066e = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f195065d.edit().putInt("show_rating_flag", 1).commit();
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        ua.f195245a = null;
        ua.b(this.f195066e, true);
    }
}
