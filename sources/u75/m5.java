package u75;

import android.content.Intent;
import android.telephony.SignalStrength;

/* loaded from: classes13.dex */
public final class m5 implements ha0.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o6 f371058a;

    public m5(o6 o6Var) {
        this.f371058a = o6Var;
    }

    @Override // ha0.f
    public void a(int i16) {
        r65.d.b(new l5(this.f371058a, i16));
    }

    @Override // ha0.f
    public void b(Intent intent) {
    }

    @Override // ha0.f
    public void onSignalStrengthsChanged(SignalStrength signalStrength) {
    }
}
