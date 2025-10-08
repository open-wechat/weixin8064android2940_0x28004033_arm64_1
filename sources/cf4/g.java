package cf4;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.oi3;

/* loaded from: classes10.dex */
public final class g implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f23425a;

    public g(u uVar) {
        this.f23425a = uVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        u uVar = this.f23425a;
        uVar.e();
        kotlin.jvm.internal.o.d(fVar);
        if (ff4.h.g(fVar)) {
            m2.e("WeCoinConsumeLogic", "cgi fail: " + fVar, null);
            uVar.d(new ge4.a(ge4.j.f237845d));
        } else {
            long j16 = ((oi3) fVar.f66523d).f406582d;
            ff4.h.l(j16);
            if (j16 >= uVar.f23469a.f237862j) {
                u.b(uVar);
            } else {
                u.c(uVar);
            }
        }
        return oh5.f0.f319900a;
    }
}
