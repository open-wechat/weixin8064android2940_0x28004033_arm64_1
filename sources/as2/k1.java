package as2;

import android.os.PowerManager;

/* loaded from: classes7.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f8952d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(l1 l1Var) {
        super(0);
        this.f8952d = l1Var;
    }

    @Override // di5.a
    public Object invoke() {
        return ((PowerManager) ((oh5.n) this.f8952d.f8935h).getValue()).newWakeLock(26, "wx:MsgWindowLock");
    }
}
