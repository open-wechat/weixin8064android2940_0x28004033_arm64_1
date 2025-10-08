package gd1;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes14.dex */
public final class e0 implements dm.m {

    /* renamed from: d */
    public static final e0 f237541d = new e0();

    /* renamed from: e */
    public static final ReentrantLock f237542e = new ReentrantLock();

    /* renamed from: f */
    public static final HashMap f237543f = new HashMap();

    /* renamed from: g */
    public static final ReentrantLock f237544g = new ReentrantLock();

    /* renamed from: h */
    public static final HashMap f237545h = new HashMap();

    static {
        a0.f237527q = d0.f237539d;
    }

    public final void a(String str, int i16) {
        ReentrantLock reentrantLock = f237542e;
        reentrantLock.lock();
        try {
            c0 c0Var = (c0) f237543f.remove(str);
            if (c0Var != null) {
                m2.j("MicroMsg.AppBrand.ThumbCdnPreDownloadManager", "cancelPreDownload result:" + b.f237528d.a(str), null);
                ReentrantLock reentrantLock2 = f237544g;
                reentrantLock2.lock();
                try {
                    HashSet hashSet = (HashSet) f237545h.remove(str);
                    if (hashSet != null) {
                        Iterator it = hashSet.iterator();
                        while (it.hasNext()) {
                            ((di5.q) it.next()).invoke(Integer.valueOf(i16), Long.valueOf(c0Var.f237535b), Long.valueOf(c0Var.f237536c));
                        }
                    }
                } finally {
                    reentrantLock2.unlock();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void b(String str, long j16, long j17) {
        m2.j("MicroMsg.AppBrand.ThumbCdnPreDownloadManager", "updateTaskInfo downloadId" + str + ", finished:" + j16 + " total:" + j17, null);
        ReentrantLock reentrantLock = f237542e;
        reentrantLock.lock();
        try {
            c0 c0Var = (c0) f237543f.get(str);
            if (c0Var != null) {
                long jMax = Math.max(j16, c0Var.f237535b);
                c0Var.f237535b = jMax;
                c0Var.f237536c = j17;
                if (jMax >= j17) {
                    m2.j("MicroMsg.AppBrand.ThumbCdnPreDownloadManager", "mark file download completed", null);
                    y yVar = y.f237591a;
                    yVar.d(yVar.b(c0Var.f237534a));
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // dm.m
    public void e(String str, int i16, dm.g gVar) {
        m2.j("MicroMsg.AppBrand.ThumbCdnPreDownloadManager", "onFinish, mediaId: " + str + ", ret: " + i16, null);
        if (str == null || gVar == null) {
            return;
        }
        b(str, gVar.field_recvedBytes, gVar.field_fileLength);
        a(str, i16);
    }

    @Override // dm.m
    public void f(String str, long j16, long j17) {
        if (str == null) {
            return;
        }
        b(str, j16, j17);
    }

    @Override // dm.m
    public void onDataAvailable(String str, long j16, long j17) {
        m2.j("MicroMsg.AppBrand.ThumbCdnPreDownloadManager", "onDataAvailable mediaId:" + str + " offset:" + j16 + " length:" + j17, null);
    }

    @Override // dm.m
    public void onM3U8Ready(String str, String str2) {
        m2.j("MicroMsg.AppBrand.ThumbCdnPreDownloadManager", "onM3U8Ready mediaId:" + str + " m3u8:" + str2, null);
    }

    @Override // dm.m
    public void onMoovReady(String str, long j16, long j17, CdnLogic.VideoInfo videoInfo) {
        m2.j("MicroMsg.AppBrand.ThumbCdnPreDownloadManager", "onMoovReady mediaId:" + str + " offset:" + j16 + " length:" + j17, null);
    }
}
