package jp0;

import android.content.Context;

/* loaded from: classes2.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f281683d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(Context context) {
        super(0);
        this.f281683d = context;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f281683d.getResources().getDisplayMetrics().widthPixels);
    }
}
