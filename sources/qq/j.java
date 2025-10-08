package qq;

import ah0.v;
import bv4.n0;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.feature.emoji.api.t6;
import com.tencent.mm.feature.emoji.f4;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import ru1.m;

/* loaded from: classes4.dex */
public final class j {

    /* renamed from: a */
    public final ArrayList f338868a = new ArrayList();

    /* renamed from: b */
    public boolean f338869b;

    /* renamed from: c */
    public c f338870c;

    public static final void a(j jVar) {
        if (jVar.f338869b) {
            m2.j("EmoticonThumbImageMgr", "mgr is busy.", null);
            return;
        }
        ArrayList arrayList = jVar.f338868a;
        if (arrayList.isEmpty()) {
            m2.j("EmoticonThumbImageMgr", "all task finished.", null);
            return;
        }
        boolean z16 = false;
        Object obj = arrayList.get(0);
        o.f(obj, "get(...)");
        c cVar = (c) obj;
        arrayList.remove(0);
        jVar.f338869b = true;
        jVar.f338870c = cVar;
        String str = cVar.f338851a;
        if (!x8.K0(str)) {
            IEmojiInfo iEmojiInfo = cVar.f338852b;
            if (x8.D0(str, iEmojiInfo.getMd5())) {
                String strD = jVar.d(iEmojiInfo);
                if (strD != null) {
                    if (strD.length() > 0) {
                        v.V(new e(jVar, strD));
                        return;
                    }
                }
                k kVarE = jVar.e(iEmojiInfo);
                if (!(kVarE.f338871a.length() > 0)) {
                    m2.j("EmoticonThumbImageMgr", "no thumb url available. start download origin emoticon. md5: " + str, null);
                    jVar.c(iEmojiInfo);
                    return;
                }
                t6 t6Var = (t6) n0.c(t6.class);
                String md52 = iEmojiInfo.getMd5();
                o.f(md52, "getMd5(...)");
                String strSa = ((f4) t6Var).sa(md52, kVarE.f338871a);
                if (w6.k(strSa)) {
                    m2.j("EmoticonThumbImageMgr", "get existing external downloaded thumb path. md5: " + iEmojiInfo.getMd5(), null);
                    v.V(new e(jVar, strSa));
                    return;
                }
                b bVar = new b(cVar.f338851a, kVarE.f338871a, kVarE.f338872b, strSa, new i(cVar, jVar, strSa, kVarE));
                String str2 = bVar.f338847b;
                boolean zK0 = x8.K0(str2);
                String str3 = bVar.f338849d;
                if (!zK0 && !x8.K0(str3)) {
                    z16 = true;
                }
                if (!z16) {
                    m2.s("EmoticonThumbImageCdnDownloader", "invalid download task. md5: " + bVar.f338846a, null);
                    bVar.a();
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                CdnLogic.C2CDownloadRequest c2CDownloadRequest = new CdnLogic.C2CDownloadRequest();
                c2CDownloadRequest.queueTimeoutSeconds = 60;
                c2CDownloadRequest.transforTimeoutSeconds = 60;
                c2CDownloadRequest.taskStartTime = jCurrentTimeMillis;
                c2CDownloadRequest.fileKey = bVar.b();
                c2CDownloadRequest.url = str2;
                c2CDownloadRequest.setSavePath(str3);
                if (CdnLogic.startHttpsDownload(c2CDownloadRequest, new a(bVar)) != 0) {
                    bVar.a();
                    return;
                }
                return;
            }
        }
        m2.e("EmoticonThumbImageMgr", "try get thumb for empty or invalid md5", null);
        jVar.b();
    }

    public final void b() {
        g0.INSTANCE.idkeyStat(96L, 61L, 1L, false);
        v.V(new d(this));
    }

    public final void c(IEmojiInfo iEmojiInfo) {
        boolean z16 = true;
        if (x8.K0(iEmojiInfo.k0()) && ((x8.K0(iEmojiInfo.O1()) || x8.K0(iEmojiInfo.getAesKey())) && ((x8.K0(iEmojiInfo.d0()) || x8.K0(iEmojiInfo.getAesKey())) && (x8.K0(iEmojiInfo.A0()) || x8.K0(iEmojiInfo.getAuthKey()))))) {
            z16 = false;
        }
        if (z16) {
            ((f4) ((t6) n0.c(t6.class))).ga(iEmojiInfo, new g(iEmojiInfo, this));
        } else {
            String md52 = iEmojiInfo.getMd5();
            if (md52 == null) {
                md52 = "";
            }
            m2.e("EmoticonThumbImageMgr", "emojiInfo can not cdn download. return for safety. md5:".concat(md52), null);
            g0.INSTANCE.idkeyStat(96L, 60L, 1L, false);
            b();
        }
    }

    public final String d(IEmojiInfo iEmojiInfo) {
        String strI0 = iEmojiInfo.i0();
        if (w6.k(strI0)) {
            m2.j("EmoticonThumbImageMgr", "get existing cover path. md5: " + iEmojiInfo.getMd5(), null);
            return strI0;
        }
        t6 t6Var = (t6) n0.c(t6.class);
        String md52 = iEmojiInfo.getMd5();
        o.f(md52, "getMd5(...)");
        String strMa = ((f4) t6Var).ma(md52);
        if (w6.k(strMa)) {
            m2.j("EmoticonThumbImageMgr", "get existing external generated thumb path. md5: " + iEmojiInfo.getMd5(), null);
            return strMa;
        }
        t6 t6Var2 = (t6) n0.c(t6.class);
        String md53 = iEmojiInfo.getMd5();
        o.f(md53, "getMd5(...)");
        ((f4) t6Var2).getClass();
        String str = m.g() + md53 + "_thumb";
        if (!w6.k(str)) {
            return null;
        }
        m2.j("EmoticonThumbImageMgr", "get existing external generated thumb path. md5: " + iEmojiInfo.getMd5(), null);
        return str;
    }

    public final k e(IEmojiInfo iEmojiInfo) {
        k kVar = new k();
        if (!x8.K0(iEmojiInfo.M())) {
            m2.j("EmoticonThumbImageMgr", "get store thumb url. md5: " + iEmojiInfo.getMd5(), null);
            String strM = iEmojiInfo.M();
            o.f(strM, "getThumbUrl(...)");
            kVar.f338871a = strM;
            return kVar;
        }
        if (!x8.K0(iEmojiInfo.F1())) {
            m2.j("EmoticonThumbImageMgr", "get generated thumb url. md5: " + iEmojiInfo.getMd5(), null);
            String strF1 = iEmojiInfo.F1();
            o.f(strF1, "getGeneratedBusinessThumbUrl(...)");
            kVar.f338871a = strF1;
            String aesKey = iEmojiInfo.getAesKey();
            o.f(aesKey, "getAesKey(...)");
            kVar.f338872b = aesKey;
        }
        return kVar;
    }
}
