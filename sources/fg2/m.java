package fg2;

import com.tencent.mm.sdk.platformtools.m2;
import sf2.f1;

/* loaded from: classes3.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f229117d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i0 f229118e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f1 f229119f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(di5.a aVar, i0 i0Var, f1 f1Var) {
        super(0);
        this.f229117d = aVar;
        this.f229118e = i0Var;
        this.f229119f = f1Var;
    }

    @Override // di5.a
    public Object invoke() {
        di5.a aVar = this.f229117d;
        if (aVar != null) {
            aVar.invoke();
        }
        boolean z16 = i0.L;
        m2.j(this.f229118e.t(), "checkAutoPlayByOutside: liveFinishCallback feed=" + this.f229119f, null);
        return oh5.f0.f319900a;
    }
}
