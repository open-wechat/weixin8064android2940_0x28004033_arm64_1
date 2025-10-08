package cj2;

import fk2.l1;
import fk2.p1;
import g32.d3;
import java.util.LinkedList;
import wq4.al2;

/* loaded from: classes2.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f24122d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.protobuf.g f24123e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ al2 f24124f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ LinkedList f24125g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f24126h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(i1 i1Var, com.tencent.mm.protobuf.g gVar, al2 al2Var, LinkedList linkedList, boolean z16) {
        super(0);
        this.f24122d = i1Var;
        this.f24123e = gVar;
        this.f24124f = al2Var;
        this.f24125g = linkedList;
        this.f24126h = z16;
    }

    @Override // di5.a
    public Object invoke() {
        i1 i1Var = this.f24122d;
        d3 d3Var = new d3(i1Var.f24094a, 0, this.f24123e, this.f24124f, this.f24125g, true, false, false, 0, false, null, null, null, 8128, null);
        d3Var.f235415t = new j0(this.f24126h, i1Var);
        d3Var.f235414s = new k0(i1Var);
        l1 l1VarE = p1.f230543a.e(i1Var.f24094a);
        if (l1VarE != null) {
            if (!(l1VarE.f230415a && !l1VarE.f230417b)) {
                l1VarE = null;
            }
            if (l1VarE != null) {
                l1VarE.f230432i0 = 1;
            }
        }
        return d3Var;
    }
}
