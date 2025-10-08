package x74;

import com.tencent.mm.sdk.platformtools.x8;
import gf5.fz;
import gf5.jx;
import java.util.Map;
import rn0.q;

/* loaded from: classes7.dex */
public class b extends rn0.h {

    /* renamed from: b */
    public int f421287b;

    /* renamed from: c */
    public String f421288c;

    /* renamed from: d */
    public String f421289d;

    /* renamed from: e */
    public String f421290e;

    /* renamed from: f */
    public jx f421291f;

    /* renamed from: g */
    public fz f421292g;

    @Override // rn0.h
    public rn0.h a() {
        b bVar = new b();
        bVar.f421287b = this.f421287b;
        bVar.f421288c = this.f421288c;
        bVar.f421289d = this.f421289d;
        bVar.f421290e = this.f421290e;
        bVar.f421291f = this.f421291f;
        bVar.f421292g = this.f421292g;
        return bVar;
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, q qVar, String str, dm.g gVar, int i16, int i17) {
        sb6.append("<tingChatRoomItem>");
        sb6.append("<type>");
        sb6.append(this.f421287b);
        sb6.append("</type>");
        sb6.append("<categoryItem>");
        sb6.append(this.f421288c);
        sb6.append("</categoryItem>");
        if (!x8.K0(this.f421290e)) {
            sb6.append("<categoryId>");
            sb6.append(this.f421290e);
            sb6.append("</categoryId>");
        } else if (this.f421291f != null) {
            sb6.append("<categoryId>");
            String strC = this.f421291f.c();
            if (strC == null) {
                strC = "";
            }
            sb6.append(strC);
            sb6.append("</categoryId>");
        }
        sb6.append("<listenItem>");
        sb6.append(this.f421289d);
        sb6.append("</listenItem>");
        sb6.append("</tingChatRoomItem>");
    }

    @Override // rn0.h
    public void d(Map map, q qVar) {
        this.f421288c = (String) map.get(".msg.appmsg.tingChatRoomItem.categoryItem");
        this.f421287b = x8.D1((String) map.get(".msg.appmsg.tingChatRoomItem.type"), 0);
        this.f421290e = (String) map.get(".msg.appmsg.tingChatRoomItem.categoryId");
        this.f421289d = (String) map.get(".msg.appmsg.tingChatRoomItem.listenItem");
        this.f421291f = d.u(this.f421288c);
        if (x8.K0(this.f421290e)) {
            jx jxVar = this.f421291f;
            this.f421290e = jxVar != null ? jxVar.c() : "";
        }
        this.f421292g = d.v(this.f421289d);
    }
}
