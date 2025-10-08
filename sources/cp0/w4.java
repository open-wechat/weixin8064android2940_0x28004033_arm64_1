package cp0;

import android.content.Context;

/* loaded from: classes2.dex */
public final class w4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f205093d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w4(Context context) {
        super(0);
        this.f205093d = context;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f205093d.getResources().getDisplayMetrics().widthPixels);
    }
}
