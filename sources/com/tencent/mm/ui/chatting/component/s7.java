package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.storage.emotion.EmojiInfo;

/* loaded from: classes7.dex */
public class s7 implements lq.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f188071a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ nx4.c f188072b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ EmojiInfo f188073c;

    public s7(com.tencent.mm.ui.widget.dialog.r3 r3Var, nx4.c cVar, EmojiInfo emojiInfo) {
        this.f188071a = r3Var;
        this.f188072b = cVar;
        this.f188073c = emojiInfo;
    }

    @Override // lq.o
    public void a(boolean z16) {
        this.f188071a.dismiss();
        if (z16) {
            nx4.c cVar = this.f188072b;
            su1.i.c(cVar.g(), 6, this.f188073c.getMd5(), cVar.v());
        }
    }
}
