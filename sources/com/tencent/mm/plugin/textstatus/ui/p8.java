package com.tencent.mm.plugin.textstatus.ui;

import com.tencent.mm.api.IEmojiInfo;

/* loaded from: classes10.dex */
public final class p8 implements com.tencent.mm.pluginsdk.ui.chat.i8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f164242a;

    public p8(TextStatusEditActivity textStatusEditActivity) {
        this.f164242a = textStatusEditActivity;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.i8
    public void a(boolean z16, int i16) {
        e64.h2 h2VarE7 = this.f164242a.e7();
        if (h2VarE7 != null) {
            h2VarE7.f219140r1++;
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.i8
    public void b(IEmojiInfo iEmojiInfo) {
        s65.a1.f(new o8(iEmojiInfo, this.f164242a));
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.i8
    public void c() {
    }
}
