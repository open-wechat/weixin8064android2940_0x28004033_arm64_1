package xn4;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;

/* loaded from: classes7.dex */
public class x extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f425646d;

    public x() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, ConstantsKinda.INTENT_LITEAPP_PATH, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "query", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "appId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, oa.b.SOURCE, "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "istransparent", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "minversion", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "hideicon", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "forbidforward", "", 2, false, null), com.tencent.mm.protobuf.j.d(0, "imageConf", "", 8, false, c.class, null), com.tencent.mm.protobuf.j.d(0, "oldImageCDNInfo", "", 8, false, fn4.e.class, null)});
        this.f425646d = iAppendAttrs;
        super.set__serialName("RecordLiteAppItem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", "", "", 0, 0, null, 0, 0, null, null});
    }

    public String getAppId() {
        return super.getString(this.f425646d + 2);
    }

    public String getPath() {
        return super.getString(this.f425646d + 0);
    }

    public c k() {
        return (c) super.getCustom(this.f425646d + 8);
    }

    public String m() {
        return super.getString(this.f425646d + 1);
    }

    public int o() {
        return super.getInteger(this.f425646d + 4);
    }

    public void p(String str) {
        super.set(this.f425646d + 2, str);
    }

    public void r(int i16) {
        super.set(this.f425646d + 6, Integer.valueOf(i16));
    }

    public void s(c cVar) {
        super.set(this.f425646d + 8, cVar);
    }

    public void t(fn4.e eVar) {
        super.set(this.f425646d + 9, eVar);
    }

    public void u(String str) {
        super.set(this.f425646d + 0, str);
    }

    public void w(String str) {
        super.set(this.f425646d + 1, str);
    }

    public void x(int i16) {
        super.set(this.f425646d + 3, Integer.valueOf(i16));
    }

    public void y(int i16) {
        super.set(this.f425646d + 4, Integer.valueOf(i16));
    }
}
