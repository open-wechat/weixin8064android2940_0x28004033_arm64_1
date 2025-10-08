package com.tencent.mm.plugin.textstatus.ui;

import com.tencent.mm.R;
import com.tencent.mm.emoji.view.EmojiStatusView;

/* loaded from: classes10.dex */
public final class u7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f164379d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u7(TextStatusEditActivity textStatusEditActivity) {
        super(0);
        this.f164379d = textStatusEditActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (EmojiStatusView) this.f164379d.findViewById(R.id.det);
    }
}
