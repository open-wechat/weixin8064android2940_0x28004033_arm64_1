package cm3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final b f25256d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f25257e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f25258f;

    /* renamed from: g, reason: collision with root package name */
    public static final b f25259g;

    /* renamed from: h, reason: collision with root package name */
    public static final b f25260h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ b[] f25261i;

    static {
        b bVar = new b("PAUSE_ACTION", 0);
        f25256d = bVar;
        b bVar2 = new b("PLAY_ACTION", 1);
        b bVar3 = new b("START_ACTION", 2);
        f25257e = bVar3;
        b bVar4 = new b("RESOURCE_LOAD_ACTION", 3);
        b bVar5 = new b("STOP_ACTION", 4);
        f25258f = bVar5;
        b bVar6 = new b("REPLACE_ACTION", 5);
        b bVar7 = new b("CONTINUE_ACTION", 6);
        f25259g = bVar7;
        b bVar8 = new b("SHAKE_ONLY", 7);
        f25260h = bVar8;
        b[] bVarArr = {bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8};
        f25261i = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f25261i.clone();
    }
}
