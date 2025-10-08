package com.tencent.mm.wallet_core.model;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.mc5;

/* loaded from: classes10.dex */
public class v implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Context f200642d;

    /* renamed from: e */
    public final /* synthetic */ mc5 f200643e;

    /* renamed from: f */
    public final /* synthetic */ Object f200644f;

    /* renamed from: g */
    public final /* synthetic */ e0 f200645g;

    public v(Context context, mc5 mc5Var, Object obj, e0 e0Var) {
        this.f200642d = context;
        this.f200643e = mc5Var;
        this.f200644f = obj;
        this.f200645g = e0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.JumpItemUtil", "showRemindWin() ok click!", null);
        f0.c(this.f200642d, this.f200643e.f404844e, this.f200644f, this.f200645g);
    }
}
