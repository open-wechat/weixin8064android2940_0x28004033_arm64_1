package jn4;

/* loaded from: classes6.dex */
public class c extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f281529d;

    public c() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "type", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "listenItem", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "listenId", "", 3, false, null)});
        this.f281529d = iAppendAttrs;
        super.set__serialName("tingListenItem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, null, 0L});
    }

    public int getType() {
        return super.getInteger(this.f281529d + 0);
    }

    public long k() {
        return super.getLong(this.f281529d + 2);
    }

    public String m() {
        return super.getString(this.f281529d + 1);
    }
}
