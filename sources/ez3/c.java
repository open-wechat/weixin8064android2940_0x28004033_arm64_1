package ez3;

import android.os.Vibrator;
import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import pw3.w0;
import pw3.x0;

/* loaded from: classes3.dex */
public final class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ViewGroup f224694d;

    public c(ViewGroup viewGroup) {
        this.f224694d = viewGroup;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView$showUnreadTierView$1");
        ViewGroup viewGroup = this.f224694d;
        Float fValueOf = Float.valueOf(viewGroup.getMeasuredHeight() / 2);
        Vibrator vibrator = x0.f331597a;
        SnsMethodCalculate.markStartTimeMs("roundCorner", "com.tencent.mm.plugin.sns.data.SnsUtil");
        viewGroup.setOutlineProvider(new w0(fValueOf));
        viewGroup.setClipToOutline(true);
        SnsMethodCalculate.markEndTimeMs("roundCorner", "com.tencent.mm.plugin.sns.data.SnsUtil");
        viewGroup.invalidate();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadTierView$showUnreadTierView$1");
    }
}
