package com.tencent.mm.ui.conversation;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public class r1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f195163d;

    public r1(Runnable runnable) {
        this.f195163d = runnable;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f195163d.run();
    }
}
