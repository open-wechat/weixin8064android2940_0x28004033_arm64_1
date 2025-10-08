package com.tencent.mm.pluginsdk.model.app;

import android.content.DialogInterface;
import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public class k0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f178718d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nx4.c f178719e;

    public k0(i8 i8Var, nx4.c cVar) {
        this.f178718d = i8Var;
        this.f178719e = cVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) throws Throwable {
        t0.z(this.f178718d);
        this.f178719e.H(true);
    }
}
