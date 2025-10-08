package jn4;

/* loaded from: classes6.dex */
public class j extends bn4.b {

    /* renamed from: f */
    public final int f281532f;

    public j() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "type", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "categoryId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "categoryItem", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "listenItem", "", 1, false, null)});
        this.f281532f = iAppendAttrs;
        super.set__serialName("tingChatRoomItem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, null, null, null});
    }

    public String k() {
        return super.getString(this.f281532f + 2);
    }

    public String m() {
        return super.getString(this.f281532f + 3);
    }
}
