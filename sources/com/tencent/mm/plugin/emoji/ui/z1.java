package com.tencent.mm.plugin.emoji.ui;

import android.content.Context;
import android.graphics.Rect;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorEditableText;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorTextDecorationsContainer;

/* loaded from: classes10.dex */
public final class z1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ EmojiEditorActivity f93039d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(EmojiEditorActivity emojiEditorActivity) {
        super(1);
        this.f93039d = emojiEditorActivity;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ut1.t tVar = (ut1.t) obj;
        EmojiEditorActivity emojiEditorActivity = this.f93039d;
        EmojiEditorTextDecorationsContainer emojiEditorTextDecorationsContainer = emojiEditorActivity.f92384q;
        if (emojiEditorTextDecorationsContainer == null) {
            kotlin.jvm.internal.o.o("textDecorationsContainer");
            throw null;
        }
        emojiEditorTextDecorationsContainer.setEnabled(true);
        if (tVar != null) {
            Rect rect = tVar.f375623f;
            if (rect.isEmpty()) {
                rect.set(emojiEditorActivity.O6().getInvisibleBounds());
            }
            EmojiEditorTextDecorationsContainer emojiEditorTextDecorationsContainer2 = emojiEditorActivity.f92384q;
            if (emojiEditorTextDecorationsContainer2 == null) {
                kotlin.jvm.internal.o.o("textDecorationsContainer");
                throw null;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiEditorTextDecorationsContainer", "attach, decoration: " + tVar, null);
            Context context = emojiEditorTextDecorationsContainer2.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            EmojiEditorEditableText emojiEditorEditableText = new EmojiEditorEditableText(context, null);
            emojiEditorEditableText.setCursorVisible(false);
            emojiEditorEditableText.setText(tVar.f375618a);
            tVar.f375619b.a(emojiEditorEditableText, tVar.f375620c);
            emojiEditorEditableText.setTag(tVar);
            emojiEditorEditableText.setOnTouchListener(new ut1.q(emojiEditorTextDecorationsContainer2));
            emojiEditorEditableText.setRotation(tVar.f375625h);
            emojiEditorEditableText.setScaleX(tVar.f375624g);
            emojiEditorEditableText.setScaleY(tVar.f375624g);
            emojiEditorEditableText.setTextSize(0, emojiEditorEditableText.getTextSize());
            emojiEditorEditableText.setOnClickListener(new ut1.s(emojiEditorTextDecorationsContainer2, tVar, emojiEditorEditableText));
            Rect rect2 = (Rect) emojiEditorTextDecorationsContainer2.getGetRenderingBounds().invoke();
            boolean z16 = tVar.f375626i;
            Rect rect3 = tVar.f375621d;
            if (!z16) {
                rect3.offsetTo((rect2.left + (rect2.width() / 2)) - (rect3.width() / 2), rect2.bottom - rect3.height());
                tVar.f375626i = true;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiEditorTextDecorationsContainer", "show text at (" + rect3 + "), bounds=" + rect3 + " viewBounds: " + rect, null);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(rect3.width(), rect3.height());
            layoutParams.leftMargin = rect3.left;
            layoutParams.topMargin = rect3.top;
            emojiEditorTextDecorationsContainer2.addView(emojiEditorEditableText, layoutParams);
        }
        ViewGroup viewGroup = emojiEditorActivity.f92383p;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("textInputLayout");
            throw null;
        }
        emojiEditorActivity.hideVKB(viewGroup);
        emojiEditorActivity.W6(rt1.a.f349410f);
        return oh5.f0.f319900a;
    }
}
