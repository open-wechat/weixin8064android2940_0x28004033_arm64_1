package com.tencent.mm.plugin.emoji.ui.v2;

import android.content.res.Resources;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class d implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiStoreV2BaseFragment f92843d;

    public d(EmojiStoreV2BaseFragment emojiStoreV2BaseFragment) {
        this.f92843d = emojiStoreV2BaseFragment;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2BaseFragment$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EmojiStoreV2BaseFragment emojiStoreV2BaseFragment = this.f92843d;
        if (!emojiStoreV2BaseFragment.isScreenEnable()) {
            ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2BaseFragment$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = emojiStoreV2BaseFragment.P;
        if (onMenuItemClickListener != null) {
            emojiStoreV2BaseFragment.getContext().getResources().getColor(R.color.FG_0);
            ((c) onMenuItemClickListener).f92841d.thisActivity().finish();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/v2/EmojiStoreV2BaseFragment$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
