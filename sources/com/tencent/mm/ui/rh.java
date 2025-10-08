package com.tencent.mm.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class rh implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SingleChatInfoUI f196557d;

    public rh(SingleChatInfoUI singleChatInfoUI) {
        this.f196557d = singleChatInfoUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) throws Throwable {
        SingleChatInfoUI singleChatInfoUI = this.f196557d;
        if (com.tencent.mm.storage.d3.x4(singleChatInfoUI.f185487o)) {
            ((b54.x) ((s44.w0) bv4.n0.c(s44.w0.class))).sa(singleChatInfoUI.f185487o, 158);
        }
        SingleChatInfoUI.M6(singleChatInfoUI);
        p90.j jVar = (p90.j) bv4.n0.c(p90.j.class);
        String str = singleChatInfoUI.f185487o;
        ((o90.e) jVar).getClass();
        com.tencent.mm.modelsimple.h1.L(str, 16);
    }
}
