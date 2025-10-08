package i65;

/* loaded from: classes5.dex */
public final class k8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final k8 f267504d = new k8();

    public k8() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.vfs.f6 storage = (com.tencent.mm.vfs.f6) obj;
        kotlin.jvm.internal.o.g(storage, "$this$storage");
        storage.f199612b = "ecs/temp_files";
        com.tencent.mm.vfs.f6.g(storage, 256 * 1048576, 7 * 86400000, null, 4, null);
        storage.f199615e = Boolean.TRUE;
        return oh5.f0.f319900a;
    }
}
