package af1;

import com.tencent.mm.plugin.appbrand.jsapi.m5;
import oh5.f0;

/* loaded from: classes8.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ e f2837d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f2838e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        super(0);
        this.f2837d = eVar;
        this.f2838e = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        f fVar = this.f2837d.f2840b;
        m5 m5Var = fVar.f2841a;
        fVar.f2841a = null;
        if (m5Var != null) {
            if (s.F) {
                String str = this.f2837d.f2839a;
            }
            this.f2838e.j(m5Var, null);
        }
        return f0.f319900a;
    }
}
