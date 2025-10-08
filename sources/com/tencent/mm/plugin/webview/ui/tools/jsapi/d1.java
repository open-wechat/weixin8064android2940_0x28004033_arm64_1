package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.util.Base64;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes.dex */
public class d1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f174928d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f174929e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f174930f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f174931g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ y0 f174932h;

    public d1(y0 y0Var, String str, gj4.y2 y2Var, String str2, String str3) {
        this.f174932h = y0Var;
        this.f174928d = str;
        this.f174929e = y2Var;
        this.f174930f = str2;
        this.f174931g = str3;
    }

    @Override // java.lang.Runnable
    public void run() throws NoSuchAlgorithmException {
        gj4.y2 y2Var = this.f174929e;
        y0 y0Var = this.f174932h;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doAddToEmoticon use base64DataString", null);
        String str = this.f174928d;
        int iIndexOf = str.indexOf(";base64,");
        try {
            byte[] bArrDecode = Base64.decode(iIndexOf != -1 ? str.substring(iIndexOf + 8, str.length()) : "", 0);
            if (com.tencent.mm.sdk.platformtools.x8.M0(bArrDecode)) {
                y0Var.j5(y2Var, "addToEmoticon:fail", null);
                return;
            }
            String strG = rj.k.g(bArrDecode);
            com.tencent.mm.feature.emoji.api.x5 x5Var = (com.tencent.mm.feature.emoji.api.x5) bv4.n0.c(com.tencent.mm.feature.emoji.api.x5.class);
            ((com.tencent.mm.feature.emoji.z1) ((com.tencent.mm.feature.emoji.api.j6) bv4.n0.c(com.tencent.mm.feature.emoji.api.j6.class))).getClass();
            String strG2 = ru1.m.g();
            ((com.tencent.mm.feature.emoji.o0) x5Var).getClass();
            String strP = EmojiLogic.p(strG2, "", strG);
            if (!com.tencent.mm.vfs.w6.k(strP) || !com.tencent.mm.vfs.w6.q(strP).equalsIgnoreCase(strG)) {
                com.tencent.mm.vfs.w6.T(strP, bArrDecode, 0, bArrDecode.length);
            }
            y0.J3(y0Var, strG, this.f174930f, this.f174931g);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doAddToEmoticon error:" + e16.getMessage(), null);
            y0Var.j5(y2Var, "addToEmoticon:fail_" + e16.getMessage(), null);
        }
    }
}
