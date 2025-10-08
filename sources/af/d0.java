package af;

import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes8.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ e0 f2784d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(e0 e0Var) {
        super(0);
        this.f2784d = e0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return new q3(this.f2784d.f2789b.getLooper());
    }
}
