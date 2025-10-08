package com.tencent.mm.plugin.finder.extension.reddot;

import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.g20;
import com.tencent.mm.plugin.finder.storage.gb0;
import com.tencent.mm.plugin.finder.storage.ib0;
import com.tencent.mm.plugin.finder.storage.oc0;

/* loaded from: classes6.dex */
public final class g2 {
    public g2(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        if (kotlin.jvm.internal.o.b(path, "FinderEntrance")) {
            if (oc0.f120146a.D() ? ((Boolean) g20.f(g20.f119691a, a20.f118939a, "\u64a4\u56de\u53d1\u73b0\u9875\u89c6\u9891\u53f7\u53f3\u4fa7\u5185\u5bb9\u7ea2\u70b9\u65f6\u662f\u5426\u5220\u9664\u6574\u4e2a\u7ea2\u70b9", iw1.c0.clicfg_finder_remove_ctrlinfo_when_dispose_finder_entrance, Boolean.FALSE, false, gb0.f119713d, 8, null)).booleanValue() : ((Boolean) ((o32.g) ((oh5.n) oc0.Z).getValue()).p()).booleanValue()) {
                return true;
            }
        }
        if (kotlin.jvm.internal.o.b(path, "FinderMentionEntrance")) {
            if (oc0.f120146a.D() ? ((Boolean) g20.f(g20.f119691a, a20.f118939a, "\u64a4\u56de\u53d1\u73b0\u9875\u89c6\u9891\u53f7\u5de6\u4fa7\u6570\u5b57\u7ea2\u70b9\u65f6\u662f\u5426\u5220\u9664\u6574\u4e2a\u7ea2\u70b9", iw1.c0.clicfg_finder_remove_ctrlinfo_when_dispose_finder_mention_entrance, Boolean.FALSE, false, ib0.f119819d, 8, null)).booleanValue() : ((Boolean) ((o32.g) ((oh5.n) oc0.f120147a0).getValue()).p()).booleanValue()) {
                return true;
            }
        }
        return false;
    }
}
