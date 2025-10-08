package x74;

import com.tencent.mm.sdk.platformtools.x8;
import gf5.jx;
import java.util.Map;
import rn0.q;
import wq4.a96;

/* loaded from: classes7.dex */
public class a extends rn0.h {

    /* renamed from: b */
    public int f421283b;

    /* renamed from: c */
    public String f421284c;

    /* renamed from: d */
    public String f421285d;

    /* renamed from: e */
    public jx f421286e;

    public static a96 f(a aVar) {
        a96 a96Var = new a96();
        if (aVar != null) {
            a96Var.f394557d = aVar.f421283b;
            a96Var.f394558e = aVar.f421284c;
            a96Var.f394559f = aVar.f421285d;
        }
        return a96Var;
    }

    @Override // rn0.h
    public rn0.h a() {
        a aVar = new a();
        aVar.f421283b = this.f421283b;
        aVar.f421284c = this.f421284c;
        aVar.f421285d = this.f421285d;
        aVar.f421286e = this.f421286e;
        return aVar;
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, q qVar, String str, dm.g gVar, int i16, int i17) {
        if (this.f421283b > 0) {
            sb6.append("<tingCategoryItem>");
            sb6.append("<type>");
            sb6.append(this.f421283b);
            sb6.append("</type>");
            sb6.append("<categoryItem>");
            sb6.append(this.f421284c);
            sb6.append("</categoryItem>");
            if (!x8.K0(this.f421285d)) {
                sb6.append("<categoryId>");
                sb6.append(this.f421285d);
                sb6.append("</categoryId>");
            } else if (this.f421286e != null) {
                sb6.append("<categoryId>");
                String strC = this.f421286e.c();
                if (strC == null) {
                    strC = "";
                }
                sb6.append(strC);
                sb6.append("</categoryId>");
            }
            sb6.append("</tingCategoryItem>");
        }
    }

    @Override // rn0.h
    public void d(Map map, q qVar) {
        this.f421284c = (String) map.get(".msg.appmsg.tingCategoryItem.categoryItem");
        this.f421283b = x8.D1((String) map.get(".msg.appmsg.tingCategoryItem.type"), 0);
        this.f421285d = (String) map.get(".msg.appmsg.tingCategoryItem.categoryId");
        this.f421286e = d.u(this.f421284c);
        if (x8.K0(this.f421285d)) {
            jx jxVar = this.f421286e;
            this.f421285d = jxVar != null ? jxVar.c() : "";
        }
        x8.G1(qVar.f347423f);
    }
}
