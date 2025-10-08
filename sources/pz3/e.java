package pz3;

import com.tencent.mm.plugin.sns.storage.a2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.q;
import ph5.c0;

/* loaded from: classes.dex */
public final class e extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final e f331942d = new e();

    public e() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage$filterList$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage$filterList$2");
        ArrayList arrayList = new ArrayList();
        Iterator it = a2.i3(c0.i(16, 32, 2, 8, 64, 128, 256, 512, 2048)).iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if ((num.intValue() & 256) != 0) {
                arrayList.add(num);
            }
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage$filterList$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage$filterList$2");
        return arrayList;
    }
}
