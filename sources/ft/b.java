package ft;

import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;
import rd5.t0;
import wq4.ln2;

/* loaded from: classes7.dex */
public final class b extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ln2 f233308d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f233309e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ln2 ln2Var, l lVar) {
        super(1);
        this.f233308d = ln2Var;
        this.f233309e = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((t0) t0.f344539d).B(new a((ln2) obj, this.f233308d, this.f233309e));
        return f0.f319900a;
    }
}
