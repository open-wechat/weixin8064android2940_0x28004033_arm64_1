package ss3;

import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public static final j f358789a = new j(null);

    /* renamed from: b, reason: collision with root package name */
    public static final Map f358790b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    public static ut3.a f358791c;

    public static final void a() {
        SnsMethodCalculate.markStartTimeMs("createChannel", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdToolsIPCProxy");
        j jVar = f358789a;
        SnsMethodCalculate.markStartTimeMs("createChannel", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdToolsIPCProxy$Companion");
        st3.a aVar = new st3.a();
        aVar.d(new h());
        aVar.c(i.f358788d);
        ut3.a aVarA = aVar.a();
        SnsMethodCalculate.markStartTimeMs("access$setIpcRequester$cp", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdToolsIPCProxy");
        f358791c = aVarA;
        SnsMethodCalculate.markEndTimeMs("access$setIpcRequester$cp", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdToolsIPCProxy");
        SnsMethodCalculate.markStartTimeMs("access$getIpcRequester$cp", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdToolsIPCProxy");
        ut3.a aVar2 = f358791c;
        SnsMethodCalculate.markEndTimeMs("access$getIpcRequester$cp", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdToolsIPCProxy");
        if (aVar2 != null) {
            ((vt3.b) aVar2).c(new Bundle());
        }
        SnsMethodCalculate.markStartTimeMs("access$getIpcRequester$cp", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdToolsIPCProxy");
        ut3.a aVar3 = f358791c;
        SnsMethodCalculate.markEndTimeMs("access$getIpcRequester$cp", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdToolsIPCProxy");
        if (aVar3 == null) {
            jVar.a();
            m2.e("AdToolsIPCProxy", "the ipc request object is null, please check the log to find the reason!", null);
        }
        SnsMethodCalculate.markEndTimeMs("createChannel", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdToolsIPCProxy$Companion");
        SnsMethodCalculate.markEndTimeMs("createChannel", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdToolsIPCProxy");
    }

    public static final void b(String className, di5.l processor) {
        SnsMethodCalculate.markStartTimeMs("injectProcessor", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdToolsIPCProxy");
        SnsMethodCalculate.markStartTimeMs("injectProcessor", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdToolsIPCProxy$Companion");
        kotlin.jvm.internal.o.g(className, "className");
        kotlin.jvm.internal.o.g(processor, "processor");
        SnsMethodCalculate.markStartTimeMs("access$getProcessors$cp", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdToolsIPCProxy");
        Map map = f358790b;
        SnsMethodCalculate.markEndTimeMs("access$getProcessors$cp", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdToolsIPCProxy");
        map.put(className, processor);
        SnsMethodCalculate.markEndTimeMs("injectProcessor", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdToolsIPCProxy$Companion");
        SnsMethodCalculate.markEndTimeMs("injectProcessor", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdToolsIPCProxy");
    }
}
