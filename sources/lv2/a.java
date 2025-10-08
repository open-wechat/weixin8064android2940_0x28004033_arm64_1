package lv2;

import com.tencent.mm.sdk.platformtools.x8;
import dm.g;
import java.util.Map;
import rn0.h;
import rn0.q;

/* loaded from: classes7.dex */
public class a extends h {

    /* renamed from: b, reason: collision with root package name */
    public String f300858b;

    /* renamed from: c, reason: collision with root package name */
    public String f300859c;

    /* renamed from: d, reason: collision with root package name */
    public String f300860d;

    /* renamed from: e, reason: collision with root package name */
    public String f300861e;

    /* renamed from: f, reason: collision with root package name */
    public String f300862f;

    /* renamed from: g, reason: collision with root package name */
    public String f300863g;

    /* renamed from: h, reason: collision with root package name */
    public String f300864h;

    /* renamed from: i, reason: collision with root package name */
    public String f300865i;

    /* renamed from: j, reason: collision with root package name */
    public String f300866j;

    @Override // rn0.h
    public h a() {
        a aVar = new a();
        aVar.f300858b = this.f300858b;
        aVar.f300859c = this.f300859c;
        aVar.f300860d = this.f300860d;
        aVar.f300861e = this.f300861e;
        aVar.f300862f = this.f300862f;
        aVar.f300863g = this.f300863g;
        aVar.f300864h = this.f300864h;
        aVar.f300865i = this.f300865i;
        aVar.f300866j = this.f300866j;
        return aVar;
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, q qVar, String str, g gVar, int i16, int i17) {
        sb6.append("<gamecenter>");
        sb6.append("<namecard>");
        sb6.append("<iconUrl>");
        sb6.append(x8.p(this.f300858b));
        sb6.append("</iconUrl>");
        sb6.append("<name>");
        sb6.append(x8.p(this.f300859c));
        sb6.append("</name>");
        sb6.append("<desc>");
        sb6.append(x8.p(this.f300860d));
        sb6.append("</desc>");
        sb6.append("<tail>");
        sb6.append(x8.p(this.f300861e));
        sb6.append("</tail>");
        sb6.append("<jumpUrl>");
        sb6.append(x8.p(this.f300862f));
        sb6.append("</jumpUrl>");
        sb6.append("<liteappId>");
        sb6.append(x8.p(this.f300863g));
        sb6.append("</liteappId>");
        sb6.append("<liteappPath>");
        sb6.append(x8.p(this.f300864h));
        sb6.append("</liteappPath>");
        sb6.append("<liteappQuery>");
        sb6.append(x8.p(this.f300865i));
        sb6.append("</liteappQuery>");
        sb6.append("<liteappMinVersion>");
        sb6.append(x8.p(this.f300866j));
        sb6.append("</liteappMinVersion>");
        sb6.append("</namecard>");
        sb6.append("</gamecenter>");
    }

    @Override // rn0.h
    public void d(Map map, q qVar) {
        if (map.get(".msg.appmsg.gamecenter.namecard") != null) {
            this.f300858b = (String) map.get(".msg.appmsg.gamecenter.namecard.iconUrl");
            this.f300859c = (String) map.get(".msg.appmsg.gamecenter.namecard.name");
            this.f300860d = (String) map.get(".msg.appmsg.gamecenter.namecard.desc");
            this.f300861e = (String) map.get(".msg.appmsg.gamecenter.namecard.tail");
            this.f300862f = (String) map.get(".msg.appmsg.gamecenter.namecard.jumpUrl");
            this.f300863g = (String) map.get(".msg.appmsg.gamecenter.namecard.liteappId");
            this.f300864h = (String) map.get(".msg.appmsg.gamecenter.namecard.liteappPath");
            this.f300865i = (String) map.get(".msg.appmsg.gamecenter.namecard.liteappQuery");
            this.f300866j = (String) map.get(".msg.appmsg.gamecenter.namecard.liteappMinVersion");
        }
    }
}
