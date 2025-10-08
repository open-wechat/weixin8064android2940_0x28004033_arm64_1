package k53;

import android.view.KeyEvent;
import android.view.MotionEvent;
import com.tencent.mm.plugin.media.view.gesture.PreviewGestureContainer;

/* loaded from: classes3.dex */
public final class o implements h {

    /* renamed from: a */
    public final t f286364a;

    /* renamed from: b */
    public final float f286365b;

    /* renamed from: c */
    public final float f286366c;

    /* renamed from: d */
    public final float f286367d;

    /* renamed from: e */
    public final MotionEvent f286368e;

    public o(t trigger, float f16, float f17, float f18, MotionEvent motionEvent, int i16, kotlin.jvm.internal.i iVar) {
        f16 = (i16 & 2) != 0 ? 0.0f : f16;
        f17 = (i16 & 4) != 0 ? 0.0f : f17;
        f18 = (i16 & 8) != 0 ? 0.0f : f18;
        motionEvent = (i16 & 16) != 0 ? null : motionEvent;
        kotlin.jvm.internal.o.g(trigger, "trigger");
        this.f286364a = trigger;
        this.f286365b = f16;
        this.f286366c = f17;
        this.f286367d = f18;
        this.f286368e = motionEvent;
    }

    @Override // k53.h
    public t a() {
        return this.f286364a;
    }

    @Override // k53.h
    public void b(j53.b gesture, j53.e pageGesture) {
        kotlin.jvm.internal.o.g(gesture, "gesture");
        kotlin.jvm.internal.o.g(pageGesture, "pageGesture");
        t tVar = t.f286381d;
        MotionEvent motionEvent = this.f286368e;
        float f16 = this.f286367d;
        float f17 = this.f286366c;
        float f18 = this.f286365b;
        t tVar2 = this.f286364a;
        if (tVar2 == tVar) {
            String content = "ScaleEvent: cancel viewpager " + f18 + ", " + f17 + ", " + f16;
            kotlin.jvm.internal.o.g(content, "content");
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            motionEventObtain.setAction(3);
            pageGesture.d(motionEventObtain);
            return;
        }
        if (tVar2 == t.f286382e) {
            String content2 = "ScaleEvent: into adapterScale " + f18 + ", " + f17 + ", " + f16;
            kotlin.jvm.internal.o.g(content2, "content");
            ((PreviewGestureContainer) gesture).z(f18, f17, f16);
            return;
        }
        if (tVar2 != t.f286383f || motionEvent == null) {
            return;
        }
        PreviewGestureContainer previewGestureContainer = (PreviewGestureContainer) gesture;
        previewGestureContainer.c(motionEvent);
        KeyEvent.Callback contentView = previewGestureContainer.getContentView();
        p43.a aVar = contentView instanceof p43.a ? (p43.a) contentView : null;
        if (aVar == null) {
            return;
        }
        aVar.b();
    }
}
