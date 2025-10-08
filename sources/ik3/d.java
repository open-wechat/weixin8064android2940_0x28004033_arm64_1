package ik3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    public static final d f270585d;

    /* renamed from: e, reason: collision with root package name */
    public static final d f270586e;

    /* renamed from: f, reason: collision with root package name */
    public static final d f270587f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ d[] f270588g;

    static {
        d dVar = new d("NONE", 0);
        f270585d = dVar;
        d dVar2 = new d("DRAG", 1);
        f270586e = dVar2;
        d dVar3 = new d("SCALE", 2);
        f270587f = dVar3;
        d[] dVarArr = {dVar, dVar2, dVar3};
        f270588g = dVarArr;
        wh5.b.a(dVarArr);
    }

    public d(String str, int i16) {
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f270588g.clone();
    }
}
