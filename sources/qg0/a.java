package qg0;

import android.util.Base64;
import com.tencent.wxmm.v2encoder;

/* loaded from: classes6.dex */
public abstract class a {
    public static float a(String str) {
        byte[] bArrDecode = Base64.decode(str, 2);
        return Float.intBitsToFloat((bArrDecode[0] << 24) + (bArrDecode[1] << v2encoder.enumCODEC_vcodec2) + (bArrDecode[2] << 8) + bArrDecode[3]);
    }
}
