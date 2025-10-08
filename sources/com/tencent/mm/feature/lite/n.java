package com.tencent.mm.feature.lite;

import android.content.Context;
import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class n implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i40.f0 f63293d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f63294e;

    public n(i iVar, i40.f0 f0Var, Context context) {
        this.f63293d = f0Var;
        this.f63294e = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        ((rd5.t0) rd5.t0.f344539d).B(new m(this));
    }
}
