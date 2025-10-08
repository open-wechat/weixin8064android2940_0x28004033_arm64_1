package wo;

import android.graphics.Canvas;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes12.dex */
public class l implements i, SurfaceHolder.Callback {

    /* renamed from: d, reason: collision with root package name */
    public final SurfaceView f394071d;

    /* renamed from: e, reason: collision with root package name */
    public final SurfaceHolder f394072e;

    /* renamed from: f, reason: collision with root package name */
    public h f394073f;

    public l(SurfaceView surfaceView, h hVar, boolean z16) {
        this.f394073f = hVar;
        this.f394071d = surfaceView;
        surfaceView.setWillNotCacheDrawing(true);
        surfaceView.setDrawingCacheEnabled(false);
        surfaceView.setWillNotDraw(true);
        if (z16) {
            surfaceView.setZOrderOnTop(true);
        } else {
            surfaceView.setZOrderMediaOverlay(true);
        }
        SurfaceHolder holder = surfaceView.getHolder();
        this.f394072e = holder;
        holder.addCallback(this);
        holder.setFormat(-2);
    }

    @Override // wo.i
    public void a(h hVar) {
        this.f394073f = hVar;
    }

    @Override // wo.i
    public float b() {
        return this.f394071d.getY();
    }

    @Override // wo.i
    public View getView() {
        return this.f394071d;
    }

    @Override // wo.i
    public Canvas lockCanvas() {
        return this.f394072e.lockCanvas();
    }

    @Override // wo.i
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.f394071d.setOnTouchListener(onTouchListener);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i16, int i17, int i18) {
        h hVar = this.f394073f;
        if (hVar != null) {
            ((to.j) hVar).l();
        }
        m2.j("SurfaceDanmakuView", "surfaceChanged, width = " + i17 + ", height = " + i18, null);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        if (this.f394073f != null) {
            m2.j("surface_lock", "surfaceCreated", null);
        }
        m2.j("SurfaceDanmakuView", "surfaceCreated, isHardwareAccelerateEnable = false", null);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        h hVar = this.f394073f;
        if (hVar != null) {
            ((to.j) hVar).m();
        }
        m2.j("SurfaceDanmakuView", "surfaceDestroyed", null);
    }

    @Override // wo.i
    public void unlock() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Object obj;
        SurfaceView surfaceView = this.f394071d;
        try {
            Field declaredField = SurfaceView.class.getDeclaredField("mSurfaceLock");
            declaredField.setAccessible(true);
            obj = declaredField.get(surfaceView);
        } catch (Exception unused) {
            obj = null;
        }
        ReentrantLock reentrantLock = (ReentrantLock) obj;
        Surface surface = surfaceView.getHolder().getSurface();
        try {
            try {
                Method declaredMethod = Surface.class.getDeclaredMethod("nativeRelease", Long.TYPE);
                declaredMethod.setAccessible(true);
                Field declaredField2 = Surface.class.getDeclaredField("mLockedObject");
                declaredField2.setAccessible(true);
                Long l16 = (Long) declaredField2.get(surface);
                m2.j("surface_lock", "SurfaceDanmakuView unlock lockObjectValue = " + l16, null);
                if (l16.longValue() != 0) {
                    declaredMethod.invoke(null, l16);
                }
                declaredField2.setLong(surface, 0L);
                m2.j("surface_lock", "SurfaceDanmakuView unlock surfaceLock = " + reentrantLock, null);
                if (reentrantLock == null || !reentrantLock.isLocked()) {
                    return;
                }
            } catch (Exception e16) {
                m2.e("surface_lock", "SurfaceDanmakuView unlock:release failed" + e16, null);
                m2.j("surface_lock", "SurfaceDanmakuView unlock surfaceLock = " + reentrantLock, null);
                if (reentrantLock == null || !reentrantLock.isLocked()) {
                    return;
                }
            }
            m2.j("surface_lock", "SurfaceDanmakuView unlock", null);
            reentrantLock.unlock();
        } catch (Throwable th6) {
            m2.j("surface_lock", "SurfaceDanmakuView unlock surfaceLock = " + reentrantLock, null);
            if (reentrantLock != null && reentrantLock.isLocked()) {
                m2.j("surface_lock", "SurfaceDanmakuView unlock", null);
                reentrantLock.unlock();
            }
            throw th6;
        }
    }

    @Override // wo.i
    public void unlockCanvasAndPost(Canvas canvas) {
        this.f394072e.unlockCanvasAndPost(canvas);
    }
}
