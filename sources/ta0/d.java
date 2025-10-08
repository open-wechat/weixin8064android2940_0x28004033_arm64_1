package ta0;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes11.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f362765d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(k kVar) {
        super(0);
        this.f362765d = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        k kVar = this.f362765d;
        long j16 = kVar.f362774a.f383282c;
        if (j16 > 0) {
            m2.j(kVar.d(), "startDelayRelease:" + j16 + ", deepBackground", null);
            ah0.v.V(new j(kVar, 100, j16));
        }
        return f0.f319900a;
    }
}
