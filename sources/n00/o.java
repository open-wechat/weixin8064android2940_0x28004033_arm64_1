package n00;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.Map;
import qq2.h0;

/* loaded from: classes2.dex */
public interface o extends bv4.m {
    static /* synthetic */ void Y9(o oVar, Context context, Map map, boolean z16, Bundle bundle, FinderObject finderObject, String str, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: jumpPlayerDetailUI");
        }
        if ((i16 & 4) != 0) {
            z16 = false;
        }
        ((h0) oVar).Pa(context, map, z16, bundle, (i16 & 16) != 0 ? null : finderObject, (i16 & 32) != 0 ? null : str);
    }
}
