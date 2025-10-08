package wh2;

import com.tencent.mm.protobuf.g;
import g32.i4;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import ph5.n0;
import qp2.j;
import wq4.ar2;
import wq4.b91;
import wq4.cr2;
import wq4.i91;
import wq4.rq0;
import wq4.z81;

/* loaded from: classes2.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ug2.c f392077d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f392078e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(ug2.c cVar, String str) {
        super(0);
        this.f392077d = cVar;
        this.f392078e = str;
    }

    @Override // di5.a
    public Object invoke() {
        int i16;
        cr2 cr2Var = new cr2();
        rq0 rq0VarA = i4.f235504a.a(10200);
        ug2.c cVar = this.f392077d;
        z81 z81Var = cVar.f372832d;
        if (z81Var.B == 2) {
            i16 = 329;
        } else {
            ar2 ar2Var = z81Var.f415833r;
            i16 = ar2Var != null && ar2Var.f395040p == 10 ? 260 : 261;
        }
        rq0VarA.set(1, Integer.valueOf(i16));
        cr2Var.f396687d = rq0VarA;
        cr2Var.f396693m = 28;
        cr2Var.f396703w = cVar.f372833e.f406996d;
        g gVar = null;
        cr2Var.f396688e = null;
        cr2Var.f396705y = new LinkedList();
        cr2Var.B = this.f392078e;
        z81 z81Var2 = cVar.f372832d;
        int i17 = z81Var2.f415823e;
        if (i17 == 4) {
            LinkedList anchor_group = z81Var2.f415837v;
            o.f(anchor_group, "anchor_group");
            b91 b91Var = (b91) n0.Y(anchor_group, 0);
            if (b91Var != null) {
                gVar = b91Var.f395372e;
            }
        } else if (i17 == 5) {
            LinkedList product_group = z81Var2.f415838w;
            o.f(product_group, "product_group");
            i91 i91Var = (i91) n0.Y(product_group, 0);
            if (i91Var != null) {
                gVar = i91Var.f401418g;
            }
        }
        cr2Var.D = gVar;
        cr2Var.E = z81Var2.f415840y;
        return (j) cr2Var.b();
    }
}
