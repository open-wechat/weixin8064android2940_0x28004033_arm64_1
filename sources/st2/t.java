package st2;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes10.dex */
public final class t {

    /* renamed from: a */
    public final RecyclerView f358927a;

    /* renamed from: b */
    public final tt2.d f358928b;

    /* renamed from: c */
    public final int f358929c;

    /* renamed from: d */
    public final int f358930d;

    /* renamed from: e */
    public final int f358931e;

    /* renamed from: f */
    public final int f358932f;

    /* renamed from: g */
    public final oh5.g f358933g;

    public t(RecyclerView recyclerView, tt2.d scrollerView, int i16, int i17, int i18, int i19) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(scrollerView, "scrollerView");
        this.f358927a = recyclerView;
        this.f358928b = scrollerView;
        this.f358929c = i16;
        this.f358930d = i17;
        this.f358931e = i18;
        this.f358932f = i19;
        this.f358933g = oh5.h.a(new s(this));
    }

    public final float a(float f16) {
        RecyclerView recyclerView = this.f358927a;
        float fMin = Math.min(1.0f, recyclerView.computeVerticalScrollOffset() / (recyclerView.computeVerticalScrollRange() - recyclerView.getHeight()));
        recyclerView.getHeight();
        return f16 * fMin;
    }

    public final int b() {
        return ((Number) ((oh5.n) this.f358933g).getValue()).intValue();
    }
}
