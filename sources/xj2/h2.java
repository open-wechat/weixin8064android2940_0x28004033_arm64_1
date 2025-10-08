package xj2;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;

/* loaded from: classes3.dex */
public final class h2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j2 f424144d;

    /* renamed from: e */
    public final /* synthetic */ tb2.e f424145e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(j2 j2Var, tb2.e eVar) {
        super(0);
        this.f424144d = j2Var;
        this.f424145e = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        j2 j2Var = this.f424144d;
        e4 e4Var = new e4(j2Var.f424152f, (d4) new g2(j2Var, this.f424145e), true);
        e4Var.setLogging(false);
        return e4Var;
    }
}
