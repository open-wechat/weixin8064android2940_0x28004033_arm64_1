package y62;

import com.tencent.mm.view.MMPAGView;

/* loaded from: classes3.dex */
public final class io implements s65.v1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ to f430922d;

    public io(to toVar) {
        this.f430922d = toVar;
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) {
        to toVar = this.f430922d;
        toVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j(toVar.f431830m, "on animate end", null);
    }

    @Override // s65.v1
    public void d(MMPAGView mMPAGView) {
        String str = this.f430922d.f431830m;
        StringBuilder sb6 = new StringBuilder("on animate progress = ");
        sb6.append(mMPAGView != null ? Double.valueOf(mMPAGView.getProgress()) : null);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
    }
}
