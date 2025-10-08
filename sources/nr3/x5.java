package nr3;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes4.dex */
public final class x5 {

    /* renamed from: a, reason: collision with root package name */
    public static final x5 f313922a = new x5();

    public final int a(Context context) {
        SnsMethodCalculate.markStartTimeMs("getTitleBarBottomY", "com.tencent.mm.plugin.sns.ad.helper.TimelineAdVisibleAreaHelper");
        if (!(context instanceof MMActivity)) {
            com.tencent.mm.sdk.platformtools.m2.e("TimelineAdVisibleAreaHelper", "getTitleBarBottomY, activity !is MMActivity", null);
            SnsMethodCalculate.markEndTimeMs("getTitleBarBottomY", "com.tencent.mm.plugin.sns.ad.helper.TimelineAdVisibleAreaHelper");
            return 0;
        }
        androidx.appcompat.app.b supportActionBar = ((MMActivity) context).getSupportActionBar();
        View viewJ = supportActionBar != null ? supportActionBar.j() : null;
        if (viewJ == null) {
            SnsMethodCalculate.markEndTimeMs("getTitleBarBottomY", "com.tencent.mm.plugin.sns.ad.helper.TimelineAdVisibleAreaHelper");
            return 0;
        }
        if (viewJ.getHeight() <= 0) {
            SnsMethodCalculate.markEndTimeMs("getTitleBarBottomY", "com.tencent.mm.plugin.sns.ad.helper.TimelineAdVisibleAreaHelper");
            return 0;
        }
        int[] iArr = {0, 0};
        viewJ.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        viewJ.getLocalVisibleRect(rect);
        viewJ.getBottom();
        rect.toString();
        viewJ.getHeight();
        int height = iArr[1] + viewJ.getHeight();
        SnsMethodCalculate.markEndTimeMs("getTitleBarBottomY", "com.tencent.mm.plugin.sns.ad.helper.TimelineAdVisibleAreaHelper");
        return height;
    }
}
