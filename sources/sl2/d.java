package sl2;

import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClientBase;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    public static final d f357221d;

    /* renamed from: e, reason: collision with root package name */
    public static final d f357222e;

    /* renamed from: f, reason: collision with root package name */
    public static final d f357223f;

    /* renamed from: g, reason: collision with root package name */
    public static final d f357224g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ d[] f357225h;

    static {
        d dVar = new d(TMAssistantDownloadSDKClientBase.CONNTECTSTATE_INIT, 0);
        f357221d = dVar;
        d dVar2 = new d("LOADING", 1);
        f357222e = dVar2;
        d dVar3 = new d("LOADED", 2);
        f357223f = dVar3;
        d dVar4 = new d("FAILURE", 3);
        f357224g = dVar4;
        d[] dVarArr = {dVar, dVar2, dVar3, dVar4};
        f357225h = dVarArr;
        wh5.b.a(dVarArr);
    }

    public d(String str, int i16) {
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f357225h.clone();
    }
}
