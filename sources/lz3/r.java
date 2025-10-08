package lz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import pw3.x0;

/* loaded from: classes.dex */
public final class r extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public static final r f301567d = new r();

    public r() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$loadWsFoldView$2");
        Long l16 = (Long) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$loadWsFoldView$2");
        kotlin.jvm.internal.o.d(l16);
        String strT0 = x0.t0(l16.longValue());
        kotlin.jvm.internal.o.f(strT0, "longToString(...)");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$loadWsFoldView$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.header.ImproveItemFooter$loadWsFoldView$2");
        return strT0;
    }
}
