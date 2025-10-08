package com.tencent.mm.plugin.webwx.ui;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public class d implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f f177808d;

    public d(f fVar) {
        this.f177808d = fVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f177808d.f177813d.B.setChecked(!r1.isChecked());
    }
}
