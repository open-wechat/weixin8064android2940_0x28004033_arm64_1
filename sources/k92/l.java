package k92;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v0;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.w6;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import xv.z;

/* loaded from: classes3.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public static final l f287819a = new l();

    public final Object a(String str, String str2, Continuation continuation) {
        dm.i iVar;
        m2.j("Finder.FinderLivePagLoader", "loadPag url:" + str + ", path:" + str2, null);
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        if (w6.k(str2)) {
            m2.j("Finder.FinderLivePagLoader", "fileExist", null);
            Result.Companion companion = Result.INSTANCE;
            rVar.resumeWith(Result.m311constructorimpl(new h(str2)));
        } else {
            try {
                iVar = new dm.i();
                iVar.f214947d = "task_FinderCdnDownloader";
                String host = new URL(str).getHost();
                int iF = com.tencent.mm.network.n.f(host, false, new ArrayList());
                int iF2 = com.tencent.mm.network.n.f(host, true, new ArrayList());
                char[] cArr = z2.f182641a;
                iVar.field_mediaId = z2.b(str.getBytes());
                iVar.f214940u1 = str;
                iVar.f214941v1 = host;
                iVar.f214943x1 = str2;
                iVar.A1 = iF;
                iVar.B1 = iF2;
                iVar.C1 = false;
                iVar.D1 = "" + v0.f182545a.c();
                iVar.E1 = "";
                iVar.G1 = 150;
                iVar.H1 = 20201;
                m2.j("Finder.FinderLivePagLoader", "attachPagTaskInfo mediaId:" + iVar.field_mediaId + " imageUrl:" + str, null);
            } catch (MalformedURLException e16) {
                m2.n("Finder.FinderLivePagLoader", e16, "", new Object[0]);
                m2.s("Finder.FinderLivePagLoader", "attachPagTaskInfo fail:" + e16, null);
                iVar = null;
            }
            if (iVar == null) {
                Result.Companion companion2 = Result.INSTANCE;
                rVar.resumeWith(Result.m311constructorimpl(new g(10000)));
            } else {
                iVar.f214949f = new dm.d(new j(str2, rVar));
                if (((wv.l) ((z) n0.c(z.class))).aa(iVar)) {
                    rVar.l(new k(iVar));
                } else {
                    m2.j("Finder.FinderLivePagLoader", "addRecvTask failed.", null);
                    Result.Companion companion3 = Result.INSTANCE;
                    rVar.resumeWith(Result.m311constructorimpl(new g(10001)));
                }
            }
        }
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }
}
