package to2;

import java.util.LinkedList;
import wq4.zs0;

/* loaded from: classes2.dex */
public final class p extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f366325d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(s sVar) {
        super(1);
        this.f366325d = sVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        zs0 it = (zs0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        boolean z16 = it.getInteger(3) == 0;
        s sVar = this.f366325d;
        sVar.f366364m = z16;
        sVar.f366363i = it.getByteString(2);
        sVar.f366365n = false;
        LinkedList list = it.getList(1);
        kotlin.jvm.internal.o.f(list, "getObject(...)");
        sVar.C3(list);
        return oh5.f0.f319900a;
    }
}
