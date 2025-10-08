package ku1;

import android.content.Intent;
import com.tencent.mm.plugin.emoji.ui.v3.EmojiStoreV3HomeUI;
import mh4.l2;
import sb0.e3;

/* loaded from: classes.dex */
public final class f0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiStoreV3HomeUI f294074d;

    public f0(EmojiStoreV3HomeUI emojiStoreV3HomeUI) {
        this.f294074d = emojiStoreV3HomeUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
        Intent intentA = l2.a();
        EmojiStoreV3HomeUI emojiStoreV3HomeUI = this.f294074d;
        ((e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).aa(intentA, emojiStoreV3HomeUI.f92927h == 17 ? 50 : 24, false, 384);
        intentA.putExtra("ftsneedkeyboard", true);
        intentA.putExtra("key_load_js_without_delay", true);
        intentA.putExtra("ftsInitToSearch", true);
        oq4.l.y(emojiStoreV3HomeUI.getContext(), intentA);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13054, Integer.valueOf(emojiStoreV3HomeUI.f92928i == 0 ? 0 : 1), 0, "");
    }
}
