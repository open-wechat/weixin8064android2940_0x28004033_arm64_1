package ev0;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes11.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final e f224103d = new e();

    public e() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("recordExptGet hasGetExpt:");
        g gVar = t.A;
        sb6.append(g.a(gVar));
        sb6.append(" hasCallNewInitBegin:");
        sb6.append(t.C);
        sb6.append(" isGetExptBeforeInit:");
        sb6.append(gVar.b());
        sb6.append(" isSupportInitContact:");
        sb6.append(((Boolean) ((oh5.n) t.D).getValue()).booleanValue());
        m2.j("MicroMsg.NetSceneInit.dkInit", sb6.toString(), null);
        return f0.f319900a;
    }
}
