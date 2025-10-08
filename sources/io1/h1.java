package io1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.n1;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes10.dex */
public final class h1 implements n1 {
    @Override // com.tencent.mm.vfs.n1
    public void a(String fsName, int i16, long j16) throws NoSuchAlgorithmException {
        kotlin.jvm.internal.o.g(fsName, "fsName");
        m2.j("MicroMsg.VFSExpireCallbackManager", "C2C_ORIGIN_IMAGE_VFS_NAME, expire, count = " + i16 + ", size = " + j16, null);
        j1.f271559d = j16;
        j1.f271557b = true;
        if (j1.f271558c) {
            j1.f271556a.a();
        }
    }
}
