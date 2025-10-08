package com.tencent.mm.pluginsdk.ui.chat;

import com.tencent.mm.api.IEmojiInfo;
import vj.x9;

/* loaded from: classes7.dex */
public class j8 extends x9 implements i8 {
    @Override // com.tencent.mm.pluginsdk.ui.chat.i8
    public void a(boolean z16, int i16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.i8
    public void b(IEmojiInfo iEmojiInfo) {
        this.f383329a.a(iEmojiInfo);
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.i8
    public void c() {
        this.f383329a.onHide();
    }
}
