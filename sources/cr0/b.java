package cr0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final b f205468d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f205469e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ b[] f205470f;

    static {
        b bVar = new b("TASK_TYPE_CREATE", 0);
        f205468d = bVar;
        b bVar2 = new b("TASK_TYPE_QUERY", 1);
        f205469e = bVar2;
        b[] bVarArr = {bVar, bVar2};
        f205470f = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f205470f.clone();
    }
}
