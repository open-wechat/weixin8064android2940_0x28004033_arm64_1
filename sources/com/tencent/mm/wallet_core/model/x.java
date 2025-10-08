package com.tencent.mm.wallet_core.model;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.h00;

/* loaded from: classes10.dex */
public class x implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f200657d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h00 f200658e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f200659f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e0 f200660g;

    public x(Context context, h00 h00Var, Object obj, e0 e0Var) {
        this.f200657d = context;
        this.f200658e = h00Var;
        this.f200659f = obj;
        this.f200660g = e0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.JumpItemUtil", "showCheckWin() right_button click!", null);
        f0.c(this.f200657d, this.f200658e.f400435h, this.f200659f, this.f200660g);
    }
}
