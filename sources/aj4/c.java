package aj4;

import com.tencent.mm.network.h2;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes8.dex */
public final class c extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f4008d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f4009e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String str, a aVar) {
        super(1);
        this.f4008d = str;
        this.f4009e = aVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        h2 connection = (h2) obj;
        o.g(connection, "connection");
        connection.f67895k = false;
        connection.f67893i = "GET";
        connection.f67897m = true;
        connection.f67904t = true;
        connection.f67899o = 2;
        connection.f67896l = this.f4008d;
        a aVar = this.f4009e;
        aVar.d(connection);
        connection.f67898n = new b(aVar, connection);
        connection.i();
        return f0.f319900a;
    }
}
