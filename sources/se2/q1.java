package se2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import qe2.z2;
import wq4.as1;
import wq4.mm1;

/* loaded from: classes3.dex */
public final class q1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u1 f355095d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f355096e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(u1 u1Var, boolean z16) {
        super(0);
        this.f355095d = u1Var;
        this.f355096e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        mm1 mm1Var;
        as1 as1Var;
        LinkedList list;
        u1 u1Var = this.f355095d;
        String str = u1Var.f355122e;
        StringBuilder sb6 = new StringBuilder("load more winner finish,success:");
        boolean z16 = this.f355096e;
        sb6.append(z16);
        sb6.append(",product size:");
        i0 i0Var = u1Var.f355118a;
        mm1 mm1Var2 = ((z2) i0Var.P0(z2.class)).f336341o;
        sb6.append((mm1Var2 == null || (as1Var = (as1) mm1Var2.getCustom(4)) == null || (list = as1Var.getList(0)) == null) ? null : Integer.valueOf(list.size()));
        m2.j(str, sb6.toString(), null);
        if (z16 && (mm1Var = ((z2) i0Var.P0(z2.class)).f336341o) != null) {
            u1Var.a(mm1Var);
        }
        return oh5.f0.f319900a;
    }
}
