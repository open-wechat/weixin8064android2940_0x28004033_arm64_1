package com.tencent.mm.pluginsdk.res.downloader.model;

import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.s2;
import java.util.List;

/* loaded from: classes8.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f179401d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f179402e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f179403f;

    public q(s sVar, List list, v vVar, String str) {
        this.f179401d = list;
        this.f179402e = vVar;
        this.f179403f = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (h hVar : this.f179401d) {
            hVar.getClass();
            boolean z16 = x8.f182599a;
            if ("CheckResUpdate".equals(this.f179402e.f179429f)) {
                com.tencent.mm.pluginsdk.res.downloader.checkresupdate.e eVar = (com.tencent.mm.pluginsdk.res.downloader.checkresupdate.e) hVar;
                StringBuilder sb6 = new StringBuilder("networkEventListener.onComplete, urlkey = ");
                String str = this.f179403f;
                sb6.append(str);
                m2.j("MicroMsg.ResDownloader.CheckResUpdateHelper", sb6.toString(), null);
                l0 l0Var = j0.f179380a;
                n0 n0VarE = l0Var.e(str);
                if (n0VarE != null) {
                    com.tencent.mm.pluginsdk.res.downloader.checkresupdate.e0.a(n0VarE.field_reportId, 10L);
                    com.tencent.mm.pluginsdk.res.downloader.checkresupdate.e0.a(n0VarE.field_reportId, 15L);
                    com.tencent.mm.pluginsdk.res.downloader.checkresupdate.e0.e(n0VarE.field_resType, n0VarE.field_subType, x8.O(n0VarE.field_fileVersion, 0), (int) n0VarE.field_reportId, 77);
                    if ((!n0VarE.field_fileCompress || n0VarE.field_fileEncrypt) && n0VarE.field_fileUpdated) {
                        com.tencent.mm.pluginsdk.res.downloader.checkresupdate.d0 d0Var = n0VarE.field_maxRetryTimes > n0VarE.field_retryTimes ? com.tencent.mm.pluginsdk.res.downloader.checkresupdate.d0.RETRY_SUCC : com.tencent.mm.pluginsdk.res.downloader.checkresupdate.d0.SUCC;
                        int i16 = n0VarE.field_resType;
                        int i17 = n0VarE.field_subType;
                        String str2 = n0VarE.field_url;
                        int iO = x8.O(n0VarE.field_fileVersion, 0);
                        String str3 = n0VarE.field_groupId2;
                        if (str3 == null) {
                            str3 = "";
                        }
                        com.tencent.mm.pluginsdk.res.downloader.checkresupdate.e0.c(i16, i17, str2, iO, d0Var, true, str3.equals("NewXml"), false, n0VarE.field_sampleId);
                    }
                    if (n0VarE.field_fileCompress || n0VarE.field_fileEncrypt) {
                        m2.j("MicroMsg.ResDownloader.CheckResUpdateHelper", "networkEventListener, addDecryptRequest", null);
                        eVar.f179269a.a(n0VarE);
                    } else {
                        CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent = new CheckResUpdateCacheFileEvent();
                        String str4 = n0VarE.field_filePath;
                        s2 s2Var = checkResUpdateCacheFileEvent.f51400g;
                        s2Var.f214048c = str4;
                        s2Var.f214051f = n0VarE.field_originalMd5;
                        s2Var.f214050e = n0VarE.field_fileUpdated;
                        s2Var.f214049d = x8.O(n0VarE.field_fileVersion, 0);
                        s2Var.f214046a = n0VarE.field_resType;
                        s2Var.f214047b = n0VarE.field_subType;
                        l0Var.f179386d.post(new com.tencent.mm.pluginsdk.res.downloader.checkresupdate.d(eVar, checkResUpdateCacheFileEvent));
                        n0VarE.field_fileUpdated = false;
                        l0Var.g(n0VarE, true);
                    }
                }
            }
        }
    }
}
