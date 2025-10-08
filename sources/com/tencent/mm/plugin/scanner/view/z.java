package com.tencent.mm.plugin.scanner.view;

import android.content.DialogInterface;
import org.json.JSONException;

/* loaded from: classes13.dex */
public final class z implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f150644d;

    public z(t0 t0Var) {
        this.f150644d = t0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) throws JSONException {
        int i17 = t0.f150615l1;
        t0 t0Var = this.f150644d;
        t0Var.x(8);
        t0.l(t0Var);
    }
}
