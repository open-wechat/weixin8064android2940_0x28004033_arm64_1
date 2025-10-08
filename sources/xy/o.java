package xy;

import android.content.Context;
import b45.d0;
import bv4.n0;
import ds2.a0;
import ds2.b0;
import ds2.r;
import ds2.t;
import ds2.x;
import ds2.y;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public final class o implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ q f428295d;

    /* renamed from: e */
    public final /* synthetic */ Context f428296e;

    public o(q qVar, Context context) {
        this.f428295d = qVar;
        this.f428296e = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q qVar = this.f428295d;
        j jVar = qVar.f428298d;
        qVar.getClass();
        dx4.a aVar = new dx4.a();
        String str = jVar.f428277i;
        if (str == null) {
            str = "";
        }
        aVar.p(str);
        aVar.o(jVar.a());
        List list = qVar.f428241a;
        boolean z16 = list == null || list.isEmpty();
        Context context = this.f428296e;
        if (z16) {
            r rVar = new r();
            rVar.f215817b = 101;
            rVar.f215820e = false;
            if (qVar.f428298d.f428279k == 1) {
                rVar.f215821f = false;
            }
            rVar.f215818c = qVar.f428302h;
            ((d0) ((b0) n0.c(b0.class))).da(context, aVar, rVar);
            return;
        }
        ((ArrayList) qVar.f428299e).addAll(qVar.f428241a);
        x xVar = qVar.f428301g;
        t tVar = new t();
        tVar.f215826b = xVar;
        a0.D0.getClass();
        tVar.f215827c = y.f215832a;
        ((b45.b0) ((a0) n0.c(a0.class))).da(context, aVar, qVar.f428299e, tVar);
    }
}
