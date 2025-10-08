package s;

import android.content.Context;
import java.util.Iterator;
import java.util.Vector;
import l.w;

/* loaded from: classes11.dex */
public class h implements h.b {

    /* renamed from: a */
    public final /* synthetic */ j f351242a;

    public h(j jVar) {
        this.f351242a = jVar;
    }

    public void a() {
        char c16 = 0;
        if (!hb5.j.f260490b.f260481o) {
            g.b.b("Network changed, clear caches", new Object[0]);
            this.f351242a.f351248e.a();
        }
        synchronized (this.f351242a.f351244a) {
            Iterator it = ((Vector) this.f351242a.f351244a).iterator();
            while (it.hasNext()) {
                ((ib5.b) ib5.d.f269222b).a((Runnable) it.next());
            }
        }
        g.b.b("Network changed, refetch server Ips", new Object[0]);
        b.b.c().d();
        if (hb5.j.f260490b.f260474h) {
            synchronized (this.f351242a.f351246c) {
                try {
                    g.b.b("Network changed, enable persistent async lookup", new Object[0]);
                    Iterator it5 = this.f351242a.f351246c.iterator();
                    while (it5.hasNext()) {
                        w wVar = (w) it5.next();
                        Object[] objArr = new Object[1];
                        objArr[c16] = wVar.f294821b;
                        g.b.b("Async lookup for %s start", objArr);
                        Context context = wVar.f294820a;
                        String str = wVar.f294821b;
                        int i16 = wVar.f294822c;
                        String str2 = wVar.f294823d;
                        l.l lVar = wVar.f294824e;
                        String str3 = wVar.f294825f;
                        boolean z16 = wVar.f294826g;
                        boolean z17 = wVar.f294827h;
                        int i17 = wVar.f294828i;
                        boolean z18 = wVar.f294829j;
                        int i18 = wVar.f294830k;
                        boolean z19 = wVar.f294831l;
                        int i19 = wVar.f294832m;
                        if (context == null) {
                            throw new IllegalStateException("mAppContext".concat(" is not initialized yet"));
                        }
                        if (str == null) {
                            throw new IllegalStateException("mHostname".concat(" is not initialized yet"));
                        }
                        if (-1 == i16) {
                            throw new IllegalStateException("mTimeoutMills".concat(" is not initialized yet"));
                        }
                        if (str2 == null) {
                            throw new IllegalStateException("mDnsIp".concat(" is not initialized yet"));
                        }
                        if (lVar == null) {
                            throw new IllegalStateException("mLookupExtra".concat(" is not initialized yet"));
                        }
                        if (str3 == null) {
                            throw new IllegalStateException("mChannel".concat(" is not initialized yet"));
                        }
                        w wVar2 = new w(context, str, i16, str2, lVar, str3, z16, z17, i17, z18, i18, z19, i19, true);
                        ((ib5.c) ib5.d.f269223c).execute(new g(this, wVar2));
                        it5.remove();
                        c16 = 0;
                    }
                } finally {
                }
            }
        }
    }
}
