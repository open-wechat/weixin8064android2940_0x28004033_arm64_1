package pe0;

import android.widget.ImageView;

/* loaded from: classes7.dex */
public interface n0 extends bv4.m {
    public static final m0 O0 = m0.f326723a;

    static /* synthetic */ ct4.z bb(n0 n0Var, String str, k kVar, ImageView imageView, String str2, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCommonPipelineState");
        }
        if ((i16 & 4) != 0) {
            imageView = null;
        }
        if ((i16 & 8) != 0) {
            str2 = "";
        }
        return ((qy2.g) n0Var).ya(str, kVar, imageView, str2);
    }
}
