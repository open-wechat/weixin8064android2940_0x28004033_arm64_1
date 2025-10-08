package mt;

import ah0.v;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes11.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f306534d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(k kVar) {
        super(0);
        this.f306534d = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        k kVar = this.f306534d;
        if (!kVar.f306549d) {
            long j16 = kVar.f306546a.f383281b;
            if (j16 > 0) {
                m2.j(kVar.d(), "startDelayRelease:" + j16 + ", background", null);
                v.V(new j(kVar, 50, j16));
            }
        }
        return f0.f319900a;
    }
}
