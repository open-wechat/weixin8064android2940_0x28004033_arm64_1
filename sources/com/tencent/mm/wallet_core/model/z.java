package com.tencent.mm.wallet_core.model;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.lc5;

/* loaded from: classes10.dex */
public class z implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f200679d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ lc5 f200680e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f200681f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e0 f200682g;

    public z(Context context, lc5 lc5Var, Object obj, e0 e0Var) {
        this.f200679d = context;
        this.f200680e = lc5Var;
        this.f200681f = obj;
        this.f200682g = e0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.JumpItemUtil", "showRemindWin3() right_button click!", null);
        f0.c(this.f200679d, this.f200680e.f403965f, this.f200681f, this.f200682g);
    }
}
