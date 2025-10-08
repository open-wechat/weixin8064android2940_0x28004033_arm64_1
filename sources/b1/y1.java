package b1;

import java.util.List;

/* loaded from: classes12.dex */
public final class y1 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f10860a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10861b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10862c;

    /* renamed from: d, reason: collision with root package name */
    public final v1 f10863d;

    /* renamed from: e, reason: collision with root package name */
    public final k1 f10864e;

    /* renamed from: f, reason: collision with root package name */
    public final k2 f10865f;

    /* renamed from: g, reason: collision with root package name */
    public final di5.p f10866g;

    public y1(boolean z16, List slotSizesSums, int i16, int i17, int i18, v1 measuredItemProvider, k1 spanLayoutProvider, k2 measuredLineFactory) {
        kotlin.jvm.internal.o.g(slotSizesSums, "slotSizesSums");
        kotlin.jvm.internal.o.g(measuredItemProvider, "measuredItemProvider");
        kotlin.jvm.internal.o.g(spanLayoutProvider, "spanLayoutProvider");
        kotlin.jvm.internal.o.g(measuredLineFactory, "measuredLineFactory");
        this.f10860a = z16;
        this.f10861b = i17;
        this.f10862c = i18;
        this.f10863d = measuredItemProvider;
        this.f10864e = spanLayoutProvider;
        this.f10865f = measuredLineFactory;
        this.f10866g = new x1(slotSizesSums, i16, this);
    }

    public final w1 a(int i16) {
        i1 i1VarB = this.f10864e.b(i16);
        List spans = i1VarB.f10705b;
        int size = spans.size();
        int i17 = i1VarB.f10704a;
        int i18 = (size == 0 || i17 + size == this.f10861b) ? 0 : this.f10862c;
        u1[] u1VarArr = new u1[size];
        int i19 = 0;
        for (int i26 = 0; i26 < size; i26++) {
            int i27 = (int) ((d) spans.get(i26)).f10628a;
            long j16 = ((i3.c) ((x1) this.f10866g).invoke(Integer.valueOf(i19), Integer.valueOf(i27))).f266494a;
            i19 += i27;
            u1VarArr[i26] = this.f10863d.a(i17 + i26, i18, j16);
        }
        i0 i0Var = (i0) this.f10865f;
        i0Var.getClass();
        kotlin.jvm.internal.o.g(spans, "spans");
        return new w1(i16, u1VarArr, spans, i0Var.f10700a, i0Var.f10701b.size(), ((androidx.compose.foundation.lazy.layout.s) i0Var.f10702c).getLayoutDirection(), i18, i0Var.f10703d, null);
    }
}
