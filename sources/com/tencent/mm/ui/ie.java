package com.tencent.mm.ui;

import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.g20;
import com.tencent.mm.plugin.finder.storage.h90;
import com.tencent.mm.plugin.finder.storage.oc0;

/* loaded from: classes9.dex */
public class ie implements pp2.d9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ yd f195749a;

    public ie(yd ydVar) {
        this.f195749a = ydVar;
    }

    public void b(String str, boolean z16) {
        yd ydVar = this.f195749a;
        if (ydVar.f199280g != null) {
            ((com.tencent.mm.plugin.finder.extension.reddot.f) ydVar.f199279f).getClass();
            if (!((oc0.f120146a.D() ? ((Number) g20.f(g20.f119691a, a20.f118939a, "\u53d1\u73b0\u9875\u5e95\u90e8\u5b57\u7b26\u7ea2\u70b9\uff1a\u89c6\u9891\u53f7\u7a7a\u5b57\u7b26\u53ea\u80fd\u8986\u76d6\u89c6\u9891\u53f7\u8bbe\u7f6e\u8fc7\u7684\u5b57\u7b26", iw1.c0.clicfg_finder_only_reset_discovery_reddot_for_finder, 1, false, h90.f119760d, 8, null)).intValue() : ((Number) ((o32.g) ((oh5.n) oc0.f120166q).getValue()).p()).intValue()) == 1)) {
                ((LauncherUIBottomTabView) ydVar.f199280g).h(true, str);
            } else if (!com.tencent.mm.sdk.platformtools.x8.K0(str) || z16) {
                ((LauncherUIBottomTabView) ydVar.f199280g).h(true, str);
            }
        }
    }
}
