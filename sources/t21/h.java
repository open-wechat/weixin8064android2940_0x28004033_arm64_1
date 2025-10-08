package t21;

import android.text.TextUtils;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportParams;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import s21.m;
import u21.h0;
import u21.i0;
import u21.l0;
import u21.n;
import u21.o;
import u21.z;

/* loaded from: classes8.dex */
public class h implements v21.b {

    /* renamed from: a */
    public final c f360317a;

    /* renamed from: b */
    public final i0 f360318b;

    /* renamed from: c */
    public l f360319c;

    /* renamed from: d */
    public l f360320d;

    /* renamed from: e */
    public final k f360321e;

    /* renamed from: f */
    public w21.c f360322f;

    /* renamed from: g */
    public w21.c f360323g;

    /* renamed from: h */
    public i f360324h;

    /* renamed from: i */
    public boolean f360325i;

    /* renamed from: j */
    public boolean f360326j;

    public h(c cVar) {
        int i16 = i0.f369134h;
        this.f360318b = h0.f369130a;
        this.f360321e = new k();
        this.f360325i = false;
        this.f360326j = false;
        this.f360317a = cVar;
        if (cVar == null) {
            return;
        }
        ArrayList arrayList = cVar.f360312j;
        if (arrayList.size() == 0) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            l lVar = (l) it.next();
            if (!TextUtils.isEmpty(lVar.f360334a)) {
                if (lVar.f360334a.startsWith("urn:schemas-upnp-org:service:AVTransport")) {
                    this.f360319c = lVar;
                } else if (lVar.f360334a.startsWith("urn:schemas-upnp-org:service:RenderingControl")) {
                    this.f360320d = lVar;
                } else {
                    lVar.f360334a.startsWith("urn:schemas-upnp-org:service:ConnectionManager");
                }
            }
        }
    }

    public final String a(l lVar) {
        c cVar = this.f360317a;
        return cVar != null ? z.a(cVar.f360304b, cVar.f360305c, lVar.f360337d) : "";
    }

    public boolean b(w21.d dVar) {
        String str;
        if (this.f360324h == null) {
            return true;
        }
        Map map = dVar.f388636b;
        if (map != null && !((HashMap) map).containsKey("LastChange")) {
            return false;
        }
        Map map2 = dVar.f388636b;
        if (map2 != null) {
            w21.a aVar = (w21.a) ((HashMap) map2).get("LastChange");
            Objects.requireNonNull(aVar);
            str = aVar.f388628a;
        } else {
            str = null;
        }
        HashMap mapA = str != null ? new l0().a(str) : null;
        if (mapA == null) {
            return false;
        }
        if ("avtEvent".equals(dVar.f388633c)) {
            w21.a aVar2 = (w21.a) mapA.get("TransportState");
            if (aVar2 != null) {
                String strA = aVar2.f388629b.a(TPReportParams.JSON_KEY_VAL);
                if ("PLAYING".equalsIgnoreCase(strA)) {
                    this.f360324h.d(this);
                } else if ("PAUSED_PLAYBACK".equalsIgnoreCase(strA)) {
                    this.f360324h.b(this);
                } else if ("STOPPED".equalsIgnoreCase(strA)) {
                    this.f360324h.c(this);
                }
            }
            w21.a aVar3 = (w21.a) mapA.get("CurrentTrackDuration");
            if (aVar3 != null) {
                String[] strArrSplit = aVar3.f388629b.a(TPReportParams.JSON_KEY_VAL).split(":");
                if (strArrSplit.length == 3) {
                    this.f360324h.e(this, (Integer.parseInt(strArrSplit[0]) * 3600) + (Integer.parseInt(strArrSplit[1]) * 60) + Integer.parseInt(strArrSplit[2]));
                }
            }
        } else if ("rdcEvent".equals(dVar.f388633c)) {
            w21.a aVar4 = (w21.a) mapA.get("Volume");
            if (aVar4 != null) {
                this.f360324h.f(this, Integer.parseInt(aVar4.f388629b.a(TPReportParams.JSON_KEY_VAL)));
            }
            if (((w21.a) mapA.get("Mute")) != null) {
                this.f360324h.a(this, !"0".equals(r6.f388629b.a(TPReportParams.JSON_KEY_VAL)));
            }
        }
        return true;
    }

    public void c(v21.a aVar) {
        l lVar = this.f360319c;
        if (lVar != null) {
            this.f360318b.g(new s21.h(a(lVar), this.f360319c.f360334a), aVar);
        }
    }

    public void d(String str, v21.a aVar) {
        l lVar = this.f360319c;
        if (lVar != null) {
            this.f360318b.g(new s21.k(a(lVar), this.f360319c.f360334a, str), aVar);
        }
    }

    public void e(v21.a aVar) {
        l lVar = this.f360319c;
        if (lVar != null) {
            this.f360318b.g(new m(a(lVar), this.f360319c.f360334a), aVar);
        }
    }

    public boolean equals(Object obj) {
        c cVar = this.f360317a;
        if (cVar == null && obj == null) {
            return true;
        }
        if (cVar == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            return cVar.equals(((h) obj).f360317a);
        }
        return false;
    }

    public void f() {
        if (this.f360325i) {
            return;
        }
        o oVar = n.f369155a;
        d dVar = new d(this);
        oVar.getClass();
        l lVar = this.f360319c;
        if (lVar != null) {
            String strC = oVar.c("/upnp/cb/AVTransport");
            c cVar = this.f360317a;
            s21.n nVar = new s21.n(z.a(cVar.f360304b, cVar.f360305c, lVar.f360338e), strC);
            int i16 = i0.f369134h;
            h0.f369130a.g(nVar, new u21.h(oVar, this, dVar));
        }
    }

    public void g() {
        if (this.f360326j) {
            return;
        }
        o oVar = n.f369155a;
        e eVar = new e(this);
        oVar.getClass();
        l lVar = this.f360320d;
        if (lVar != null) {
            String strC = oVar.c("/upnp/cb/RenderControl");
            c cVar = this.f360317a;
            s21.n nVar = new s21.n(z.a(cVar.f360304b, cVar.f360305c, lVar.f360338e), strC);
            int i16 = i0.f369134h;
            h0.f369130a.g(nVar, new u21.i(oVar, this, eVar));
        }
    }

    public void h() {
        if (this.f360325i) {
            o oVar = n.f369155a;
            f fVar = new f(this);
            oVar.getClass();
            l lVar = this.f360319c;
            w21.c cVar = this.f360322f;
            if (lVar == null || cVar == null || cVar.f388631a == null) {
                return;
            }
            c cVar2 = this.f360317a;
            s21.o oVar2 = new s21.o(z.a(cVar2.f360304b, cVar2.f360305c, lVar.f360338e), cVar.f388631a);
            int i16 = i0.f369134h;
            h0.f369130a.g(oVar2, new u21.j(oVar, cVar, fVar));
        }
    }

    public void i() {
        if (this.f360326j) {
            o oVar = n.f369155a;
            g gVar = new g(this);
            oVar.getClass();
            l lVar = this.f360320d;
            w21.c cVar = this.f360323g;
            if (lVar == null || cVar == null || cVar.f388631a == null) {
                return;
            }
            c cVar2 = this.f360317a;
            s21.o oVar2 = new s21.o(z.a(cVar2.f360304b, cVar2.f360305c, lVar.f360338e), cVar.f388631a);
            int i16 = i0.f369134h;
            h0.f369130a.g(oVar2, new u21.k(oVar, cVar, gVar));
        }
    }

    public String toString() {
        return "MRDevice{mDevice=" + this.f360317a + '}';
    }
}
