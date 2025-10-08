package com.tencent.mm.plugin.emoji.ui.v2;

import android.widget.AbsListView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class l implements AbsListView.OnScrollListener {

    /* renamed from: d */
    public final /* synthetic */ EmojiStoreV2RankUI f92859d;

    public l(EmojiStoreV2RankUI emojiStoreV2RankUI) {
        this.f92859d = emojiStoreV2RankUI;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i16, int i17, int i18) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i18));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2RankUI$1", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2RankUI$1", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2RankUI$1", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        if (i16 == 0) {
            EmojiStoreV2RankUI.k7(this.f92859d);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2RankUI$1", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }
}
