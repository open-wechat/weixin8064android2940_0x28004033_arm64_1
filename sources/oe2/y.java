package oe2;

/* loaded from: classes9.dex */
public class y implements com.tencent.mm.pluginsdk.ui.r1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f319158a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.pluginsdk.ui.t1 f319159b;

    public y(z zVar, String str, com.tencent.mm.pluginsdk.ui.t1 t1Var) {
        this.f319158a = str;
        this.f319159b = t1Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.r1
    public boolean U(String str) {
        if (!this.f319158a.equals(str)) {
            return true;
        }
        com.tencent.mm.pluginsdk.ui.t1 t1Var = this.f319159b;
        com.tencent.mm.pluginsdk.ui.t1.f180879q.d(t1Var.f180889p);
        t1Var.f180888o = null;
        return true;
    }
}
