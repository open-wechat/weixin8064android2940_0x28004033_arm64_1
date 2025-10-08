package com.tencent.mm.storage;

/* loaded from: classes7.dex */
public final class f3 {
    public f3(kotlin.jvm.internal.i iVar) {
    }

    public final String a(String username) {
        kotlin.jvm.internal.o.g(username, "username");
        if (!wk5.n0.y(username, "@", false)) {
            return wk5.i0.w(username, "gh_", false) ? "biz" : "normal";
        }
        String str = (String) ph5.n0.Y(wk5.n0.b0(username, new String[]{"@"}, false, 0, 6, null), 1);
        return str != null ? str : "other.at";
    }
}
