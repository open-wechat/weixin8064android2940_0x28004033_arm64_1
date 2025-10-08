package af;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public final class k0 {

    /* renamed from: c, reason: collision with root package name */
    public static final Field f2821c;

    /* renamed from: a, reason: collision with root package name */
    public final SurfaceTexture f2822a;

    /* renamed from: b, reason: collision with root package name */
    public final List f2823b = new ArrayList();

    static {
        Field declaredField;
        try {
            declaredField = SurfaceTexture.class.getDeclaredField("mOnFrameAvailableHandler");
            try {
                declaredField.setAccessible(true);
            } catch (Exception e16) {
                e = e16;
                m2.s("MicroMsg.AppBrand.SurfaceTextureWrapper", "get mOnFrameAvailableHandler fail since " + e.toString(), null);
                f2821c = declaredField;
            }
        } catch (Exception e17) {
            e = e17;
            declaredField = null;
        }
        f2821c = declaredField;
    }

    public k0(SurfaceTexture surfaceTexture) {
        this.f2822a = surfaceTexture;
    }

    public static k0 a(SurfaceTexture surfaceTexture) {
        synchronized (surfaceTexture) {
            Field field = f2821c;
            if (field == null) {
                return null;
            }
            try {
                Handler handler = (Handler) field.get(surfaceTexture);
                if (handler == null) {
                    m2.s("MicroMsg.AppBrand.SurfaceTextureWrapper", "wrap, hookSurfaceTexture, originOnFrameAvailableHandler is null", null);
                    return null;
                }
                if (handler instanceof i0) {
                    m2.j("MicroMsg.AppBrand.SurfaceTextureWrapper", "wrap, hookSurfaceTexture, already hook", null);
                    return ((i0) handler).f2810a;
                }
                k0 k0Var = new k0(surfaceTexture);
                field.set(surfaceTexture, new i0(handler, k0Var));
                return k0Var;
            } catch (Exception e16) {
                m2.s("MicroMsg.AppBrand.SurfaceTextureWrapper", "wrap, hookSurfaceTexture fail since " + e16.toString(), null);
                return null;
            }
        }
    }
}
