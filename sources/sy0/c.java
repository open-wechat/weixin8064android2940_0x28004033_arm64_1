package sy0;

import com.tencent.mm.picker.base.view.WheelView;
import java.util.TimerTask;

/* loaded from: classes14.dex */
public final class c extends TimerTask {

    /* renamed from: d, reason: collision with root package name */
    public float f359530d = 2.1474836E9f;

    /* renamed from: e, reason: collision with root package name */
    public final float f359531e;

    /* renamed from: f, reason: collision with root package name */
    public final WheelView f359532f;

    public c(WheelView wheelView, float f16) {
        this.f359532f = wheelView;
        this.f359531e = f16;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        if (this.f359530d == 2.1474836E9f) {
            float f16 = this.f359531e;
            if (Math.abs(f16) > 2000.0f) {
                this.f359530d = f16 <= 0.0f ? -2000.0f : 2000.0f;
            } else {
                this.f359530d = f16;
            }
        }
        float fAbs = Math.abs(this.f359530d);
        WheelView wheelView = this.f359532f;
        if (fAbs >= 0.0f && Math.abs(this.f359530d) <= 20.0f) {
            wheelView.a();
            wheelView.getHandler().sendEmptyMessage(2000);
            return;
        }
        float f17 = (int) (this.f359530d / 100.0f);
        wheelView.setTotalScrollY(wheelView.getTotalScrollY() - f17);
        if (!wheelView.A) {
            float itemHeight = wheelView.getItemHeight();
            float totalScrollY = (-wheelView.getInitPosition()) * itemHeight;
            float itemsCount = ((wheelView.getItemsCount() - 1) - wheelView.getInitPosition()) * itemHeight;
            double d16 = itemHeight * 0.25d;
            if (wheelView.getTotalScrollY() - d16 < totalScrollY) {
                totalScrollY = wheelView.getTotalScrollY() + f17;
            } else if (wheelView.getTotalScrollY() + d16 > itemsCount) {
                itemsCount = wheelView.getTotalScrollY() + f17;
            }
            if (wheelView.getTotalScrollY() <= totalScrollY) {
                this.f359530d = 40.0f;
                wheelView.setTotalScrollY((int) totalScrollY);
            } else if (wheelView.getTotalScrollY() >= itemsCount) {
                wheelView.setTotalScrollY((int) itemsCount);
                this.f359530d = -40.0f;
            }
        }
        float f18 = this.f359530d;
        if (f18 < 0.0f) {
            this.f359530d = f18 + 20.0f;
        } else {
            this.f359530d = f18 - 20.0f;
        }
        wheelView.getHandler().sendEmptyMessage(1000);
    }
}
