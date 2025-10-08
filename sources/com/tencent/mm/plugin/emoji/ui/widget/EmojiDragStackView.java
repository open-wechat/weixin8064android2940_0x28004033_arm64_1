package com.tencent.mm.plugin.emoji.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.storage.emotion.EmojiInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import up.h;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/emoji/ui/widget/EmojiDragStackView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-emoji_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class EmojiDragStackView extends FrameLayout {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmojiDragStackView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        setClipToPadding(false);
        setClipChildren(false);
    }

    public final View a(EmojiInfo emojiInfo, int i16, int i17, Integer num) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.a6l, (ViewGroup) this, false);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i16, i17);
        layoutParams.gravity = 81;
        viewInflate.setLayoutParams(layoutParams);
        if (num != null) {
            TextView textView = (TextView) viewInflate.findViewById(R.id.f43101mn1);
            textView.setText(num.toString());
            textView.setVisibility(0);
        }
        h hVar = h.f374649a;
        View viewFindViewById = viewInflate.findViewById(R.id.h88);
        o.f(viewFindViewById, "findViewById(...)");
        hVar.d(emojiInfo, (ImageView) viewFindViewById, null);
        return viewInflate;
    }
}
