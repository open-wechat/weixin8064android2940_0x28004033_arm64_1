package sy0;

import com.tencent.mm.picker.base.view.WheelView;
import java.util.TimerTask;

/* loaded from: classes14.dex */
public final class e extends TimerTask {

    /* renamed from: d, reason: collision with root package name */
    public int f359534d = Integer.MAX_VALUE;

    /* renamed from: e, reason: collision with root package name */
    public int f359535e = 0;

    /* renamed from: f, reason: collision with root package name */
    public final int f359536f;

    /* renamed from: g, reason: collision with root package name */
    public final WheelView f359537g;

    public e(WheelView wheelView, int i16) {
        this.f359537g = wheelView;
        this.f359536f = i16;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        if (this.f359534d == Integer.MAX_VALUE) {
            this.f359534d = this.f359536f;
        }
        int i16 = this.f359534d;
        int i17 = (int) (i16 * 0.1f);
        this.f359535e = i17;
        if (i17 == 0) {
            if (i16 < 0) {
                this.f359535e = -1;
            } else {
                this.f359535e = 1;
            }
        }
        int iAbs = Math.abs(i16);
        WheelView wheelView = this.f359537g;
        if (iAbs <= 1) {
            wheelView.a();
            wheelView.getHandler().sendEmptyMessage(3000);
            return;
        }
        wheelView.setTotalScrollY(wheelView.getTotalScrollY() + this.f359535e);
        if (!wheelView.A) {
            float itemHeight = wheelView.getItemHeight();
            float itemsCount = ((wheelView.getItemsCount() - 1) - wheelView.getInitPosition()) * itemHeight;
            if (wheelView.getTotalScrollY() <= (-wheelView.getInitPosition()) * itemHeight || wheelView.getTotalScrollY() >= itemsCount) {
                wheelView.setTotalScrollY(wheelView.getTotalScrollY() - this.f359535e);
                wheelView.a();
                wheelView.getHandler().sendEmptyMessage(3000);
                return;
            }
        }
        wheelView.getHandler().sendEmptyMessage(1000);
        this.f359534d -= this.f359535e;
    }
}
