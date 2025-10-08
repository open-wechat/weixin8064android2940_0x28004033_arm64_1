package y31;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes8.dex */
public final class j extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e65.b f428988d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f428989e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(e65.b bVar, List list) {
        super(4);
        this.f428988d = bVar;
        this.f428989e = list;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String errMsg = (String) obj2;
        List list = (List) obj3;
        i iVar = (i) obj4;
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        StringBuilder sb6 = new StringBuilder("getPhoneNumber isSuccess:");
        sb6.append(zBooleanValue);
        sb6.append(", errMsg:");
        sb6.append(errMsg);
        sb6.append(", phoneItems:");
        sb6.append(list != null ? list.size() : 0);
        m2.j("MicroMsg.JsApiGetPhoneNumberNew", sb6.toString(), null);
        e65.b bVar = this.f428988d;
        if (zBooleanValue) {
            bVar.c(h65.j.c(lb1.o0.f297233a.c(list, this.f428989e), iVar));
        } else {
            if (errMsg.length() == 0) {
                errMsg = "network request fail";
            }
            bVar.a(errMsg);
        }
        return oh5.f0.f319900a;
    }
}
