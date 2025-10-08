package q23;

import android.content.Context;
import android.os.SystemClock;
import com.tencent.magicbrush.biz.MBBizManager;
import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.rtmp.TXLiveConstants;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes8.dex */
public final class h1 extends b1 implements o23.c {
    public final String N;
    public boolean P;
    public final HashMap Q;
    public final Set R;
    public y33.n S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(Context context, String serviceName, MBBizManager bizManager, o23.b client) {
        super(context, serviceName, bizManager, client);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(serviceName, "serviceName");
        kotlin.jvm.internal.o.g(bizManager, "bizManager");
        kotlin.jvm.internal.o.g(client, "client");
        this.N = serviceName;
        this.Q = new HashMap();
        this.R = new LinkedHashSet();
    }

    @Override // q23.b1
    public void K() {
        super.K();
        y33.n nVar = this.S;
        if (nVar != null) {
            nVar.c();
        }
        synchronized (this) {
            this.P = true;
            W();
        }
    }

    @Override // q23.b1
    public void Q(MBBuildConfig config) {
        kotlin.jvm.internal.o.g(config, "config");
        if (config.f139140t) {
            y33.n nVar = new y33.n(this.N, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, TXLiveConstants.PUSH_EVT_ROOM_IN_FAILED, null);
            String str = nVar.f429395b;
            kotlin.jvm.internal.o.g(str, "<set-?>");
            config.f139129f = str;
            boolean z16 = x8.f182599a;
            nVar.f429398e = SystemClock.elapsedRealtime();
            this.S = nVar;
        }
        super.Q(config);
    }

    @Override // q23.b1
    public boolean R(int i16) {
        return true;
    }

    public synchronized void T(String from) {
        kotlin.jvm.internal.o.g(from, "from");
        this.R.add(new c1(from, false));
        X();
        if (this.P) {
            U(from);
        } else {
            this.Q.put(from, new ph5.q());
        }
    }

    public final void U(String str) {
        m2.j(this.L, "biz connect by " + str, null);
        F().post(new d1(this, str));
    }

    public synchronized void V(String from) {
        kotlin.jvm.internal.o.g(from, "from");
        ah0.v.b0(this.R, new e1(from));
        if (this.P) {
            m2.j(this.L, "biz disconnect by ".concat(from), null);
            ((s23.g) F()).post(new f1(this, from));
        }
        this.Q.remove(from);
        X();
    }

    public final void W() {
        HashMap map = this.Q;
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            ph5.q qVar = (ph5.q) entry.getValue();
            U(str);
            Iterator it = qVar.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                ((s23.g) F()).post(new g1(this, str, str2));
            }
        }
        map.clear();
    }

    public final void X() {
        Set set = this.R;
        boolean z16 = true;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator it = set.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (!((c1) it.next()).f332579b) {
                    z16 = false;
                    break;
                }
            }
        }
        String str = this.L;
        if (z16) {
            m2.j(str, "all paused! public service will trigger pause!", null);
            L();
        } else {
            m2.j(str, "resume public service", null);
            O();
        }
    }

    @Override // q23.b1, o23.d
    public void l(int i16) {
        y33.n nVar = this.S;
        if (nVar != null) {
            boolean z16 = x8.f182599a;
            nVar.f429402i = SystemClock.elapsedRealtime();
        }
        super.l(i16);
    }

    @Override // q23.b1
    public void onCreated() {
        super.onCreated();
        y33.n nVar = this.S;
        if (nVar != null) {
            nVar.b();
        }
        y33.n nVar2 = this.S;
        if (nVar2 != null) {
            boolean z16 = x8.f182599a;
            nVar2.f429400g = SystemClock.elapsedRealtime();
        }
        S();
    }

    @Override // q23.b1
    public void onDestroy(int i16) {
        super.onDestroy(i16);
        y33.n nVar = this.S;
        if (nVar != null) {
            nVar.a();
        }
    }

    @Override // q23.b1, o23.d
    public void setMute(boolean z16) {
    }
}
