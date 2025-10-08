package mh1;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.system.ErrnoException;
import android.system.Os;
import android.system.StructStatVfs;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.wechat.aff.affroam.c0;
import com.tencent.wechat.aff.affroam.d0;
import com.tencent.wechat.aff.affroam.x;
import com.tencent.wechat.aff.affroam.y;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import v55.i1;

/* loaded from: classes11.dex */
public final class c implements kh1.g {

    /* renamed from: a, reason: collision with root package name */
    public k f304940a;

    /* renamed from: b, reason: collision with root package name */
    public r f304941b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f304942c = oh5.h.a(b.f304939d);

    @Override // kh1.g
    public boolean a(String remotePath) {
        kotlin.jvm.internal.o.g(remotePath, "remotePath");
        m2.j("MicroMsg.SAFUDiskChannel", "deleteUDiskPath ".concat(remotePath), null);
        k kVar = this.f304940a;
        if (kVar == null) {
            kotlin.jvm.internal.o.o("documentLruCache");
            throw null;
        }
        kVar.f304956b.c(-1);
        kVar.f304957c.c(-1);
        if (kVar.f304955a.b(remotePath, true)) {
            return true;
        }
        k kVar2 = this.f304940a;
        if (kVar2 != null) {
            return kVar2.a(remotePath, false) == null;
        }
        kotlin.jvm.internal.o.o("documentLruCache");
        throw null;
    }

    @Override // kh1.g
    public c0 b(String filePath) {
        kotlin.jvm.internal.o.g(filePath, "filePath");
        k kVar = this.f304940a;
        if (kVar == null) {
            kotlin.jvm.internal.o.o("documentLruCache");
            throw null;
        }
        r rVarA = kVar.a(filePath, false);
        if (rVarA == null) {
            m2.e("MicroMsg.SAFUDiskChannel", "dirDoc == null, parentPath = %s", filePath);
            return null;
        }
        c0 c0Var = new c0();
        c0Var.f202409e = rVarA.f304971a.getPath();
        c0Var.f202410f = rVarA.f304972b;
        c0Var.f202411g = rVarA.f304973c;
        c0Var.f202412h = 0L;
        c0Var.f202413i = 0L;
        c0Var.f202408d = rVarA.e();
        return c0Var;
    }

