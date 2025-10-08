package com.tencent.mm.plugin.lite.ui;

import android.content.DialogInterface;

/* loaded from: classes12.dex */
public class r1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ s1 f135813d;

    public r1(s1 s1Var) {
        this.f135813d = s1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f135813d.f135817d.finish();
    }
}
