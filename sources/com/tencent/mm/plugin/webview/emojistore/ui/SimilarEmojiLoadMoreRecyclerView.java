package com.tencent.mm.plugin.webview.emojistore.ui;

import android.content.Context;
import android.util.AttributeSet;
import bj4.c;
import com.tencent.mm.emoji.panel.EmojiPanelRecyclerView;
import com.tencent.mm.feature.emoji.api.y6;
import com.tencent.mm.feature.emoji.api.z6;
import fq.b;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public class SimilarEmojiLoadMoreRecyclerView extends EmojiPanelRecyclerView implements z6 {

    /* renamed from: n2, reason: collision with root package name */
    public y6 f172012n2;

    /* renamed from: o2, reason: collision with root package name */
    public boolean f172013o2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimilarEmojiLoadMoreRecyclerView(Context context) {
        super(context, null);
        o.g(context, "context");
        setEnableLongPress(false);
        f(new b(this));
        f(new c(this));
    }

    @Override // com.tencent.mm.feature.emoji.api.z6
    public void setOnLoadingStateChangedListener(y6 y6Var) {
        this.f172012n2 = y6Var;
    }

    public SimilarEmojiLoadMoreRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setEnableLongPress(false);
        f(new b(this));
        f(new c(this));
    }

    public SimilarEmojiLoadMoreRecyclerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        setEnableLongPress(false);
        f(new b(this));
        f(new c(this));
    }
}
