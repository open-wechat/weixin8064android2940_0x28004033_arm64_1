package rg2;

import java.util.ArrayList;
import kotlin.coroutines.Continuation;
import wq4.t22;

/* loaded from: classes2.dex */
public final class p2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t2 f345782d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f345783e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f345784f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ t22 f345785g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(t2 t2Var, ArrayList arrayList, ArrayList arrayList2, t22 t22Var, Continuation continuation) {
        super(2, continuation);
        this.f345782d = t2Var;
        this.f345783e = arrayList;
        this.f345784f = arrayList2;
        this.f345785g = t22Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p2(this.f345782d, this.f345783e, this.f345784f, this.f345785g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        p2 p2Var = (p2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        p2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x021f A[EDGE_INSN: B:236:0x021f->B:138:0x021f BREAK  A[LOOP:4: B:96:0x01ae->B:240:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:240:? A[LOOP:4: B:96:0x01ae->B:240:?, LOOP_END, SYNTHETIC] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 787
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rg2.p2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
