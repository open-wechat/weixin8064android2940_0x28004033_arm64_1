package mh4;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes4.dex */
public class f2 extends rn0.h {

    /* renamed from: b */
    public String f305129b;

    /* renamed from: c */
    public String f305130c;

    /* renamed from: d */
    public String f305131d;

    /* renamed from: e */
    public String f305132e;

    /* renamed from: f */
    public long f305133f;

    /* renamed from: g */
    public String f305134g;

    /* renamed from: h */
    public String f305135h;

    /* renamed from: i */
    public String f305136i;

    /* renamed from: j */
    public String f305137j;

    /* renamed from: k */
    public String f305138k;

    /* renamed from: l */
    public String f305139l;

    /* renamed from: m */
    public String f305140m;

    /* renamed from: n */
    public String f305141n;

    /* renamed from: o */
    public String f305142o;

    /* renamed from: p */
    public String f305143p;

    /* renamed from: q */
    public String f305144q;

    /* renamed from: r */
    public String f305145r;

    /* renamed from: s */
    public long f305146s;

    /* renamed from: t */
    public String f305147t;

    /* renamed from: u */
    public String f305148u;

    @Override // rn0.h
    public rn0.h a() {
        f2 f2Var = new f2();
        f2Var.f305129b = this.f305129b;
        f2Var.f305130c = this.f305130c;
        f2Var.f305131d = this.f305131d;
        f2Var.f305132e = this.f305132e;
        f2Var.f305133f = this.f305133f;
        f2Var.f305134g = this.f305134g;
        f2Var.f305135h = this.f305135h;
        f2Var.f305136i = this.f305136i;
        f2Var.f305137j = this.f305137j;
        f2Var.f305138k = this.f305138k;
        f2Var.f305139l = this.f305139l;
        f2Var.f305140m = this.f305140m;
        f2Var.f305141n = this.f305141n;
        f2Var.f305142o = this.f305142o;
        f2Var.f305143p = this.f305143p;
        f2Var.f305144q = this.f305144q;
        f2Var.f305145r = this.f305145r;
        f2Var.f305146s = this.f305146s;
        f2Var.f305147t = this.f305147t;
        f2Var.f305148u = this.f305148u;
        return f2Var;
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, rn0.q qVar, String str, dm.g gVar, int i16, int i17) {
        sb6.append("<websearch>");
        if (!x8.K0(this.f305129b)) {
            sb6.append("<relevant_vid>");
            sb6.append(rn0.q.g(this.f305129b));
            sb6.append("</relevant_vid>");
        }
        if (!x8.K0(this.f305130c)) {
            sb6.append("<relevant_expand>");
            sb6.append(rn0.q.g(this.f305130c));
            sb6.append("</relevant_expand>");
        }
        if (!x8.K0(this.f305130c)) {
            sb6.append("<relevant_expand>");
            sb6.append(rn0.q.g(this.f305130c));
            sb6.append("</relevant_expand>");
        }
        if (!x8.K0(this.f305131d)) {
            sb6.append("<relevant_pre_searchid>");
            sb6.append(rn0.q.g(this.f305131d));
            sb6.append("</relevant_pre_searchid>");
        }
        if (!x8.K0(this.f305132e)) {
            sb6.append("<relevant_shared_openid>");
            sb6.append(rn0.q.g(this.f305132e));
            sb6.append("</relevant_shared_openid>");
        }
        if (this.f305133f >= 0) {
            sb6.append("<rec_category>");
            sb6.append(this.f305133f);
            sb6.append("</rec_category>");
        }
        if (!x8.K0(this.f305134g)) {
            sb6.append("<shareUrl>");
            sb6.append(rn0.q.g(this.f305134g));
            sb6.append("</shareUrl>");
        }
        if (!x8.K0(this.f305135h)) {
            sb6.append("<shareTitle>");
            sb6.append(rn0.q.g(this.f305135h));
            sb6.append("</shareTitle>");
        }
        if (!x8.K0(this.f305136i)) {
            sb6.append("<shareDesc>");
            sb6.append(rn0.q.g(this.f305136i));
            sb6.append("</shareDesc>");
        }
        if (!x8.K0(this.f305137j)) {
            sb6.append("<shareImgUrl>");
            sb6.append(rn0.q.g(this.f305137j));
            sb6.append("</shareImgUrl>");
        }
        if (!x8.K0(this.f305138k)) {
            sb6.append("<shareString>");
            sb6.append(rn0.q.g(this.f305138k));
            sb6.append("</shareString>");
        }
        if (!x8.K0(this.f305139l)) {
            sb6.append("<shareStringUrl>");
            sb6.append(rn0.q.g(this.f305139l));
            sb6.append("</shareStringUrl>");
        }
        if (!x8.K0(this.f305140m)) {
            sb6.append("<source>");
            sb6.append(rn0.q.g(this.f305140m));
            sb6.append("</source>");
        }
        if (!x8.K0(this.f305141n)) {
            sb6.append("<sourceUrl>");
            sb6.append(rn0.q.g(this.f305141n));
            sb6.append("</sourceUrl>");
        }
        if (!x8.K0(this.f305142o)) {
            sb6.append("<strPlayCount>");
            sb6.append(rn0.q.g(this.f305142o));
            sb6.append("</strPlayCount>");
        }
        if (!x8.K0(this.f305143p)) {
            sb6.append("<titleUrl>");
            sb6.append(rn0.q.g(this.f305143p));
            sb6.append("</titleUrl>");
        }
        if (!x8.K0(this.f305144q)) {
            sb6.append("<extReqParams>");
            sb6.append(rn0.q.g(this.f305144q));
            sb6.append("</extReqParams>");
        }
        if (!x8.K0(this.f305145r)) {
            sb6.append("<tagList>");
            sb6.append(rn0.q.g(this.f305145r));
            sb6.append("</tagList>");
        }
        if (this.f305146s >= 0) {
            sb6.append("<channelId>");
            sb6.append(this.f305146s);
            sb6.append("</channelId>");
        }
        if (!x8.K0(this.f305147t)) {
            sb6.append("<thumbUrl>");
            sb6.append(rn0.q.g(this.f305147t));
            sb6.append("</thumbUrl>");
        }
        if (!x8.K0(this.f305148u)) {
            sb6.append("<shareTag>");
            sb6.append(rn0.q.g(this.f305148u));
            sb6.append("</shareTag>");
        }
        sb6.append("</websearch>");
    }

