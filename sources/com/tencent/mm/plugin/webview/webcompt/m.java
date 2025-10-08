package com.tencent.mm.plugin.webview.webcompt;

import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.t6;

/* loaded from: classes6.dex */
public final class m implements t6 {

    /* renamed from: a, reason: collision with root package name */
    public static final m f177671a = new m();

    @Override // com.tencent.mm.vfs.t6
    public final boolean accept(r6 filter) {
        kotlin.jvm.internal.o.g(filter, "filter");
        if (!filter.x()) {
            return false;
        }
        String name = filter.getName();
        kotlin.jvm.internal.o.f(name, "getName(...)");
        if (!wk5.i0.l(name, ".js", false)) {
            String name2 = filter.getName();
            kotlin.jvm.internal.o.f(name2, "getName(...)");
            if (!wk5.i0.l(name2, ".json", false)) {
                return false;
            }
        }
        return true;
    }
}
