package com.tencent.mm.plugin.emoji.ui.v2;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import mh4.l2;
import sb0.a2;
import sb0.e3;
import tb0.u0;
import tb0.v0;

/* loaded from: classes.dex */
public class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiStoreV2UI f92858d;

    public k0(EmojiStoreV2UI emojiStoreV2UI) {
        this.f92858d = emojiStoreV2UI;
    }

    @Override // java.lang.Runnable
    public void run() {
        v0 v0Var = (v0) bv4.n0.c(v0.class);
        EmojiStoreV2UI emojiStoreV2UI = this.f92858d;
        boolean zAa = ((a2) v0Var).aa(emojiStoreV2UI.f92827p, 384);
        ((e3) ((u0) bv4.n0.c(u0.class))).getClass();
        Intent intentA = l2.a();
        ((e3) ((u0) bv4.n0.c(u0.class))).aa(intentA, emojiStoreV2UI.f92827p, false, 384);
        intentA.putExtra("ftsneedkeyboard", !zAa);
        m2.j("MicroMsg.emoji.EmojiStoreV2UI", "reportEntranceScene = %s", Integer.valueOf(emojiStoreV2UI.f92827p));
        intentA.putExtra("key_load_js_without_delay", true);
        intentA.putExtra("ftsInitToSearch", true);
        intentA.putExtra("ftsNeedShowCamera", false);
        oq4.l.y(emojiStoreV2UI.getContext(), intentA);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13054, Integer.valueOf(emojiStoreV2UI.f92823i == 0 ? 0 : 1), 0, "");
    }
}
