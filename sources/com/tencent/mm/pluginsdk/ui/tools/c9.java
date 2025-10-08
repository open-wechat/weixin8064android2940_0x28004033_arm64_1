package com.tencent.mm.pluginsdk.ui.tools;

/* loaded from: classes.dex */
public abstract class c9 {
    public static String a(String str) {
        int iIndexOf;
        return (!com.tencent.mm.sdk.platformtools.x8.K0(str) && (iIndexOf = str.indexOf("#")) >= 0) ? str.substring(0, iIndexOf) : str;
    }
}
