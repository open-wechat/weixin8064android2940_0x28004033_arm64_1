package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import com.tencent.mm.plugin.emoji.model.EmojiLogic;

/* loaded from: classes.dex */
public class e1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.vfs.r6 f174957d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f174958e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f174959f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y0 f174960g;

    public e1(y0 y0Var, com.tencent.mm.vfs.r6 r6Var, String str, String str2) {
        this.f174960g = y0Var;
        this.f174957d = r6Var;
        this.f174958e = str;
        this.f174959f = str2;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        com.tencent.mm.vfs.r6 r6Var = this.f174957d;
        String strQ = com.tencent.mm.vfs.w6.q(r6Var.t());
        com.tencent.mm.feature.emoji.api.x5 x5Var = (com.tencent.mm.feature.emoji.api.x5) bv4.n0.c(com.tencent.mm.feature.emoji.api.x5.class);
        ((com.tencent.mm.feature.emoji.z1) ((com.tencent.mm.feature.emoji.api.j6) bv4.n0.c(com.tencent.mm.feature.emoji.api.j6.class))).getClass();
        String strG = ru1.m.g();
        ((com.tencent.mm.feature.emoji.o0) x5Var).getClass();
        String strP = EmojiLogic.p(strG, "", strQ);
        if (!com.tencent.mm.vfs.w6.k(strP)) {
            com.tencent.mm.vfs.w6.c(r6Var.o(), strP);
        }
        y0.J3(this.f174960g, strQ, this.f174958e, this.f174959f);
    }
}
