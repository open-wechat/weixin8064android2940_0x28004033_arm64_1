package kk5;

import com.google.android.gms.stats.CodePackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class x2 {

    /* renamed from: d, reason: collision with root package name */
    public static final x2 f291226d;

    /* renamed from: e, reason: collision with root package name */
    public static final x2 f291227e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ x2[] f291228f;

    static {
        x2 x2Var = new x2("SUPERTYPE", 0);
        f291226d = x2Var;
        x2 x2Var2 = new x2(CodePackage.COMMON, 1);
        f291227e = x2Var2;
        x2[] x2VarArr = {x2Var, x2Var2};
        f291228f = x2VarArr;
        wh5.b.a(x2VarArr);
    }

    public x2(String str, int i16) {
    }

    public static x2 valueOf(String str) {
        return (x2) Enum.valueOf(x2.class, str);
    }

    public static x2[] values() {
        return (x2[]) f291228f.clone();
    }
}
