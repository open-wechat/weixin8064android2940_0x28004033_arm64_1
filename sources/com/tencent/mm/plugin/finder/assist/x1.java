package com.tencent.mm.plugin.finder.assist;

/* loaded from: classes.dex */
public final class x1 {
    public x1(kotlin.jvm.internal.i iVar) {
    }

    public final String a() {
        String str = com.tencent.mm.vfs.q7.b("finder") + '/';
        com.tencent.mm.sdk.platformtools.m2.j("CoverResultHelper", "FINDER_DATA_ROOT=" + str, null);
        String str2 = str + "image/";
        com.tencent.mm.sdk.platformtools.m2.j("CoverResultHelper", "FINDER_IMG_DIR=" + str2, null);
        return str2 + "cover_edit_for_output";
    }
}
