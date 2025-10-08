package cj2;

import java.util.LinkedList;
import kotlin.coroutines.Continuation;
import wq4.al2;

/* loaded from: classes2.dex */
public final class m0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f24137d;

    /* renamed from: e, reason: collision with root package name */
    public Object f24138e;

    /* renamed from: f, reason: collision with root package name */
    public int f24139f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f24140g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f24141h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ i1 f24142i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ d0 f24143m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.protobuf.g f24144n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ al2 f24145o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ LinkedList f24146p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f24147q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(di5.l lVar, i1 i1Var, d0 d0Var, com.tencent.mm.protobuf.g gVar, al2 al2Var, LinkedList linkedList, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f24141h = lVar;
        this.f24142i = i1Var;
        this.f24143m = d0Var;
        this.f24144n = gVar;
        this.f24145o = al2Var;
        this.f24146p = linkedList;
        this.f24147q = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        m0 m0Var = new m0(this.f24141h, this.f24142i, this.f24143m, this.f24144n, this.f24145o, this.f24146p, this.f24147q, continuation);
        m0Var.f24140g = obj;
        return m0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0183  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 393
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cj2.m0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
