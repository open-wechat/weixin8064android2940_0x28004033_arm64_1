package i65;

import com.tencent.mm.vfs.FileSystem;
import com.tencent.mm.vfs.VideoGCFileSystem;

/* loaded from: classes5.dex */
public final class k7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final k7 f267503d = new k7();

    public k7() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FileSystem it = (FileSystem) obj;
        kotlin.jvm.internal.o.g(it, "it");
        VideoGCFileSystem videoGCFileSystem = new VideoGCFileSystem(it);
        videoGCFileSystem.a("video", new com.tencent.mm.vfs.g8());
        return videoGCFileSystem;
    }
}
