package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.mm.ipcinvoker.type.IPCString;

/* loaded from: classes6.dex */
public abstract class a9 {
    public static final void a(String str, String str2) {
        if (str == null || str.length() == 0) {
            return;
        }
        if (str2 == null || str2.length() == 0) {
            return;
        }
        com.tencent.mm.ipcinvoker.f.a(str, new IPCString(str2), z8.f85138d, null);
    }
}
