package sr2;

import androidx.lifecycle.k0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.flutter_voip.VoIPFlutterApi;

/* loaded from: classes12.dex */
public final class a0 implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public static final a0 f358299d = new a0();

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        b0 b0Var = b0.f358301d;
        kotlin.jvm.internal.o.d(bool);
        boolean zBooleanValue = bool.booleanValue();
        m2.j("MicroMsg.FlutterVoipService", "onSystemRotateLockedChanged: " + zBooleanValue, null);
        VoIPFlutterApi voIPFlutterApi = b0.f358302e;
        if (voIPFlutterApi != null) {
            voIPFlutterApi.onSystemRotateLockChanged(zBooleanValue, new c("onSystemRotateLockedChanged: " + zBooleanValue + ", callback"));
        }
    }
}
