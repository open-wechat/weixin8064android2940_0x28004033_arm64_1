package ng;

import android.view.View;
import com.tencent.magicbrush.MBRuntime;

/* loaded from: classes8.dex */
public interface r {
    void d(boolean z16, int i16, di5.l lVar, MBRuntime mBRuntime);

    Object getSurface();

    View getThisView();

    y getViewType();

    void onDestroy();

    void setSurfaceListener(t tVar);
}
