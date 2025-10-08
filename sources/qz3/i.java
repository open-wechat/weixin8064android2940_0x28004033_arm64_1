package qz3;

import android.os.HandlerThread;
import bv4.n0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import xv.z;

/* loaded from: classes3.dex */
public final class i extends vh5.l implements di5.p {
    public i(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveImageDownloadUtil$onDestroy$1");
        i iVar = new i(continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveImageDownloadUtil$onDestroy$1");
        return iVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveImageDownloadUtil$onDestroy$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveImageDownloadUtil$onDestroy$1");
        i iVar = (i) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        iVar.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveImageDownloadUtil$onDestroy$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveImageDownloadUtil$onDestroy$1");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveImageDownloadUtil$onDestroy$1");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m2.j("MicroMsg.ImproveImageDownloadUtil", "downloadingTask size:" + l.a().size(), null);
        for (Map.Entry entry : l.a().entrySet()) {
            m2.j("MicroMsg.ImproveImageDownloadUtil", "exec removeTask task id2:" + ((String) entry.getValue()), null);
            ((wv.l) ((z) n0.c(z.class))).ga((String) entry.getValue());
        }
        l.a().clear();
        SnsMethodCalculate.markStartTimeMs("access$getCancelTask$p", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveImageDownloadUtil");
        HashMap map = l.f341238b;
        SnsMethodCalculate.markEndTimeMs("access$getCancelTask$p", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveImageDownloadUtil");
        map.clear();
        SnsMethodCalculate.markStartTimeMs("access$getThread$p", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveImageDownloadUtil");
        HandlerThread handlerThread = l.f341239c;
        SnsMethodCalculate.markEndTimeMs("access$getThread$p", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveImageDownloadUtil");
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveImageDownloadUtil$onDestroy$1");
        return f0Var;
    }
}
