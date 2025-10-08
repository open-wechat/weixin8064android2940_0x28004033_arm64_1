package uq0;

import android.content.Context;

/* loaded from: classes2.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f374751d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(Context context) {
        super(0);
        this.f374751d = context;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f374751d.getResources().getDisplayMetrics().widthPixels);
    }
}
