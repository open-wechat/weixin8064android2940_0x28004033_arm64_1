package es0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    public static final d f223371d;

    /* renamed from: e, reason: collision with root package name */
    public static final d f223372e;

    /* renamed from: f, reason: collision with root package name */
    public static final d f223373f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ d[] f223374g;

    static {
        d dVar = new d("MainText", 0);
        f223371d = dVar;
        d dVar2 = new d("SecondaryText", 1);
        f223372e = dVar2;
        d dVar3 = new d("EdgesGradient", 2);
        f223373f = dVar3;
        d[] dVarArr = {dVar, dVar2, dVar3};
        f223374g = dVarArr;
        wh5.b.a(dVarArr);
    }

    public d(String str, int i16) {
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f223374g.clone();
    }
}
