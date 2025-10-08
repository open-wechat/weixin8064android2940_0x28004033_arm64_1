package com.tencent.mm.wallet_core.model;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.lc5;

/* loaded from: classes10.dex */
public class a0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f200492d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ lc5 f200493e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f200494f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e0 f200495g;

    public a0(Context context, lc5 lc5Var, Object obj, e0 e0Var) {
        this.f200492d = context;
        this.f200493e = lc5Var;
        this.f200494f = obj;
        this.f200495g = e0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.JumpItemUtil", "showRemindWin3() left_button click!", null);
        f0.c(this.f200492d, this.f200493e.f403964e, this.f200494f, this.f200495g);
    }
}
