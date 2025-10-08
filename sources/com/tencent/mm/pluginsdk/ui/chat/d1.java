package com.tencent.mm.pluginsdk.ui.chat;

import android.content.Context;
import android.net.Uri;

/* loaded from: classes7.dex */
public class d1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f179965d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Uri f179966e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f179967f;

    public d1(ChatFooter chatFooter, Context context, Uri uri) {
        this.f179967f = chatFooter;
        this.f179965d = context;
        this.f179966e = uri;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        String strC = wp4.e.c(this.f179965d.getContentResolver(), this.f179966e, 1);
        ChatFooter chatFooter = this.f179967f;
        j4 j4Var = chatFooter.D2;
        if (com.tencent.mm.sdk.platformtools.x8.K0(j4Var != null ? j4Var.c() : chatFooter.f179676d)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatFooter", "doSendImage : talker is null", null);
            return;
        }
        if (strC == null || strC.equals("") || !com.tencent.mm.vfs.w6.k(strC)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatFooter", " doSendImage : filePath is null or empty", null);
            return;
        }
        d30.o0 o0Var = new d30.o0();
        o0Var.f207679a = 6;
        String strS = nt0.w1.s();
        k30.g gVar = new k30.g(strC, 0, strS == null ? "" : strS, chatFooter.D2.c(), o0Var);
        gVar.f285961i = "chatfoot_send_img";
        gVar.f285959g = 0;
        ((o30.r) ((qr.x0) bv4.n0.c(qr.x0.class))).Ta(gVar);
    }
}
