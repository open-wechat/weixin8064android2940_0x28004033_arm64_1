package com.tencent.mm.plugin.magicbrush;

import com.tencent.mm.plugin.magicbrush.api.IMBNetworkService$Key;

/* loaded from: classes8.dex */
public abstract /* synthetic */ class p5 {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f139366a;

    static {
        int[] iArr = new int[IMBNetworkService$Key.values().length];
        try {
            iArr[IMBNetworkService$Key.Download.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[IMBNetworkService$Key.CDNDownload.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f139366a = iArr;
    }
}
