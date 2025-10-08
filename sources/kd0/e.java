package kd0;

import android.content.Context;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.view.TextureRegistry;

/* loaded from: classes12.dex */
public class e {

    /* renamed from: a */
    public final TextureRegistry.SurfaceTextureEntry f288418a;

    /* renamed from: b */
    public final EventChannel f288419b;

    public e(f fVar, Context context, EventChannel eventChannel, TextureRegistry.SurfaceTextureEntry surfaceTextureEntry, String str, MethodChannel.Result result, Class cls) {
        new d();
        this.f288419b = eventChannel;
        this.f288418a = surfaceTextureEntry;
        try {
            s.e.a(cls.newInstance());
            throw null;
        } catch (IllegalAccessException e16) {
            e16.toString();
            throw new RuntimeException("video class is empty.");
        } catch (InstantiationException e17) {
            e17.toString();
            throw new RuntimeException("video class is empty.");
        }
    }

    public void a() {
        this.f288418a.release();
        this.f288419b.setStreamHandler(null);
    }
}
