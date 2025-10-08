package k15;

import android.content.Context;

/* loaded from: classes2.dex */
public final class d1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f285632d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(Context context) {
        super(0);
        this.f285632d = context;
    }

    @Override // di5.a
    public Object invoke() {
        return Float.valueOf(this.f285632d.getResources().getDisplayMetrics().density);
    }
}
