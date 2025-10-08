package com.tencent.mm.wallet_core.model;

import android.content.DialogInterface;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes10.dex */
public class v0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMActivity f200646d;

    public v0(y0 y0Var, MMActivity mMActivity) {
        this.f200646d = mMActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f200646d.finish();
    }
}
