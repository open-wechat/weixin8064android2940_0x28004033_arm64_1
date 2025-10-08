package nl1;

import android.content.Context;
import bv4.n0;
import bv4.w;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ol1.t;
import ol1.u;
import ph5.b0;
import zq.q;

@cv4.b
/* loaded from: classes9.dex */
public final class d extends w implements u, t {

    /* renamed from: d */
    public l f312646d;

    public void aa(int i16) {
        l lVar = this.f312646d;
        if (lVar != null) {
            lVar.f312670a.remove(Integer.valueOf(i16));
        } else {
            kotlin.jvm.internal.o.o("syncExtension");
            throw null;
        }
    }

    public void da(boolean z16) {
        m2.j("Byp.BypService", "paybyp selector enable is : " + z16, null);
        if (!z16) {
            List list = a.f312642a;
            ArrayList arrayList = a.f312643b;
            if (arrayList.contains(11)) {
                arrayList.remove((Object) 11);
                return;
            }
            return;
        }
        List list2 = a.f312642a;
        ArrayList arrayList2 = a.f312643b;
        if (!arrayList2.contains(11)) {
            arrayList2.add(11);
        }
        l lVar = this.f312646d;
        if (lVar != null) {
            l.b(lVar, b0.c(11), g.f312656m, false, 0, 12, null);
        } else {
            kotlin.jvm.internal.o.o("syncExtension");
            throw null;
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountReleased(context);
        synchronized (ql1.o.f337996a) {
            for (ql1.m config : ql1.o.f337997b) {
                synchronized (ql1.o.f337996a) {
                    kotlin.jvm.internal.o.g(config, "config");
                }
            }
            Iterator it = ((zq.e) ((zq.c) zq.g.f(ql1.n.class)).all()).iterator();
            while (it.hasNext()) {
                Object obj = (ql1.n) ((q) it.next()).get();
                if (obj != null) {
                    ((ql1.a) obj).n();
                }
            }
        }
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f312646d = new l();
        if (a3.q()) {
            m2.j("Byp.BypService", "[configure]", null);
            tf1.k kVar = (tf1.k) n0.c(tf1.k.class);
            ((sf1.i) kVar).f355233d.x(new c(this));
        }
    }
}
