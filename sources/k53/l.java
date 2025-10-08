package k53;

import android.view.KeyEvent;
import android.view.MotionEvent;
import com.tencent.mm.plugin.media.view.gesture.PreviewGestureContainer;
import com.tencent.mm.ui.widget.cropview.CropLayout;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class l implements h {

    /* renamed from: a */
    public final t f286356a;

    /* renamed from: b */
    public final MotionEvent f286357b;

    /* renamed from: c */
    public final MotionEvent f286358c;

    /* renamed from: d */
    public final float f286359d;

    /* renamed from: e */
    public final float f286360e;

    public l(t trigger, MotionEvent motionEvent, MotionEvent e26, float f16, float f17) {
        kotlin.jvm.internal.o.g(trigger, "trigger");
        kotlin.jvm.internal.o.g(e26, "e2");
        this.f286356a = trigger;
        this.f286357b = motionEvent;
        this.f286358c = e26;
        this.f286359d = f16;
        this.f286360e = f17;
    }

    @Override // k53.h
    public t a() {
        return this.f286356a;
    }

    @Override // k53.h
    public void b(j53.b gesture, j53.e pageGesture) {
        kotlin.jvm.internal.o.g(gesture, "gesture");
        kotlin.jvm.internal.o.g(pageGesture, "pageGesture");
        t tVar = t.f286386i;
        MotionEvent motionEvent = this.f286357b;
        MotionEvent event = this.f286358c;
        float f16 = this.f286360e;
        float f17 = this.f286359d;
        t tVar2 = this.f286356a;
        if (tVar2 == tVar) {
            String content = "MoveEvent: into dispatcher.onScroll(MOVE_SCROLL) " + f17 + ' ' + f16;
            kotlin.jvm.internal.o.g(content, "content");
            ((PreviewGestureContainer) gesture).f139821w1.onScroll(motionEvent, event, f17, f16);
            return;
        }
        if (tVar2 == t.f286387m) {
            String content2 = "MoveEvent: into dispatcher.onScroll(MOVE_VERTICAL_SCROLL) " + f17 + ' ' + f16;
            kotlin.jvm.internal.o.g(content2, "content");
            ((PreviewGestureContainer) gesture).f139821w1.onScroll(motionEvent, event, f17, f16);
            return;
        }
        if (tVar2 == t.f286385h) {
            ((PreviewGestureContainer) gesture).f139821w1.onDown(event);
            return;
        }
        if (tVar2 == t.f286389o) {
            PreviewGestureContainer previewGestureContainer = (PreviewGestureContainer) gesture;
            kotlin.jvm.internal.o.g(event, "event");
            previewGestureContainer.r();
            previewGestureContainer.s();
            previewGestureContainer.t();
            previewGestureContainer.v();
            previewGestureContainer.u();
            Objects.toString(previewGestureContainer.getVisibilityRect());
            Objects.toString(previewGestureContainer.getContentRectF());
            if (previewGestureContainer.r()) {
                CropLayout.G(previewGestureContainer, null, 1, null);
            }
            KeyEvent.Callback contentView = previewGestureContainer.getContentView();
            p43.a aVar = contentView instanceof p43.a ? (p43.a) contentView : null;
            if (aVar == null) {
                return;
            }
            aVar.b();
        }
    }

    public /* synthetic */ l(t tVar, MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17, int i16, kotlin.jvm.internal.i iVar) {
        this(tVar, (i16 & 2) != 0 ? null : motionEvent, motionEvent2, (i16 & 8) != 0 ? 0.0f : f16, (i16 & 16) != 0 ? 0.0f : f17);
    }
}
