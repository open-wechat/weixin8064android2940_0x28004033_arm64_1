package com.tencent.mm.plugin.emoji.ui.v2;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class f0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EmojiStoreV2TabView f92847d;

    public f0(EmojiStoreV2TabView emojiStoreV2TabView) {
        this.f92847d = emojiStoreV2TabView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2TabView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int iIntValue = ((Integer) view.getTag()).intValue();
        h0 h0Var = this.f92847d.f92814o;
        if (h0Var != null) {
            m0 m0Var = (m0) h0Var;
            EmojiStoreV2UI emojiStoreV2UI = m0Var.f92863f;
            if (iIntValue != emojiStoreV2UI.f92823i) {
                m0Var.f92861d.setCurrentItem(iIntValue, false);
            }
            emojiStoreV2UI.f92823i = iIntValue;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2TabView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
