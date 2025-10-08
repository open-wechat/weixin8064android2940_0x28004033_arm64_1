package re2;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes3.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f344595d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xd2.x f344596e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(s sVar, xd2.x xVar) {
        super(0);
        this.f344595d = sVar;
        this.f344596e = xVar;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j(this.f344595d.f344606g, "resumeStatus statusResume:" + this.f344595d.f344611o + ",lotteryInfo:" + this.f344596e, null);
        if (this.f344596e.f422778d != null && !this.f344595d.f344611o) {
            this.f344595d.f344611o = true;
            d0 d0VarC = s.c(this.f344595d, this.f344596e);
            d0VarC.f344580e = true;
            m2.j(this.f344595d.f344606g, "resumeStatus " + d0VarC, null);
            this.f344595d.t(d0VarC.f344576a, d0VarC.f344577b, d0VarC.f344579d, d0VarC.f344580e);
        }
        return f0.f319900a;
    }
}
