package um1;

import bv4.n0;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import hu0.x1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public abstract class c {

    /* renamed from: a */
    public static List f374288a = new ArrayList();

    public static void a(String str, String str2, int i16, int i17) {
        String str3;
        b bVar;
        b bVar2;
        if (str == null || str2 == null || i16 == 0) {
            m2.e("MicroMsg.CDNDownloadHelpper", "the params is wrongful", null);
            return;
        }
        char[] cArr = z2.f182641a;
        String strB = z2.b(str.getBytes());
        r6 r6Var = new r6(gm1.q.f254494c);
        if (!r6Var.H()) {
            m2.j("MicroMsg.CDNDownloadHelpper", "mkdirs failed.File is exist = " + r6Var.m(), null);
        }
        String str4 = i17 == 2 ? ".jpeg" : ".mp4";
        if (r6Var.o().endsWith("/")) {
            str3 = r6Var.o() + strB + str4;
        } else {
            str3 = r6Var.o() + "/" + strB + str4;
        }
        m2.j("MicroMsg.CDNDownloadHelpper", "get file path from capture file name : %s == %s", strB, str3);
        m2.j("MicroMsg.CDNDownloadHelpper", "before downloadVideoFromCDN fieldId:%s, aseKey:%s, dataLength:%d, type:%d, filePath:%s", str, str2, Integer.valueOf(i16), Integer.valueOf(i17), str3);
        m2.j("MicroMsg.CDNDownloadHelpper", "read file length = " + w6.l(str3), null);
        int i18 = 0;
        if (w6.k(str3) && w6.l(str3) == i16) {
            while (i18 < ((ArrayList) f374288a).size()) {
                WeakReference weakReference = (WeakReference) ((ArrayList) f374288a).get(i18);
                if (weakReference != null && (bVar2 = (b) weakReference.get()) != null) {
                    bVar2.G1(str, str3);
                }
                i18++;
            }
            return;
        }
        m2.j("MicroMsg.CDNDownloadHelpper", "filePath:%s is't exist, so download from CDN", str3);
        dm.l lVar = new dm.l();
        lVar.f214947d = "task_CDNDownloadHelpper";
        lVar.f214949f = new a(str, str3);
        lVar.f214948e = false;
        boolean z16 = x8.f182599a;
        lVar.field_mediaId = x1.b("cardgiftfile", System.currentTimeMillis(), str, str);
        lVar.field_fullpath = str3;
        lVar.field_totalLen = i16;
        lVar.field_fileType = CdnLogic.kMediaTypeBeatificFile;
        lVar.field_fileId = str;
        lVar.field_aesKey = str2;
        lVar.field_priority = 2;
        lVar.field_needStorage = true;
        boolean zAa = ((wv.l) ((xv.z) n0.c(xv.z.class))).aa(lVar);
        m2.j("MicroMsg.CDNDownloadHelpper", "add download cdn task : %b, fileId : %s", Boolean.valueOf(zAa), lVar.field_fileId);
        if (zAa) {
            return;
        }
        while (i18 < ((ArrayList) f374288a).size()) {
            WeakReference weakReference2 = (WeakReference) ((ArrayList) f374288a).get(i18);
            if (weakReference2 != null && (bVar = (b) weakReference2.get()) != null) {
                bVar.K(str);
            }
            i18++;
        }
        m2.e("MicroMsg.CDNDownloadHelpper", "can't download from cdn!!!", null);
    }

    public static void b(b bVar) {
        if (f374288a == null) {
            f374288a = new ArrayList();
        }
        if (bVar == null) {
            m2.e("MicroMsg.CDNDownloadHelpper", "ICDNDownloadCallback is null", null);
        } else {
            m2.j("MicroMsg.CDNDownloadHelpper", "register:%d", Integer.valueOf(bVar.hashCode()));
            f374288a.add(new WeakReference(bVar));
        }
    }

    public static void c(b bVar) {
        b bVar2;
        if (f374288a == null || bVar == null) {
            return;
        }
        m2.j("MicroMsg.CDNDownloadHelpper", "unregister:%d", Integer.valueOf(bVar.hashCode()));
        for (int i16 = 0; i16 < f374288a.size(); i16++) {
            WeakReference weakReference = (WeakReference) f374288a.get(i16);
            if (weakReference != null && (bVar2 = (b) weakReference.get()) != null && bVar2.equals(bVar)) {
                f374288a.remove(weakReference);
                return;
            }
        }
    }
}
