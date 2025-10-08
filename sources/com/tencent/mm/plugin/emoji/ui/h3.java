package com.tencent.mm.plugin.emoji.ui;

import android.content.res.Resources;
import android.os.Message;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class h3 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a */
    public final /* synthetic */ EmojiStoreVpHeader f92606a;

    public h3(EmojiStoreVpHeader emojiStoreVpHeader, f3 f3Var) {
        this.f92606a = emojiStoreVpHeader;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) throws Resources.NotFoundException {
        h3 h3Var;
        if (this.f92606a.f92455p || message.what == 0) {
            LinkedList linkedList = this.f92606a.f92449g;
            if (linkedList == null || linkedList.size() <= 1) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.emoji.EmojiStoreVpHeader", "list is null", null);
                return;
            }
            EmojiStoreVpHeader emojiStoreVpHeader = this.f92606a;
            if (emojiStoreVpHeader.f92451i == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.emoji.EmojiStoreVpHeader", "adapter is null", null);
                return;
            }
            int currentItem = emojiStoreVpHeader.f92447e.getCurrentItem() + 1;
            if (currentItem >= this.f92606a.f92451i.getCount()) {
                currentItem = (this.f92606a.f92449g.size() * 60) / 2;
            }
            this.f92606a.f92447e.setCurrentItem(currentItem);
            if (!this.f92606a.f92455p || (h3Var = this.f92606a.f92454o) == null) {
                return;
            }
            sendMessageDelayed(h3Var.obtainMessage(0), 5000L);
        }
    }
}
