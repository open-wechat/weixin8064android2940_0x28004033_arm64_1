package com.tencent.mm.plugin.emoji.ui;

import android.util.Size;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorClipView;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorPreviewLayout;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class s1 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiEditorActivity f92692d;

    public s1(EmojiEditorActivity emojiEditorActivity) {
        this.f92692d = emojiEditorActivity;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        Size size = (Size) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiEditorActivity", "size changed: " + size, null);
        EmojiEditorActivity emojiEditorActivity = this.f92692d;
        EmojiEditorClipView emojiEditorClipView = emojiEditorActivity.f92387t;
        if (emojiEditorClipView == null) {
            kotlin.jvm.internal.o.o("clipView");
            throw null;
        }
        int width = size.getWidth();
        int height = size.getHeight();
        emojiEditorClipView.f92076f = width;
        emojiEditorClipView.f92077g = height;
        emojiEditorClipView.invalidate();
        EmojiEditorPreviewLayout emojiEditorPreviewLayoutO6 = emojiEditorActivity.O6();
        int width2 = size.getWidth();
        int height2 = size.getHeight();
        emojiEditorPreviewLayoutO6.f92101d = width2;
        emojiEditorPreviewLayoutO6.f92102e = height2;
        emojiEditorPreviewLayoutO6.requestLayout();
        return oh5.f0.f319900a;
    }
}
