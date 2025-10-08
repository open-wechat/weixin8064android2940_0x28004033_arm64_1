package pq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Comparator;

/* loaded from: classes10.dex */
public final class f3 implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final f3 f329934d = new f3();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("compare", "com.tencent.mm.plugin.sns.SnsFinderPostManager$sortVideoBitrate$1");
        a aVar = (a) obj;
        a aVar2 = (a) obj2;
        SnsMethodCalculate.markStartTimeMs("compare", "com.tencent.mm.plugin.sns.SnsFinderPostManager$sortVideoBitrate$1");
        kotlin.jvm.internal.o.e(aVar, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.ABAResult");
        kotlin.jvm.internal.o.e(aVar2, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.ABAResult");
        int iA = aVar.a();
        int iA2 = aVar2.a();
        int i16 = iA2 < iA ? -1 : iA < iA2 ? 1 : 0;
        SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.SnsFinderPostManager$sortVideoBitrate$1");
        SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.SnsFinderPostManager$sortVideoBitrate$1");
        return i16;
    }
}
