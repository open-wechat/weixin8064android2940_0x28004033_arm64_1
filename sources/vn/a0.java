package vn;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class a0 extends u0 {
    @Override // vn.q0
    public String a(String str) {
        if (a3.q()) {
            String strA = super.a(str);
            String strQ8 = xc3.r.INSTANCE.q8();
            boolean z16 = x8.f182599a;
            if (strQ8 == null) {
                strQ8 = "";
            }
            if (!strQ8.equals(strA)) {
                synchronized (this.f384901c) {
                    this.f384899a = false;
                    this.f384900b = null;
                    c(null);
                }
            }
        }
        return super.a(str);
    }
}
