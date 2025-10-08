package c35;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f19431d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(z zVar) {
        super(0);
        this.f19431d = zVar;
    }

    @Override // di5.a
    public Object invoke() {
        z zVar = this.f19431d;
        qb3.f fVarB = (q25.d) ((oh5.n) zVar.f19465o).getValue();
        if (!x8.K0(zVar.f19457d)) {
            fVarB = ((q25.r) ((oh5.n) zVar.f19463m).getValue()).b((q25.d) ((oh5.n) zVar.f19465o).getValue());
        }
        return ((Boolean) ((oh5.n) zVar.f19462i).getValue()).booleanValue() ? ((q25.f) ((oh5.n) zVar.f19466p).getValue()).b(fVarB) : fVarB;
    }
}
