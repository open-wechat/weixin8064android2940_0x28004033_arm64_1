package m82;

import com.tencent.mm.modelbase.n1;
import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;
import rg0.j1;

/* loaded from: classes.dex */
public final class e extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n1 f303339d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f303340e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(n1 n1Var, f fVar) {
        super(1);
        this.f303339d = n1Var;
        this.f303340e = fVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        j1.d().s(this.f303339d.getType(), this.f303340e);
        return f0.f319900a;
    }
}
