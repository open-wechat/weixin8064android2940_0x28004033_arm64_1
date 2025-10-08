package f41;

import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClientBase;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class e0 {

    /* renamed from: d, reason: collision with root package name */
    public static final e0 f225813d;

    /* renamed from: e, reason: collision with root package name */
    public static final e0 f225814e;

    /* renamed from: f, reason: collision with root package name */
    public static final e0 f225815f;

    /* renamed from: g, reason: collision with root package name */
    public static final e0 f225816g;

    /* renamed from: h, reason: collision with root package name */
    public static final e0 f225817h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ e0[] f225818i;

    static {
        e0 e0Var = new e0(TMAssistantDownloadSDKClientBase.CONNTECTSTATE_INIT, 0);
        f225813d = e0Var;
        e0 e0Var2 = new e0("CREATED", 1);
        f225814e = e0Var2;
        e0 e0Var3 = new e0("CONNECTED", 2);
        f225815f = e0Var3;
        e0 e0Var4 = new e0("DESTROYED", 3);
        f225816g = e0Var4;
        e0 e0Var5 = new e0("TROUBLESOME", 4);
        f225817h = e0Var5;
        e0[] e0VarArr = {e0Var, e0Var2, e0Var3, e0Var4, e0Var5};
        f225818i = e0VarArr;
        wh5.b.a(e0VarArr);
    }

    public e0(String str, int i16) {
    }

    public static e0 valueOf(String str) {
        return (e0) Enum.valueOf(e0.class, str);
    }

    public static e0[] values() {
        return (e0[]) f225818i.clone();
    }
}
