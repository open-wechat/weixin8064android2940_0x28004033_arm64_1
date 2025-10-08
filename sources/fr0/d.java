package fr0;

import android.view.Surface;
import com.tencent.maas.camstudio.frame.VideoFrame;
import kotlin.coroutines.Continuation;
import zj0.p0;

/* loaded from: classes6.dex */
public interface d {
    void a(VideoFrame videoFrame);

    Object b(Continuation continuation);

    void c(p0 p0Var, am0.j jVar);

    void d();

    Surface getSurface();

    void onPause();

    void onResume();

    void release();
}
