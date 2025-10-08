package sf2;

import kotlin.Result;
import pp2.xa;
import wq4.ns0;
import wq4.ta2;

/* loaded from: classes.dex */
public final class m5 implements xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f355472d;

    public m5(kotlinx.coroutines.q qVar) {
        this.f355472d = qVar;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        ta2 req = (ta2) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SetProfileCoverViewModel", "onModifyResult, retCode: " + ret.getInteger(1) + " retMsg:" + ret.getString(2), null);
        Result.Companion companion = Result.INSTANCE;
        ((kotlinx.coroutines.r) this.f355472d).resumeWith(Result.m311constructorimpl(new oh5.l(Integer.valueOf(ret.getInteger(1)), ret.getString(2))));
    }
}
