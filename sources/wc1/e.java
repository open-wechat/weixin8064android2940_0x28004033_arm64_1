package wc1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.ui.record.WAGameRecordShareUI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import tw4.g4;
import tw4.o4;

/* loaded from: classes6.dex */
public final class e implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WAGameRecordShareUI f390430d;

    public e(WAGameRecordShareUI wAGameRecordShareUI) {
        this.f390430d = wAGameRecordShareUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        WAGameRecordShareUI wAGameRecordShareUI = this.f390430d;
        ArrayList arrayList = wAGameRecordShareUI.f84956i;
        if (arrayList == null) {
            kotlin.jvm.internal.o.o("shareOptionsInParam");
            throw null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (num != null && num.intValue() == 0) {
                String strR = is4.a.r(wAGameRecordShareUI.getContext(), R.string.a1y);
                kotlin.jvm.internal.o.f(strR, "getString(...)");
                String str = String.format(strR, Arrays.copyOf(new Object[]{wAGameRecordShareUI.f84954g.f386085b}, 1));
                kotlin.jvm.internal.o.f(str, "format(...)");
                g4Var.f(0, str);
            }
            if (num != null && num.intValue() == 1) {
                g4Var.f(1, is4.a.r(wAGameRecordShareUI.getContext(), R.string.a1x));
            }
            if (num != null && num.intValue() == 2) {
                g4Var.f(2, is4.a.r(wAGameRecordShareUI.getContext(), R.string.a2x));
            }
        }
    }
}
