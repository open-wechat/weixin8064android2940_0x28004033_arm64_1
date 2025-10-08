package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.util.Base64;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes.dex */
public class g1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f175010d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175011e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f175012f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y0 f175013g;

    public g1(y0 y0Var, String str, gj4.y2 y2Var, String str2) {
        this.f175013g = y0Var;
        this.f175010d = str;
        this.f175011e = y2Var;
        this.f175012f = str2;
    }

    @Override // java.lang.Runnable
    public void run() throws NoSuchAlgorithmException {
        gj4.y2 y2Var = this.f175011e;
        y0 y0Var = this.f175013g;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doShareEmoticon use base64DataString", null);
        String str = this.f175010d;
        int iIndexOf = str.indexOf(";base64,");
        try {
            byte[] bArrDecode = Base64.decode(iIndexOf != -1 ? str.substring(iIndexOf + 8, str.length()) : "", 0);
            if (com.tencent.mm.sdk.platformtools.x8.M0(bArrDecode)) {
                y0Var.j5(y2Var, "shareEmoticon:fail", null);
                return;
            }
            String strG = rj.k.g(bArrDecode);
            if (com.tencent.mm.sdk.platformtools.x8.K0(strG)) {
                y0Var.j5(y2Var, "shareEmoticon:fail empty buffer", null);
                return;
            }
            com.tencent.mm.feature.emoji.api.x5 x5Var = (com.tencent.mm.feature.emoji.api.x5) bv4.n0.c(com.tencent.mm.feature.emoji.api.x5.class);
            ((com.tencent.mm.feature.emoji.z1) ((com.tencent.mm.feature.emoji.api.j6) bv4.n0.c(com.tencent.mm.feature.emoji.api.j6.class))).getClass();
            String strG2 = ru1.m.g();
            ((com.tencent.mm.feature.emoji.o0) x5Var).getClass();
            String strP = EmojiLogic.p(strG2, "", strG);
            if (!com.tencent.mm.vfs.w6.k(strP) || !com.tencent.mm.vfs.w6.q(strP).equalsIgnoreCase(strG)) {
                com.tencent.mm.vfs.w6.T(strP, bArrDecode, 0, bArrDecode.length);
            }
            y0Var.getClass();
            com.tencent.mm.sdk.platformtools.x3.h(new k1(y0Var, strG, this.f175012f));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doShareEmoticon error:" + e16.getMessage(), null);
            y0Var.j5(y2Var, "shareEmoticon:fail_" + e16.getMessage(), null);
        }
    }
}
