package com.tencent.maas.moviecomposing;

import com.tencent.maas.instamovie.base.MJError;
import com.tencent.maas.moviecomposing.ExportSessionCallback$ExportSessionCallbackArg;
import com.tencent.mm.sdk.platformtools.m2;
import rq0.c5;
import rq0.m4;

/* loaded from: classes6.dex */
public class n extends ExportSessionCallback$BaseCallback {

    /* renamed from: a */
    public final j f29958a;

    public n(ExportSession exportSession, j jVar) {
        super(exportSession);
        this.f29958a = jVar;
    }

    @Override // com.tencent.maas.moviecomposing.ExportSessionCallback$BaseCallback
    public void onInvoke(ExportSession exportSession, Object obj) {
        MJError.MaasEC maasEC;
        ExportSessionCallback$ExportSessionCallbackArg.CompleteArg completeArg = (ExportSessionCallback$ExportSessionCallbackArg.CompleteArg) obj;
        j jVar = this.f29958a;
        if (jVar == null || completeArg == null) {
            return;
        }
        MJError mJError = completeArg.error;
        m4 m4Var = (m4) jVar;
        StringBuilder sb6 = new StringBuilder("startExporting: cancelExporting errorCode ");
        sb6.append((mJError == null || (maasEC = mJError.f29625ec) == null) ? null : Integer.valueOf(maasEC.getErrorCode()));
        sb6.append(" message ");
        sb6.append(mJError != null ? mJError.message : null);
        sb6.append(' ');
        m2.j("MovieComp.MainComposingUIC", sb6.toString(), null);
        c5.a4(m4Var.f348137a, m4Var.f348138b);
    }
}
