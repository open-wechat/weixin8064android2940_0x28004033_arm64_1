package i65;

/* loaded from: classes5.dex */
public final class g6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final g6 f267462d = new g6();

    public g6() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.vfs.f6 storage = (com.tencent.mm.vfs.f6) obj;
        kotlin.jvm.internal.o.g(storage, "$this$storage");
        storage.f199612b = "files/xlog";
        storage.j("${data}/${dir}");
        storage.f199616f = Boolean.TRUE;
        storage.c(10 * 86400000);
        return oh5.f0.f319900a;
    }
}
