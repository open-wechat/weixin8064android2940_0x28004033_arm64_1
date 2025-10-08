package k32;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.qs2;
import wq4.ta2;

/* loaded from: classes7.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f286037d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(di5.l lVar) {
        super(1);
        this.f286037d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        qs2 qs2Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        q0.f286042e.getClass();
        String str = q0.f286043f;
        StringBuilder sb6 = new StringBuilder("upload head img errType ");
        String string = null;
        sb6.append(fVar != null ? Integer.valueOf(fVar.f66520a) : null);
        sb6.append(" errCode ");
        sb6.append(fVar != null ? Integer.valueOf(fVar.f66521b) : null);
        sb6.append(" errMsg ");
        sb6.append(fVar != null ? fVar.f66522c : null);
        m2.j(str, sb6.toString(), null);
        ta2 ta2Var = new ta2();
        if (fVar != null && (qs2Var = (qs2) fVar.f66523d) != null) {
            string = qs2Var.getString(3);
        }
        ta2Var.set(3, string);
        this.f286037d.invoke(ta2Var);
        return oh5.f0.f319900a;
    }
}
