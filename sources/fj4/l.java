package fj4;

import com.tencent.mm.network.h2;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z7;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes8.dex */
public final class l extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f229846d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f229847e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Continuation f229848f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(p pVar, Map map, Continuation continuation) {
        super(1);
        this.f229846d = pVar;
        this.f229847e = map;
        this.f229848f = continuation;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        h2 conn = (h2) obj;
        kotlin.jvm.internal.o.g(conn, "conn");
        p pVar = this.f229846d;
        k kVar = new k(pVar, this.f229848f);
        pVar.getClass();
        conn.f67895k = false;
        conn.f67893i = "GET";
        conn.f67897m = true;
        conn.f67899o = 2;
        for (Map.Entry entry : this.f229847e.entrySet()) {
            conn.e((String) entry.getKey(), (String) entry.getValue());
        }
        z7 z7VarA = z7.a("wcf://WebPrefetchContent/spa/auth");
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        conn.f67896l = z7VarA.toString();
        conn.f67898n = new j(kVar);
        conn.f67890f = 10000;
        conn.f67889e = 3000;
        conn.i();
        return f0.f319900a;
    }
}
