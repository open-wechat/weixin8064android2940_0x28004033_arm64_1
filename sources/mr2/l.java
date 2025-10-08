package mr2;

import android.view.MotionEvent;
import com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.w5;

/* loaded from: classes12.dex */
public final class l extends w5 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFlutterViewActivity f306334d;

    public l(MMFlutterViewActivity mMFlutterViewActivity) {
        this.f306334d = mMFlutterViewActivity;
    }

    @Override // tw4.w5, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        MMFlutterViewActivity mMFlutterViewActivity = this.f306334d;
        if (mMFlutterViewActivity.f129122t != 0) {
            return false;
        }
        mMFlutterViewActivity.f129122t = System.currentTimeMillis();
        m2.j(mMFlutterViewActivity.f129110e, "onFling, velocity:" + f16 + ", velocityY:" + f17 + " firstScrollMills:" + mMFlutterViewActivity.f129122t, null);
        return false;
    }

    @Override // tw4.w5, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        MMFlutterViewActivity mMFlutterViewActivity = this.f306334d;
        if (mMFlutterViewActivity.f129122t != 0) {
            return false;
        }
        mMFlutterViewActivity.f129122t = System.currentTimeMillis();
        m2.j(mMFlutterViewActivity.f129110e, "onScroll, distanceX:" + f16 + ", distanceY:" + f17 + ", firstScrollMills:" + mMFlutterViewActivity.f129122t, null);
        return false;
    }
}
