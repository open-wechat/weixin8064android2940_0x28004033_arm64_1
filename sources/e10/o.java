package e10;

import android.graphics.drawable.Drawable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public interface o extends bv4.m {
    static m E7(o oVar, String id6, String title, String desc, Map map, String str, Drawable drawable, int i16, boolean z16, boolean z17, di5.l lVar, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createForceNotifyCommonItem");
        }
        Map extraParams = (i17 & 8) != 0 ? new HashMap() : map;
        String str2 = (i17 & 16) != 0 ? null : str;
        Drawable drawable2 = (i17 & 32) != 0 ? null : drawable;
        int i18 = (i17 & 64) != 0 ? 0 : i16;
        boolean z18 = (i17 & 128) != 0 ? true : z16;
        boolean z19 = (i17 & 256) != 0 ? true : z17;
        di5.l lVar2 = (i17 & 512) != 0 ? null : lVar;
        ((d10.i) oVar).getClass();
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(desc, "desc");
        kotlin.jvm.internal.o.g(extraParams, "extraParams");
        return new yr2.h(id6, title, desc, extraParams, i18, str2, drawable2, z18, z19, lVar2);
    }
}
