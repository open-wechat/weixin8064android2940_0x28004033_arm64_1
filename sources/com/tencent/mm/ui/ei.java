package com.tencent.mm.ui;

import android.content.Context;
import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class ei implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Context f195444d;

    /* renamed from: e */
    public final /* synthetic */ SingleChatInfoUI f195445e;

    public ei(SingleChatInfoUI singleChatInfoUI, Context context) {
        this.f195445e = singleChatInfoUI;
        this.f195444d = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SingleChatInfoUI singleChatInfoUI = this.f195445e;
        sx0.f.a(singleChatInfoUI.f185487o, 9, 0);
        String str = singleChatInfoUI.f185487o;
        singleChatInfoUI.getClass();
        ((ox0.t1) ((mx0.y) bv4.n0.c(mx0.y.class))).da(str, new gi(singleChatInfoUI, this.f195444d));
    }
}