    @Override // rn0.h
    public void d(Map map, rn0.q qVar) {
        this.f305129b = (String) map.get(".msg.appmsg.websearch.relevant_vid");
        this.f305130c = (String) map.get(".msg.appmsg.websearch.relevant_expand");
        this.f305131d = (String) map.get(".msg.appmsg.websearch.relevant_pre_searchid");
        this.f305132e = (String) map.get(".msg.appmsg.websearch.relevant_shared_openid");
        this.f305133f = x8.O((String) map.get(".msg.appmsg.websearch.rec_category"), -1);
        this.f305134g = (String) map.get(".msg.appmsg.websearch.shareUrl");
        this.f305135h = (String) map.get(".msg.appmsg.websearch.shareTitle");
        this.f305136i = (String) map.get(".msg.appmsg.websearch.shareDesc");
        this.f305137j = (String) map.get(".msg.appmsg.websearch.shareImgUrl");
        this.f305138k = (String) map.get(".msg.appmsg.websearch.shareString");
        this.f305139l = (String) map.get(".msg.appmsg.websearch.shareStringUrl");
        this.f305140m = (String) map.get(".msg.appmsg.websearch.source");
        this.f305141n = (String) map.get(".msg.appmsg.websearch.sourceUrl");
        this.f305142o = (String) map.get(".msg.appmsg.websearch.strPlayCount");
        this.f305143p = (String) map.get(".msg.appmsg.websearch.titleUrl");
        this.f305144q = (String) map.get(".msg.appmsg.websearch.extReqParams");
        this.f305145r = (String) map.get(".msg.appmsg.websearch.tagList");
        this.f305146s = x8.U((String) map.get(".msg.appmsg.websearch.channelId"), -1L);
        this.f305147t = (String) map.get(".msg.appmsg.websearch.thumbUrl");
        this.f305148u = (String) map.get(".msg.appmsg.websearch.shareTag");
    }
}
