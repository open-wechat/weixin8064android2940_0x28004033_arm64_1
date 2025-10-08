package com.tencent.mm.pluginsdk.ui.chat;

/* loaded from: classes7.dex */
public class m implements f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppPanel f180092a;

    public m(AppPanel appPanel) {
        this.f180092a = appPanel;
    }

    public int a(int i16) {
        AppPanel appPanel = this.f180092a;
        int i17 = appPanel.f179655u;
        if (i16 >= i17) {
            return (i16 < i17 || i16 >= appPanel.f179656v) ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        }
        int length = appPanel.f179644g.length;
        int i18 = 0;
        for (int i19 = 0; i19 < length; i19++) {
            if (appPanel.f179644g[i19]) {
                if (i18 == i16) {
                    return i19;
                }
                i18++;
            }
        }
        return Integer.MAX_VALUE;
    }
}
