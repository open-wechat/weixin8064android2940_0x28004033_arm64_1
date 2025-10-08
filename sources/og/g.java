package og;

import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f319443a = new HashMap();

    public final int a(ViewGroup viewGroup, View view, int i16) {
        o.g(viewGroup, "viewGroup");
        o.g(view, "view");
        HashMap map = this.f319443a;
        Integer num = (Integer) map.get(view);
        if (num != null && num.intValue() == i16) {
            return -2;
        }
        map.put(view, Integer.valueOf(i16));
        int childCount = viewGroup.getChildCount();
        boolean z16 = false;
        int i17 = 0;
        for (int i18 = 0; i18 < childCount; i18++) {
            Object obj = map.get(viewGroup.getChildAt(i18));
            o.d(obj);
            if (i16 < ((Number) obj).intValue()) {
                z16 = true;
                i17 = i18;
            }
        }
        if (z16) {
            return i17;
        }
        return -1;
    }
}
