package com.tencent.mm.plugin.finder.ui.fav;

import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClientBase;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ d[] f121477d;

    static {
        d[] dVarArr = {new d(TMAssistantDownloadSDKClientBase.CONNTECTSTATE_INIT, 0), new d("LOADING", 1), new d("LOADED", 2), new d("FAILURE", 3)};
        f121477d = dVarArr;
        wh5.b.a(dVarArr);
    }

    public d(String str, int i16) {
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f121477d.clone();
    }
}
