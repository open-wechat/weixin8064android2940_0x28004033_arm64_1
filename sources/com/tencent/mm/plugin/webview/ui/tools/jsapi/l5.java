package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import java.util.Iterator;

/* loaded from: classes.dex */
public abstract /* synthetic */ class l5 {
    public static /* synthetic */ String a(CharSequence charSequence, Iterable iterable) {
        if (charSequence == null) {
            throw new NullPointerException("delimiter");
        }
        StringBuilder sb6 = new StringBuilder();
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            while (true) {
                sb6.append((CharSequence) it.next());
                if (!it.hasNext()) {
                    break;
                }
                sb6.append(charSequence);
            }
        }
        return sb6.toString();
    }
}
