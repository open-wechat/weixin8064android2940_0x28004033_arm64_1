package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClientBase;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    public static final d f126045d;

    /* renamed from: e, reason: collision with root package name */
    public static final d f126046e;

    /* renamed from: f, reason: collision with root package name */
    public static final d f126047f;

    /* renamed from: g, reason: collision with root package name */
    public static final d f126048g;

    /* renamed from: h, reason: collision with root package name */
    public static final d f126049h;

    /* renamed from: i, reason: collision with root package name */
    public static final d f126050i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ d[] f126051m;

    static {
        d dVar = new d(TMAssistantDownloadSDKClientBase.CONNTECTSTATE_INIT, 0);
        f126045d = dVar;
        d dVar2 = new d("ENTER", 1);
        f126046e = dVar2;
        d dVar3 = new d("PRE_CONFIRM", 2);
        f126047f = dVar3;
        d dVar4 = new d("CONFIRMED", 3);
        f126048g = dVar4;
        d dVar5 = new d("EXIT", 4);
        f126049h = dVar5;
        d dVar6 = new d("DESTROY", 5);
        f126050i = dVar6;
        d[] dVarArr = {dVar, dVar2, dVar3, dVar4, dVar5, dVar6};
        f126051m = dVarArr;
        wh5.b.a(dVarArr);
    }

    public d(String str, int i16) {
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f126051m.clone();
    }
}
