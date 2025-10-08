package fo3;

import android.view.MotionEvent;
import com.tencent.mm.plugin.scanner.ui.widget.BaseScrollTabView;
import java.util.ArrayList;
import tw4.w5;

/* loaded from: classes12.dex */
public final class e extends w5 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseScrollTabView f232384d;

    public e(BaseScrollTabView baseScrollTabView) {
        this.f232384d = baseScrollTabView;
    }

    @Override // tw4.w5, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        BaseScrollTabView baseScrollTabView = this.f232384d;
        boolean z16 = baseScrollTabView.B == baseScrollTabView.f150332i;
        if (Math.abs(f16) > Math.abs(f17) && z16) {
            ArrayList arrayList = baseScrollTabView.f150330g;
            if (f16 <= -100.0f) {
                int i16 = baseScrollTabView.f150332i + 1;
                if (i16 >= 0 && i16 < arrayList.size()) {
                    baseScrollTabView.C = true;
                    baseScrollTabView.j(i16, 2);
                }
            } else if (f16 >= 100.0f) {
                int i17 = baseScrollTabView.f150332i - 1;
                if (i17 >= 0 && i17 < arrayList.size()) {
                    baseScrollTabView.C = true;
                    baseScrollTabView.j(i17, 2);
                }
            }
        }
        return false;
    }
}
