package com.tencent.mm.plugin.subapp.jdbiz;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class j implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ JDRemindDialog f162227d;

    public j(JDRemindDialog jDRemindDialog) {
        this.f162227d = jDRemindDialog;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f162227d.finish();
    }
}
