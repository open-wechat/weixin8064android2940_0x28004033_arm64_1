package com.tencent.maas.moviecomposing;

import com.tencent.maas.instamovie.base.MJError;
import com.tencent.maas.moviecomposing.ExportSessionCallback$ExportSessionCallbackArg;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import rq0.q4;

/* loaded from: classes6.dex */
public class o extends ExportSessionCallback$BaseCallback {

    /* renamed from: a */
    public final k f29959a;

    public o(ExportSession exportSession, k kVar) {
        super(exportSession);
        this.f29959a = kVar;
    }

    @Override // com.tencent.maas.moviecomposing.ExportSessionCallback$BaseCallback
    public void onInvoke(ExportSession exportSession, Object obj) {
        ExportSessionCallback$ExportSessionCallbackArg.OnExportCompleteArgs onExportCompleteArgs = (ExportSessionCallback$ExportSessionCallbackArg.OnExportCompleteArgs) obj;
        k kVar = this.f29959a;
        if (kVar == null || onExportCompleteArgs == null) {
            return;
        }
        String str = onExportCompleteArgs.checksum;
        boolean z16 = onExportCompleteArgs.isSoftwareEncoding;
        MJError mJError = onExportCompleteArgs.error;
        m2.j("MovieComp.MainComposingUIC", "startExporting: onComplete, checksum:" + str + ", isSoftwareEncoding:" + z16 + ", error:" + mJError, null);
        Result.Companion companion = Result.INSTANCE;
        ((kotlinx.coroutines.r) ((q4) kVar).f348279a).resumeWith(Result.m311constructorimpl(new oh5.o(str, Boolean.valueOf(z16), mJError)));
    }
}
