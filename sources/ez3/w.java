package ez3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Comparator;

/* loaded from: classes.dex */
public final class w implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final w f224731d = new w();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("compare", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap$1");
        String str = (String) obj;
        SnsMethodCalculate.markStartTimeMs("compare", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap$1");
        kotlin.jvm.internal.o.d(str);
        int iCompareTo = ((String) obj2).compareTo(str);
        SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap$1");
        SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap$1");
        return iCompareTo;
    }
}
