package dd2;

import java.util.LinkedList;
import oh5.f0;

/* loaded from: classes.dex */
public final class f extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f210250d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(LinkedList linkedList) {
        super(1);
        this.f210250d = linkedList;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String id6 = (String) obj;
        kotlin.jvm.internal.o.g(id6, "id");
        this.f210250d.add(id6);
        return f0.f319900a;
    }
}
