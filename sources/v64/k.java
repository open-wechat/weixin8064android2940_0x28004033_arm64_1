package v64;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes13.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ n f379475d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(n nVar) {
        super(0);
        this.f379475d = nVar;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j(this.f379475d.f379478k, "start finished ensure imageBitmap, isStarted:" + this.f379475d.f379492y + ", isPlaying:" + this.f379475d.f379491x + ", isInvokeOnPlayStarted:" + this.f379475d.B, null);
        this.f379475d.f379491x = true;
        n.p(this.f379475d);
        n nVar = this.f379475d;
        synchronized (nVar) {
            if (!nVar.B) {
                ah0.v.V(new f(nVar));
                nVar.B = true;
            }
        }
        return f0.f319900a;
    }
}
