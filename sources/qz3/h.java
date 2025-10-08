package qz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f341233d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f341234e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f341233d = str;
        this.f341234e = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveImageDownloadUtil$addTask$1");
        h hVar = new h(this.f341233d, this.f341234e, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveImageDownloadUtil$addTask$1");
        return hVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveImageDownloadUtil$addTask$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveImageDownloadUtil$addTask$1");
        h hVar = (h) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        hVar.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveImageDownloadUtil$addTask$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveImageDownloadUtil$addTask$1");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveImageDownloadUtil$addTask$1");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        HashMap mapA = l.a();
        String str = this.f341233d;
        String str2 = this.f341234e;
        mapA.put(str, str2);
        m2.j("MicroMsg.ImproveImageDownloadUtil", "addTask feedMediaId:" + str + " task id:" + str2, null);
        SnsMethodCalculate.markStartTimeMs("access$getCancelTask$p", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveImageDownloadUtil");
        HashMap map = l.f341238b;
        SnsMethodCalculate.markEndTimeMs("access$getCancelTask$p", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveImageDownloadUtil");
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (kotlin.jvm.internal.o.b(entry.getKey(), str2)) {
                it.remove();
                ((de5.c) entry.getValue()).cancel(true);
                m2.j("MicroMsg.ImproveImageDownloadUtil", "cancel task id:" + str2, null);
            }
        }
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveImageDownloadUtil$addTask$1");
        return f0Var;
    }
}
