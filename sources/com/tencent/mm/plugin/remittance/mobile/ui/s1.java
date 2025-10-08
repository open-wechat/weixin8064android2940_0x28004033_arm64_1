package com.tencent.mm.plugin.remittance.mobile.ui;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes10.dex */
public class s1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ t1 f147409d;

    public s1(t1 t1Var) {
        this.f147409d = t1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        x3.i(new r1(this), 500L);
    }
}
