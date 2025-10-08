package com.tencent.mm.plugin.game.model.silent_download;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.plugin.downloader.model.i1;
import com.tencent.mm.plugin.downloader.model.m0;
import com.tencent.mm.sdk.platformtools.m2;
import gx.p1;
import hx.q1;
import vt2.s1;

/* loaded from: classes9.dex */
public class l implements i1 {
    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void b(long j16, int i16, boolean z16) {
        m2.j("MicroMsg.GameSilentDownloadCallback", "onTaskFailed, errCode:%d", Integer.valueOf(i16));
        if (i16 != 104) {
            ((p1) ((q1) n0.c(q1.class))).getClass();
            os1.a aVarC = m0.c(j16);
            if (aVarC == null || !aVarC.field_autoDownload) {
                return;
            }
            u.c(aVarC.field_appId, 1, i16);
            s(aVarC.field_appId);
        }
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void f(long j16, String str, boolean z16) {
        m2.j("MicroMsg.GameSilentDownloadCallback", "onTaskFinished", null);
        ((p1) ((q1) n0.c(q1.class))).getClass();
        os1.a aVarC = m0.c(j16);
        if (aVarC == null || !aVarC.field_autoDownload) {
            return;
        }
        u.c(aVarC.field_appId, 0, 0);
        s(aVarC.field_appId);
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void l(long j16) {
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void n(long j16, String str, long j17, long j18) {
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void o(long j16, String str) {
        t("onTaskResumed", j16, true);
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void p(long j16) {
        t("onTaskPaused", j16, false);
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void q(long j16, String str) {
        t("onTaskStarted", j16, true);
    }

    @Override // com.tencent.mm.plugin.downloader.model.g1
    public void r(long j16) {
        m2.j("MicroMsg.GameSilentDownloadCallback", "onTaskRemoved", null);
        ((p1) ((q1) n0.c(q1.class))).getClass();
        os1.a aVarC = m0.c(j16);
        if (aVarC == null || !aVarC.field_autoDownload) {
            return;
        }
        u.c(aVarC.field_appId, 2, 0);
        s(aVarC.field_appId);
    }

    public final void s(String str) {
        n nVar = new n();
        nVar.field_appId = str;
        m2.j("MicroMsg.GameSilentDownloadCallback", "removeSilentDownloadTask, appid:%s, ret:%b", str, Boolean.valueOf(((com.tencent.mm.plugin.game.p1) ((s1) n0.c(s1.class))).Ca().delete(nVar, new String[0])));
    }

    public final void t(String str, long j16, boolean z16) {
        n nVarX0;
        m2.j("MicroMsg.GameSilentDownloadCallback", str, null);
        ((p1) ((q1) n0.c(q1.class))).getClass();
        os1.a aVarC = m0.c(j16);
        if (aVarC != null && TextUtils.equals(str, "onTaskStarted") && (nVarX0 = ((com.tencent.mm.plugin.game.p1) ((s1) n0.c(s1.class))).Ca().x0(aVarC.field_appId)) != null) {
            td0.a.a().b(12, nVarX0.field_appId, "ok", 0L);
        }
        if (aVarC == null || !aVarC.field_autoDownload) {
            return;
        }
        m2.j("MicroMsg.GameSilentDownloadCallback", "%s. appid:%s, ret:%b", str, aVarC.field_appId, Boolean.valueOf(((com.tencent.mm.plugin.game.p1) ((s1) n0.c(s1.class))).Ca().S0(aVarC.field_appId, z16)));
    }
}
