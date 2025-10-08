package fk2;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class z2 {

    /* renamed from: e, reason: collision with root package name */
    public static final z2 f230711e;

    /* renamed from: f, reason: collision with root package name */
    public static final z2 f230712f;

    /* renamed from: g, reason: collision with root package name */
    public static final z2 f230713g;

    /* renamed from: h, reason: collision with root package name */
    public static final z2 f230714h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ z2[] f230715i;

    /* renamed from: d, reason: collision with root package name */
    public final int f230716d;

    static {
        z2 z2Var = new z2(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 0, 0);
        f230711e = z2Var;
        z2 z2Var2 = new z2("VIDEO_COMPLETE", 1, 1);
        f230712f = z2Var2;
        z2 z2Var3 = new z2("CLOSE_DIRECTLY", 2, 2);
        f230713g = z2Var3;
        z2 z2Var4 = new z2("DISLIKE", 3, 3);
        f230714h = z2Var4;
        z2[] z2VarArr = {z2Var, z2Var2, z2Var3, z2Var4};
        f230715i = z2VarArr;
        wh5.b.a(z2VarArr);
    }

    public z2(String str, int i16, int i17) {
        this.f230716d = i17;
    }

    public static z2 valueOf(String str) {
        return (z2) Enum.valueOf(z2.class, str);
    }

    public static z2[] values() {
        return (z2[]) f230715i.clone();
    }
}
