package com.tencent.mm.modelavatar;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes8.dex */
public class y0 implements d4 {

    /* renamed from: d */
    public Runnable f66471d;

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        int size = z0.f66472a.size();
        m2.e("MicroMsg.RemoveAvatarTask", "RemoveOldAvatar left count:" + size, null);
        if (size <= 2000 || z0.f66473b >= 300) {
            Runnable runnable = this.f66471d;
            if (runnable != null) {
                runnable.run();
            }
            z0.f66473b = 0;
            return false;
        }
        long jB = j1.u().f345459f.b(Thread.currentThread().getId());
        for (int i16 = size - 1; i16 >= size - 30; i16--) {
            z0.f66473b++;
            String str = (String) z0.f66472a.get(i16);
            z0.f66472a.remove(i16);
            b1.da().m(str, false);
            b1.da().m(str, true);
            b1.ma().t0(str);
        }
        j1.u().f345459f.h(jB);
        return true;
    }
}
