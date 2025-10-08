package com.tencent.mm.pluginsdk.ui.chat;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.emoji.view.EmojiStatusView;

/* loaded from: classes10.dex */
public class b9 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d */
    public final EmojiStatusView f179909d;

    /* renamed from: e */
    public eq.p f179910e;

    /* renamed from: f */
    public final /* synthetic */ c9 f179911f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9(c9 c9Var, View view) {
        super(view);
        this.f179911f = c9Var;
        EmojiStatusView emojiStatusView = (EmojiStatusView) view.findViewById(R.id.ns1);
        this.f179909d = emojiStatusView;
        emojiStatusView.setOnClickListener(new a9(this, c9Var));
    }
}
