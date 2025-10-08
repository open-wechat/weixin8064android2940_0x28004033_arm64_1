package hk1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class u {

    /* renamed from: d, reason: collision with root package name */
    public static final u f262393d;

    /* renamed from: e, reason: collision with root package name */
    public static final u f262394e;

    /* renamed from: f, reason: collision with root package name */
    public static final u f262395f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ u[] f262396g;

    static {
        u uVar = new u("None", 0);
        f262393d = uVar;
        u uVar2 = new u("Loading", 1);
        f262394e = uVar2;
        u uVar3 = new u("End", 2);
        f262395f = uVar3;
        u[] uVarArr = {uVar, uVar2, uVar3};
        f262396g = uVarArr;
        wh5.b.a(uVarArr);
    }

    public u(String str, int i16) {
    }

    public static u valueOf(String str) {
        return (u) Enum.valueOf(u.class, str);
    }

    public static u[] values() {
        return (u[]) f262396g.clone();
    }
}
