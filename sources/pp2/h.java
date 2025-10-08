package pp2;

import java.util.Map;
import wq4.tm2;

/* loaded from: classes7.dex */
public final class h extends rn0.h {

    /* renamed from: g */
    public int f329467g;

    /* renamed from: j */
    public int f329470j;

    /* renamed from: b */
    public tm2 f329462b = new tm2();

    /* renamed from: c */
    public String f329463c = "";

    /* renamed from: d */
    public String f329464d = "";

    /* renamed from: e */
    public String f329465e = "";

    /* renamed from: f */
    public String f329466f = "";

    /* renamed from: h */
    public String f329468h = "";

    /* renamed from: i */
    public String f329469i = "";

    @Override // rn0.h
    public rn0.h a() {
        h hVar = new h();
        hVar.m(this.f329463c);
        hVar.j(this.f329464d);
        hVar.l(this.f329465e);
        hVar.i(this.f329466f);
        hVar.h(this.f329467g);
        hVar.f329468h = this.f329468h;
        hVar.f329462b = this.f329462b;
        hVar.k(this.f329470j);
        return hVar;
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, rn0.q qVar, String str, dm.g gVar, int i16, int i17) {
        kotlin.jvm.internal.o.g(sb6, "sb");
        sb6.append("<findernamecard>");
        sb6.append("<username>");
        sb6.append(com.tencent.mm.sdk.platformtools.x8.p(this.f329463c));
        sb6.append("</username>");
        sb6.append("<avatar>");
        sb6.append(rn0.q.g(this.f329464d));
        sb6.append("</avatar>");
        sb6.append("<nickname>");
        sb6.append(com.tencent.mm.sdk.platformtools.x8.p(this.f329465e));
        sb6.append("</nickname>");
        int i18 = this.f329470j;
        if (i18 == 0) {
            sb6.append("<auth_job>");
            sb6.append(com.tencent.mm.sdk.platformtools.x8.p(this.f329466f));
            sb6.append("</auth_job>");
            sb6.append("<auth_icon>");
            sb6.append(this.f329467g);
            sb6.append("</auth_icon>");
            sb6.append("<auth_icon_url>");
            sb6.append(com.tencent.mm.sdk.platformtools.x8.p(this.f329468h));
            sb6.append("</auth_icon_url>");
        } else if (i18 == 1) {
            sb6.append("<content_type>");
            sb6.append(this.f329470j);
            sb6.append("</content_type>");
        }
        sb6.append("<ecSource>");
        sb6.append(com.tencent.mm.sdk.platformtools.da.a(this.f329469i));
        sb6.append("</ecSource>");
        sb6.append("<lastGMsgID>");
        sb6.append(com.tencent.mm.sdk.platformtools.da.a(this.f329462b.getString(7)));
        sb6.append("</lastGMsgID>");
        sb6.append("</findernamecard>");
    }

    @Override // rn0.h
    public void d(Map values, rn0.q qVar) {
        kotlin.jvm.internal.o.g(values, "values");
        String str = (String) values.get(".msg.appmsg.findernamecard.username");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        m(str);
        String str2 = (String) values.get(".msg.appmsg.findernamecard.avatar");
        if (str2 == null) {
            str2 = "";
        }
        j(str2);
        String str3 = (String) values.get(".msg.appmsg.findernamecard.nickname");
        if (str3 == null) {
            str3 = "";
        }
        l(str3);
        String str4 = (String) values.get(".msg.appmsg.findernamecard.auth_job");
        if (str4 == null) {
            str4 = "";
        }
        i(str4);
        h(com.tencent.mm.sdk.platformtools.x8.D1((String) values.get(".msg.appmsg.findernamecard.auth_icon"), 0));
        String str5 = (String) values.get(".msg.appmsg.findernamecard.auth_icon_url");
        if (str5 == null) {
            str5 = "";
        }
        this.f329468h = str5;
        String str6 = (String) values.get(".msg.appmsg.findernamecard.ecSource");
        if (str6 == null) {
            str6 = "";
        }
        this.f329469i = str6;
        k(com.tencent.mm.sdk.platformtools.x8.D1((String) values.get(".msg.appmsg.findernamecard.content_type"), 0));
        this.f329462b.set(0, this.f329463c);
        this.f329462b.set(2, this.f329464d);
        this.f329462b.set(1, this.f329465e);
        this.f329462b.set(3, this.f329466f);
        this.f329462b.set(4, Integer.valueOf(this.f329467g));
        this.f329462b.set(6, this.f329469i);
        tm2 tm2Var = this.f329462b;
        String str7 = (String) values.get(".msg.appmsg.findernamecard.lastGMsgID");
        tm2Var.set(7, str7 != null ? str7 : "");
    }

    public final String f() {
        return this.f329465e;
    }

    public final tm2 g() {
        return this.f329462b;
    }

    public final void h(int i16) {
        this.f329462b.set(4, Integer.valueOf(i16));
        this.f329467g = i16;
    }

    public final void i(String value) {
        kotlin.jvm.internal.o.g(value, "value");
        this.f329462b.set(3, value);
        this.f329466f = value;
    }

    public final void j(String value) {
        kotlin.jvm.internal.o.g(value, "value");
        this.f329462b.set(2, value);
        this.f329464d = value;
    }

    public final void k(int i16) {
        this.f329462b.set(8, Integer.valueOf(i16));
        this.f329470j = i16;
    }

    public final void l(String value) {
        kotlin.jvm.internal.o.g(value, "value");
        this.f329462b.set(1, value);
        this.f329465e = value;
    }

    public final void m(String value) {
        kotlin.jvm.internal.o.g(value, "value");
        this.f329462b.set(0, value);
        this.f329463c = value;
    }
}
