package ri0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j0 f346162d;

    /* renamed from: e */
    public final /* synthetic */ int f346163e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(j0 j0Var, int i16) {
        super(0);
        this.f346162d = j0Var;
        this.f346163e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        j1 j1Var = this.f346162d.f346182p;
        if (j1Var != null) {
            StringBuilder sb6 = new StringBuilder("updateMirrorMode mirrorMode:");
            int i16 = this.f346163e;
            sb6.append(i16);
            sb6.append(" mirror:");
            sb6.append(j1Var.f328723o);
            m2.j("MicroMsg.LiveTexEditRenderer", sb6.toString(), null);
            j1Var.Q = i16;
        }
        return oh5.f0.f319900a;
    }
}
