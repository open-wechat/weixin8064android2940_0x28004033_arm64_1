package j1;

import java.util.List;

/* loaded from: classes12.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j4 f275773d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f275774e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f275775f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(j4 j4Var, d dVar, List list) {
        super(3);
        this.f275773d = j4Var;
        this.f275774e = dVar;
        this.f275775f = list;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        e applier = (e) obj;
        n4 slots = (n4) obj2;
        c4 rememberManager = (c4) obj3;
        kotlin.jvm.internal.o.g(applier, "applier");
        kotlin.jvm.internal.o.g(slots, "slots");
        kotlin.jvm.internal.o.g(rememberManager, "rememberManager");
        List list = this.f275775f;
        j4 j4Var = this.f275773d;
        n4 n4VarH = j4Var.h();
        try {
            int size = list.size();
            for (int i16 = 0; i16 < size; i16++) {
                ((di5.q) list.get(i16)).invoke(applier, n4VarH, rememberManager);
            }
            n4VarH.e();
            int i17 = slots.f275744m;
            slots.f275744m = i17 + 1;
            if (i17 == 0) {
                slots.f275747p.b(((slots.f275733b.length / 5) - slots.f275737f) - slots.f275738g);
            }
            d dVar = this.f275774e;
            dVar.getClass();
            slots.s(j4Var, j4Var.d(dVar));
            slots.i();
            return oh5.f0.f319900a;
        } catch (Throwable th6) {
            n4VarH.e();
            throw th6;
        }
    }
}
