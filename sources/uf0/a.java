package uf0;

import com.tencent.mm.sdk.platformtools.d4;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public class a implements d4 {
    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        Map map = c.f372611c;
        synchronized (map) {
            ((HashMap) map).clear();
        }
        return false;
    }
}
