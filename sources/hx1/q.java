package hx1;

import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes13.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f265579d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r rVar) {
        super(0);
        this.f265579d = rVar;
    }

    @Override // di5.a
    public Object invoke() {
        q3 q3Var = new q3("hellhound_msgq", new p(this.f265579d));
        q3Var.setLogging(false);
        return q3Var;
    }
}
