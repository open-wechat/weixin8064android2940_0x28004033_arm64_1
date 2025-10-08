package com.tencent.maas.moviecomposing;

import com.tencent.maas.moviecomposing.ExportSessionCallback$ExportSessionCallbackArg;
import com.tencent.mm.sdk.platformtools.m2;
import rq0.b5;
import rq0.c5;
import rq0.p4;

/* loaded from: classes6.dex */
public class p extends ExportSessionCallback$BaseCallback {

    /* renamed from: a */
    public final l f29960a;

    public p(ExportSession exportSession, l lVar, boolean z16) {
        super(exportSession, z16);
        this.f29960a = lVar;
    }

    @Override // com.tencent.maas.moviecomposing.ExportSessionCallback$BaseCallback
    public void onInvoke(ExportSession exportSession, Object obj) {
        ExportSessionCallback$ExportSessionCallbackArg.OnExportProgressArgs onExportProgressArgs = (ExportSessionCallback$ExportSessionCallbackArg.OnExportProgressArgs) obj;
        l lVar = this.f29960a;
        if (lVar == null || onExportProgressArgs == null) {
            return;
        }
        int i16 = (int) ((onExportProgressArgs.frameIndex / r4.f348246a.f292775d) * 100);
        m2.j("MovieComp.MainComposingUIC", "startExporting: onProgress progress " + i16, null);
        c5 c5Var = ((p4) lVar).f348247b;
        sq0.e eVar = c5Var.f347828p0;
        eVar.getClass();
        eVar.a(sq0.c.f357918h);
        c5Var.v4(new b5(c5Var, i16, null));
    }
}
