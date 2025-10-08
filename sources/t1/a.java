package t1;

import java.util.List;

/* loaded from: classes.dex */
public final class a extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f360111d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(List list) {
        super(1);
        this.f360111d = list;
    }

    @Override // di5.l
    public Object invoke(Object state) {
        kotlin.jvm.internal.o.g(state, "state");
        List list = this.f360111d;
        int size = list.size();
        for (int i16 = 0; i16 < size; i16++) {
            ((di5.l) list.get(i16)).invoke(state);
        }
        return oh5.f0.f319900a;
    }
}
