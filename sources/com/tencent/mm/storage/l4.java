package com.tencent.mm.storage;

import com.tencent.mm.autogen.mmdata.rpt.CustomEmotionRecognitionSwitchStruct;
import com.tencent.mm.repairer.config.emoji.RepairerConfigEmojiShowCustomEmojiPrivacyNotice;
import wq4.pw2;

@cv4.b
/* loaded from: classes10.dex */
public final class l4 extends bv4.w implements com.tencent.mm.feature.emoji.api.c6 {

    /* renamed from: d */
    public static final l4 f183600d = new l4();

    public final boolean aa() {
        if (!com.tencent.mm.sdk.platformtools.a3.q()) {
            return false;
        }
        if (!((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_android_emoticon_privacy_setting, false) || ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
            return false;
        }
        ((kz.a) ((lz.h) bv4.n0.c(lz.h.class))).aa();
        Object objL = rg0.j1.u().d().l(274436, null);
        if (objL == null) {
            return false;
        }
        String str = (String) objL;
        return !com.tencent.mm.sdk.platformtools.x8.K0(str) && str.toUpperCase().equals("CN");
    }

    public boolean da() {
        return aa() && (nt0.w1.j() & 17592186044416L) != 0;
    }

    public final boolean fa() {
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_emoticon_enable_bubble_recommend, false)) {
            if (!((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_android_emoticon_privacy_setting, false)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiPrivacy", "match shouldShowPrivacyPolicy", null);
                return true;
            }
            if (ya()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiPrivacy", "match shouldShowPrivacyPolicy", null);
                return true;
            }
        }
        if (aa()) {
            return (nt0.w1.j() & 2097152) != 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiPrivacy", "match isEmojiRecommendAllowed", null);
        return false;
    }

    public final void ga(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiPrivacy", "setEmojiRecommendFromPersonalizedEnabled: enabled=" + z16, null);
        long j16 = nt0.w1.j();
        nt0.w1.Q(z16 ? j16 | 17592186044416L : j16 & (-17592186044417L));
        pw2 pw2Var = new pw2();
        pw2Var.f407714d = 102;
        pw2Var.f407715e = z16 ? 1 : 2;
        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(23, pw2Var));
        d4.f183316j.g();
    }

    public final void ma(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiPrivacy", "setEmojiRecommendFromUnsavedEnabled: enabled=" + z16, null);
        long j16 = nt0.w1.j();
        nt0.w1.Q(z16 ? j16 | 2097152 : j16 & (-2097153));
        pw2 pw2Var = new pw2();
        pw2Var.f407714d = 86;
        pw2Var.f407715e = z16 ? 1 : 2;
        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(23, pw2Var));
    }

    public final void sa(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiPrivacy", "setUserAcceptation: agreed=" + z16, null);
        pw2 pw2Var = new pw2();
        pw2Var.f407714d = 85;
        pw2Var.f407715e = z16 ? 1 : 2;
        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(23, pw2Var));
        long j16 = nt0.w1.j();
        nt0.w1.Q(z16 ? j16 | 17592188141568L : j16 & (-17592188141569L));
        CustomEmotionRecognitionSwitchStruct customEmotionRecognitionSwitchStruct = new CustomEmotionRecognitionSwitchStruct();
        customEmotionRecognitionSwitchStruct.f53035d = 3;
        customEmotionRecognitionSwitchStruct.f53036e = z16 ? 2L : 3L;
        customEmotionRecognitionSwitchStruct.k();
    }

    public final boolean ya() {
        if (v55.c1.f378898a.g(new RepairerConfigEmojiShowCustomEmojiPrivacyNotice()) == 1) {
            return true;
        }
        return aa() && (nt0.w1.j() & 1048576) == 0;
    }
}
