package sr0;

import android.content.Context;

/* loaded from: classes2.dex */
public final class u2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f358225d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(Context context) {
        super(0);
        this.f358225d = context;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f358225d.getResources().getDisplayMetrics().widthPixels);
    }
}
