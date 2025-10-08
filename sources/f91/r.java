package f91;

import com.tencent.mm.network.h2;
import oh5.f0;

/* loaded from: classes8.dex */
public final class r extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f227482d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f227483e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(String str, o oVar) {
        super(1);
        this.f227482d = str;
        this.f227483e = oVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        h2 connection = (h2) obj;
        kotlin.jvm.internal.o.g(connection, "connection");
        connection.f67895k = false;
        connection.f67893i = "GET";
        connection.f67897m = true;
        connection.f67904t = true;
        connection.f67899o = 2;
        connection.f67896l = this.f227482d;
        o oVar = this.f227483e;
        ((p) oVar).getClass();
        connection.f67898n = new q(oVar, connection);
        connection.i();
        return f0.f319900a;
    }
}
