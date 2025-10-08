package j42;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import dz0.w6;
import java.util.ArrayList;
import java.util.List;
import to2.w1;

/* loaded from: classes2.dex */
public abstract class u {
    /* JADX WARN: Removed duplicated region for block: B:250:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x017b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List a(int r16, wq4.al2 r17, int r18, boolean r19, boolean r20, boolean r21, int r22, int r23, java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 498
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j42.u.a(int, wq4.al2, int, boolean, boolean, boolean, int, int, java.lang.Object):java.util.List");
    }

    public static final List b(List cacheDataList, int i16) {
        kotlin.jvm.internal.o.g(cacheDataList, "cacheDataList");
        ArrayList arrayList = new ArrayList();
        androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(w6.class).a(w1.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        w1 w1Var = (w1) c1VarA;
        int i17 = 0;
        for (Object obj : cacheDataList) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) obj;
            if (i17 >= 2) {
                if (cl2.k.f24702a.i(i16, baseFinderFeed.getFeedObject().field_id)) {
                    break;
                }
                if (baseFinderFeed.getFeedObject().field_id != 0 && !w1Var.C3(i16, baseFinderFeed.getFeedObject().field_id)) {
                    arrayList.add(baseFinderFeed);
                }
            }
            i17 = i18;
        }
        return arrayList;
    }
}
