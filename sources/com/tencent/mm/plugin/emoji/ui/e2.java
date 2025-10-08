package com.tencent.mm.plugin.emoji.ui;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public final class e2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiMineListFragment f92532d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(EmojiMineListFragment emojiMineListFragment) {
        super(0);
        this.f92532d = emojiMineListFragment;
    }

    @Override // di5.a
    public Object invoke() {
        return (RecyclerView) this.f92532d.requireView().findViewById(R.id.f40795dc5);
    }
}
