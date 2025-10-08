package com.tencent.mm.plugin.scanner.model;

import android.graphics.Point;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileFailedEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileResultEvent;
import com.tencent.qbar.QbarNative$QBarPoint;
import com.tencent.qbar.WxQBarResult;
import com.tencent.qbar.WxQbarNative$QBarReportMsg;
import dl.eq;
import dl.fq;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes13.dex */
public class t0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f149699d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f149700e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w80.s2 f149701f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f149702g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List f149703h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ u0 f149704i;

    public t0(u0 u0Var, List list, long j16, w80.s2 s2Var, List list2, List list3) {
        this.f149704i = u0Var;
        this.f149699d = list;
        this.f149700e = j16;
        this.f149701f = s2Var;
        this.f149702g = list2;
        this.f149703h = list3;
    }

    @Override // java.lang.Runnable
    public void run() {
        w80.s2 s2Var = this.f149701f;
        u0 u0Var = this.f149704i;
        long j16 = this.f149700e;
        List<WxQBarResult> list = this.f149699d;
        if (list == null || list.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecogQBarOfImageFileListener", "%d scan file no result", Long.valueOf(j16));
            if (((HashMap) u0Var.f149710a.f149722d).containsKey(Long.valueOf(j16))) {
                RecogQBarOfImageFileFailedEvent recogQBarOfImageFileFailedEvent = new RecogQBarOfImageFileFailedEvent();
                String str = (String) ((HashMap) u0Var.f149710a.f149722d).get(Long.valueOf(j16));
                eq eqVar = recogQBarOfImageFileFailedEvent.f52009g;
                eqVar.f212733a = str;
                boolean z16 = false;
                eqVar.f212734b = s2Var != null ? s2Var.f389772e : 0;
                if (s2Var != null && s2Var.f389773f) {
                    z16 = true;
                }
                eqVar.f212735c = z16;
                recogQBarOfImageFileFailedEvent.e();
                ((HashMap) u0Var.f149710a.f149722d).remove(Long.valueOf(j16));
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecogQBarOfImageFileListener", "%d scan file get %d results ", Long.valueOf(j16), Integer.valueOf(list.size()));
        RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent = new RecogQBarOfImageFileResultEvent();
        if (((HashMap) u0Var.f149710a.f149722d).containsKey(Long.valueOf(j16))) {
            String str2 = (String) ((HashMap) u0Var.f149710a.f149722d).get(Long.valueOf(j16));
            fq fqVar = recogQBarOfImageFileResultEvent.f52010g;
            fqVar.f212846a = str2;
            Point point = s2Var.f389771d;
            if (point != null) {
                fqVar.f212852g = point.x;
                fqVar.f212853h = point.y;
            }
            fqVar.f212857l = s2Var.f389773f;
            fqVar.f212856k = s2Var.f389772e;
            fqVar.f212847b = new ArrayList();
            fqVar.f212849d = new ArrayList();
            fqVar.f212851f = new ArrayList();
            fqVar.f212848c = new ArrayList();
            fqVar.f212850e = new ArrayList();
            fqVar.f212854i = new ArrayList();
            fqVar.f212855j = new ArrayList();
            fqVar.f212858m = new ArrayList();
            for (WxQBarResult wxQBarResult : list) {
                fqVar.f212847b.add(wxQBarResult.f237465f);
                fqVar.f212849d.add(wxQBarResult.f237464e);
                fqVar.f212851f.add(Integer.valueOf(wxQBarResult.f237468i));
                fqVar.f212848c.add(Integer.valueOf(com.tencent.mm.plugin.scanner.i1.a(wxQBarResult.f237464e)));
            }
            List list2 = this.f149702g;
            if (list2 != null && !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    fqVar.f212850e.add(Integer.valueOf(((WxQbarNative$QBarReportMsg) it.next()).qrcodeVersion));
                }
            }
            List<QbarNative$QBarPoint> list3 = this.f149703h;
            if (list3 != null && !list3.isEmpty()) {
                for (QbarNative$QBarPoint qbarNative$QBarPoint : list3) {
                    if (qbarNative$QBarPoint != null) {
                        float fMax = Math.max(0.0f, (((qbarNative$QBarPoint.f201847x0 + qbarNative$QBarPoint.f201848x1) + qbarNative$QBarPoint.f201849x2) + qbarNative$QBarPoint.f201850x3) / 4.0f);
                        float fMax2 = Math.max(0.0f, (((qbarNative$QBarPoint.f201851y0 + qbarNative$QBarPoint.f201852y1) + qbarNative$QBarPoint.f201853y2) + qbarNative$QBarPoint.f201854y3) / 4.0f);
                        fqVar.f212854i.add(Float.valueOf(fMax));
                        fqVar.f212855j.add(Float.valueOf(fMax2));
                        if (fqVar.f212852g > 0 && fqVar.f212853h > 0) {
                            float fMin = Math.min(qbarNative$QBarPoint.f201849x2, qbarNative$QBarPoint.f201850x3);
                            float fMin2 = Math.min(qbarNative$QBarPoint.f201851y0, qbarNative$QBarPoint.f201854y3);
                            float fMax3 = Math.max(qbarNative$QBarPoint.f201847x0, qbarNative$QBarPoint.f201848x1);
                            float fMax4 = Math.max(qbarNative$QBarPoint.f201852y1, qbarNative$QBarPoint.f201853y2);
                            int i16 = fqVar.f212852g;
                            int i17 = fqVar.f212853h;
                            fqVar.f212858m.add(Float.valueOf(fMin / i16));
                            fqVar.f212858m.add(Float.valueOf(fMin2 / i17));
                            fqVar.f212858m.add(Float.valueOf(fMax3 / i16));
                            fqVar.f212858m.add(Float.valueOf(fMax4 / i17));
                        }
                    }
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecogQBarOfImageFileListener", "mFileScanCallback result:%d codeName:%d codeType:%d codeVersion:$d codePointCenterX:%d codePointCenterY:%d", Integer.valueOf(fqVar.f212847b.size()), Integer.valueOf(fqVar.f212849d.size()), Integer.valueOf(fqVar.f212848c.size()), Integer.valueOf(fqVar.f212850e.size()), Integer.valueOf(fqVar.f212854i.size()), Integer.valueOf(fqVar.f212855j.size()));
            recogQBarOfImageFileResultEvent.e();
            ((HashMap) u0Var.f149710a.f149722d).remove(Long.valueOf(j16));
        }
    }
}
