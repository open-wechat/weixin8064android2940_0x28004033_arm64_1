package com.tencent.mm.ui.chatting.component;

import android.widget.FrameLayout;
import com.tencent.mm.magicbrush.plugin.emoji.ui.MEHolderView;

/* loaded from: classes8.dex */
public final class a8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j8 f186976d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a8(j8 j8Var) {
        super(0);
        this.f186976d = j8Var;
    }

    @Override // di5.a
    public Object invoke() {
        j8 j8Var = this.f186976d;
        nx4.c mChattingContext = j8Var.f186947d;
        kotlin.jvm.internal.o.f(mChattingContext, "mChattingContext");
        MEHolderView mEHolderView = (MEHolderView) ((oh5.n) j8Var.f187588u).getValue();
        kotlin.jvm.internal.o.f(mEHolderView, "access$getMagicEmojiHolder(...)");
        FrameLayout frameLayout = (FrameLayout) ((oh5.n) j8Var.f187589v).getValue();
        kotlin.jvm.internal.o.f(frameLayout, "access$getMagicEmojiBeneathCoverViewHolder(...)");
        return new q15.h(mChattingContext, mEHolderView, frameLayout, new z7(j8Var));
    }
}
