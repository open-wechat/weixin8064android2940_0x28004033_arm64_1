package bk3;

import com.tencent.mm.plugin.lite.LiteAppCenter;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class f {

    /* renamed from: d, reason: collision with root package name */
    public static final f f16834d;

    /* renamed from: e, reason: collision with root package name */
    public static final f f16835e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ f[] f16836f;

    static {
        f fVar = new f(LiteAppCenter.FRAMEWORK_TYPE_NONE, 0);
        f16834d = fVar;
        f fVar2 = new f("blink", 1);
        f16835e = fVar2;
        f[] fVarArr = {fVar, fVar2};
        f16836f = fVarArr;
        wh5.b.a(fVarArr);
    }

    public f(String str, int i16) {
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f16836f.clone();
    }
}
