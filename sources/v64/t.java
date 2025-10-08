package v64;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes14.dex */
public final class t extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ x f379501d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(x xVar) {
        super(1);
        this.f379501d = xVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        y64.b it = (y64.b) obj;
        kotlin.jvm.internal.o.g(it, "it");
        x xVar = this.f379501d;
        m2.j(xVar.f379507k, "onPlayStarted", null);
        x.r(xVar);
        xVar.f379517u = true;
        long j16 = xVar.f379519w;
        y64.v vVar = xVar.f379508l;
        String str = xVar.f379507k;
        if (j16 >= 0) {
            m2.j(str, "onPlayStarted seek to target:" + xVar.f379519w, null);
            vVar.z((int) xVar.f379519w, true, new r(xVar));
            xVar.f379519w = -1L;
        } else {
            long j17 = xVar.f379509m;
            if (j17 < 0 || xVar.f379510n <= 0 || j17 >= xVar.f379514r) {
                x.q(xVar);
            } else {
                m2.j(str, "onPlayStarted seek to playRange:[" + xVar.f379509m + ',' + xVar.f379510n + ']', null);
                vVar.z((int) xVar.f379509m, true, new s(xVar));
            }
        }
        return f0.f319900a;
    }
}
