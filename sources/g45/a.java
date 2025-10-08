package g45;

import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClientBase;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f236069d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f236070e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f236071f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ a[] f236072g;

    static {
        a aVar = new a("UNKNOWN", 0);
        f236069d = aVar;
        a aVar2 = new a(TMAssistantDownloadSDKClientBase.CONNTECTSTATE_INIT, 1);
        f236070e = aVar2;
        a aVar3 = new a(TMAssistantDownloadSDKClientBase.CONNTECTSTATE_FINISH, 2);
        f236071f = aVar3;
        a[] aVarArr = {aVar, aVar2, aVar3};
        f236072g = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f236072g.clone();
    }
}
