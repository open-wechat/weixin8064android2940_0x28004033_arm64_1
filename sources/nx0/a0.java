package nx0;

import com.tencent.mm.storage.d3;
import nt0.wa;
import nt0.z7;

/* loaded from: classes7.dex */
public final class a0 implements wa {
    @Override // nt0.wa
    public z7 Ec() {
        return new z();
    }

    @Override // nt0.wa
    public boolean Of(String str, int i16) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return d3.g4(str);
    }
}
