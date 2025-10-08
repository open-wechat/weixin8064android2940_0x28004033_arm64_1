package com.tencent.mm.wallet_core.model;

import android.content.DialogInterface;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes10.dex */
public class w0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMActivity f200653d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f200654e;

    public w0(y0 y0Var, MMActivity mMActivity) {
        this.f200654e = y0Var;
        this.f200653d = mMActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        if (this.f200654e.O()) {
            this.f200653d.finish();
        }
    }
}
