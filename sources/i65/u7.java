package i65;

import com.tencent.mm.vfs.FileSystem;
import com.tencent.mm.vfs.MigrationFileSystem;
import com.tencent.mm.vfs.NativeFileSystem;

/* loaded from: classes10.dex */
public final class u7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final u7 f267599d = new u7();

    public u7() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FileSystem it = (FileSystem) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return new MigrationFileSystem(false, false, it, new NativeFileSystem("${sdTo}/MicroMsg/${accountSalt}/image"));
    }
}
