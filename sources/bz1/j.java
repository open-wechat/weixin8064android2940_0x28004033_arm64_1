package bz1;

import com.tencent.mm.plugin.ext.provider.ExtControlProviderSNS;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes4.dex */
public class j implements d4 {
    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        ExtControlProviderSNS.f94372t = false;
        return false;
    }
}
