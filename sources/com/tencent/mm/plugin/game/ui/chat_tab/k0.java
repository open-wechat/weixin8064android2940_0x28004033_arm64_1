package com.tencent.mm.plugin.game.ui.chat_tab;

import com.tencent.mm.plugin.game.ui.chat_tab.GameTabData2;
import java.util.LinkedHashMap;

/* loaded from: classes6.dex */
public class k0 extends LinkedHashMap {
    public k0(GameTabData2 gameTabData2) {
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public GameTabData2.TabItem put(String str, GameTabData2.TabItem tabItem) {
        tabItem.A = size() + 1;
        return (GameTabData2.TabItem) super.put(str, tabItem);
    }
}
