package com.tencent.mm.wallet_core.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class j implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditHintView f200835d;

    public j(EditHintView editHintView) {
        this.f200835d = editHintView;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f200835d.D.dismiss();
    }
}
