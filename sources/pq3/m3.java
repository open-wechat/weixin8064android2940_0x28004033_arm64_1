package pq3;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class m3 {
    public m3(kotlin.jvm.internal.i iVar) {
    }

    public final int a(Context context, boolean z16, boolean z17) {
        SnsMethodCalculate.markStartTimeMs("estimateBottomHeight", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper$Companion");
        if (context == null) {
            SnsMethodCalculate.markEndTimeMs("estimateBottomHeight", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper$Companion");
            return 0;
        }
        int iH = is4.a.h(context, R.dimen.f36506cn);
        int iH2 = z16 ? is4.a.h(context, R.dimen.f36526d7) : 0;
        int iH3 = is4.a.h(context, R.dimen.f36550dv);
        int iB = is4.a.b(context, 14) + is4.a.h(context, R.dimen.f36462bl) + is4.a.h(context, R.dimen.f36506cn) + is4.a.h(context, R.dimen.f36518cz);
        if (z16 && z17) {
            int i16 = iH + iH2 + iH3 + iB;
            SnsMethodCalculate.markEndTimeMs("estimateBottomHeight", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper$Companion");
            return i16;
        }
        if (z16 || !z17) {
            SnsMethodCalculate.markEndTimeMs("estimateBottomHeight", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper$Companion");
            return iB;
        }
        int i17 = iH + iB;
        SnsMethodCalculate.markEndTimeMs("estimateBottomHeight", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper$Companion");
        return i17;
    }
}
