package wo;

import android.graphics.Canvas;
import android.view.View;
import com.tencent.mm.danmaku.render.NativeDanmakuView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public class k implements i, j {

    /* renamed from: d, reason: collision with root package name */
    public boolean f394068d;

    /* renamed from: e, reason: collision with root package name */
    public h f394069e;

    /* renamed from: f, reason: collision with root package name */
    public final NativeDanmakuView f394070f;

    public k(NativeDanmakuView nativeDanmakuView) {
        this.f394070f = nativeDanmakuView;
        nativeDanmakuView.f61777d = this;
    }

    @Override // wo.i
    public void a(h hVar) {
        this.f394069e = hVar;
    }

    @Override // wo.i
    public float b() {
        return this.f394070f.getY();
    }

    public void c() {
        if (this.f394068d) {
            h hVar = this.f394069e;
            if (hVar != null) {
                ((to.j) hVar).l();
                return;
            }
            return;
        }
        if (this.f394069e != null) {
            m2.j("surface_lock", "surfaceCreated", null);
            ((to.j) this.f394069e).l();
        }
        this.f394068d = true;
    }

    @Override // wo.i
    public View getView() {
        return this.f394070f;
    }

    @Override // wo.i
    public Canvas lockCanvas() {
        return null;
    }

    @Override // wo.i
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.f394070f.setOnTouchListener(onTouchListener);
    }

    @Override // wo.i
    public void unlock() {
    }

    @Override // wo.i
    public void unlockCanvasAndPost(Canvas canvas) {
    }
}
