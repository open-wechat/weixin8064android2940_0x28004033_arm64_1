package com.tencent.mm.wallet_core.model;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.h00;

/* loaded from: classes10.dex */
public class y implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f200664d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h00 f200665e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f200666f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e0 f200667g;

    public y(Context context, h00 h00Var, Object obj, e0 e0Var) {
        this.f200664d = context;
        this.f200665e = h00Var;
        this.f200666f = obj;
        this.f200667g = e0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.JumpItemUtil", "showCheckWin() left_button click!", null);
        f0.c(this.f200664d, this.f200665e.f400434g, this.f200666f, this.f200667g);
    }
}
