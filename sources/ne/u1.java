package ne;

import com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public final class u1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f310661d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(LinkedList linkedList) {
        super(1);
        this.f310661d = linkedList;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f310661d.add(LaunchParcel.a(com.tencent.mm.plugin.appbrand.appstorage.k1.i(it)));
        return oh5.f0.f319900a;
    }
}
