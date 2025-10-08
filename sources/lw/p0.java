package lw;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class p0 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ p0[] f301162d;

    static {
        p0[] p0VarArr = {new p0("SCENE_NORMAL", 0, 1L), new p0("SCENE_RECORD", 1, 2L)};
        f301162d = p0VarArr;
        wh5.b.a(p0VarArr);
    }

    public p0(String str, int i16, long j16) {
    }

    public static p0 valueOf(String str) {
        return (p0) Enum.valueOf(p0.class, str);
    }

    public static p0[] values() {
        return (p0[]) f301162d.clone();
    }
}
