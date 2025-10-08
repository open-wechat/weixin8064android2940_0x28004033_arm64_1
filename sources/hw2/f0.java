package hw2;

import com.tencent.mm.storage.d3;
import nt0.wa;
import nt0.z7;

/* loaded from: classes7.dex */
public final class f0 implements wa {
    @Override // nt0.wa
    public z7 Ec() {
        return new e0();
    }

    @Override // nt0.wa
    public boolean Of(String str, int i16) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return d3.S3(str) || d3.T3(str);
    }
}
