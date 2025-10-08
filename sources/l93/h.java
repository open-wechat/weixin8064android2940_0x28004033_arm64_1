package l93;

import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClientBase;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class h {

    /* renamed from: d, reason: collision with root package name */
    public static final h f296855d;

    /* renamed from: e, reason: collision with root package name */
    public static final h f296856e;

    /* renamed from: f, reason: collision with root package name */
    public static final h f296857f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ h[] f296858g;

    static {
        h hVar = new h(TMAssistantDownloadSDKClientBase.CONNTECTSTATE_INIT, 0);
        f296855d = hVar;
        h hVar2 = new h("VIRTUAL", 1);
        f296856e = hVar2;
        h hVar3 = new h("REAL", 2);
        f296857f = hVar3;
        h[] hVarArr = {hVar, hVar2, hVar3};
        f296858g = hVarArr;
        wh5.b.a(hVarArr);
    }

    public h(String str, int i16) {
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) f296858g.clone();
    }
}
