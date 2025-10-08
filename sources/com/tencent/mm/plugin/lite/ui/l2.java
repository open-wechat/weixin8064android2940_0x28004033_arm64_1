package com.tencent.mm.plugin.lite.ui;

import android.content.DialogInterface;

/* loaded from: classes12.dex */
public class l2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m2 f135779d;

    public l2(m2 m2Var) {
        this.f135779d = m2Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f135779d.f135789d.finish();
    }
}
