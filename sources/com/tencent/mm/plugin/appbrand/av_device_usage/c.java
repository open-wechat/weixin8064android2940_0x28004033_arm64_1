package com.tencent.mm.plugin.appbrand.av_device_usage;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00040\u0004H\n\u00a2\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lcom/tencent/mm/ipcinvoker/type/IPCBoolean;", "kotlin.jvm.PlatformType", "parcelableScene", "Lcom/tencent/mm/plugin/appbrand/av_device_usage/ParcelableAVDeviceUsageScene;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
final class c<InputType, ResultType> implements com.tencent.mm.ipcinvoker.k0 {
    static {
        new c();
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        ParcelableAVDeviceUsageScene parcelableAVDeviceUsageScene = (ParcelableAVDeviceUsageScene) obj;
        if (parcelableAVDeviceUsageScene == null) {
            m2.e("MicroMsg.AVDeviceUsageClientService", "IPCSyncInvokeTask.invoke, parcelableScene is null", null);
            return new IPCBoolean(false);
        }
        q qVar = q.f72322d;
        b41.d scene = parcelableAVDeviceUsageScene.f72274d;
        kotlin.jvm.internal.o.g(scene, "scene");
        return new IPCBoolean(o.f72305a.a(scene).a());
    }
}
