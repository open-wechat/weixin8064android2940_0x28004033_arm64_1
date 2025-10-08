package rn1;

import android.os.RemoteException;
import com.tencent.mm.plugin.cdndownloader.ipc.CDNTaskInfo;
import com.tencent.mm.plugin.downloader.model.w;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes9.dex */
public class c implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f347553d;

    public c(f fVar) {
        this.f347553d = fVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        f fVar = this.f347553d;
        if (((HashSet) fVar.f347561g).size() == 0) {
            return false;
        }
        on1.c cVar = fVar.f347559e;
        if (cVar != null) {
            try {
                cVar.we();
            } catch (RemoteException unused) {
                m2.e("MicroMsg.CDNDownloadClient", "check process active false", null);
                g0 g0Var = g0.INSTANCE;
                g0Var.idkeyStat(710L, 3L, 1L, false);
                fVar.getClass();
                if (System.currentTimeMillis() - fVar.f347558d > 120000) {
                    fVar.f347558d = System.currentTimeMillis();
                    Iterator it = ((HashSet) fVar.f347561g).iterator();
                    while (it.hasNext()) {
                        ((CDNTaskInfo) it.next()).f90127q = true;
                    }
                    fVar.d();
                    return true;
                }
                m2.j("MicroMsg.CDNDownloadClient", "dead twice in 1 min, something wrong must be happened", null);
                g0Var.idkeyStat(710L, 4L, 1L, false);
                Iterator it5 = ((HashSet) fVar.f347561g).iterator();
                while (it5.hasNext()) {
                    ((w) fVar.f347562h).a(((CDNTaskInfo) it5.next()).f90118e, 4, 204, null);
                }
                ((tn1.a) fVar.f347561g).clear();
                vn1.c cVarA = vn1.b.a();
                if (cVarA != null) {
                    cVarA.execSQL("CdnDownloadInfo", String.format("delete from %s", "CdnDownloadInfo"));
                }
                return false;
            }
        }
        return true;
    }
}
