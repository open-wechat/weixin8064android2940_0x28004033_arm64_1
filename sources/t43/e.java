package t43;

import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClientBase;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final e f361419d;

    /* renamed from: e, reason: collision with root package name */
    public static final e f361420e;

    /* renamed from: f, reason: collision with root package name */
    public static final e f361421f;

    /* renamed from: g, reason: collision with root package name */
    public static final e f361422g;

    /* renamed from: h, reason: collision with root package name */
    public static final e f361423h;

    /* renamed from: i, reason: collision with root package name */
    public static final e f361424i;

    /* renamed from: m, reason: collision with root package name */
    public static final e f361425m;

    /* renamed from: n, reason: collision with root package name */
    public static final e f361426n;

    /* renamed from: o, reason: collision with root package name */
    public static final e f361427o;

    /* renamed from: p, reason: collision with root package name */
    public static final e f361428p;

    /* renamed from: q, reason: collision with root package name */
    public static final e f361429q;

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ e[] f361430r;

    static {
        e eVar = new e(TMAssistantDownloadSDKClientBase.CONNTECTSTATE_INIT, 0);
        f361419d = eVar;
        e eVar2 = new e("ALREADY_DOWNLOADED", 1);
        f361420e = eVar2;
        e eVar3 = new e("WAIT_FOR_DOWNLOAD", 2);
        f361421f = eVar3;
        e eVar4 = new e("DOWNLOAD_ING", 3);
        f361422g = eVar4;
        e eVar5 = new e("DOWNLOAD_SUCCESS", 4);
        f361423h = eVar5;
        e eVar6 = new e("DOWNLOAD_FAILED", 5);
        f361424i = eVar6;
        e eVar7 = new e("DOWNLOAD_CANCEL", 6);
        f361425m = eVar7;
        e eVar8 = new e("TRANSLATED", 7);
        f361426n = eVar8;
        e eVar9 = new e("INVALID", 8);
        f361427o = eVar9;
        e eVar10 = new e("SEC_INVALID", 9);
        f361428p = eVar10;
        e eVar11 = new e("UNKNOWN", 10);
        f361429q = eVar11;
        e[] eVarArr = {eVar, eVar2, eVar3, eVar4, eVar5, eVar6, eVar7, eVar8, eVar9, eVar10, eVar11};
        f361430r = eVarArr;
        wh5.b.a(eVarArr);
    }

    public e(String str, int i16) {
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f361430r.clone();
    }
}
