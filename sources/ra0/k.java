package ra0;

import oh5.f0;
import vj.e8;

/* loaded from: classes14.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f343693d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f343694e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f343695f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(n nVar, int i16, String str) {
        super(0);
        this.f343693d = nVar;
        this.f343694e = i16;
        this.f343695f = str;
    }

    @Override // di5.a
    public Object invoke() {
        n nVar = this.f343693d;
        i iVar = nVar.f343698d;
        double dB = iVar != null ? iVar.b() : 0.0d;
        if (nVar.f343699e == q.f343711f) {
            nVar.f343699e = q.f343709d;
            e8 e8Var = nVar.f343703i;
            if (e8Var != null) {
                e8Var.a(this.f343694e, this.f343695f, dB);
            }
        }
        return f0.f319900a;
    }
}
