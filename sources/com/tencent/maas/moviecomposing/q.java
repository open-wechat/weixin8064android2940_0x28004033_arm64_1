package com.tencent.maas.moviecomposing;

import com.tencent.maas.moviecomposing.ExportSessionCallback$ExportSessionCallbackArg;
import com.tencent.mm.sdk.platformtools.m2;
import rq0.o4;

/* loaded from: classes6.dex */
public class q extends ExportSessionCallback$BaseCallback {

    /* renamed from: a */
    public final m f29961a;

    public q(ExportSession exportSession, m mVar) {
        super(exportSession);
        this.f29961a = mVar;
    }

    @Override // com.tencent.maas.moviecomposing.ExportSessionCallback$BaseCallback
    public void onInvoke(ExportSession exportSession, Object obj) {
        ExportSessionCallback$ExportSessionCallbackArg.OnExportStartedArgs onExportStartedArgs = (ExportSessionCallback$ExportSessionCallbackArg.OnExportStartedArgs) obj;
        m mVar = this.f29961a;
        if (mVar == null || onExportStartedArgs == null) {
            return;
        }
        o4 o4Var = (o4) mVar;
        o4Var.f348215a.f292775d = onExportStartedArgs.totalFrameCount;
        m2.j("MovieComp.MainComposingUIC", "startExporting: onStarted", null);
        sq0.e eVar = o4Var.f348216b.f347828p0;
        eVar.getClass();
        eVar.a(sq0.c.f357917g);
    }
}
