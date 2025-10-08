package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.R;
import com.tencent.mm.autogen.events.AppEmojiMsgProgressEvent;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* loaded from: classes7.dex */
public class o7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AppEmojiMsgProgressEvent f187888d;

    public o7(EmojiComponent$1 emojiComponent$1, AppEmojiMsgProgressEvent appEmojiMsgProgressEvent) {
        this.f187888d = appEmojiMsgProgressEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        dl.a0 a0Var = this.f187888d.f51333g;
        String str = a0Var.f212265a;
        int i16 = a0Var.f212266b;
        int i17 = a0Var.f212267c;
        HashMap map = (HashMap) com.tencent.mm.ui.chatting.viewitems.k6.f191622i;
        if (!map.containsKey(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("AppMsgEmojiItemHolder", "no contain attchid:%s", null);
            return;
        }
        com.tencent.mm.ui.chatting.viewitems.k6 k6Var = (com.tencent.mm.ui.chatting.viewitems.k6) ((WeakReference) map.get(str)).get();
        if (k6Var != null) {
            if (i17 == 0) {
                k6Var.f191624c.setVisibility(0);
                k6Var.f191626e.setVisibility(8);
                k6Var.f191625d.setVisibility(8);
                k6Var.f191624c.setProgress(0);
                return;
            }
            if (i17 == 1) {
                k6Var.f191624c.setVisibility(8);
                k6Var.f191626e.setVisibility(8);
                k6Var.f191625d.setVisibility(8);
            } else {
                if (i17 != 2) {
                    return;
                }
                k6Var.f191624c.setVisibility(8);
                k6Var.f191626e.setVisibility(8);
                k6Var.f191625d.setVisibility(0);
                k6Var.f191624c.setProgress(i16);
                k6Var.f191625d.setImageResource(R.drawable.emoji_download_failed_btn);
                com.tencent.mm.ui.chatting.viewitems.a0 a0Var2 = k6Var.chattingItem;
                if (a0Var2 instanceof com.tencent.mm.ui.chatting.viewitems.l6) {
                    ((com.tencent.mm.ui.chatting.viewitems.l6) a0Var2).f191701t = true;
                }
            }
        }
    }
}
