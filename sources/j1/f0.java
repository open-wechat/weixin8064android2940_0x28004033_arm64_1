package j1;

import java.util.List;

/* loaded from: classes12.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f275600d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f275601e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(kotlin.jvm.internal.f0 f0Var, List list) {
        super(3);
        this.f275600d = f0Var;
        this.f275601e = list;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        e applier = (e) obj;
        kotlin.jvm.internal.o.g(applier, "applier");
        kotlin.jvm.internal.o.g((n4) obj2, "<anonymous parameter 1>");
        kotlin.jvm.internal.o.g((c4) obj3, "<anonymous parameter 2>");
        int i16 = this.f275600d.f292775d;
        List list = this.f275601e;
        int size = list.size();
        for (int i17 = 0; i17 < size; i17++) {
            Object obj4 = list.get(i17);
            int i18 = i16 + i17;
            applier.g(i18, obj4);
            applier.f(i18, obj4);
        }
        return oh5.f0.f319900a;
    }
}