    @Override // kh1.g
    public d0 c(String parentPath) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(parentPath, "parentPath");
        k kVar = this.f304940a;
        if (kVar == null) {
            kotlin.jvm.internal.o.o("documentLruCache");
            throw null;
        }
        r rVarA = kVar.a(parentPath, false);
        if (rVarA == null) {
            m2.e("MicroMsg.SAFUDiskChannel", "dirDoc == null, parentPath = %s", parentPath);
            return null;
        }
        boolean z16 = rVarA.f304972b;
        if (!z16) {
            m2.e("MicroMsg.SAFUDiskChannel", "dirDoc is not directory", null);
            return null;
        }
        d0 d0Var = new d0();
        o oVarF = rVarA.f();
        c0 c0Var = new c0();
        c0Var.f202409e = parentPath;
        c0Var.f202410f = z16;
        c0Var.f202411g = oVarF.f304962a;
        long j16 = oVarF.f304963b;
        c0Var.f202412h = j16;
        c0Var.f202413i = j16;
        c0Var.f202408d = rVarA.e();
        LinkedList linkedList = d0Var.f202419d;
        linkedList.add(c0Var);
        Iterator it = ((ArrayList) rVarA.g()).iterator();
        while (it.hasNext()) {
            r rVar = (r) it.next();
            o oVarF2 = rVar.f();
            String strE = rVar.e();
            c0 c0Var2 = new c0();
            c0Var2.f202409e = parentPath + '/' + strE;
            c0Var2.f202410f = rVar.f304972b;
            c0Var2.f202411g = oVarF2.f304962a;
            long j17 = oVarF2.f304963b;
            c0Var2.f202412h = j17;
            c0Var2.f202413i = j17;
            c0Var2.f202408d = strE;
            linkedList.add(c0Var2);
        }
        return d0Var;
    }

    @Override // kh1.g
    public boolean d() {
        r rVar = this.f304941b;
        return (rVar == null || r.f304969d.b(rVar.f304971a) == null) ? false : true;
    }

    @Override // kh1.g
    public kh1.f e(String localPath, String remotePath, kh1.d dVar) {
        kotlin.jvm.internal.o.g(localPath, "localPath");
        kotlin.jvm.internal.o.g(remotePath, "remotePath");
        return (kh1.f) i1.a("copyLocal2UDisk", new a(localPath, remotePath, this, dVar));
    }

    @Override // kh1.g
    public InputStream f(String remotePath) {
        kotlin.jvm.internal.o.g(remotePath, "remotePath");
        k kVar = this.f304940a;
        if (kVar == null) {
            kotlin.jvm.internal.o.o("documentLruCache");
            throw null;
        }
        r rVarA = kVar.a(remotePath, false);
        if (rVarA == null || rVarA.f304972b) {
            return null;
        }
        i iVar = i.f304950a;
        Uri uri = rVarA.f304971a;
        kotlin.jvm.internal.o.g(uri, "uri");
        return iVar.c(uri);
    }

    @Override // kh1.g
    public OutputStream g(String remotePath) {
        kotlin.jvm.internal.o.g(remotePath, "remotePath");
        k kVar = this.f304940a;
        if (kVar == null) {
            kotlin.jvm.internal.o.o("documentLruCache");
            throw null;
        }
        r rVarA = kVar.a(remotePath, true);
        if (rVarA == null || rVarA.f304972b) {
            return null;
        }
        i iVar = i.f304950a;
        Uri uri = rVarA.f304971a;
        kotlin.jvm.internal.o.g(uri, "uri");
        return iVar.d(uri);
    }

    @Override // kh1.g
    public boolean h(String remotePath) {
        kotlin.jvm.internal.o.g(remotePath, "remotePath");
        m2.j("MicroMsg.SAFUDiskChannel", "deleteUDiskPath ".concat(remotePath), null);
        k kVar = this.f304940a;
        if (kVar == null) {
            kotlin.jvm.internal.o.o("documentLruCache");
            throw null;
        }
        kVar.f304957c.remove(remotePath);
        if (!kVar.f304955a.b(remotePath, false)) {
            k kVar2 = this.f304940a;
            if (kVar2 == null) {
                kotlin.jvm.internal.o.o("documentLruCache");
                throw null;
            }
            if (!(kVar2.a(remotePath, false) == null)) {
                return false;
            }
        }
        return true;
    }

    @Override // kh1.g
    public kh1.f i(String remotePath, String localPath, kh1.d dVar) {
        InputStream inputStream;
        Throwable th6;
        FileOutputStream fileOutputStream;
        kh1.f fVar;
        kotlin.jvm.internal.o.g(remotePath, "remotePath");
        kotlin.jvm.internal.o.g(localPath, "localPath");
        m2.j("MicroMsg.SAFUDiskChannel", "copyUDisk2Local remotePath = " + remotePath + ", localPath = " + localPath, null);
        k kVar = this.f304940a;
        if (kVar == null) {
            kotlin.jvm.internal.o.o("documentLruCache");
            throw null;
        }
        r rVarA = kVar.a(remotePath, false);
        if (rVarA == null) {
            m2.e("MicroMsg.SAFUDiskChannel", "Failed to get remotePath(" + remotePath + ')', null);
            return kh1.f.f289467g;
        }
        Uri remoteUri = rVarA.f304971a;
        m2.j("MicroMsg.SAFUDiskChannel", "copyUDisk2Local remoteUri = %s, localPath = %s", remoteUri, localPath);
        File file = new File(localPath);
        file.delete();
        if (rVarA.f304972b) {
            return kh1.f.f289468h;
        }
        i iVar = i.f304950a;
        kotlin.jvm.internal.o.g(remoteUri, "remoteUri");
        try {
            InputStream inputStreamC = iVar.c(remoteUri);
            if (inputStreamC == null) {
                m2.e("SAFUtils", "inputStream = " + inputStreamC + ", outputStream = null", null);
                return kh1.f.f289469i;
            }
            try {
                fileOutputStream = new FileOutputStream(file);
                try {
                    i.a(iVar, inputStreamC, fileOutputStream, dVar, 0, 8, null);
                    file.getAbsolutePath();
                    fVar = kh1.f.f289465e;
                } catch (Throwable th7) {
                    inputStream = inputStreamC;
                    try {
                        throw th7;
                    } catch (Throwable th8) {
                        try {
                            ai5.b.a(fileOutputStream, th7);
                            throw th8;
                        } catch (Throwable th9) {
                            th = th9;
                            th6 = th;
                            try {
                                throw th6;
                            } catch (Throwable th10) {
                                ai5.b.a(inputStream, th6);
                                throw th10;
                            }
                        }
                    }
                }
            } catch (Throwable th11) {
                th = th11;
                inputStream = inputStreamC;
            }
            try {
                ai5.b.a(fileOutputStream, null);
                ai5.b.a(inputStreamC, null);
                return fVar;
            } catch (Throwable th12) {
                th = th12;
                inputStream = inputStreamC;
                th6 = th;
                throw th6;
            }
        } catch (FileNotFoundException e16) {
            m2.n("SAFUtils", e16, "Fail to copy. remoteUri=" + remoteUri + ", local=" + file.getAbsolutePath(), new Object[0]);
            return kh1.f.f289467g;
        } catch (Exception e17) {
            m2.n("SAFUtils", e17, "Fail to copy. remoteUri=" + remoteUri + ", local=" + file.getAbsolutePath(), new Object[0]);
            return kh1.f.f289466f;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0116  */
    @Override // kh1.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean j(ih1.d r10) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: mh1.c.j(ih1.d):boolean");
    }

    @Override // kh1.g
    public x k() throws ErrnoException, FileNotFoundException {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        k kVar;
        rg1.m mVar = new rg1.m();
        m2.j("MicroMsg.SAFUDiskChannel", "[getDiskInfo] start openAsFd st=" + mVar, null);
        try {
            kVar = this.f304940a;
        } catch (Exception e16) {
            m2.n("MicroMsg.SAFUDiskChannel", e16, "Fail to get fd", new Object[0]);
            assetFileDescriptorOpenAssetFileDescriptor = null;
        }
        if (kVar == null) {
            kotlin.jvm.internal.o.o("documentLruCache");
            throw null;
        }
        r rVar = kVar.f304955a;
        rVar.getClass();
        i iVar = i.f304950a;
        Uri uri = rVar.f304971a;
        kotlin.jvm.internal.o.g(uri, "uri");
        assetFileDescriptorOpenAssetFileDescriptor = i.f304951b.openAssetFileDescriptor(uri, "a+", null);
        y yVar = y.kAffRoamDiskTypePortableDisk;
        if (assetFileDescriptorOpenAssetFileDescriptor == null) {
            m2.j("MicroMsg.SAFUDiskChannel", "Fail to open parcelFd, using fake info. st=" + mVar, null);
            x xVar = new x();
            xVar.f202629d = yVar;
            xVar.f202632g = 0L;
            xVar.f202631f = 0L;
            xVar.f202630e = 0L;
            xVar.f202633h = n();
            return xVar;
        }
        StructStatVfs structStatVfsFstatvfs = Os.fstatvfs(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
        long j16 = structStatVfsFstatvfs.f_bfree;
        long j17 = structStatVfsFstatvfs.f_bsize;
        long j18 = j16 * j17;
        long j19 = structStatVfsFstatvfs.f_blocks * j17;
        m2.j("MicroMsg.SAFUDiskChannel", "getDiskInfo, st=" + mVar, null);
        x xVar2 = new x();
        xVar2.f202629d = yVar;
        xVar2.f202632g = j19;
        xVar2.f202631f = j18;
        xVar2.f202630e = j19 - j18;
        xVar2.f202633h = n();
        return xVar2;
    }

    @Override // kh1.g
    public ArrayList l(ArrayList dirPaths) {
        kotlin.jvm.internal.o.g(dirPaths, "dirPaths");
        ArrayList arrayList = new ArrayList();
        Iterator it = dirPaths.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            long jCurrentTimeMillis = System.currentTimeMillis();
            k kVar = this.f304940a;
            if (kVar == null) {
                kotlin.jvm.internal.o.o("documentLruCache");
                throw null;
            }
            long jM = m(kVar.a(str, false));
            m2.j("MicroMsg.SAFUDiskChannel", "getDirSize, path = " + str + ", size=" + jM + ", cost=" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
            arrayList.add(Long.valueOf(jM));
        }
        return arrayList;
    }

    public final long m(r rVar) {
        long jM = 0;
        if ((rVar == null) || !rVar.f304972b) {
            if (rVar != null) {
                return rVar.f304973c;
            }
            return 0L;
        }
        Iterator it = rVar.g().iterator();
        while (it.hasNext()) {
            jM += m((r) it.next());
        }
        return jM;
    }

    public boolean n() {
        boolean z16 = ((r4) ((oh5.n) this.f304942c).getValue()).getInt("StreamModeEnable", 0) == 1;
        m2.j("MicroMsg.SAFUDiskChannel", "Check if support stream transport mode = %s", Boolean.valueOf(z16));
        return z16;
    }

    @Override // kh1.g
    public boolean uninit() {
        m2.j("MicroMsg.SAFUDiskChannel", "uninit", null);
        return true;
    }
}
