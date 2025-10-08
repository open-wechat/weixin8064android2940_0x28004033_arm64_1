package y31;

import java.util.List;

/* loaded from: classes8.dex */
public final class u extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e65.b f429043d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(e65.b bVar) {
        super(4);
        this.f429043d = bVar;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String errMsg = (String) obj2;
        List list = (List) obj3;
        i iVar = (i) obj4;
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        e65.b bVar = this.f429043d;
        if (zBooleanValue) {
            bVar.c(h65.j.c(lb1.o0.f297233a.c(list, null), iVar));
        } else {
            if (errMsg.length() == 0) {
                errMsg = "network request fail";
            }
            bVar.a(errMsg);
        }
        return oh5.f0.f319900a;
    }
}
