package jp0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class o {

    /* renamed from: d, reason: collision with root package name */
    public static final o f281674d;

    /* renamed from: e, reason: collision with root package name */
    public static final o f281675e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ o[] f281676f;

    static {
        o oVar = new o("FRAME_SIZE_UPDATED", 0);
        f281674d = oVar;
        o oVar2 = new o("FRAME_LOCATION_UPDATED", 1);
        f281675e = oVar2;
        o[] oVarArr = {oVar, oVar2};
        f281676f = oVarArr;
        wh5.b.a(oVarArr);
    }

    public o(String str, int i16) {
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) f281676f.clone();
    }
}
