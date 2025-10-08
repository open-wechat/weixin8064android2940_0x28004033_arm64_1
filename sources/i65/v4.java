package i65;

/* loaded from: classes5.dex */
public final class v4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final v4 f267605d = new v4();

    public v4() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.vfs.f6 storage = (com.tencent.mm.vfs.f6) obj;
        kotlin.jvm.internal.o.g(storage, "$this$storage");
        com.tencent.mm.vfs.f6.g(storage, 256 * 1048576, 1 * 86400000, null, 4, null);
        storage.f199612b = "ting/audio_cache";
        storage.f199615e = Boolean.TRUE;
        return oh5.f0.f319900a;
    }
}
