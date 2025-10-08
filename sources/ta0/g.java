package ta0;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes11.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ k f362768d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(k kVar) {
        super(0);
        this.f362768d = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        k kVar = this.f362768d;
        kVar.f362777d = false;
        long j16 = kVar.f362774a.f383280a;
        if (j16 > 0) {
            m2.j(kVar.d(), "startDelayRelease:" + j16 + ", inactive", null);
            ah0.v.V(new j(kVar, 0, j16));
        }
        return f0.f319900a;
    }
}
