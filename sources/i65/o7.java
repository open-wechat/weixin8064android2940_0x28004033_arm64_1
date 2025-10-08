package i65;

import com.tencent.mm.vfs.AttachmentGCFileSystem;
import com.tencent.mm.vfs.FileSystem;

/* loaded from: classes5.dex */
public final class o7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final o7 f267543d = new o7();

    public o7() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FileSystem it = (FileSystem) obj;
        kotlin.jvm.internal.o.g(it, "it");
        AttachmentGCFileSystem attachmentGCFileSystem = new AttachmentGCFileSystem(it);
        attachmentGCFileSystem.a("attachment", new com.tencent.mm.vfs.n());
        return attachmentGCFileSystem;
    }
}
