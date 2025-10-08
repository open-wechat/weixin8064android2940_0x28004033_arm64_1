package kh4;

/* loaded from: classes.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final m f289537d = new m();

    public m() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (!(obj instanceof String)) {
            return obj instanceof Number ? ((Number) obj).toString() : "null";
        }
        return "'" + obj + '\'';
    }
}
