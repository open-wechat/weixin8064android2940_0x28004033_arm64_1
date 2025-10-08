package com.tencent.mm.ui;

import android.content.Context;
import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class v3 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Context f197719d;

    /* renamed from: e */
    public final /* synthetic */ String f197720e;

    /* renamed from: f */
    public final /* synthetic */ int f197721f;

    public v3(Context context, String str, int i16) {
        this.f197719d = context;
        this.f197720e = str;
        this.f197721f = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        z3.c(this.f197719d, this.f197720e, this.f197721f);
    }
}
