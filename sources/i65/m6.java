package i65;

import com.tencent.mm.vfs.FileSystem;
import com.tencent.mm.vfs.RC4EncryptedFileSystem;

/* loaded from: classes5.dex */
public final class m6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final m6 f267522d = new m6();

    public m6() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FileSystem it = (FileSystem) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return new RC4EncryptedFileSystem(it, "msgsynchoronize");
    }
}
