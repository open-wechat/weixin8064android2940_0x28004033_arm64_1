package wo0;

import di5.l;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class f {

    /* renamed from: e, reason: collision with root package name */
    public static final f f394094e;

    /* renamed from: f, reason: collision with root package name */
    public static final f f394095f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ f[] f394096g;

    /* renamed from: d, reason: collision with root package name */
    public final l f394097d;

    static {
        f fVar = new f("ViewLayoutPosition", 0, d.f394092d);
        f394094e = fVar;
        f fVar2 = new f("ViewAdapterPosition", 1, e.f394093d);
        f394095f = fVar2;
        f[] fVarArr = {fVar, fVar2};
        f394096g = fVarArr;
        wh5.b.a(fVarArr);
    }

    public f(String str, int i16, l lVar) {
        this.f394097d = lVar;
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f394096g.clone();
    }
}
