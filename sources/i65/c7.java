package i65;

/* loaded from: classes5.dex */
public final class c7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final c7 f267423d = new c7();

    public c7() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.vfs.f6 storage = (com.tencent.mm.vfs.f6) obj;
        kotlin.jvm.internal.o.g(storage, "$this$storage");
        storage.f199612b = "flutter/mem_cache";
        com.tencent.mm.vfs.f6.g(storage, 200 * 1048576, 7 * 86400000, null, 4, null);
        storage.f199615e = Boolean.FALSE;
        return oh5.f0.f319900a;
    }
}
