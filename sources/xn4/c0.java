package xn4;

/* loaded from: classes7.dex */
public class c0 extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f425620d;

    public c0() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "type", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "svrid", "", 3, false, null), com.tencent.mm.protobuf.j.e(0, "displayname", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "content", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "referdesc", "", 1, false, null)});
        this.f425620d = iAppendAttrs;
        super.set__serialName("RecordReferMsgItem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, 0L, "", "", ""});
    }

    public String getContent() {
        return super.getString(this.f425620d + 3);
    }

    public String getDisplayName() {
        return super.getString(this.f425620d + 2);
    }

    public int getType() {
        return super.getInteger(this.f425620d + 0);
    }

    public long k() {
        return super.getLong(this.f425620d + 1);
    }
}
