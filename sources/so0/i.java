package so0;

import android.view.View;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel;
import di5.p;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class i implements j {

    /* renamed from: a, reason: collision with root package name */
    public float f357664a;

    /* renamed from: b, reason: collision with root package name */
    public p f357665b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f357666c = oh5.h.a(new g(this));

    @Override // so0.j
    public void a(BaseComposingPanel panel, View animView, View backgroundView, p onTranslation, di5.a end) {
        o.g(panel, "panel");
        o.g(animView, "animView");
        o.g(backgroundView, "backgroundView");
        o.g(onTranslation, "onTranslation");
        o.g(end, "end");
        animView.animate().withEndAction(new h(end)).setDuration(300L).start();
    }

    @Override // so0.j
    public void b(BaseComposingPanel panel, View animView, View backgroundView, p onTranslation, di5.a end) {
        o.g(panel, "panel");
        o.g(animView, "animView");
        o.g(backgroundView, "backgroundView");
        o.g(onTranslation, "onTranslation");
        o.g(end, "end");
        this.f357665b = onTranslation;
        end.invoke();
    }
}
