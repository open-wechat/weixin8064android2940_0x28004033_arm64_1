package ri2;

import android.os.Handler;
import android.view.Display;
import android.view.MotionEvent;
import oh5.f0;

/* loaded from: classes11.dex */
public final class e extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ f f346316d;

    /* renamed from: e */
    public final /* synthetic */ Display.Mode f346317e;

    /* renamed from: f */
    public final /* synthetic */ Display.Mode f346318f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, Display.Mode mode, Display.Mode mode2) {
        super(1);
        this.f346316d = fVar;
        this.f346317e = mode;
        this.f346318f = mode2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MotionEvent event = (MotionEvent) obj;
        kotlin.jvm.internal.o.g(event, "event");
        event.getAction();
        f fVar = this.f346316d;
        fVar.D3(this.f346317e);
        oh5.g gVar = fVar.f346319d;
        ((Handler) gVar.getValue()).removeCallbacksAndMessages(null);
        oh5.g gVar2 = fVar.f346320e;
        ((b) gVar2.getValue()).f346312d = this.f346318f;
        ((Handler) gVar.getValue()).postDelayed((b) gVar2.getValue(), 2000L);
        return f0.f319900a;
    }
}
