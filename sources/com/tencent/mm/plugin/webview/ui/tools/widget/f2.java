package com.tencent.mm.plugin.webview.ui.tools.widget;

import java.util.Comparator;

/* loaded from: classes6.dex */
public class f2 implements Comparator {
    public f2(o2 o2Var) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return ((com.tencent.xweb.z) obj).hashCode() - ((com.tencent.xweb.z) obj2).hashCode();
    }
}
