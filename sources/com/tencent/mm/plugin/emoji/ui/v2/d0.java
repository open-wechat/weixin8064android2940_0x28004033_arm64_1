package com.tencent.mm.plugin.emoji.ui.v2;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.ui.contact.LabelContainerView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class d0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ EmojiStoreV2SingleProductUI f92844d;

    public d0(EmojiStoreV2SingleProductUI emojiStoreV2SingleProductUI) {
        this.f92844d = emojiStoreV2SingleProductUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        EmojiStoreV2SingleProductUI emojiStoreV2SingleProductUI = this.f92844d;
        LabelContainerView labelContainerView = emojiStoreV2SingleProductUI.f92769J;
        if (labelContainerView != null) {
            labelContainerView.setVisibility(0);
            ArrayList arrayList = new ArrayList();
            arrayList.add(emojiStoreV2SingleProductUI.I);
            emojiStoreV2SingleProductUI.K.r(arrayList, emojiStoreV2SingleProductUI.M);
            emojiStoreV2SingleProductUI.setMMTitle(R.string.bzm);
            emojiStoreV2SingleProductUI.showOptionMenu(1001, false);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(12788, "1");
        }
        return false;
    }
}
