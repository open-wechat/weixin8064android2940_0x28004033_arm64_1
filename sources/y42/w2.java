package y42;

import wq4.kr4;
import wq4.kw5;

/* loaded from: classes2.dex */
public final class w2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kw5 f429727d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(kw5 kw5Var) {
        super(1);
        this.f429727d = kw5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        kr4 it = (kr4) obj;
        kotlin.jvm.internal.o.g(it, "it");
        StringBuilder sb6 = new StringBuilder("Succeed to preload POI basic info, id:");
        kw5 kw5Var = this.f429727d;
        sb6.append(kw5Var.getString(5));
        sb6.append(" name:");
        sb6.append(kw5Var.getString(3));
        com.tencent.mm.sdk.platformtools.m2.j("PoiPreloadAndJumpHandler", sb6.toString(), null);
        return oh5.f0.f319900a;
    }
}
