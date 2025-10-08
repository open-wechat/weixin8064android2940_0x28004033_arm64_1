package g1;

import w2.n1;

/* loaded from: classes12.dex */
public abstract class w {
    public static final long a(int i16, int i17, boolean z16, boolean z17) {
        return i17 == 0 ? n1.a(i16, i16) : i16 == 0 ? z16 ? n1.a(1, 0) : n1.a(0, 1) : i16 == i17 ? z16 ? n1.a(i17 - 1, i17) : n1.a(i17, i17 - 1) : z16 ? !z17 ? n1.a(i16 - 1, i16) : n1.a(i16 + 1, i16) : !z17 ? n1.a(i16, i16 + 1) : n1.a(i16, i16 - 1);
    }
}
