package com.tencent.mm.plugin.emoji.ui;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorClipView;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorEditableText;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorTextDecorationsContainer;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class f1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EmojiEditorActivity f92555d;

    public f1(EmojiEditorActivity emojiEditorActivity) {
        this.f92555d = emojiEditorActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/EmojiEditorActivity$setupButtons$$inlined$onClicked$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EmojiEditorActivity emojiEditorActivity = this.f92555d;
        emojiEditorActivity.O6().setFitBounds(null);
        emojiEditorActivity.W6(rt1.a.f349410f);
        EmojiEditorClipView emojiEditorClipView = emojiEditorActivity.f92387t;
        if (emojiEditorClipView == null) {
            kotlin.jvm.internal.o.o("clipView");
            throw null;
        }
        Rect rectA = emojiEditorClipView.a();
        emojiEditorActivity.O6().setVideoClipBounds(rectA);
        EmojiEditorTextDecorationsContainer emojiEditorTextDecorationsContainer = emojiEditorActivity.f92384q;
        if (emojiEditorTextDecorationsContainer == null) {
            kotlin.jvm.internal.o.o("textDecorationsContainer");
            throw null;
        }
        Rect viewBounds = emojiEditorActivity.O6().getInvisibleBounds();
        kotlin.jvm.internal.o.g(viewBounds, "viewBounds");
        ji5.k kVarL = ji5.p.l(0, emojiEditorTextDecorationsContainer.getChildCount());
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(kVarL, 10));
        Iterator it = kVarL.iterator();
        while (((ji5.j) it).hasNext()) {
            arrayList2.add(emojiEditorTextDecorationsContainer.getChildAt(((ph5.x0) it).b()));
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            Object next = it5.next();
            if (next instanceof EmojiEditorEditableText) {
                arrayList3.add(next);
            }
        }
        Iterator it6 = arrayList3.iterator();
        while (it6.hasNext()) {
            EmojiEditorEditableText emojiEditorEditableText = (EmojiEditorEditableText) it6.next();
            Object tag = emojiEditorEditableText.getTag();
            kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorTextInputViewController.TextDecoration");
            ut1.t tVar = (ut1.t) tag;
            ViewGroup.LayoutParams layoutParams = emojiEditorEditableText.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            tVar.f375621d.offsetTo(layoutParams2.leftMargin, layoutParams2.topMargin);
            tVar.f375624g = emojiEditorEditableText.getScaleX();
            tVar.f375623f.set(viewBounds);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiEditorActivity", "video clip bounds: " + rectA, null);
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/EmojiEditorActivity$setupButtons$$inlined$onClicked$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
