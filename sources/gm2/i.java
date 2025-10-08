package gm2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class i {

    /* renamed from: d, reason: collision with root package name */
    public static final i f254570d;

    /* renamed from: e, reason: collision with root package name */
    public static final i f254571e;

    /* renamed from: f, reason: collision with root package name */
    public static final i f254572f;

    /* renamed from: g, reason: collision with root package name */
    public static final i f254573g;

    /* renamed from: h, reason: collision with root package name */
    public static final i f254574h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ i[] f254575i;

    static {
        i iVar = new i("Undefined", 0);
        f254570d = iVar;
        i iVar2 = new i("Music", 1);
        f254571e = iVar2;
        i iVar3 = new i("Audio", 2);
        f254572f = iVar3;
        i iVar4 = new i("Album", 3);
        f254573g = iVar4;
        i iVar5 = new i("Category", 4);
        f254574h = iVar5;
        i[] iVarArr = {iVar, iVar2, iVar3, iVar4, iVar5};
        f254575i = iVarArr;
        wh5.b.a(iVarArr);
    }

    public i(String str, int i16) {
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f254575i.clone();
    }
}
