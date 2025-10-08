package bz1;

import com.tencent.mm.plugin.ext.provider.ExtControlProviderNearBy;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes9.dex */
public class f implements d4 {
    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        ExtControlProviderNearBy.B = false;
        return false;
    }
}
