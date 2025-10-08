package ez2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final b f224689d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f224690e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ b[] f224691f;

    static {
        b bVar = new b("SCENE_CHOOSE_LOGIN", 0);
        f224689d = bVar;
        b bVar2 = new b("SCENE_CHOOSE_REG", 1);
        f224690e = bVar2;
        b[] bVarArr = {bVar, bVar2};
        f224691f = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f224691f.clone();
    }
}
