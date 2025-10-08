package qz3;

import android.content.Context;
import android.graphics.Rect;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.yk;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.nk;

/* loaded from: classes4.dex */
public final class d {

    /* renamed from: d */
    public static boolean f341225d = true;

    /* renamed from: a */
    public final int f341226a;

    /* renamed from: b */
    public final oh5.g f341227b = oh5.h.a(c.f341224d);

    /* renamed from: c */
    public final oh5.g f341228c = oh5.h.a(new b(this));

    static {
        new a(null);
    }

    public d(int i16) {
        this.f341226a = i16;
        SnsMethodCalculate.markStartTimeMs("updateServerConfig$default", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveAutoPlayManager$Companion");
        SnsMethodCalculate.markStartTimeMs("updateServerConfig", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveAutoPlayManager$Companion");
        boolean z16 = r4.G().n("MicroMsg.Improve.AutoPlayUtil", 0) <= 0;
        SnsMethodCalculate.markStartTimeMs("access$setAutoPlayServerConfig$cp", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveAutoPlayManager");
        f341225d = z16;
        SnsMethodCalculate.markEndTimeMs("access$setAutoPlayServerConfig$cp", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveAutoPlayManager");
        SnsMethodCalculate.markEndTimeMs("updateServerConfig", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveAutoPlayManager$Companion");
        SnsMethodCalculate.markEndTimeMs("updateServerConfig$default", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveAutoPlayManager$Companion");
    }

    public final boolean a(Context context, Rect rect) {
        SnsMethodCalculate.markStartTimeMs("checkItemVisible", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveAutoPlayManager");
        boolean z16 = false;
        if (rect.isEmpty()) {
            SnsMethodCalculate.markEndTimeMs("checkItemVisible", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveAutoPlayManager");
            return false;
        }
        fz3.d dVar = fz3.d.f234378a;
        SnsMethodCalculate.markStartTimeMs("getActionBottomPoistion", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        kotlin.jvm.internal.o.g(context, "context");
        int iH = is4.a.h(context, R.dimen.ay) + nk.h(context);
        SnsMethodCalculate.markEndTimeMs("getActionBottomPoistion", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig");
        int i16 = rect.bottom;
        if (i16 > iH && i16 > iH + ((i16 - rect.top) / 2)) {
            int i17 = context.getResources().getDisplayMetrics().heightPixels;
            int i18 = rect.top;
            if (i17 - i18 > (rect.bottom - i18) / 2) {
                z16 = true;
            }
        }
        SnsMethodCalculate.markEndTimeMs("checkItemVisible", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveAutoPlayManager");
        return z16;
    }

    public final yk b() {
        SnsMethodCalculate.markStartTimeMs("getSnsNetworkMgr", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveAutoPlayManager");
        yk ykVar = (yk) ((oh5.n) this.f341227b).getValue();
        SnsMethodCalculate.markEndTimeMs("getSnsNetworkMgr", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveAutoPlayManager");
        return ykVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x013e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(androidx.recyclerview.widget.RecyclerView r17, int r18, java.util.ArrayList r19) {
        /*
            Method dump skipped, instructions count: 426
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qz3.d.c(androidx.recyclerview.widget.RecyclerView, int, java.util.ArrayList):void");
    }
}
