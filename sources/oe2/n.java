package oe2;

import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClientBase;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class n {

    /* renamed from: d, reason: collision with root package name */
    public static final n f319007d;

    /* renamed from: e, reason: collision with root package name */
    public static final n f319008e;

    /* renamed from: f, reason: collision with root package name */
    public static final n f319009f;

    /* renamed from: g, reason: collision with root package name */
    public static final n f319010g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ n[] f319011h;

    static {
        n nVar = new n(TMAssistantDownloadSDKClientBase.CONNTECTSTATE_INIT, 0);
        f319007d = nVar;
        n nVar2 = new n("NO_CACHE", 1);
        f319008e = nVar2;
        n nVar3 = new n("WITH_CACHED", 2);
        f319009f = nVar3;
        n nVar4 = new n("WITH_INVISIBLE_CACHE", 3);
        f319010g = nVar4;
        n[] nVarArr = {nVar, nVar2, nVar3, nVar4};
        f319011h = nVarArr;
        wh5.b.a(nVarArr);
    }

    public n(String str, int i16) {
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) f319011h.clone();
    }
}
