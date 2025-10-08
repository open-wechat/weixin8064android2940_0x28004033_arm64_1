package com.tencent.mm.plugin.exdevice.ui;

import android.content.DialogInterface;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.w9;

/* loaded from: classes10.dex */
public class p implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q f94066d;

    public p(q qVar) {
        this.f94066d = qVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.plugin.exdevice.model.q0.c(this.f94066d.f94079e.getContext(), "https://" + w9.a(R.string.fy1) + "/steprank/step/connect-help.html");
    }
}
