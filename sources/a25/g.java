package a25;

import android.view.MotionEvent;
import b25.j0;
import com.tencent.mm.plugin.media.view.gesture.PreviewGestureContainer;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class g implements ym3.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j53.b f825a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f826b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f827c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f828d;

    public g(j53.b bVar, o oVar, int i16, i iVar) {
        this.f825a = bVar;
        this.f826b = oVar;
        this.f827c = i16;
        this.f828d = iVar;
    }

    @Override // ym3.a
    public void a(float f16, float f17, float f18) {
        j53.b bVar = this.f825a;
        m2.j("MediaGallery.ChatXGestureAdapter", "zoomTo currentScale:" + bVar.getCurrentScaleRatio() + " targetScale" + f16, null);
        MotionEvent motionEventObtain = MotionEvent.obtain(0L, 0L, 0, f17, f18, 0);
        j53.c cVar = ((PreviewGestureContainer) bVar).f139821w1;
        if (cVar != null) {
            cVar.onDoubleTap(motionEventObtain);
        }
    }

    @Override // ym3.a
    public float b(float f16, float f17) {
        j53.b bVar = this.f825a;
        float currentScaleRatio = bVar.getCurrentScaleRatio();
        float minScaleRatio = bVar.getMinScaleRatio();
        float f18 = 100;
        int i16 = (int) (currentScaleRatio * f18);
        int i17 = (int) (f18 * minScaleRatio);
        float f19 = Math.abs(i16 - i17) <= 10 ? 2.0f : minScaleRatio;
        m2.j("MediaGallery.ChatXGestureAdapter", "doubleTabZoom curScale:" + currentScaleRatio + '(' + i16 + "%) minScale:" + minScaleRatio + '(' + i17 + "%) targetScale:" + f19 + " threshold:10", null);
        MotionEvent motionEventObtain = MotionEvent.obtain(0L, 0L, 0, f16, f17, 0);
        j53.c cVar = ((PreviewGestureContainer) bVar).f139821w1;
        if (cVar != null) {
            cVar.onDoubleTap(motionEventObtain);
        }
        return f19;
    }

    @Override // ym3.a
    public float c() {
        return 1.0f;
    }

    @Override // ym3.a
    public void d(ym3.b bVar) {
        j53.b bVar2 = this.f825a;
        PreviewGestureContainer previewGestureContainer = bVar2 instanceof PreviewGestureContainer ? (PreviewGestureContainer) bVar2 : null;
        if (previewGestureContainer == null) {
            return;
        }
        previewGestureContainer.setOnScaleChangedListener(new f(bVar));
    }

    @Override // ym3.a
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return false;
        }
        i iVar = this.f828d;
        iVar.getClass();
        return iVar.f832b.dispatchTouchEvent(motionEvent);
    }

    @Override // ym3.a
    public float e() {
        return this.f825a.getCurrentScaleRatio();
    }

    @Override // ym3.a
    public void f() {
        o oVar = this.f826b;
        if (oVar != null) {
            oVar.d(this.f827c, new j0(true));
        }
    }

    @Override // ym3.a
    public void reset() {
        o oVar = this.f826b;
        if (oVar != null) {
            oVar.d(this.f827c, new j0(false));
        }
    }
}
