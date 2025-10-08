package com.tencent.mm.plugin.emoji.ui;

import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* loaded from: classes4.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ EmojiDesignerPackInfoUI f92707d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(EmojiDesignerPackInfoUI emojiDesignerPackInfoUI) {
        super(2);
        this.f92707d = emojiDesignerPackInfoUI;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        List list = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        EmojiDesignerPackInfoUI emojiDesignerPackInfoUI = this.f92707d;
        String str = emojiDesignerPackInfoUI.f92363e;
        StringBuilder sb6 = new StringBuilder("onCreateView: ");
        sb6.append(list != null ? Integer.valueOf(list.size()) : null);
        sb6.append(", ");
        sb6.append(zBooleanValue);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        ((RecyclerView) ((oh5.n) emojiDesignerPackInfoUI.f92364f).getValue()).post(new t0(zBooleanValue, emojiDesignerPackInfoUI, list));
        return oh5.f0.f319900a;
    }
}
