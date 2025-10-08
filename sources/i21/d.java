package i21;

import com.tencent.mm.sdk.platformtools.x8;
import gl.c0;
import h21.q3;
import ht4.i0;
import ht4.l0;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class d extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f266297e = a.f266295s;

    /* renamed from: d, reason: collision with root package name */
    public final i0 f266298d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(i0 db6) {
        super(db6, a.f266294r, "AppBrandPrefetchWxaAttrsMarkTable", c0.f248623h);
        o.g(db6, "db");
        this.f266298d = db6;
    }

    public final void G0(c key) {
        o.g(key, "key");
        long jI1 = x8.i1();
        a aVar = new a();
        aVar.field_prefetchUpdateTime = jI1;
        if (key instanceof b) {
            String str = ((b) key).f266296a;
            aVar.field_username = str;
            aVar.field_appId = q3.d(str);
        }
        super.replace(aVar);
    }

    public final void x0(List usernameList) {
        o.g(usernameList, "usernameList");
        long id6 = Thread.currentThread().getId();
        i0 i0Var = this.f266298d;
        long jB = i0Var.b(id6);
        Iterator it = usernameList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!(str == null || str.length() == 0)) {
                G0(new b(str));
            }
        }
        i0Var.h(jB);
    }
}
