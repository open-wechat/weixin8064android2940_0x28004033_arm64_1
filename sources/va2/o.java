package va2;

import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import ph5.n0;
import wq4.th1;

/* loaded from: classes3.dex */
public final class o extends androidx.recyclerview.widget.b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f380593a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f380594b;

    public o(p pVar, ArrayList arrayList) {
        this.f380593a = pVar;
        this.f380594b = arrayList;
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean a(int i16, int i17) {
        ga2.h hVar;
        ga2.h hVar2;
        ga2.i iVar = (ga2.i) n0.Y(this.f380593a.f380602h, i16);
        Integer numValueOf = null;
        Integer numValueOf2 = (iVar == null || (hVar2 = iVar.f236970d) == null) ? null : Integer.valueOf(hVar2.ordinal());
        ga2.i iVar2 = (ga2.i) n0.Y(this.f380594b, i17);
        if (iVar2 != null && (hVar = iVar2.f236970d) != null) {
            numValueOf = Integer.valueOf(hVar.ordinal());
        }
        return kotlin.jvm.internal.o.b(numValueOf2, numValueOf);
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean b(int i16, int i17) {
        th1 th1Var;
        FinderContact finderContact;
        th1 th1Var2;
        FinderContact finderContact2;
        ga2.i iVar = (ga2.i) n0.Y(this.f380593a.f380602h, i16);
        String username = null;
        String username2 = (iVar == null || (th1Var2 = iVar.f236971e) == null || (finderContact2 = (FinderContact) th1Var2.getCustom(0)) == null) ? null : finderContact2.getUsername();
        ga2.i iVar2 = (ga2.i) n0.Y(this.f380594b, i17);
        if (iVar2 != null && (th1Var = iVar2.f236971e) != null && (finderContact = (FinderContact) th1Var.getCustom(0)) != null) {
            username = finderContact.getUsername();
        }
        return kotlin.jvm.internal.o.b(username2, username);
    }

    @Override // androidx.recyclerview.widget.b0
    public int d() {
        return this.f380594b.size();
    }

    @Override // androidx.recyclerview.widget.b0
    public int e() {
        return this.f380593a.f380602h.size();
    }
}
