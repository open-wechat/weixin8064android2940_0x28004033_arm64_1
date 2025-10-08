package oe2;

import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClientBase;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class p {

    /* renamed from: d, reason: collision with root package name */
    public static final p f319047d;

    /* renamed from: e, reason: collision with root package name */
    public static final p f319048e;

    /* renamed from: f, reason: collision with root package name */
    public static final p f319049f;

    /* renamed from: g, reason: collision with root package name */
    public static final p f319050g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ p[] f319051h;

    static {
        p pVar = new p(TMAssistantDownloadSDKClientBase.CONNTECTSTATE_INIT, 0);
        f319047d = pVar;
        p pVar2 = new p("LOADING", 1);
        f319048e = pVar2;
        p pVar3 = new p("LOADED", 2);
        f319049f = pVar3;
        p pVar4 = new p("FAILURE", 3);
        f319050g = pVar4;
        p[] pVarArr = {pVar, pVar2, pVar3, pVar4};
        f319051h = pVarArr;
        wh5.b.a(pVarArr);
    }

    public p(String str, int i16) {
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) f319051h.clone();
    }
}
