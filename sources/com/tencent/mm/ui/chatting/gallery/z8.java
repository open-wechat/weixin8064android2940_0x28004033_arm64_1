package com.tencent.mm.ui.chatting.gallery;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public final class z8 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final z8 f189566d = new z8();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        if (dialogInterface != null) {
            dialogInterface.cancel();
        }
    }
}
