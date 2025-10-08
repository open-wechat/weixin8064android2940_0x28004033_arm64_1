package cf4;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.UUID;

/* loaded from: classes10.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ u f23462d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(u uVar) {
        super(0);
        this.f23462d = uVar;
    }

    @Override // di5.a
    public Object invoke() {
        u uVar = this.f23462d;
        af4.r.f2938a = uVar.f23469a.f237853a;
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        af4.r.f2940c = string;
        int iOrdinal = uVar.f23469a.f237858f.ordinal();
        if (iOrdinal == 0) {
            u.b(uVar);
        } else if (iOrdinal == 1) {
            u.c(uVar);
        } else if (iOrdinal == 2) {
            m2.j("WeCoinConsumeLogic", "directIfEnoughCoin", null);
            uVar.g();
            new bf4.e().j().s(new g(uVar));
        }
        return oh5.f0.f319900a;
    }
}
