package p23;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f323854d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(r0 r0Var) {
        super(0);
        this.f323854d = r0Var;
    }

    @Override // di5.a
    public Object invoke() {
        r0 r0Var = this.f323854d;
        y33.n nVar = r0Var.f323897r;
        if (nVar != null && nVar.f429396c == 0) {
            boolean z16 = x8.f182599a;
            nVar.f429396c = SystemClock.elapsedRealtime();
        }
        if (r0Var.f323900u == null) {
            r0Var.f323895p = true;
            r0Var.f323883d.invoke();
        }
        return oh5.f0.f319900a;
    }
}
