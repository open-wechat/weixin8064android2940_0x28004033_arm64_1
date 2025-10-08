package lh1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.o2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import com.tencent.wechat.aff.affroam.c0;
import com.tencent.wechat.aff.affroam.d0;
import com.tencent.wechat.aff.affroam.x;
import com.tencent.wechat.aff.affroam.y;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;

/* loaded from: classes11.dex */
public final class c implements kh1.g {

    /* renamed from: a, reason: collision with root package name */
    public String f298097a;

    /* renamed from: b, reason: collision with root package name */
    public r6 f298098b;

    @Override // kh1.g
    public boolean a(String remotePath) {
        o.g(remotePath, "remotePath");
        r6 r6Var = this.f298098b;
        if (r6Var == null) {
            o.o("rootPath");
            throw null;
        }
        String strO = new r6(r6Var, remotePath).o();
        o.f(strO, "getAbsolutePath(...)");
        return w6.g(strO, true) || !w6.k(strO);
    }

    @Override // kh1.g
    public c0 b(String filePath) {
        o.g(filePath, "filePath");
        r6 r6Var = this.f298098b;
        if (r6Var == null) {
            o.o("rootPath");
            throw null;
        }
        r6 r6Var2 = new r6(r6Var, filePath);
        if (!r6Var2.m()) {
            return null;
        }
        c0 c0Var = new c0();
        c0Var.f202409e = r6Var2.o();
        c0Var.f202410f = r6Var2.w();
        c0Var.f202411g = r6Var2.z();
        c0Var.f202412h = r6Var2.y();
        c0Var.f202413i = r6Var2.y();
        c0Var.f202408d = r6Var2.getName();
        return c0Var;
    }

    @Override // kh1.g
    public d0 c(String parentPath) {
        o.g(parentPath, "parentPath");
        r6 r6Var = this.f298098b;
        if (r6Var == null) {
            o.o("rootPath");
            throw null;
        }
        r6 r6Var2 = new r6(r6Var, parentPath);
        if (!r6Var2.m()) {
            m2.e("DirectDiskChannel", "dirDoc is not exist, parentPath = %s", parentPath);
            return null;
        }
        if (!r6Var2.w()) {
            m2.e("DirectDiskChannel", "dirDoc is not directory", null);
            return null;
        }
        d0 d0Var = new d0();
        c0 c0Var = new c0();
        c0Var.f202409e = parentPath;
        c0Var.f202410f = r6Var2.w();
        c0Var.f202411g = r6Var2.z();
        c0Var.f202412h = r6Var2.y();
        c0Var.f202413i = r6Var2.y();
        c0Var.f202408d = r6Var2.getName();
        LinkedList linkedList = d0Var.f202419d;
        linkedList.add(c0Var);
        r6[] r6VarArrE = r6Var2.E();
        if (r6VarArrE != null) {
            for (r6 r6Var3 : r6VarArrE) {
                c0 c0Var2 = new c0();
                c0Var2.f202409e = parentPath + '/' + r6Var3.getName();
                c0Var2.f202410f = r6Var3.w();
                c0Var2.f202411g = r6Var3.z();
                c0Var2.f202412h = r6Var3.y();
                c0Var2.f202413i = r6Var3.y();
                c0Var2.f202408d = r6Var3.getName();
                linkedList.add(c0Var2);
            }
        }
        return d0Var;
    }

    @Override // kh1.g
    public boolean d() {
        r6 r6Var = this.f298098b;
        if (r6Var != null) {
            return r6Var.m();
        }
        o.o("rootPath");
        throw null;
    }

    @Override // kh1.g
    public kh1.f e(String localPath, String remotePath, kh1.d dVar) {
        o.g(localPath, "localPath");
        o.g(remotePath, "remotePath");
        r6 r6Var = this.f298098b;
        if (r6Var == null) {
            o.o("rootPath");
            throw null;
        }
        r6 r6Var2 = new r6(r6Var, remotePath);
        r6 r6Var3 = new r6(z7.a(localPath));
        m2.j("DirectDiskChannel", "copyLocal2UDisk, localPath=" + localPath + ", localLength=" + r6Var3.z() + ", remotePath=" + remotePath, null);
        r6 r6VarR = r6Var2.r();
        if ((r6VarR != null && (r6VarR.m() || r6VarR.H())) || (r6VarR != null && r6VarR.m())) {
            return h.f298106a.a(r6Var3, r6Var2, dVar);
        }
        m2.e("DirectDiskChannel", "[copyLocal2UDisk] Parent=" + r6VarR + " is not exist and can't create", null);
        return kh1.f.f289470m;
    }

    @Override // kh1.g
    public InputStream f(String remotePath) {
        o.g(remotePath, "remotePath");
        r6 r6Var = this.f298098b;
        if (r6Var == null) {
            o.o("rootPath");
            throw null;
        }
        r6 r6Var2 = new r6(r6Var, remotePath);
        if (!r6Var2.m()) {
            m2.e("DirectDiskChannel", "path(" + r6Var2 + ") not exists.", null);
            return null;
        }
        Exception e16 = null;
        for (int i16 = 1; i16 < 4; i16++) {
            try {
                InputStream inputStreamD = w6.D(r6Var2);
                o.f(inputStreamD, "openRead(...)");
                return inputStreamD;
            } catch (Exception e17) {
                e16 = e17;
                try {
                    m2.e("DirectUtils", "openRead(" + r6Var2 + ") failed, tryCount=" + i16 + '.', null);
                } catch (Throwable th6) {
                    m2.n("DirectDiskChannel", th6, "openRead(" + r6Var2 + ") failed.", new Object[0]);
                    return null;
                }
            }
        }
        o.d(e16);
        throw e16;
    }

