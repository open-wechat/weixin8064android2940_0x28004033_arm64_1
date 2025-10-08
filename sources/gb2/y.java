package gb2;

import com.tencent.mm.sdk.platformtools.m2;
import i72.m3;
import i72.o3;
import i72.p3;
import oh5.f0;

/* loaded from: classes3.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f237132d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l92.a f237133e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(z zVar, l92.a aVar) {
        super(0);
        this.f237132d = zVar;
        this.f237133e = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        p3 p3VarO3;
        m3 m3Var = (m3) this.f237132d.f237135b.l(m3.class);
        if (m3Var != null && (p3VarO3 = m3Var.O3()) != null) {
            String strB = this.f237133e.b();
            m2.j(p3VarO3.f267891b, "keepPayMic sdkId: ".concat(strB), null);
            o3 o3Var = (o3) p3VarO3.f267892c.get(strB);
            if (o3Var != null) {
                o3Var.f267879e = true;
            }
        }
        return f0.f319900a;
    }
}
