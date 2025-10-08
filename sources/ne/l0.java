package ne;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.skyline.jni.ISkylineFileSystemCallback;

/* loaded from: classes6.dex */
public final class l0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m0 f310610d;

    /* renamed from: e */
    public final /* synthetic */ ISkylineFileSystemCallback f310611e;

    /* renamed from: f */
    public final /* synthetic */ byte[] f310612f;

    /* renamed from: g */
    public final /* synthetic */ String f310613g;

    public l0(m0 m0Var, ISkylineFileSystemCallback iSkylineFileSystemCallback, byte[] bArr, String str) {
        this.f310610d = m0Var;
        this.f310611e = iSkylineFileSystemCallback;
        this.f310612f = bArr;
        this.f310613g = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.plugin.appbrand.appstorage.t1 fileSystem = this.f310610d.f310616a.getFileSystem();
        kotlin.jvm.internal.o.d(fileSystem);
        r6 r6VarAllocTempFile = fileSystem.allocTempFile("tmp" + System.currentTimeMillis());
        if (r6VarAllocTempFile == null) {
            m2.e("Luggage.SkylineFileSystemImpl", "tmpFile is null, error", null);
            this.f310611e.onWriteTempFile(-1, "");
            return;
        }
        w6.S(r6VarAllocTempFile.o(), this.f310612f);
        zc1.e0 e0Var = new zc1.e0();
        com.tencent.mm.plugin.appbrand.appstorage.t1 fileSystem2 = this.f310610d.f310616a.getFileSystem();
        kotlin.jvm.internal.o.d(fileSystem2);
        boolean z16 = true;
        fileSystem2.createTempFileFrom(r6VarAllocTempFile, this.f310613g, true, e0Var);
        m2.j("Luggage.SkylineFileSystemImpl", "writeTempFileAsync success: " + ((String) e0Var.f443487a), null);
        CharSequence charSequence = (CharSequence) e0Var.f443487a;
        if (charSequence != null && charSequence.length() != 0) {
            z16 = false;
        }
        if (z16) {
            m2.e("Luggage.SkylineFileSystemImpl", "pTempFilePath is null, error", null);
            this.f310611e.onWriteTempFile(-1, "");
        } else {
            ISkylineFileSystemCallback iSkylineFileSystemCallback = this.f310611e;
            Object value = e0Var.f443487a;
            kotlin.jvm.internal.o.f(value, "value");
            iSkylineFileSystemCallback.onWriteTempFile(0, (String) value);
        }
    }
}
