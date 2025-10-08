package sr2;

import androidx.lifecycle.k0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.flutter_voip.VoIPFlutterApi;

/* loaded from: classes12.dex */
public final class t implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public static final t f358362d = new t();

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Integer num = (Integer) obj;
        m2.j("MicroMsg.FlutterVoipService", "physicalOrientationObserver, " + num, null);
        b0 b0Var = b0.f358301d;
        kotlin.jvm.internal.o.d(num);
        int iIntValue = num.intValue();
        m2.j("MicroMsg.FlutterVoipService", "onPhysicalOrientationChanged: " + iIntValue, null);
        VoIPFlutterApi voIPFlutterApi = b0.f358302e;
        if (voIPFlutterApi != null) {
            voIPFlutterApi.onDevicePhysicalOrientationChanged(iIntValue, new c("onPhysicalOrientationChanged: " + iIntValue + ", callback"));
        }
    }
}
