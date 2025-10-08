package com.tencent.mm.ui.tools;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public class m9 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShowImageUI f197264d;

    public m9(ShowImageUI showImageUI) {
        this.f197264d = showImageUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f197264d.finish();
    }
}
