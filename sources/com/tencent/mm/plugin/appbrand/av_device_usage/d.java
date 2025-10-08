package com.tencent.mm.plugin.appbrand.av_device_usage;

import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00040\u0004H\n\u00a2\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "kotlin.jvm.PlatformType", "params", "Lcom/tencent/mm/plugin/appbrand/av_device_usage/AVDeviceUsageClientService$MarkInUseParams;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
final class d<InputType, ResultType> implements com.tencent.mm.ipcinvoker.k0 {

    /* renamed from: a, reason: collision with root package name */
    public static final d f72282a = new d();

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        AVDeviceUsageClientService$MarkInUseParams aVDeviceUsageClientService$MarkInUseParams = (AVDeviceUsageClientService$MarkInUseParams) obj;
        IPCVoid iPCVoid = IPCVoid.f64407d;
        if (aVDeviceUsageClientService$MarkInUseParams == null) {
            m2.e("MicroMsg.AVDeviceUsageClientService", "IPCSyncInvokeTask.invoke, params is null", null);
        } else {
            q.f72322d.T(aVDeviceUsageClientService$MarkInUseParams.f72263d.f72274d, aVDeviceUsageClientService$MarkInUseParams.f72264e, aVDeviceUsageClientService$MarkInUseParams.f72265f);
        }
        return iPCVoid;
    }
}
