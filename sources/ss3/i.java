package ss3;

import android.os.Bundle;
import android.os.Parcelable;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public final class i implements tt3.a {

    /* renamed from: d */
    public static final i f358788d = new i();

    @Override // tt3.a
    public final void onCallbackFromServer(Bundle bundle) {
        Parcelable parcelable;
        SnsMethodCalculate.markStartTimeMs("onCallbackFromServer", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdToolsIPCProxy$Companion$createChannel$builder$1");
        if (bundle != null) {
            try {
                parcelable = bundle.getParcelable("obj");
            } catch (Throwable th6) {
                k.f358789a.a();
                m2.n("AdToolsIPCProxy", th6, "call with error", new Object[0]);
            }
            if (parcelable != null) {
                String name = parcelable.getClass().getName();
                j jVar = k.f358789a;
                SnsMethodCalculate.markStartTimeMs("access$getProcessors$cp", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdToolsIPCProxy");
                Map map = k.f358790b;
                SnsMethodCalculate.markEndTimeMs("access$getProcessors$cp", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdToolsIPCProxy");
                di5.l lVar = (di5.l) ((LinkedHashMap) map).get(name);
                if (lVar == null) {
                    SnsMethodCalculate.markEndTimeMs("onCallbackFromServer", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdToolsIPCProxy$Companion$createChannel$builder$1");
                    return;
                }
                lVar.invoke(parcelable);
                k.f358789a.a();
                m2.j("AdToolsIPCProxy", "clientCall() call success~", null);
                SnsMethodCalculate.markEndTimeMs("onCallbackFromServer", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdToolsIPCProxy$Companion$createChannel$builder$1");
                return;
            }
        }
        SnsMethodCalculate.markEndTimeMs("onCallbackFromServer", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdToolsIPCProxy$Companion$createChannel$builder$1");
    }
}
