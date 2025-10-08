package vt0;

import com.tencent.mm.storage.d3;
import nt0.b2;

/* loaded from: classes7.dex */
public abstract class d {
    public static final int a(String str) {
        int i16 = d3.d4(str) ? 2 : d3.A4(str) ? 3 : 1;
        if (b2.P(str)) {
            return 4;
        }
        return i16;
    }
}
