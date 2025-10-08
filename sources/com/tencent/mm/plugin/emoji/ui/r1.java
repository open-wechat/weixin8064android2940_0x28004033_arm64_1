package com.tencent.mm.plugin.emoji.ui;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorEditableText;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorTextDecorationsContainer;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class r1 implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiEditorActivity f92687d;

    public r1(EmojiEditorActivity emojiEditorActivity) {
        this.f92687d = emojiEditorActivity;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        EmojiEditorTextDecorationsContainer emojiEditorTextDecorationsContainer = this.f92687d.f92384q;
        if (emojiEditorTextDecorationsContainer == null) {
            kotlin.jvm.internal.o.o("textDecorationsContainer");
            throw null;
        }
        Rect rect = new Rect(i16, i17, i18, i19);
        ji5.k kVarL = ji5.p.l(0, emojiEditorTextDecorationsContainer.getChildCount());
        ArrayList arrayList = new ArrayList(ph5.d0.q(kVarL, 10));
        Iterator it = kVarL.iterator();
        while (((ji5.j) it).hasNext()) {
            arrayList.add(emojiEditorTextDecorationsContainer.getChildAt(((ph5.x0) it).b()));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            Object next = it5.next();
            if (next instanceof EmojiEditorEditableText) {
                arrayList2.add(next);
            }
        }
        Iterator it6 = arrayList2.iterator();
        while (it6.hasNext()) {
            EmojiEditorEditableText emojiEditorEditableText = (EmojiEditorEditableText) it6.next();
            Object tag = emojiEditorEditableText.getTag();
            kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorTextInputViewController.TextDecoration");
            ut1.t tVar = (ut1.t) tag;
            float fWidth = rect.width() / tVar.f375623f.width();
            float f16 = tVar.f375624g * fWidth;
            emojiEditorEditableText.setScaleX(f16);
            emojiEditorEditableText.setScaleY(f16);
            Rect rect2 = tVar.f375621d;
            int iCenterX = rect2.centerX();
            Rect rect3 = tVar.f375623f;
            int i36 = iCenterX - rect3.left;
            int iCenterY = rect2.centerY() - rect3.top;
            float f17 = rect.left + (i36 * fWidth);
            float f18 = rect.top + (iCenterY * fWidth);
            ViewGroup.LayoutParams layoutParams = emojiEditorEditableText.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.leftMargin = (int) (f17 - (rect2.width() / 2));
            layoutParams2.topMargin = (int) (f18 - (rect2.height() / 2));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiEditorTextDecorationsContainer", "decoration updated, position: (" + layoutParams2.leftMargin + ", " + layoutParams2.topMargin + "), scale: " + f16 + ", viewBounds: " + rect, null);
            emojiEditorEditableText.requestLayout();
        }
        emojiEditorTextDecorationsContainer.requestLayout();
    }
}
