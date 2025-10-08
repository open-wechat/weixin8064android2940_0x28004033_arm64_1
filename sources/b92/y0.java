package b92;

import java.util.List;

/* loaded from: classes14.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f13389d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f13390e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y82.c f13391f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(c1 c1Var, int i16, y82.c cVar) {
        super(1);
        this.f13389d = c1Var;
        this.f13390e = i16;
        this.f13391f = cVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        List list = (List) obj;
        if (list != null) {
            ah0.v.V(new x0(this.f13389d, list, this.f13390e, this.f13391f));
        }
        return oh5.f0.f319900a;
    }
}
