package com.tencent.mm.plugin.emoji.ui.v2;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.contact.LabelContainerView;
import java.util.HashMap;
import tw4.t6;

/* loaded from: classes10.dex */
public class c0 implements t6 {

    /* renamed from: d */
    public final /* synthetic */ EmojiStoreV2SingleProductUI f92842d;

    public c0(EmojiStoreV2SingleProductUI emojiStoreV2SingleProductUI) {
        this.f92842d = emojiStoreV2SingleProductUI;
    }

    @Override // tw4.t6
    public void a(String str) {
    }

    @Override // tw4.t6
    public void c() {
    }

    @Override // tw4.t6
    public void d(String str) {
    }

    @Override // tw4.t6
    public void f(String str) {
        EmojiStoreV2SingleProductUI emojiStoreV2SingleProductUI = this.f92842d;
        if (x8.K0(emojiStoreV2SingleProductUI.I) || x8.K0(str) || !str.equals(emojiStoreV2SingleProductUI.I)) {
            return;
        }
        emojiStoreV2SingleProductUI.K.s(emojiStoreV2SingleProductUI.I, true);
    }

    @Override // tw4.t6
    public void g(String str) {
    }

    @Override // tw4.t6
    public void h(String str) {
        int i16 = EmojiStoreV2SingleProductUI.V;
        EmojiStoreV2SingleProductUI emojiStoreV2SingleProductUI = this.f92842d;
        emojiStoreV2SingleProductUI.setMMTitle(R.string.bz4);
        emojiStoreV2SingleProductUI.showOptionMenu(1001, emojiStoreV2SingleProductUI.C);
        HashMap map = emojiStoreV2SingleProductUI.L;
        if (map == null || !map.containsKey(str)) {
            emojiStoreV2SingleProductUI.F = null;
            emojiStoreV2SingleProductUI.G = -1;
            emojiStoreV2SingleProductUI.I = emojiStoreV2SingleProductUI.getString(R.string.bzs);
            emojiStoreV2SingleProductUI.f92781s = 1;
            emojiStoreV2SingleProductUI.f92772g = 0;
            emojiStoreV2SingleProductUI.L6(emojiStoreV2SingleProductUI.F);
            emojiStoreV2SingleProductUI.P6("");
        } else {
            emojiStoreV2SingleProductUI.G = -1;
            emojiStoreV2SingleProductUI.I = str;
            emojiStoreV2SingleProductUI.f92781s = 4;
            emojiStoreV2SingleProductUI.f92772g = ((Integer) emojiStoreV2SingleProductUI.L.get(str)).intValue();
            emojiStoreV2SingleProductUI.L6(null);
            emojiStoreV2SingleProductUI.P6(str);
        }
        LabelContainerView labelContainerView = emojiStoreV2SingleProductUI.f92769J;
        if (labelContainerView != null) {
            labelContainerView.setVisibility(8);
        }
    }

    @Override // tw4.t6
    public void j(boolean z16, int i16) {
    }
}
