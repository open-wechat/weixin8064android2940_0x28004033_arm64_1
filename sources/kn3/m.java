package kn3;

import android.os.Looper;
import com.tencent.mm.sdk.platformtools.q3;
import sg0.w;

/* loaded from: classes7.dex */
public class m implements w {
    @Override // sg0.w
    public void onNetworkChange(int i16) {
        new q3(Looper.getMainLooper()).post(go3.n.f254951d);
    }
}
