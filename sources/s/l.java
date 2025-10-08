package s;

import java.util.Vector;
import l.w;

/* loaded from: classes11.dex */
public class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f351251d;

    /* renamed from: e */
    public final /* synthetic */ int f351252e;

    /* renamed from: f */
    public final /* synthetic */ w f351253f;

    /* renamed from: g */
    public final /* synthetic */ j f351254g;

    public l(j jVar, String str, int i16, w wVar) {
        this.f351254g = jVar;
        this.f351251d = str;
        this.f351252e = i16;
        this.f351253f = wVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        g.b.b("%.2f of TTL goes by, lookup for %s(%d) async", Float.valueOf(0.75f), this.f351251d, Integer.valueOf(this.f351252e));
        ((ib5.c) ib5.d.f269223c).execute(new k(this));
        ((Vector) this.f351254g.f351244a).remove(this);
    }
}
