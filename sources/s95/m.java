package s95;

import android.content.Context;
import java.util.List;

/* loaded from: classes13.dex */
public interface m extends bv4.m {
    static /* synthetic */ void l8(m mVar, Context context, List list, boolean z16, String str, boolean z17, boolean z18, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createNew");
        }
        mVar.Qa(context, list, z16, str, (i16 & 16) != 0 ? false : z17, (i16 & 32) != 0 ? false : z18);
    }

    void Qa(Context context, List list, boolean z16, String str, boolean z17, boolean z18);

    void S();

    void Wb();

    boolean X0();

    boolean a1();

    void cg(Context context, String str, boolean z16, boolean z17, di5.l lVar);

    void q7(byte[] bArr, boolean z16, int i16, boolean z17);
}
