package y20;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class k {

    /* renamed from: d, reason: collision with root package name */
    public static final k f428762d;

    /* renamed from: e, reason: collision with root package name */
    public static final k f428763e;

    /* renamed from: f, reason: collision with root package name */
    public static final k f428764f;

    /* renamed from: g, reason: collision with root package name */
    public static final k f428765g;

    /* renamed from: h, reason: collision with root package name */
    public static final k f428766h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ k[] f428767i;

    static {
        k kVar = new k("SUCCESS", 0);
        f428762d = kVar;
        k kVar2 = new k("NO_NEED_UPDATE", 1);
        f428763e = kVar2;
        k kVar3 = new k("REQUEST_ERROR", 2);
        f428764f = kVar3;
        k kVar4 = new k("PROTOBUF_ERROR", 3);
        f428765g = kVar4;
        k kVar5 = new k("CGI_ERROR", 4);
        f428766h = kVar5;
        k[] kVarArr = {kVar, kVar2, kVar3, kVar4, kVar5};
        f428767i = kVarArr;
        wh5.b.a(kVarArr);
    }

    public k(String str, int i16) {
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f428767i.clone();
    }
}
