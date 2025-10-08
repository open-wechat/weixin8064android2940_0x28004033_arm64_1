package di4;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ f0 f211746d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(f0 f0Var) {
        super(1);
        this.f211746d = f0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ji5.k range = (ji5.k) obj;
        kotlin.jvm.internal.o.g(range, "range");
        f0 f0Var = this.f211746d;
        List list = f0Var.f211750b;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (((ki4.e0) ((fi4.j) obj2)).c()) {
                arrayList.add(obj2);
            }
        }
        int i16 = range.f280342d;
        if (i16 < 0) {
            i16 = 0;
        }
        int i17 = range.f280343e;
        int size = i17 < 0 ? arrayList.size() : i17 + 1;
        int size2 = arrayList.size();
        List list2 = f0Var.f211750b;
        if (i16 >= size2 || size > arrayList.size()) {
            m2.e("[FTSNativeGlobalTeach] FTSTeachVerticalEntryViewItem", "expose check skip total:" + list2.size() + " visible:" + arrayList.size() + " start:" + i16 + " end:" + size, null);
        } else {
            list2.size();
            arrayList.size();
            Iterator it = arrayList.subList(i16, size).iterator();
            while (it.hasNext()) {
                ((ki4.e0) ((fi4.j) it.next())).w();
            }
        }
        return oh5.f0.f319900a;
    }
}
