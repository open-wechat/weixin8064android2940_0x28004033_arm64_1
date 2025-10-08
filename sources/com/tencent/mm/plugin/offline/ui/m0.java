package com.tencent.mm.plugin.offline.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class m0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f143866d;

    public m0(a1 a1Var) {
        this.f143866d = a1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        this.f143866d.f143781a.finish();
    }
}
