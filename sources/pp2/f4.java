package pp2;

import java.util.Map;

/* loaded from: classes7.dex */
public class f4 extends rn0.h {

    /* renamed from: b, reason: collision with root package name */
    public String f329445b;

    /* renamed from: c, reason: collision with root package name */
    public String f329446c;

    /* renamed from: d, reason: collision with root package name */
    public String f329447d;

    /* renamed from: e, reason: collision with root package name */
    public int f329448e;

    /* renamed from: f, reason: collision with root package name */
    public String f329449f;

    @Override // rn0.h
    public rn0.h a() {
        f4 f4Var = new f4();
        f4Var.f329445b = this.f329445b;
        f4Var.f329446c = this.f329446c;
        f4Var.f329447d = this.f329447d;
        f4Var.f329448e = this.f329448e;
        f4Var.f329449f = this.f329449f;
        return f4Var;
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, rn0.q qVar, String str, dm.g gVar, int i16, int i17) {
        sb6.append("<finderGuarantee>");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f329445b)) {
            sb6.append("<title>");
            sb6.append(rn0.q.g(this.f329445b));
            sb6.append("</title>");
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f329446c)) {
            sb6.append("<desc>");
            sb6.append(rn0.q.g(this.f329446c));
            sb6.append("</desc>");
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f329447d)) {
            sb6.append("<relativePath>");
            sb6.append(rn0.q.g(this.f329447d));
            sb6.append("</relativePath>");
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f329449f)) {
            sb6.append("<appid>");
            sb6.append(rn0.q.g(this.f329449f));
            sb6.append("</appid>");
        }
        sb6.append("<scene>");
        sb6.append(rn0.q.g(String.valueOf(this.f329448e)));
        sb6.append("</scene>");
        sb6.append("</finderGuarantee>");
    }

    @Override // rn0.h
    public void d(Map map, rn0.q qVar) {
        this.f329445b = (String) map.get(".msg.appmsg.finderGuarantee.title");
        this.f329446c = (String) map.get(".msg.appmsg.finderGuarantee.desc");
        this.f329447d = (String) map.get(".msg.appmsg.finderGuarantee.relativePath");
        this.f329449f = (String) map.get(".msg.appmsg.finderGuarantee.appid");
        this.f329448e = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.finderGuarantee.scene"), 0);
    }
}
