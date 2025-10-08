package mt;

import ah0.v;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes11.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f306537d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(k kVar) {
        super(0);
        this.f306537d = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        k kVar = this.f306537d;
        long j16 = kVar.f306546a.f383282c;
        if (j16 > 0) {
            m2.j(kVar.d(), "startDelayRelease:" + j16 + ", deepBackground", null);
            v.V(new j(kVar, 100, j16));
        }
        return f0.f319900a;
    }
}
