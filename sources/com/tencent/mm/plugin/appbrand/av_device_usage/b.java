package com.tencent.mm.plugin.appbrand.av_device_usage;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00040\u0004H\n\u00a2\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lcom/tencent/mm/plugin/appbrand/av_device_usage/ParcelableAVDeviceStatus;", "kotlin.jvm.PlatformType", "paramsBundle", "Landroid/os/Bundle;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
final class b<InputType, ResultType> implements com.tencent.mm.ipcinvoker.k0 {

    /* renamed from: a, reason: collision with root package name */
    public static final b f72276a = new b();

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        b41.d dVar;
        Bundle bundle = (Bundle) obj;
        bundle.setClassLoader(ParcelableAVDeviceUsageScene.class.getClassLoader());
        ParcelableAVDeviceUsageScene parcelableAVDeviceUsageScene = (ParcelableAVDeviceUsageScene) bundle.getParcelable(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
        b41.c cVar = b41.b.f11846a;
        if (parcelableAVDeviceUsageScene == null || (dVar = parcelableAVDeviceUsageScene.f72274d) == null) {
            m2.e("MicroMsg.AVDeviceUsageClientService", "IPCSyncInvokeTask.invoke, scene is null", null);
            if (kotlin.jvm.internal.o.b(cVar, cVar)) {
                return new ParcelableAVDeviceStatus(true, "");
            }
            if (cVar instanceof b41.a) {
                return new ParcelableAVDeviceStatus(false, ((b41.a) cVar).f11845a);
            }
            throw new oh5.j();
        }
        ue0.f fVarC = ue0.e.c(bundle.getBinder("onStatusChange"));
        b41.c cVarR3 = q.f72322d.R3(dVar, fVarC != null ? new c0(fVarC) : null);
        if (kotlin.jvm.internal.o.b(cVarR3, cVar)) {
            return new ParcelableAVDeviceStatus(true, "");
        }
        if (cVarR3 instanceof b41.a) {
            return new ParcelableAVDeviceStatus(false, ((b41.a) cVarR3).f11845a);
        }
        throw new oh5.j();
    }
}
