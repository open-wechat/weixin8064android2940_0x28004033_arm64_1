package com.tencent.mm.plugin.appbrand.appcache;

import java.util.Locale;

/* loaded from: classes8.dex */
public class f6 extends Exception {
    public f6(String str) {
        super(String.format(Locale.US, "%s not found", str));
    }
}
