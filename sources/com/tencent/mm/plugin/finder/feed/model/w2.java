package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClientBase;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class w2 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ w2[] f102547d;

    static {
        w2[] w2VarArr = {new w2(TMAssistantDownloadSDKClientBase.CONNTECTSTATE_INIT, 0), new w2("LOADING", 1), new w2("LOADED", 2), new w2("FAILURE", 3)};
        f102547d = w2VarArr;
        wh5.b.a(w2VarArr);
    }

    public w2(String str, int i16) {
    }

    public static w2 valueOf(String str) {
        return (w2) Enum.valueOf(w2.class, str);
    }

    public static w2[] values() {
        return (w2[]) f102547d.clone();
    }
}
