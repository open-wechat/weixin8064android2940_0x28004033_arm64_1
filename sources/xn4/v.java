package xn4;

/* loaded from: classes7.dex */
public class v extends gp3.j {

    /* renamed from: d */
    public final int f425644d;

    public v() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "topic", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "topicType", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "fromFeedId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "iconUrl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "desc", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "patMusicId", "", 1, false, null), com.tencent.mm.protobuf.j.d(0, oa.b.LOCATION, "", 8, false, u.class, null), com.tencent.mm.protobuf.j.d(0, "event", "", 8, false, t.class, null)});
        this.f425644d = iAppendAttrs;
        super.set__serialName("RecordFinderTopicShareItem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", -1, null, "", "", "", null, null});
    }

    @Override // gp3.k
    public boolean checkValueSkip(String fieldSerializeName, Object obj, boolean z16) {
        kotlin.jvm.internal.o.g(fieldSerializeName, "fieldSerializeName");
        boolean zCheckValueSkip = super.checkValueSkip(fieldSerializeName, obj, z16);
        if (!zCheckValueSkip && kotlin.jvm.internal.o.b(fieldSerializeName, "topicType") && kotlin.jvm.internal.o.b(obj, -1) && z16) {
            return true;
        }
        return zCheckValueSkip;
    }

    public String k() {
        return super.getString(this.f425644d + 4);
    }

    public String m() {
        return super.getString(this.f425644d + 0);
    }

    public t o() {
        return (t) super.getCustom(this.f425644d + 7);
    }

    public int p() {
        return super.getInteger(this.f425644d + 1);
    }

    public void r(String str) {
        super.set(this.f425644d + 4, str);
    }

    public void s(String str) {
        super.set(this.f425644d + 3, str);
    }

    public void t(String str) {
        super.set(this.f425644d + 5, str);
    }

    public void u(String str) {
        super.set(this.f425644d + 0, str);
    }

    public void w(t tVar) {
        super.set(this.f425644d + 7, tVar);
    }

    public void x(u uVar) {
        super.set(this.f425644d + 6, uVar);
    }

    public void y(int i16) {
        super.set(this.f425644d + 1, Integer.valueOf(i16));
    }
}
