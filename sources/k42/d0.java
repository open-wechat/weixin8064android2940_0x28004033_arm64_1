package k42;

import com.tencent.mm.app.l2;
import rd5.t0;

/* loaded from: classes9.dex */
public final class d0 implements l2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f286187d;

    public d0(i0 i0Var) {
        this.f286187d = i0Var;
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        ((t0) t0.f344539d).B(new c0(this.f286187d));
    }
}
