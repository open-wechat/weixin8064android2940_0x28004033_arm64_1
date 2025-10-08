package com.tencent.mm.plugin.emoji.ui.v2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.emoji.ui.v2.EmojiStoreV2TabView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class g0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ EmojiStoreV2TabView.AnonymousClass2 f92849d;

    public g0(EmojiStoreV2TabView.AnonymousClass2 anonymousClass2) {
        this.f92849d = anonymousClass2;
    }

    @Override // java.lang.Runnable
    public void run() {
        EmojiStoreV2TabView.AnonymousClass2 anonymousClass2 = this.f92849d;
        try {
            if (EmojiStoreV2TabView.this.f92812m != null) {
                if (!x8.K0(com.tencent.mm.plugin.emoji.model.o.a().f92197e)) {
                    EmojiStoreV2TabView.this.f92812m.setText(com.tencent.mm.plugin.emoji.model.o.a().f92197e);
                } else if (com.tencent.mm.plugin.emoji.model.o.a().f92196d) {
                    EmojiStoreV2TabView.this.f92812m.setText(R.string.byx);
                } else {
                    EmojiStoreV2TabView.this.f92812m.setText(R.string.byw);
                }
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.emoji.EmojiStoreV2TabView", e16, "event update error", new Object[0]);
        }
    }
}
