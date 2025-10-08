package rn0;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes7.dex */
public class f extends h {

    /* renamed from: l */
    public g1 f347265l;

    /* renamed from: n */
    public String f347267n;

    /* renamed from: o */
    public int f347268o;

    /* renamed from: p */
    public int f347269p;

    /* renamed from: b */
    public int f347255b = -1;

    /* renamed from: c */
    public int f347256c = -1;

    /* renamed from: d */
    public int f347257d = -1;

    /* renamed from: e */
    public int f347258e = -1;

    /* renamed from: f */
    public int f347259f = -1;

    /* renamed from: g */
    public int f347260g = 0;

    /* renamed from: h */
    public int f347261h = 0;

    /* renamed from: i */
    public int f347262i = 0;

    /* renamed from: j */
    public String f347263j = "";

    /* renamed from: k */
    public boolean f347264k = false;

    /* renamed from: m */
    public int f347266m = 0;

    /* renamed from: q */
    public int f347270q = 0;

    /* renamed from: r */
    public String f347271r = "0";

    public static boolean f(int i16) {
        return i16 == 5 || i16 == 16;
    }

    @Override // rn0.h
    public h a() {
        int i16 = this.f347255b;
        if (i16 == -1 && !this.f347264k && this.f347266m != 1) {
            return null;
        }
        f fVar = new f();
        fVar.f347255b = i16;
        fVar.f347256c = this.f347256c;
        fVar.f347257d = this.f347257d;
        fVar.f347258e = this.f347258e;
        fVar.f347259f = this.f347259f;
        fVar.f347260g = this.f347260g;
        fVar.f347263j = this.f347263j;
        fVar.f347262i = this.f347262i;
        fVar.f347264k = this.f347264k;
        fVar.f347265l = this.f347265l;
        fVar.f347261h = this.f347261h;
        fVar.f347266m = this.f347266m;
        fVar.f347267n = this.f347267n;
        fVar.f347268o = this.f347268o;
        fVar.f347269p = this.f347269p;
        fVar.f347270q = this.f347270q;
        fVar.f347271r = this.f347271r;
        return fVar;
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, q qVar, String str, dm.g gVar, int i16, int i17) {
        String str2;
        if (this.f347255b != -1 || this.f347266m == 1) {
            if (!x8.K0(this.f347263j)) {
                this.f347260g = 1;
            }
            sb6.append("<mmreadershare>");
            sb6.append("<itemshowtype>");
            sb6.append(this.f347255b);
            sb6.append("</itemshowtype>");
            sb6.append("<ispaysubscribe>");
            sb6.append(this.f347261h);
            sb6.append("</ispaysubscribe>");
            if (this.f347266m == 1) {
                sb6.append("<showsourceinfo>");
                sb6.append(this.f347266m);
                sb6.append("</showsourceinfo>");
            }
            if (f(this.f347255b)) {
                sb6.append("<pubtime>");
                sb6.append(this.f347256c);
                sb6.append("</pubtime>");
                sb6.append("<duration>");
                sb6.append(this.f347257d);
                sb6.append("</duration>");
                sb6.append("<width>");
                sb6.append(this.f347258e);
                sb6.append("</width>");
                sb6.append("<height>");
                sb6.append(this.f347259f);
                sb6.append("</height>");
                sb6.append("<nativepage>");
                sb6.append(this.f347260g);
                sb6.append("</nativepage>");
                sb6.append("<funcflag>");
                sb6.append(this.f347262i);
                sb6.append("</funcflag>");
                sb6.append("<vid>");
                sb6.append(x8.p(this.f347263j));
                sb6.append("</vid>");
                String str3 = this.f347267n;
                if (str3 != null && !str3.isEmpty() && this.f347268o > 0 && this.f347269p > 0) {
                    sb6.append("<coverpicimageurl>");
                    sb6.append(x8.p(this.f347267n));
                    sb6.append("</coverpicimageurl>");
                    sb6.append("<coverpicwidth>");
                    sb6.append(this.f347268o);
                    sb6.append("</coverpicwidth>");
                    sb6.append("<coverpicheight>");
                    sb6.append(this.f347269p);
                    sb6.append("</coverpicheight>");
                    sb6.append("<isfindercontact>");
                    sb6.append(this.f347271r);
                    sb6.append("</isfindercontact>");
                }
            }
            if (this.f347255b == 8 && (str2 = this.f347267n) != null && !str2.isEmpty() && this.f347268o > 0 && this.f347269p > 0 && this.f347270q > 0) {
                sb6.append("<coverpicimageurl>");
                sb6.append(x8.p(this.f347267n));
                sb6.append("</coverpicimageurl>");
                sb6.append("<coverpicwidth>");
                sb6.append(this.f347268o);
                sb6.append("</coverpicwidth>");
                sb6.append("<coverpicheight>");
                sb6.append(this.f347269p);
                sb6.append("</coverpicheight>");
                sb6.append("<piccount>");
                sb6.append(this.f347270q);
                sb6.append("</piccount>");
                sb6.append("<isfindercontact>");
                sb6.append(this.f347271r);
                sb6.append("</isfindercontact>");
            }
            sb6.append("</mmreadershare>");
        }
        if (!this.f347264k || this.f347265l == null) {
            return;
        }
        sb6.append("<mmbrandmpvideo>");
        sb6.append("<vid>");
        sb6.append(x8.p(this.f347265l.f399816f));
        sb6.append("</vid>");
        sb6.append("<videourl>");
        sb6.append(x8.p(this.f347265l.f399815e));
        sb6.append("</videourl>");
        sb6.append("<mpurl>");
        sb6.append(x8.p(this.f347265l.f399814d));
        sb6.append("</mpurl>");
        sb6.append("<thumbwidth>");
        sb6.append(this.f347265l.f399820m);
        sb6.append("</thumbwidth>");
        sb6.append("<thumbheight>");
        sb6.append(this.f347265l.f399821n);
        sb6.append("</thumbheight>");
        sb6.append("<duration>");
        sb6.append(this.f347265l.f399819i);
        sb6.append("</duration>");
        sb6.append("</mmbrandmpvideo>");
    }

