package sf2;

import pp2.xa;
import wq4.ns0;
import wq4.ta2;

/* loaded from: classes7.dex */
public final class o5 implements xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w5 f355507d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k5 f355508e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f355509f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f355510g;

    public o5(w5 w5Var, k5 k5Var, String str, int i16) {
        this.f355507d = w5Var;
        this.f355508e = k5Var;
        this.f355509f = str;
        this.f355510g = i16;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        ta2 req = (ta2) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SetProfileCoverViewModel", "onModifyResult, retCode: " + ret.getInteger(1) + " retMsg:" + ret.getString(2), null);
        kotlinx.coroutines.l.c(this.f355507d.getMainScope(), th5.m.f364638d, kotlinx.coroutines.z0.DEFAULT, new n5(this.f355508e, this.f355509f, this.f355510g, ret, null));
    }
}
