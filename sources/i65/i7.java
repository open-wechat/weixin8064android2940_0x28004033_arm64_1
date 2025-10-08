package i65;

import com.tencent.mm.vfs.FileSystem;
import com.tencent.mm.vfs.ImageGCFileSystem;

/* loaded from: classes5.dex */
public final class i7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final i7 f267483d = new i7();

    public i7() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FileSystem it = (FileSystem) obj;
        kotlin.jvm.internal.o.g(it, "it");
        ImageGCFileSystem imageGCFileSystem = new ImageGCFileSystem(it);
        imageGCFileSystem.a("image2", new com.tencent.mm.vfs.f3());
        return imageGCFileSystem;
    }
}
