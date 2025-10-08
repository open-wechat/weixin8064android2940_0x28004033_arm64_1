package com.tencent.mm.plugin.emoji.ui;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.GridLayoutManager;
import com.tencent.mm.plugin.emoji.ui.widget.EmojiDragStackView;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class z implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiCustomUI f93036d;

    public z(EmojiCustomUI emojiCustomUI) {
        this.f93036d = emojiCustomUI;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        EmojiCustomUI emojiCustomUI = this.f93036d;
        emojiCustomUI.f92321g.C();
        emojiCustomUI.N6(true);
        emojiCustomUI.f92336y.setVisibility(0);
        EmojiDragStackView emojiDragStackView = emojiCustomUI.f92336y;
        GridLayoutManager layoutManager = emojiCustomUI.f92322h;
        ArrayList emojis = emojiCustomUI.f92331t;
        qu1.x dragGesture = emojiCustomUI.U;
        emojiDragStackView.getClass();
        kotlin.jvm.internal.o.g(layoutManager, "layoutManager");
        kotlin.jvm.internal.o.g(emojis, "emojis");
        kotlin.jvm.internal.o.g(dragGesture, "dragGesture");
        emojiDragStackView.setVisibility(0);
        emojiDragStackView.removeAllViews();
        View viewFindViewByPosition = layoutManager.findViewByPosition(layoutManager.w());
        if (viewFindViewByPosition == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        ViewGroup.LayoutParams layoutParams = emojiDragStackView.getLayoutParams();
        layoutParams.width = viewFindViewByPosition.getWidth();
        layoutParams.height = viewFindViewByPosition.getHeight();
        if (emojis.size() >= 3) {
            View viewA = emojiDragStackView.a((EmojiInfo) emojis.get(emojis.size() - 3), viewFindViewByPosition.getWidth(), viewFindViewByPosition.getHeight(), null);
            viewA.setTranslationX(s65.x.a(emojiDragStackView.getContext(), -6.0f));
            viewA.setTranslationY(s65.x.a(emojiDragStackView.getContext(), -4.0f));
            viewA.setRotation(3.0f);
            viewA.setElevation(s65.x.a(emojiDragStackView.getContext(), 4.0f));
            emojiDragStackView.addView(viewA);
        }
        if (emojis.size() >= 2) {
            View viewA2 = emojiDragStackView.a((EmojiInfo) emojis.get(emojis.size() - 2), viewFindViewByPosition.getWidth(), viewFindViewByPosition.getHeight(), null);
            viewA2.setTranslationX(s65.x.a(emojiDragStackView.getContext(), -4.0f));
            viewA2.setTranslationY(s65.x.a(emojiDragStackView.getContext(), -4.0f));
            viewA2.setRotation(-3.0f);
            viewA2.setElevation(s65.x.a(emojiDragStackView.getContext(), 8.0f));
            emojiDragStackView.addView(viewA2);
        }
        View viewA3 = emojiDragStackView.a((EmojiInfo) emojis.get(emojis.size() - 1), viewFindViewByPosition.getWidth(), viewFindViewByPosition.getHeight(), Integer.valueOf(emojis.size()));
        viewA3.setElevation(s65.x.a(emojiDragStackView.getContext(), 16.0f));
        emojiDragStackView.addView(viewA3);
        ViewGroup.LayoutParams layoutParams2 = emojiDragStackView.getLayoutParams();
        layoutParams2.width = viewFindViewByPosition.getWidth() + s65.x.a(emojiDragStackView.getContext(), 14.0f);
        layoutParams2.height = viewFindViewByPosition.getHeight() + s65.x.a(emojiDragStackView.getContext(), 12.0f);
        emojiDragStackView.setLayoutParams(layoutParams2);
        dragGesture.f340235p.set(0, 0, viewFindViewByPosition.getWidth(), viewFindViewByPosition.getHeight());
        emojiCustomUI.f92320f.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        emojiCustomUI.f92320f.post(new Runnable() { // from class: com.tencent.mm.plugin.emoji.ui.z$$a
            @Override // java.lang.Runnable
            public final void run() {
                qu1.e eVar = this.f93037d.f93036d.f92335x;
                eVar.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiFreeSortingItemDec", "switchToDragMode: ", null);
                eVar.f340196i = true;
                eVar.f340191d.C0();
            }
        });
        emojiCustomUI.f92321g.notifyItemRangeChanged(emojiCustomUI.f92322h.w(), emojiCustomUI.f92322h.getChildCount());
    }
}
