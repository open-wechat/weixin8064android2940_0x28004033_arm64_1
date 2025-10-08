package com.tencent.mm.ui;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.SharedPreferences;

/* loaded from: classes9.dex */
public class kb implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f195868d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f195869e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ DialogInterface.OnClickListener f195870f;

    public kb(SharedPreferences sharedPreferences, Activity activity, DialogInterface.OnClickListener onClickListener) {
        this.f195868d = sharedPreferences;
        this.f195869e = activity;
        this.f195870f = onClickListener;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SharedPreferences.Editor editorEdit = this.f195868d.edit();
        editorEdit.putBoolean("gprs_alert", false);
        editorEdit.commit();
        com.tencent.mm.sdk.platformtools.a0.f181954i = false;
        dialogInterface.dismiss();
        nb.b(this.f195869e);
        DialogInterface.OnClickListener onClickListener = this.f195870f;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, i16);
        }
    }
}
