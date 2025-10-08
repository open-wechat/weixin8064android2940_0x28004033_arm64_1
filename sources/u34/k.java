package u34;

import android.os.Looper;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes9.dex */
public class k extends com.tencent.mm.network.r0 {

    /* renamed from: d */
    public final /* synthetic */ l f369622d;

    public k(l lVar) {
        this.f369622d = lVar;
    }

    @Override // com.tencent.mm.network.s0
    public void onNetworkChange(int i16) {
        if (i16 != 4) {
            return;
        }
        new q3(Looper.getMainLooper()).post(new j(this));
    }
}
