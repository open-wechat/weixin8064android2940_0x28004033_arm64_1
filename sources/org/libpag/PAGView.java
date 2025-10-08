package org.libpag;

import android.app.Activity;
import android.app.FragmentManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.opengl.EGLContext;
import android.util.AttributeSet;
import android.view.TextureView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.libpag.PAGAnimator;
import org.libpag.PAGFile;

/* loaded from: classes14.dex */
public class PAGView extends TextureView implements TextureView.SurfaceTextureListener, fn5.d, PAGAnimator.Listener {

    /* renamed from: a */
    private TextureView.SurfaceTextureListener f321626a;

    /* renamed from: b */
    private PAGPlayer f321627b;

    /* renamed from: c */
    private PAGSurface f321628c;

    /* renamed from: d */
    private PAGAnimator f321629d;

    /* renamed from: e */
    private String f321630e;

    /* renamed from: f */
    private boolean f321631f;

    /* renamed from: g */
    private EGLContext f321632g;

    /* renamed from: h */
    private ArrayList f321633h;

    /* renamed from: i */
    private ArrayList f321634i;

    /* renamed from: j */
    private PAGViewFrameUpdateListener f321635j;

    /* renamed from: k */
    private SurfaceDestroyTaskExecutor f321636k;

    /* renamed from: l */
    private boolean f321637l;

    @Deprecated
    public interface PAGFlushListener {
        void onFlush();
    }

    public interface PAGViewFrameUpdateListener {
        void onAnimationUpdateWithFrameInfo(boolean z16, double d16);
    }

    public interface PAGViewListener {
        void onAnimationCancel(PAGView pAGView);

        void onAnimationEnd(PAGView pAGView);

        void onAnimationRepeat(PAGView pAGView);

        void onAnimationStart(PAGView pAGView);

        void onAnimationUpdate(PAGView pAGView);
    }

