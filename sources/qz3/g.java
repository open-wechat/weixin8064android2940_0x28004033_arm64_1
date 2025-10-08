package qz3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SnsFeedRelocateEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import dl.nv;

/* loaded from: classes4.dex */
public final class g {

    /* renamed from: a */
    public static final g f341232a = new g();

    public final void a(View view, int i16) {
        SnsMethodCalculate.markStartTimeMs("relocateFeed", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveFeedRelocateUtil");
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("relocateFeed", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveFeedRelocateUtil");
            return;
        }
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i17 = iArr[1];
        int height = i17 + view.getHeight();
        SnsMethodCalculate.markStartTimeMs("relocateFeed$default", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveFeedRelocateUtil");
        b(view, i17, height, i16, null);
        SnsMethodCalculate.markEndTimeMs("relocateFeed$default", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveFeedRelocateUtil");
        SnsMethodCalculate.markEndTimeMs("relocateFeed", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveFeedRelocateUtil");
    }

    public final void b(View view, int i16, int i17, int i18, Runnable runnable) {
        SnsMethodCalculate.markStartTimeMs("relocateFeed", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveFeedRelocateUtil");
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("relocateFeed", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveFeedRelocateUtil");
            return;
        }
        int dimensionPixelSize = a3.f181960a.getResources().getDimensionPixelSize(R.dimen.bo) + i18;
        SnsFeedRelocateEvent snsFeedRelocateEvent = new SnsFeedRelocateEvent();
        nv nvVar = snsFeedRelocateEvent.f52147g;
        nvVar.f213713a = view;
        nvVar.f213714b = i16;
        nvVar.f213715c = i17;
        nvVar.f213716d = dimensionPixelSize;
        nvVar.f213717e = runnable;
        snsFeedRelocateEvent.e();
        m2.j("MicroMsg.Improve.FeedRelocateUtil", "relocateFeed: changeAreaTop:" + i16 + ", changeAreaBottom:" + i17 + ", totalExtraOffsetY:" + dimensionPixelSize, null);
        SnsMethodCalculate.markEndTimeMs("relocateFeed", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveFeedRelocateUtil");
    }
}
