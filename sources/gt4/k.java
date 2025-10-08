package gt4;

import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import java.util.HashMap;

/* loaded from: classes8.dex */
public abstract class k {

    /* renamed from: d, reason: collision with root package name */
    public String f255856d;

    /* renamed from: e, reason: collision with root package name */
    public volatile j f255857e;

    /* renamed from: f, reason: collision with root package name */
    public volatile HandlerThread f255858f;

    public k(String str, Looper looper) {
        this.f255856d = str;
        this.f255857e = new j(looper, this, null);
    }

    public final void b(c cVar) {
        j jVar = this.f255857e;
        Object obj = j.f255839q;
        jVar.a(cVar, null);
    }

    public final Message c() {
        j jVar = this.f255857e;
        if (jVar == null) {
            return null;
        }
        return jVar.f255842c;
    }

    public final a d() {
        j jVar = this.f255857e;
        if (jVar == null) {
            return null;
        }
        return jVar.f255845f[jVar.f255846g].f255836a;
    }

    public void e(String str) {
    }

    public void f(String str) {
    }

    public void g() {
    }

    public void h() {
        i();
    }

    public final void i() {
        j jVar = this.f255857e;
        if (jVar == null) {
            return;
        }
        if (jVar.f255841b) {
            jVar.f255851l.e("quit:");
        }
        jVar.sendMessage(jVar.obtainMessage(-1, j.f255839q));
    }

    public boolean j(Message message) {
        return true;
    }

    public final void k(int i16) {
        j jVar = this.f255857e;
        if (jVar == null) {
            return;
        }
        jVar.sendMessage(Message.obtain(this.f255857e, i16));
    }

    public final void m(c cVar) {
        j jVar = this.f255857e;
        if (jVar.f255841b) {
            jVar.f255851l.e("setInitialState: initialState=" + cVar.getName());
        }
        jVar.f255853n = cVar;
    }

    public void n() {
        j jVar = this.f255857e;
        if (jVar == null) {
            return;
        }
        if (jVar.f255841b) {
            jVar.f255851l.e("completeConstruction: E");
        }
        HashMap map = jVar.f255852m;
        int i16 = 0;
        int i17 = 0;
        for (i iVar : map.values()) {
            int i18 = 0;
            while (iVar != null) {
                iVar = iVar.f255837b;
                i18++;
            }
            if (i17 < i18) {
                i17 = i18;
            }
        }
        if (jVar.f255841b) {
            jVar.f255851l.e("completeConstruction: maxDepth=" + i17);
        }
        jVar.f255845f = new i[i17];
        jVar.f255847h = new i[i17];
        if (jVar.f255841b) {
            jVar.f255851l.e("setupInitialStateStack: E mInitialState=" + jVar.f255853n.getName());
        }
        i iVar2 = (i) map.get(jVar.f255853n);
        while (true) {
            jVar.f255848i = i16;
            if (iVar2 == null) {
                break;
            }
            jVar.f255847h[i16] = iVar2;
            iVar2 = iVar2.f255837b;
            i16++;
        }
        jVar.f255846g = -1;
        jVar.c();
        jVar.sendMessageAtFrontOfQueue(jVar.obtainMessage(-2, j.f255839q));
        if (jVar.f255841b) {
            jVar.f255851l.e("completeConstruction: X");
        }
    }

    public final void p(a aVar) {
        j jVar = this.f255857e;
        Object obj = j.f255839q;
        jVar.d(aVar);
    }

    public void q(Message message) {
        if (this.f255857e.f255841b) {
            f(" - unhandledMessage: msg.what=" + message.what);
        }
    }
}
