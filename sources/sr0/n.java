package sr0;

import android.content.Context;

/* loaded from: classes12.dex */
public abstract class n implements tr0.c {

    /* renamed from: a */
    public final int f358125a;

    /* renamed from: b */
    public final int f358126b;

    /* renamed from: c */
    public final oh5.g f358127c;

    public n(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f358125a = (int) (js4.m.a(com.tencent.mm.sdk.platformtools.a3.f181960a).getDisplayMetrics().density * 30);
        this.f358126b = (int) (js4.m.a(com.tencent.mm.sdk.platformtools.a3.f181960a).getDisplayMetrics().density * 8);
        this.f358127c = oh5.h.a(new m(context));
    }

    public final float a() {
        return ((Number) ((oh5.n) this.f358127c).getValue()).floatValue();
    }
}
