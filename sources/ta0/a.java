package ta0;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes11.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f362757d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(k kVar) {
        super(0);
        this.f362757d = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        k kVar = this.f362757d;
        if (!kVar.f362777d) {
            long j16 = kVar.f362774a.f383281b;
            if (j16 > 0) {
                m2.j(kVar.d(), "startDelayRelease:" + j16 + ", background", null);
                ah0.v.V(new j(kVar, 50, j16));
            }
        }
        return f0.f319900a;
    }
}
