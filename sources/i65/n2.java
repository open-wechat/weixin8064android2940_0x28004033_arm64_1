package i65;

import com.tencent.mm.vfs.FileSystem;
import com.tencent.mm.vfs.RC4EncryptedFileSystem;

/* loaded from: classes5.dex */
public final class n2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final n2 f267528d = new n2();

    public n2() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FileSystem it = (FileSystem) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return new RC4EncryptedFileSystem(it, "bizimg");
    }
}
