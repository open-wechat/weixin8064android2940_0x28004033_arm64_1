package rn1;

import android.os.RemoteException;
import com.tencent.mm.network.r0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class e extends r0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f347555d;

    public e(f fVar) {
        this.f347555d = fVar;
    }

    @Override // com.tencent.mm.network.s0
    public void onNetworkChange(int i16) {
        f fVar = this.f347555d;
        fVar.getClass();
        m2.j("MicroMsg.CDNDownloadClient", "notifyNetworkChange: " + i16, null);
        on1.c cVar = fVar.f347559e;
        if (cVar != null) {
            try {
                cVar.g8(i16);
            } catch (RemoteException unused) {
            }
        }
    }
}
