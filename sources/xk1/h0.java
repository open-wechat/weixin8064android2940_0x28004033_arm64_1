package xk1;

import android.os.Looper;

/* loaded from: classes6.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f424379d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(int i16) {
        super(0);
        this.f424379d = i16;
    }

    @Override // di5.a
    public Object invoke() {
        Looper.myQueue().addIdleHandler(new g0(this.f424379d));
        return oh5.f0.f319900a;
    }
}
