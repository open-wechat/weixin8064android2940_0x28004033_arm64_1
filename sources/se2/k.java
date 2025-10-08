package se2;

import android.content.res.Resources;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import qe2.z2;
import wq4.as1;
import wq4.mm1;

/* loaded from: classes3.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f355040d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f355041e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(n nVar, boolean z16) {
        super(0);
        this.f355040d = nVar;
        this.f355041e = z16;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        mm1 mm1Var;
        as1 as1Var;
        LinkedList list;
        n nVar = this.f355040d;
        String str = nVar.B;
        StringBuilder sb6 = new StringBuilder("load more winner finish,success:");
        boolean z16 = this.f355041e;
        sb6.append(z16);
        sb6.append(",product size:");
        mm1 mm1Var2 = ((z2) nVar.P0(z2.class)).f336341o;
        sb6.append((mm1Var2 == null || (as1Var = (as1) mm1Var2.getCustom(4)) == null || (list = as1Var.getList(0)) == null) ? null : Integer.valueOf(list.size()));
        m2.j(str, sb6.toString(), null);
        if (z16 && (mm1Var = ((z2) nVar.P0(z2.class)).f336341o) != null) {
            nVar.B1(mm1Var);
        }
        return oh5.f0.f319900a;
    }
}
