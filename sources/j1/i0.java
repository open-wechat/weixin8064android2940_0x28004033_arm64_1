package j1;

import java.util.List;

/* loaded from: classes12.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f275632d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f275633e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(kotlin.jvm.internal.f0 f0Var, List list) {
        super(3);
        this.f275632d = f0Var;
        this.f275633e = list;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        e applier = (e) obj;
        n4 slots = (n4) obj2;
        c4 rememberManager = (c4) obj3;
        kotlin.jvm.internal.o.g(applier, "applier");
        kotlin.jvm.internal.o.g(slots, "slots");
        kotlin.jvm.internal.o.g(rememberManager, "rememberManager");
        int i16 = this.f275632d.f292775d;
        if (i16 > 0) {
            applier = new w2(applier, i16);
        }
        List list = this.f275633e;
        int size = list.size();
        for (int i17 = 0; i17 < size; i17++) {
            ((di5.q) list.get(i17)).invoke(applier, slots, rememberManager);
        }
        return oh5.f0.f319900a;
    }
}