    @Override // rn0.h
    public void d(Map map, q qVar) {
        this.f347261h = x8.O((String) map.get(".msg.appmsg.mmreadershare.ispaysubscribe"), 0);
        this.f347255b = x8.O((String) map.get(".msg.appmsg.mmreadershare.itemshowtype"), -1);
        this.f347266m = x8.O((String) map.get(".msg.appmsg.mmreadershare.showsourceinfo"), 0);
        int i16 = this.f347255b;
        if (i16 == 5 || i16 == 16) {
            this.f347256c = x8.O((String) map.get(".msg.appmsg.mmreadershare.pubtime"), 0);
            this.f347257d = x8.O((String) map.get(".msg.appmsg.mmreadershare.duration"), 0);
            this.f347258e = x8.O((String) map.get(".msg.appmsg.mmreadershare.width"), 0);
            this.f347259f = x8.O((String) map.get(".msg.appmsg.mmreadershare.height"), 0);
            this.f347260g = x8.O((String) map.get(".msg.appmsg.mmreadershare.nativepage"), 0);
            this.f347262i = x8.O((String) map.get(".msg.appmsg.mmreadershare.funcflag"), 0);
            this.f347263j = (String) map.get(".msg.appmsg.mmreadershare.vid");
        }
        if (!x8.K0((String) map.get(".msg.appmsg.mmbrandmpvideo.mpurl")) && !x8.K0((String) map.get(".msg.appmsg.mmbrandmpvideo.videourl"))) {
            this.f347264k = true;
            g1 g1Var = new g1();
            this.f347265l = g1Var;
            g1Var.f399816f = (String) map.get(".msg.appmsg.mmbrandmpvideo.vid");
            this.f347265l.f399815e = (String) map.get(".msg.appmsg.mmbrandmpvideo.videourl");
            this.f347265l.f399814d = (String) map.get(".msg.appmsg.mmbrandmpvideo.mpurl");
            this.f347265l.f399818h = (String) map.get(".msg.appmsg.thumburl");
            this.f347265l.f399817g = (String) map.get(".msg.appmsg.title");
            this.f347265l.f399822o = (String) map.get(".msg.appmsg.url");
            this.f347265l.f399823p = (String) map.get(".msg.appmsg.sourceusername");
            this.f347265l.f399824q = (String) map.get(".msg.appmsg.sourcedisplayname");
            this.f347265l.f399819i = (int) x8.K((String) map.get(".msg.appmsg.mmbrandmpvideo.duration"), 0.0f);
            this.f347265l.f399820m = (int) x8.K((String) map.get(".msg.appmsg.mmbrandmpvideo.thumbwidth"), 0.0f);
            this.f347265l.f399821n = (int) x8.K((String) map.get(".msg.appmsg.mmbrandmpvideo.thumbheight"), 0.0f);
        }
        if (this.f347255b == 8 && !x8.K0((String) map.get(".msg.appmsg.mmreadershare.coverpicimageurl")) && !x8.K0((String) map.get(".msg.appmsg.mmreadershare.coverpicwidth")) && !x8.K0((String) map.get(".msg.appmsg.mmreadershare.coverpicheight")) && !x8.K0((String) map.get(".msg.appmsg.mmreadershare.piccount"))) {
            this.f347267n = (String) map.get(".msg.appmsg.mmreadershare.coverpicimageurl");
            this.f347268o = x8.P((String) map.get(".msg.appmsg.mmreadershare.coverpicwidth"), 0);
            this.f347269p = x8.P((String) map.get(".msg.appmsg.mmreadershare.coverpicheight"), 0);
            this.f347270q = x8.O((String) map.get(".msg.appmsg.mmreadershare.piccount"), 0);
            this.f347271r = (String) map.get(".msg.appmsg.mmreadershare.isfindercontact");
        }
        if (!f(this.f347255b) || x8.K0((String) map.get(".msg.appmsg.mmreadershare.coverpicimageurl")) || x8.K0((String) map.get(".msg.appmsg.mmreadershare.coverpicwidth")) || x8.K0((String) map.get(".msg.appmsg.mmreadershare.coverpicheight"))) {
            return;
        }
        this.f347267n = (String) map.get(".msg.appmsg.mmreadershare.coverpicimageurl");
        this.f347268o = x8.P((String) map.get(".msg.appmsg.mmreadershare.coverpicwidth"), 0);
        this.f347269p = x8.P((String) map.get(".msg.appmsg.mmreadershare.coverpicheight"), 0);
        this.f347271r = (String) map.get(".msg.appmsg.mmreadershare.isfindercontact");
    }
}
