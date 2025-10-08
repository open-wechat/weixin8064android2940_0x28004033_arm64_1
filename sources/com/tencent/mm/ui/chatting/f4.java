package com.tencent.mm.ui.chatting;

import android.content.DialogInterface;

/* loaded from: classes4.dex */
public class f4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f188520d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f188521e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d4 f188522f;

    public f4(d4 d4Var, boolean z16, int i16) {
        this.f188522f = d4Var;
        this.f188520d = z16;
        this.f188521e = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        boolean z16 = this.f188520d;
        d4 d4Var = this.f188522f;
        int i17 = this.f188521e;
        if (z16) {
            d4.K(12, i17, d4Var.f188448l);
        } else {
            d4.K(9, i17, d4Var.f188448l);
        }
    }
}
