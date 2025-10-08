package com.tencent.mm.sdk.platformtools;

import com.tencent.kinda.framework.widget.tools.ResourcesUtils;

/* loaded from: classes6.dex */
public abstract class g1 {
    public static boolean a(String str) {
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        String lowerCase = str.toLowerCase();
        return lowerCase.endsWith(".bmp") || lowerCase.endsWith(".png") || lowerCase.endsWith(ResourcesUtils.JPG) || lowerCase.endsWith(".jpeg") || lowerCase.endsWith(".gif");
    }
}