    public interface SurfaceDestroyTaskExecutor {
        void execute(Runnable runnable);
    }

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zIsOpaque = PAGView.this.isOpaque();
            PAGView.this.setOpaque(!zIsOpaque);
            PAGView.this.setOpaque(zIsOpaque);
        }
    }

    public class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ SurfaceTexture f321644a;

        public b(SurfaceTexture surfaceTexture) {
            this.f321644a = surfaceTexture;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f321644a.release();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList arrayList;
            synchronized (PAGView.this) {
                arrayList = new ArrayList(PAGView.this.f321634i);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((PAGFlushListener) it.next()).onFlush();
            }
        }
    }

    public PAGView(Context context) {
        super(context);
        this.f321630e = "";
        this.f321631f = false;
        this.f321632g = null;
        this.f321633h = new ArrayList();
        this.f321634i = new ArrayList();
        this.f321635j = null;
        this.f321636k = null;
        this.f321637l = false;
        b();
    }

    private void c() {
        post(new a());
    }

    public void addListener(PAGViewListener pAGViewListener) {
        synchronized (this) {
            this.f321633h.add(pAGViewListener);
        }
    }

    @Deprecated
    public void addPAGFlushListener(PAGFlushListener pAGFlushListener) {
        synchronized (this) {
            this.f321634i.add(pAGFlushListener);
        }
    }

    public boolean cacheEnabled() {
        return this.f321627b.cacheEnabled();
    }

    public float cacheScale() {
        return this.f321627b.cacheScale();
    }

    public long currentFrame() {
        return this.f321627b.currentFrame();
    }

    public long duration() {
        return this.f321627b.duration();
    }

    public boolean flush() {
        return this.f321627b.flush();
    }

    public void freeCache() {
        PAGSurface pAGSurface = this.f321628c;
        if (pAGSurface != null) {
            pAGSurface.freeCache();
        }
    }

    public RectF getBounds(PAGLayer pAGLayer) {
        return pAGLayer != null ? this.f321627b.getBounds(pAGLayer) : new RectF();
    }

    public PAGComposition getComposition() {
        return this.f321627b.getComposition();
    }

    public PAGLayer[] getLayersUnderPoint(float f16, float f17) {
        return this.f321627b.getLayersUnderPoint(f16, f17);
    }

    public String getPath() {
        return this.f321630e;
    }

    public double getProgress() {
        return this.f321627b.getProgress();
    }

    public boolean isPlaying() {
        return this.f321629d.isRunning();
    }

    public boolean isSync() {
        return this.f321629d.isSync();
    }

    public Bitmap makeSnapshot() {
        PAGSurface pAGSurface = this.f321628c;
        if (pAGSurface != null) {
            return pAGSurface.makeSnapshot();
        }
        return null;
    }

    public Matrix matrix() {
        return this.f321627b.matrix();
    }

    public float maxFrameRate() {
        return this.f321627b.maxFrameRate();
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationCancel(PAGAnimator pAGAnimator) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f321633h);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((PAGViewListener) it.next()).onAnimationCancel(this);
        }
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationEnd(PAGAnimator pAGAnimator) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f321633h);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((PAGViewListener) it.next()).onAnimationEnd(this);
        }
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationRepeat(PAGAnimator pAGAnimator) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f321633h);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((PAGViewListener) it.next()).onAnimationRepeat(this);
        }
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationStart(PAGAnimator pAGAnimator) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f321633h);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((PAGViewListener) it.next()).onAnimationStart(this);
        }
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationUpdate(PAGAnimator pAGAnimator) {
        ArrayList arrayList;
        this.f321627b.setProgress(pAGAnimator.progress());
        synchronized (this) {
            if (this.f321631f) {
                if (this.f321637l) {
                    pAGAnimator.setDuration(this.f321627b.duration());
                }
                double dNanoTime = System.nanoTime();
                boolean zFlush = flush();
                double dNanoTime2 = (System.nanoTime() - dNanoTime) / 1000000.0d;
                if (zFlush) {
                    c();
                }
                PAGViewFrameUpdateListener pAGViewFrameUpdateListener = this.f321635j;
                if (pAGViewFrameUpdateListener != null) {
                    pAGViewFrameUpdateListener.onAnimationUpdateWithFrameInfo(zFlush, dNanoTime2);
                }
                synchronized (this) {
                    arrayList = new ArrayList(this.f321633h);
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((PAGViewListener) it.next()).onAnimationUpdate(this);
                }
                if (this.f321634i.isEmpty()) {
                    return;
                }
                post(new c());
            }
        }
    }

    @Override // android.view.TextureView, android.view.View
    public void onAttachedToWindow() {
        this.f321631f = true;
        super.onAttachedToWindow();
        a();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        this.f321631f = false;
        super.onDetachedFromWindow();
        PAGSurface pAGSurface = this.f321628c;
        if (pAGSurface != null) {
            pAGSurface.release();
            this.f321628c = null;
        }
        a();
    }

    @Override // fn5.d
    public void onResume() {
        if (this.f321637l) {
            setVisibility(4);
            setVisibility(0);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
        PAGSurface pAGSurface = this.f321628c;
        if (pAGSurface != null) {
            pAGSurface.release();
            this.f321628c = null;
        }
        PAGSurface pAGSurfaceFromSurfaceTexture = PAGSurface.FromSurfaceTexture(surfaceTexture, this.f321632g);
        this.f321628c = pAGSurfaceFromSurfaceTexture;
        this.f321627b.setSurface(pAGSurfaceFromSurfaceTexture);
        PAGSurface pAGSurface2 = this.f321628c;
        if (pAGSurface2 == null) {
            return;
        }
        pAGSurface2.clearAll();
        this.f321629d.update();
        TextureView.SurfaceTextureListener surfaceTextureListener = this.f321626a;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureAvailable(surfaceTexture, i16, i17);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(final SurfaceTexture surfaceTexture) {
        SurfaceDestroyTaskExecutor surfaceDestroyTaskExecutor = this.f321636k;
        if (surfaceDestroyTaskExecutor != null) {
            surfaceDestroyTaskExecutor.execute(new Runnable() { // from class: org.libpag.PAGView$$a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f321638d.b(surfaceTexture);
                }
            });
        } else {
            b(surfaceTexture);
        }
        post(new b(surfaceTexture));
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) {
        PAGSurface pAGSurface = this.f321628c;
        if (pAGSurface != null) {
            pAGSurface.updateSize();
            this.f321628c.clearAll();
            this.f321629d.update();
        }
        TextureView.SurfaceTextureListener surfaceTextureListener = this.f321626a;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureSizeChanged(surfaceTexture, i16, i17);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        TextureView.SurfaceTextureListener surfaceTextureListener = this.f321626a;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureUpdated(surfaceTexture);
        }
    }

    @Override // android.view.View
    public void onVisibilityAggregated(boolean z16) {
        super.onVisibilityAggregated(z16);
        a();
    }

    public void pause() {
        this.f321629d.cancel();
    }

    public void play() {
        this.f321627b.prepare();
        this.f321629d.a();
    }

    public void release() {
        PAGPlayer pAGPlayer = this.f321627b;
        if (pAGPlayer != null) {
            pAGPlayer.release();
        }
    }

    public void removeListener(PAGViewListener pAGViewListener) {
        synchronized (this) {
            this.f321633h.remove(pAGViewListener);
        }
    }

    @Deprecated
    public void removePAGFlushListener(PAGFlushListener pAGFlushListener) {
        synchronized (this) {
            this.f321634i.remove(pAGFlushListener);
        }
    }

    public int repeatCount() {
        return this.f321629d.repeatCount();
    }

    public int scaleMode() {
        return this.f321627b.scaleMode();
    }

    @Override // android.view.TextureView, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
    }

    public void setCacheEnabled(boolean z16) {
        this.f321627b.setCacheEnabled(z16);
    }

    public void setCacheScale(float f16) {
        this.f321627b.setCacheScale(f16);
    }

    public void setComposition(PAGComposition pAGComposition) {
        this.f321630e = null;
        this.f321627b.setComposition(pAGComposition);
        this.f321629d.setProgress(this.f321627b.getProgress());
        if (this.f321637l) {
            this.f321629d.setDuration(this.f321627b.duration());
        }
    }

    public void setFrameUpdateListener(PAGViewFrameUpdateListener pAGViewFrameUpdateListener) {
        this.f321635j = pAGViewFrameUpdateListener;
    }

    public void setMatrix(Matrix matrix) {
        this.f321627b.setMatrix(matrix);
    }

    public void setMaxFrameRate(float f16) {
        this.f321627b.setMaxFrameRate(f16);
    }

    public boolean setPath(String str) {
        PAGFile pAGFileLoad = (str == null || !str.startsWith("assets://")) ? PAGFile.Load(str) : PAGFile.Load(getContext().getAssets(), str.substring(9));
        setComposition(pAGFileLoad);
        this.f321630e = str;
        return pAGFileLoad != null;
    }

    public void setPathAsync(final String str, final PAGFile.LoadListener loadListener) {
        NativeTask.Run(new Runnable() { // from class: org.libpag.PAGView$$b
            @Override // java.lang.Runnable
            public final void run() {
                this.f321640d.a(str, loadListener);
            }
        });
    }

    public void setProgress(double d16) {
        this.f321627b.setProgress(d16);
        this.f321629d.setProgress(this.f321627b.getProgress());
        this.f321629d.update();
    }

    public void setRepeatCount(int i16) {
        this.f321629d.setRepeatCount(i16);
    }

    public void setScaleMode(int i16) {
        this.f321627b.setScaleMode(i16);
    }

    public void setSurfaceDestroyTaskExecutor(SurfaceDestroyTaskExecutor surfaceDestroyTaskExecutor) {
        this.f321636k = surfaceDestroyTaskExecutor;
    }

    @Override // android.view.TextureView
    public void setSurfaceTextureListener(TextureView.SurfaceTextureListener surfaceTextureListener) {
        if (surfaceTextureListener == this) {
            super.setSurfaceTextureListener(surfaceTextureListener);
        } else {
            this.f321626a = surfaceTextureListener;
        }
    }

    public void setSync(boolean z16) {
        this.f321629d.setSync(z16);
    }

    public void setUseDiskCache(boolean z16) {
        this.f321627b.setUseDiskCache(z16);
    }

    public void setVideoEnabled(boolean z16) {
        this.f321627b.setVideoEnabled(z16);
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        super.setVisibility(i16);
        a();
    }

    public void stop() {
        this.f321629d.cancel();
    }

    public boolean useDiskCache() {
        return this.f321627b.useDiskCache();
    }

    public boolean videoEnabled() {
        return this.f321627b.videoEnabled();
    }

    private void b() {
        fn5.b bVar = fn5.b.f232244f;
        bVar.getClass();
        if (getContext() instanceof Activity) {
            Activity activity = (Activity) getContext();
            if (!activity.isDestroyed()) {
                FragmentManager fragmentManager = activity.getFragmentManager();
                fn5.c cVar = (fn5.c) ((HashMap) bVar.f232246e).get(fragmentManager);
                if (cVar == null && (cVar = (fn5.c) fragmentManager.findFragmentByTag("io.pag.manager")) == null) {
                    cVar = new fn5.c();
                    ((HashMap) bVar.f232246e).put(fragmentManager, cVar);
                    fragmentManager.beginTransaction().add(cVar, "io.pag.manager").commitAllowingStateLoss();
                    bVar.f232245d.obtainMessage(1, fragmentManager).sendToTarget();
                }
                synchronized (cVar.f232248e) {
                    cVar.f232247d.add(this);
                }
            }
        }
        setOpaque(false);
        this.f321627b = new PAGPlayer();
        setSurfaceTextureListener(this);
        this.f321629d = PAGAnimator.a(getContext(), this);
    }

    public /* synthetic */ void a(String str, PAGFile.LoadListener loadListener) {
        setPath(str);
        if (loadListener != null) {
            loadListener.onLoad((PAGFile) this.f321627b.getComposition());
        }
    }

    /* renamed from: a */
    public void b(SurfaceTexture surfaceTexture) {
        this.f321627b.setSurface(null);
        TextureView.SurfaceTextureListener surfaceTextureListener = this.f321626a;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureDestroyed(surfaceTexture);
        }
        PAGSurface pAGSurface = this.f321628c;
        if (pAGSurface != null) {
            pAGSurface.freeCache();
        }
    }

    private void a() {
        boolean z16 = this.f321631f && isShown();
        if (this.f321637l == z16) {
            return;
        }
        this.f321637l = z16;
        if (z16) {
            this.f321629d.setDuration(this.f321627b.duration());
            this.f321629d.update();
        } else {
            this.f321629d.setDuration(0L);
        }
    }

    public PAGView(Context context, EGLContext eGLContext) {
        super(context);
        this.f321630e = "";
        this.f321631f = false;
        this.f321632g = null;
        this.f321633h = new ArrayList();
        this.f321634i = new ArrayList();
        this.f321635j = null;
        this.f321636k = null;
        this.f321637l = false;
        this.f321632g = eGLContext;
        b();
    }

    public PAGView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f321630e = "";
        this.f321631f = false;
        this.f321632g = null;
        this.f321633h = new ArrayList();
        this.f321634i = new ArrayList();
        this.f321635j = null;
        this.f321636k = null;
        this.f321637l = false;
        b();
    }

    public PAGView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f321630e = "";
        this.f321631f = false;
        this.f321632g = null;
        this.f321633h = new ArrayList();
        this.f321634i = new ArrayList();
        this.f321635j = null;
        this.f321636k = null;
        this.f321637l = false;
        b();
    }
}
