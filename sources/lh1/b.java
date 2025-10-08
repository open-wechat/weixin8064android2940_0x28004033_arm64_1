package lh1;

import android.os.Build;
import android.os.Environment;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kh1.t;
import kh1.v;
import kotlin.jvm.internal.o;
import oh5.j;
import ph5.d0;
import ph5.p0;

/* loaded from: classes7.dex */
public final class b {

    /* renamed from: a */
    public static final b f298093a = new b();

    /* renamed from: b */
    public static final Object f298094b = new Object();

    /* renamed from: c */
    public static final String[] f298095c = {"/storage/"};

    /* renamed from: d */
    public static final String f298096d = "/" + Environment.DIRECTORY_DOCUMENTS + "/ChatBackup";

    public final boolean a(String uuid) {
        Object next;
        o.g(uuid, "uuid");
        int iOrdinal = g().ordinal();
        if (iOrdinal == 0) {
            t tVar = t.f289494d;
            List list = t.f289498h;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (o.b(((ih1.d) it.next()).f270026f, uuid)) {
                        return true;
                    }
                }
            }
            return false;
        }
        if (iOrdinal == 1) {
            return false;
        }
        if (iOrdinal != 2) {
            throw new j();
        }
        t tVar2 = t.f289494d;
        Iterator it5 = t.f289498h.iterator();
        while (true) {
            if (!it5.hasNext()) {
                next = null;
                break;
            }
            next = it5.next();
            if (o.b(((ih1.d) next).f270026f, uuid)) {
                break;
            }
        }
        ih1.d dVar = (ih1.d) next;
        if (dVar != null) {
            return b(uuid, dVar.f270025e);
        }
        m2.s("RoamBackup.DirectDiskAccessor", "Fail to find volume that uuid is ".concat(uuid), null);
        return false;
    }

    public final synchronized boolean b(String str, String str2) {
        boolean z16;
        boolean zC;
        m2.j("RoamBackup.DirectDiskAccessor", "[checkAccessory] uuid=" + str + ", api-level=" + Build.VERSION.SDK_INT, null);
        z16 = true;
        if (str2.length() == 0) {
            m2.j("RoamBackup.DirectDiskAccessor", "Fail to get directory, do default attempts", null);
            String str3 = f298095c[0];
            b bVar = f298093a;
            StringBuilder sb6 = new StringBuilder();
            sb6.append(str3);
            sb6.append(str);
            zC = bVar.c(sb6.toString());
        } else {
            zC = c(str2);
        }
        if (zC) {
            r4 r4VarG = r4.G();
            synchronized (f298094b) {
                r4VarG.A("roam_direct_access_ability", "SUPPORTED");
                r4VarG.remove("roam_direct_access_fail_count");
            }
        } else {
            f();
            z16 = false;
        }
        return z16;
    }

    public final boolean c(String str) throws IOException {
        try {
            File file = new File(str, Environment.DIRECTORY_DOCUMENTS);
            if (!file.exists() && !file.mkdirs()) {
                m2.j("RoamBackup.DirectDiskAccessor", "[checkAccessImpl] Path=" + file + " is not exist and can't create.", null);
                return false;
            }
            if (file.canRead() && file.canWrite()) {
                File file2 = new File(file, ".rwTestTmpFile_" + System.currentTimeMillis());
                file2.deleteOnExit();
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                byte[] bytes = "read write permission test.".getBytes(wk5.c.f393260a);
                o.f(bytes, "getBytes(...)");
                fileOutputStream.write(bytes);
                fileOutputStream.close();
                file2.delete();
                m2.j("RoamBackup.DirectDiskAccessor", "[checkAccessImpl] Path=" + file + " is ok", null);
                return true;
            }
            m2.j("RoamBackup.DirectDiskAccessor", "[checkAccessImpl] Permission Denied, path=" + file + '.', null);
            return false;
        } catch (IOException e16) {
            m2.e("RoamBackup.DirectDiskAccessor", "[checkAccessImpl] error: " + e16, null);
            return false;
        } catch (SecurityException e17) {
            m2.e("RoamBackup.DirectDiskAccessor", "[checkAccessImpl] error: " + e17, null);
            return false;
        }
    }

    public final List d() throws InterruptedException {
        int iOrdinal = g().ordinal();
        if (iOrdinal == 0) {
            List listB = v.f289500a.b();
            ArrayList arrayList = new ArrayList(d0.q(listB, 10));
            Iterator it = listB.iterator();
            while (it.hasNext()) {
                arrayList.add(ih1.d.a((ih1.d) it.next(), null, null, null, null, f298096d, null, "Direct_Access_Mark", 47, null));
            }
            return arrayList;
        }
        if (iOrdinal == 1) {
            return p0.f327427d;
        }
        if (iOrdinal != 2) {
            throw new j();
        }
        List<ih1.d> listB2 = v.f289500a.b();
        ArrayList arrayList2 = new ArrayList();
        for (ih1.d dVar : listB2) {
            if (Thread.interrupted()) {
                throw new InterruptedException("May stopped by user.");
            }
            ih1.d dVarA = f298093a.b(dVar.f270026f, dVar.f270025e) ? ih1.d.a(dVar, null, null, null, null, f298096d, null, "Direct_Access_Mark", 47, null) : null;
            if (dVarA != null) {
                arrayList2.add(dVarA);
            }
        }
        return arrayList2;
    }

    public final String e(String uuid) {
        Object next;
        o.g(uuid, "uuid");
        t tVar = t.f289494d;
        Iterator it = t.f289498h.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (o.b(((ih1.d) next).f270026f, uuid)) {
                break;
            }
        }
        ih1.d dVar = (ih1.d) next;
        if (dVar != null) {
            return dVar.f270025e;
        }
        return null;
    }

    public final void f() {
        r4 r4VarG = r4.G();
        synchronized (f298094b) {
            int iN = r4VarG.n("roam_direct_access_fail_count", 0);
            StringBuilder sb6 = new StringBuilder("[incrementFailCount] from ");
            sb6.append(iN);
            sb6.append(" to ");
            int i16 = iN + 1;
            sb6.append(i16);
            m2.j("RoamBackup.DirectDiskAccessor", sb6.toString(), null);
            r4VarG.x("roam_direct_access_fail_count", i16);
            if (i16 >= 16) {
                r4VarG.A("roam_direct_access_ability", "UNSUPPORTED");
                r4VarG.remove("roam_direct_access_fail_count");
            }
        }
    }

    public final a g() {
        String strT;
        synchronized (f298094b) {
            strT = r4.G().t("roam_direct_access_ability", "UNKNOWN");
        }
        m2.j("RoamBackup.DirectDiskAccessor", "isCurrentPhoneSupportedDirectAccess = " + strT, null);
        return o.b(strT, "SUPPORTED") ? a.f298089d : o.b(strT, "UNSUPPORTED") ? a.f298090e : a.f298091f;
    }

    public final boolean h(ih1.d deviceInfo) {
        o.g(deviceInfo, "deviceInfo");
        return o.b(deviceInfo.f270027g, "Direct_Access_Mark");
    }
}
