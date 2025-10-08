package uj1;

import com.tencent.mm.storage.d3;
import nt0.wa;
import nt0.z7;

/* loaded from: classes7.dex */
public final class o implements wa {
    @Override // nt0.wa
    public z7 Ec() {
        return new n();
    }

    @Override // nt0.wa
    public boolean Of(String str, int i16) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return d3.D3(str);
    }
}
