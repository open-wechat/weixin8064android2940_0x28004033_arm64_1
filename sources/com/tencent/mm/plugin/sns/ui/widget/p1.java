package com.tencent.mm.plugin.sns.ui.widget;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.vfs.r6;
import java.util.Comparator;

/* loaded from: classes.dex */
public final class p1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("compare", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache$clearExpiredItem$1$run$$inlined$sortedBy$1");
        int iB = rh5.a.b(Long.valueOf(((r6) obj).y()), Long.valueOf(((r6) obj2).y()));
        SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache$clearExpiredItem$1$run$$inlined$sortedBy$1");
        return iB;
    }
}
