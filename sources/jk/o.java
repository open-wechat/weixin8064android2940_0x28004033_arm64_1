package jk;

/* loaded from: classes13.dex */
public interface o {
    static /* synthetic */ void F9(o oVar, int i16, String str, String str2, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onDeviceChanged");
        }
        if ((i17 & 2) != 0) {
            str = null;
        }
        if ((i17 & 4) != 0) {
            str2 = null;
        }
        ((g) oVar).Ra(i16, str, str2);
    }
}
