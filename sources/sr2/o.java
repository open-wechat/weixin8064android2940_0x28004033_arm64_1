package sr2;

import com.tencent.pigeon.flutter_voip.VoIPFlutterApi;

/* loaded from: classes12.dex */
public final class o implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f358331d;

    public o(boolean z16) {
        this.f358331d = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VoIPFlutterApi voIPFlutterApi = b0.f358302e;
        if (voIPFlutterApi != null) {
            StringBuilder sb6 = new StringBuilder("callback onScreenStateChanged(");
            boolean z16 = this.f358331d;
            sb6.append(z16);
            sb6.append(')');
            voIPFlutterApi.onScreenStateChanged(z16, new c(sb6.toString()));
        }
    }
}