    @Override // kh1.g
    public OutputStream g(String remotePath) {
        o.g(remotePath, "remotePath");
        r6 r6Var = this.f298098b;
        if (r6Var == null) {
            o.o("rootPath");
            throw null;
        }
        r6 r6Var2 = new r6(r6Var, remotePath);
        r6 r6VarR = r6Var2.r();
        if ((r6VarR == null || !(r6VarR.m() || r6VarR.H())) && (r6VarR == null || !r6VarR.m())) {
            m2.e("DirectDiskChannel", "[openDocumentAsOutputStream] Parent=" + r6VarR + " is not exist and can't create", null);
            return null;
        }
        Exception e16 = null;
        for (int i16 = 1; i16 < 4; i16++) {
            try {
                try {
                    OutputStream outputStreamI = w6.I(r6Var2);
                    o.f(outputStreamI, "openWrite(...)");
                    return outputStreamI;
                } catch (Exception e17) {
                    e16 = e17;
                    m2.e("DirectUtils", "openWrite(" + r6Var2 + ") failed, tryCount=" + i16 + '.', null);
                }
            } catch (Throwable th6) {
                m2.n("DirectDiskChannel", th6, "openWrite(" + r6Var2 + ") failed.", new Object[0]);
                return null;
            }
        }
        o.d(e16);
        throw e16;
    }

    @Override // kh1.g
    public boolean h(String remotePath) {
        o.g(remotePath, "remotePath");
        r6 r6Var = this.f298098b;
        if (r6Var == null) {
            o.o("rootPath");
            throw null;
        }
        String strO = new r6(r6Var, remotePath).o();
        o.f(strO, "getAbsolutePath(...)");
        return w6.h(strO) || !w6.k(strO);
    }

    @Override // kh1.g
    public kh1.f i(String remotePath, String localPath, kh1.d dVar) {
        o.g(remotePath, "remotePath");
        o.g(localPath, "localPath");
        m2.j("DirectDiskChannel", "copyUDisk2Local remotePath = " + remotePath + ", localPath = " + localPath, null);
        r6 r6Var = this.f298098b;
        if (r6Var == null) {
            o.o("rootPath");
            throw null;
        }
        r6 r6Var2 = new r6(r6Var, remotePath);
        if (!r6Var2.m()) {
            m2.e("DirectDiskChannel", "Failed to get remotePath(" + remotePath + ')', null);
            return kh1.f.f289467g;
        }
        if (r6Var2.w()) {
            m2.e("DirectDiskChannel", "remotePath=" + remotePath + " is a directory", null);
            return kh1.f.f289468h;
        }
        m2.j("DirectDiskChannel", "copyUDisk2Local remoteUri = %s, localPath = %s", r6Var2, localPath);
        r6 r6Var3 = new r6(z7.a(localPath));
        r6 r6VarR = r6Var3.r();
        if ((r6VarR != null && (r6VarR.m() || r6VarR.H())) || (r6VarR != null && r6VarR.m())) {
            return h.f298106a.a(r6Var2, r6Var3, dVar);
        }
        m2.e("DirectDiskChannel", "[copyUDisk2Local] Parent=" + r6VarR + " is not exist and can't create", null);
        return kh1.f.f289470m;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x010d  */
    @Override // kh1.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean j(ih1.d r9) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: lh1.c.j(ih1.d):boolean");
    }

    @Override // kh1.g
    public x k() {
        o2 o2VarG;
        r6 r6Var = this.f298098b;
        if (r6Var == null) {
            o.o("rootPath");
            throw null;
        }
        long jU = r6Var.u();
        r6 r6Var2 = this.f298098b;
        if (r6Var2 == null) {
            o.o("rootPath");
            throw null;
        }
        z2 z2VarJ = r6Var2.J();
        long j16 = 0;
        if (z2VarJ.a() && (o2VarG = z2VarJ.f199952a.g(z2VarJ.f199953b)) != null) {
            j16 = o2VarG.f199791d;
        }
        x xVar = new x();
        xVar.f202629d = y.kAffRoamDiskTypePortableDisk;
        xVar.f202632g = j16;
        xVar.f202631f = jU;
        xVar.f202630e = j16 - jU;
        xVar.f202633h = false;
        return xVar;
    }

    @Override // kh1.g
    public ArrayList l(ArrayList dirPaths) {
        o.g(dirPaths, "dirPaths");
        ArrayList arrayList = new ArrayList();
        Iterator it = dirPaths.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            long jCurrentTimeMillis = System.currentTimeMillis();
            r6 r6Var = this.f298098b;
            if (r6Var == null) {
                o.o("rootPath");
                throw null;
            }
            long jM = m(new r6(r6Var, str));
            m2.j("DirectDiskChannel", "getDirSize, path = " + str + ", size=" + jM + ", cost=" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
            arrayList.add(Long.valueOf(jM));
        }
        return arrayList;
    }

    public final long m(r6 r6Var) {
        if (!r6Var.w()) {
            return r6Var.z();
        }
        r6[] r6VarArrE = r6Var.E();
        long jM = 0;
        if (r6VarArrE != null) {
            for (r6 r6Var2 : r6VarArrE) {
                o.d(r6Var2);
                jM += m(r6Var2);
            }
        }
        return jM;
    }

    @Override // kh1.g
    public boolean uninit() {
        return true;
    }
}
