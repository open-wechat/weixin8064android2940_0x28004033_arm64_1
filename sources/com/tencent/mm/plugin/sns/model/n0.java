package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes4.dex */
public class n0 implements com.tencent.mm.modelbase.j1 {
    @Override // com.tencent.mm.modelbase.j1
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.model.DownloadManagerOnSceneEnd");
        m0 m0VarZb = l4.Zb();
        m0VarZb.getClass();
        SnsMethodCalculate.markStartTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.model.DownloadManager");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DownloadManager", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str + " type = " + n1Var.getType() + " @" + m0VarZb.hashCode(), null);
        if (n1Var.getType() != 208) {
            SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.model.DownloadManager");
        } else {
            o2 o2Var = (o2) n1Var;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DownloadManager", "[%s][media:%s]NetSceneSnsDownload download finish type:%d code:%d", "[image-flow]", o2Var.K(), Integer.valueOf(i16), Integer.valueOf(i17));
            String mediaId = o2Var.K();
            gx3.r0 r0Var = gx3.r0.f256900a;
            SnsMethodCalculate.markStartTimeMs("netSceneSnsDownloadFinish", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
            kotlin.jvm.internal.o.g(mediaId, "mediaId");
            ah0.v.N("SnsImageLoadReporter", new gx3.f0(mediaId, i16, i17));
            SnsMethodCalculate.markEndTimeMs("netSceneSnsDownloadFinish", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
            Set set = m0VarZb.f154689j;
            if (i16 == 0 && i17 == 0) {
                if (n1Var.getType() == 208) {
                    Iterator it = ((CopyOnWriteArraySet) set).iterator();
                    while (it.hasNext()) {
                        h0 h0Var = (h0) it.next();
                        if (h0Var != null) {
                            if (o2Var.L() == 3) {
                                h0Var.onSetbg();
                            } else if (o2Var.L() == 1 || o2Var.L() == 5 || o2Var.L() == 7) {
                                h0Var.onThumbFinish(o2Var.K());
                            } else if (o2Var.L() == 2 || o2Var.L() == 10 || o2Var.L() == 11 || o2Var.L() == 8) {
                                h0Var.onImageFinish(o2Var.K(), o2Var.L(), true);
                            }
                        }
                    }
                }
                SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.model.DownloadManager");
            } else {
                if (o2Var.L() == 2 || o2Var.L() == 10 || o2Var.L() == 11 || o2Var.L() == 8) {
                    Iterator it5 = ((CopyOnWriteArraySet) set).iterator();
                    while (it5.hasNext()) {
                        h0 h0Var2 = (h0) it5.next();
                        if (h0Var2 != null) {
                            h0Var2.onImageFinish(o2Var.K(), o2Var.L(), false);
                        }
                    }
                }
                SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.model.DownloadManager");
            }
        }
        SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.model.DownloadManagerOnSceneEnd");
    }
}
