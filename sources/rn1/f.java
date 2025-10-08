package rn1;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.database.Cursor;
import android.os.HandlerThread;
import android.os.RemoteException;
import com.tencent.mm.ipcinvoker.w0;
import com.tencent.mm.plugin.cdndownloader.ipc.CDNTaskInfo;
import com.tencent.mm.plugin.cdndownloader.ipc.CDNTaskState;
import com.tencent.mm.plugin.cdndownloader.service.CDNDownloadServiceSlot;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashSet;
import java.util.Set;
import rg0.j1;

/* loaded from: classes9.dex */
public class f implements ef0.a {

    /* renamed from: o */
    public static f f347556o;

    /* renamed from: p */
    public static final Object f347557p = new Object();

    /* renamed from: e */
    public on1.c f347559e;

    /* renamed from: f */
    public final Context f347560f;

    /* renamed from: h */
    public g f347562h;

    /* renamed from: d */
    public long f347558d = 0;

    /* renamed from: g */
    public final Set f347561g = new tn1.a(new a(this));

    /* renamed from: i */
    public final ServiceConnection f347563i = new b(this);

    /* renamed from: m */
    public final e4 f347564m = new e4(((HandlerThread) w0.a().f64410a.getLooper().getThread()).getLooper(), (d4) new c(this), true);

    /* renamed from: n */
    public final on1.f f347565n = new d(this);

    public f() {
        e eVar = new e(this);
        this.f347560f = a3.f181960a;
        j1.i();
        j1.n().a(eVar);
        d();
    }

    public static void a(f fVar) {
        on1.c cVar = fVar.f347559e;
        if (cVar != null) {
            try {
                cVar.D4();
            } catch (RemoteException e16) {
                m2.e("MicroMsg.CDNDownloadClient", "removeIPCTaskMarker: " + e16, null);
            }
        }
        fVar.f347558d = 0L;
    }

    public static synchronized f f() {
        if (f347556o == null) {
            f347556o = new f();
        }
        return f347556o;
    }

    public final void b() {
        on1.c cVar = this.f347559e;
        if (cVar != null) {
            try {
                cVar.Ka();
            } catch (RemoteException e16) {
                m2.e("MicroMsg.CDNDownloadClient", "addIPCTaskMarker: " + e16, null);
            }
        }
    }

    public final void c(CDNTaskInfo cDNTaskInfo) {
        ((tn1.a) this.f347561g).add(cDNTaskInfo);
        vn1.a aVar = new vn1.a();
        aVar.field_mediaId = cDNTaskInfo.f90119f;
        aVar.field_downloadUrlHashCode = cDNTaskInfo.f90118e.hashCode();
        aVar.field_downloadUrl = cDNTaskInfo.f90118e;
        aVar.field_httpsUrl = cDNTaskInfo.f90121h;
        aVar.field_filePath = cDNTaskInfo.f90120g;
        aVar.field_verifyHeaders = cDNTaskInfo.f90122i;
        aVar.field_allowMobileNetDownload = Boolean.valueOf(cDNTaskInfo.f90125o);
        aVar.field_wifiAutoDownload = Boolean.valueOf(cDNTaskInfo.f90126p);
        aVar.field_game_package_download = Boolean.valueOf(cDNTaskInfo.f90117d);
        vn1.c cVarA = vn1.b.a();
        if (cVarA != null) {
            m2.j("MicroMsg.CdnDownloadInfoDBHelp", "insert: " + cVarA.insert(aVar), null);
        }
    }

    public final synchronized void d() {
        try {
            m2.j("MicroMsg.CDNDownloadClient", "bindService: " + this.f347560f.bindService(new Intent(this.f347560f, (Class<?>) CDNDownloadServiceSlot.class), this.f347563i, 1), null);
        } catch (Exception e16) {
            m2.e("MicroMsg.CDNDownloadClient", "bindService: " + e16.getMessage(), null);
        }
    }

    public final CDNTaskInfo e(String str) {
        vn1.a aVar;
        Cursor cursorRawQuery;
        vn1.c cVarA = vn1.b.a();
        if (cVarA == null || (cursorRawQuery = cVarA.rawQuery(String.format("select * from %s where %s=%s", "CdnDownloadInfo", "downloadUrlHashCode", Integer.valueOf(str.hashCode())), new String[0])) == null) {
            aVar = null;
        } else {
            aVar = null;
            while (cursorRawQuery.moveToNext()) {
                aVar = new vn1.a();
                aVar.convertFrom(cursorRawQuery);
            }
            cursorRawQuery.close();
        }
        if (aVar == null) {
            return null;
        }
        CDNTaskInfo cDNTaskInfo = new CDNTaskInfo(str);
        cDNTaskInfo.f90121h = aVar.field_httpsUrl;
        cDNTaskInfo.f90119f = aVar.field_mediaId;
        cDNTaskInfo.f90120g = aVar.field_filePath;
        cDNTaskInfo.f90122i = aVar.field_verifyHeaders;
        cDNTaskInfo.f90125o = aVar.field_allowMobileNetDownload.booleanValue();
        cDNTaskInfo.f90126p = aVar.field_wifiAutoDownload.booleanValue();
        cDNTaskInfo.f90117d = aVar.field_game_package_download.booleanValue();
        cDNTaskInfo.f90123m = 15;
        cDNTaskInfo.f90124n = 3600;
        return cDNTaskInfo;
    }

    public synchronized CDNTaskState g(String str) {
        CDNTaskInfo cDNTaskInfoE;
        m2.j("MicroMsg.CDNDownloadClient", "queryDownloadTask: " + str, null);
        if (x8.K0(str)) {
            m2.s("MicroMsg.CDNDownloadClient", "queryDownloadTask, url invalid", null);
            return null;
        }
        on1.c cVar = this.f347559e;
        if (cVar != null) {
            try {
                CDNTaskState cDNTaskStateK5 = cVar.K5(str);
                int i16 = cDNTaskStateK5.f90130d;
                if (i16 == 100 || i16 == 101) {
                    if (!((HashSet) this.f347561g).contains(new CDNTaskInfo(str)) && (cDNTaskInfoE = e(str)) != null) {
                        ((tn1.a) this.f347561g).add(cDNTaskInfoE);
                    }
                } else if (((HashSet) this.f347561g).contains(new CDNTaskInfo(str))) {
                    cDNTaskStateK5.f90130d = 101;
                }
                return cDNTaskStateK5;
            } catch (RemoteException e16) {
                m2.e("MicroMsg.CDNDownloadClient", "queryDownloadTask, " + e16.getMessage(), null);
            }
        }
        if (!((HashSet) this.f347561g).contains(new CDNTaskInfo(str))) {
            return null;
        }
        CDNTaskState cDNTaskState = new CDNTaskState();
        cDNTaskState.f90130d = 101;
        return cDNTaskState;
    }

    public final void h(CDNTaskInfo cDNTaskInfo) {
        ((tn1.a) this.f347561g).remove(cDNTaskInfo);
        String str = cDNTaskInfo.f90118e;
        vn1.c cVarA = vn1.b.a();
        if (cVarA != null) {
            m2.j("MicroMsg.CdnDownloadInfoDBHelp", "removeDownloadInfoByDownloadUrl: " + cVarA.execSQL("CdnDownloadInfo", String.format("delete from %s where %s=%s", "CdnDownloadInfo", "downloadUrlHashCode", Integer.valueOf(str.hashCode()))), null);
        }
    }
}
