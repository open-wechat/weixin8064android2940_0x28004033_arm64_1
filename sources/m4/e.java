package m4;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;

/* loaded from: classes12.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.drawerlayout.widget.b f302203d;

    public e(androidx.drawerlayout.widget.b bVar) {
        this.f302203d = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        View viewD;
        int width;
        androidx.drawerlayout.widget.b bVar = this.f302203d;
        int i16 = bVar.f6847b.f6809o;
        int i17 = bVar.f6846a;
        boolean z16 = i17 == 3;
        DrawerLayout drawerLayout = bVar.f6849d;
        if (z16) {
            viewD = drawerLayout.d(3);
            width = (viewD != null ? -viewD.getWidth() : 0) + i16;
        } else {
            viewD = drawerLayout.d(5);
            width = drawerLayout.getWidth() - i16;
        }
        if (viewD != null) {
            if (((!z16 || viewD.getLeft() >= width) && (z16 || viewD.getLeft() <= width)) || drawerLayout.g(viewD) != 0) {
                return;
            }
            DrawerLayout.LayoutParams layoutParams = (DrawerLayout.LayoutParams) viewD.getLayoutParams();
            bVar.f6847b.u(viewD, width, viewD.getTop());
            layoutParams.f6839c = true;
            drawerLayout.invalidate();
            View viewD2 = drawerLayout.d(i17 == 3 ? 5 : 3);
            if (viewD2 != null) {
                drawerLayout.b(viewD2);
            }
            if (drawerLayout.f6833w) {
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            int childCount = drawerLayout.getChildCount();
            for (int i18 = 0; i18 < childCount; i18++) {
                drawerLayout.getChildAt(i18).dispatchTouchEvent(motionEventObtain);
            }
            motionEventObtain.recycle();
            drawerLayout.f6833w = true;
        }
    }
}
