package com.tencent.luggage.sdk.processes;

import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClientBase;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class t {

    /* renamed from: d, reason: collision with root package name */
    public static final t f29208d;

    /* renamed from: e, reason: collision with root package name */
    public static final t f29209e;

    /* renamed from: f, reason: collision with root package name */
    public static final t f29210f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ t[] f29211g;

    static {
        t tVar = new t(TMAssistantDownloadSDKClientBase.CONNTECTSTATE_INIT, 0);
        f29208d = tVar;
        t tVar2 = new t("PRE_RENDERED", 1);
        f29209e = tVar2;
        t tVar3 = new t("RUNNING", 2);
        f29210f = tVar3;
        t[] tVarArr = {tVar, tVar2, tVar3};
        f29211g = tVarArr;
        wh5.b.a(tVarArr);
    }

    public t(String str, int i16) {
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) f29211g.clone();
    }
}
