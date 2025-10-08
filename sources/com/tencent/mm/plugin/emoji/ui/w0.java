package com.tencent.mm.plugin.emoji.ui;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ EmojiDesignerPackInfoUI f93005d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(EmojiDesignerPackInfoUI emojiDesignerPackInfoUI) {
        super(0);
        this.f93005d = emojiDesignerPackInfoUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (RecyclerView) this.f93005d.findViewById(R.id.hy0);
    }
}
