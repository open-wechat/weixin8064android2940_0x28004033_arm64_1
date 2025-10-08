package com.tencent.mm.ui.report;

import com.tencent.mm.storage.i8;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;
import lq1.v;

/* loaded from: classes13.dex */
public final class y {

    /* renamed from: a */
    public static final y f196550a;

    /* renamed from: c */
    public static final Map f196551c;

    static {
        y yVar = new y();
        f196550a = yVar;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        concurrentHashMap.put(l.f196537d, new n0(yVar));
        concurrentHashMap.put(l.f196538e, new o0(yVar));
        concurrentHashMap.put(l.f196539f, new p0(yVar));
        concurrentHashMap.put(l.f196540g, new q0(yVar));
        concurrentHashMap.put(l.f196541h, new r0(yVar));
        concurrentHashMap.put(l.f196542i, new s0(yVar));
        concurrentHashMap.put(l.f196543m, new t0(yVar));
        concurrentHashMap.put(l.f196544n, new u0(yVar));
        concurrentHashMap.put(l.f196545o, new v0(yVar));
        concurrentHashMap.put(l.f196546p, new l0(yVar));
        concurrentHashMap.put(l.f196547q, new m0(yVar));
        f196551c = concurrentHashMap;
    }

    public final v a() {
        return (v) bv4.n0.c(v.class);
    }

    public final HashMap b(k filePreviewReportParams) {
        int i16;
        o.g(filePreviewReportParams, "filePreviewReportParams");
        HashMap map = new HashMap();
        i8 i8Var = filePreviewReportParams.f196525a;
        int i17 = 1;
        if (i8Var.c2() == 0) {
            m[] mVarArr = m.f196549d;
            i16 = 1;
        } else {
            m[] mVarArr2 = m.f196549d;
            i16 = 2;
        }
        map.put("upload_download_source", Integer.valueOf(i16));
        map.put("file_extension", filePreviewReportParams.f196526b);
        map.put("msgsvrid", Long.valueOf(i8Var.P0()));
        if (i8Var.J0() == 1) {
            c[] cVarArr = c.f196459d;
        } else {
            c[] cVarArr2 = c.f196459d;
            i17 = 2;
        }
        map.put("send_source", Integer.valueOf(i17));
        map.put("data_item_Id", filePreviewReportParams.f196527c);
        map.put("msg_client_id", i8Var.V0() + '_' + i8Var.getMsgId());
        return map;
    }

    public final void c(l type, k filePreviewReportParams) {
        o.g(type, "type");
        o.g(filePreviewReportParams, "filePreviewReportParams");
        ah0.v.N("MicroMsg.File.FilePreviewReporter", new k0(type, filePreviewReportParams));
    }
}
