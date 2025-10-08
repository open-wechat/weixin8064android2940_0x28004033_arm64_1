package com.tencent.mm.ui.chatting.gallery;

import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClientBase;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class r {

    /* renamed from: d, reason: collision with root package name */
    public static final r f189288d;

    /* renamed from: e, reason: collision with root package name */
    public static final r f189289e;

    /* renamed from: f, reason: collision with root package name */
    public static final r f189290f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ r[] f189291g;

    static {
        r rVar = new r(TMAssistantDownloadSDKClientBase.CONNTECTSTATE_INIT, 0);
        f189288d = rVar;
        r rVar2 = new r("LOADING", 1);
        f189289e = rVar2;
        r rVar3 = new r("PROGRESS", 2);
        f189290f = rVar3;
        r[] rVarArr = {rVar, rVar2, rVar3};
        f189291g = rVarArr;
        wh5.b.a(rVarArr);
    }

    public r(String str, int i16) {
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) f189291g.clone();
    }
}
