package jq0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class o {

    /* renamed from: d, reason: collision with root package name */
    public static final o f282077d;

    /* renamed from: e, reason: collision with root package name */
    public static final o f282078e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ o[] f282079f;

    static {
        o oVar = new o("Idle", 0);
        f282077d = oVar;
        o oVar2 = new o("Covering", 1);
        f282078e = oVar2;
        o[] oVarArr = {oVar, oVar2};
        f282079f = oVarArr;
        wh5.b.a(oVarArr);
    }

    public o(String str, int i16) {
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) f282079f.clone();
    }
}
