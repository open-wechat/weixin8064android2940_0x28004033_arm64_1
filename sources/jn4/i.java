package jn4;

/* loaded from: classes6.dex */
public class i extends bn4.b {

    /* renamed from: f, reason: collision with root package name */
    public final int f281531f;

    public i() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.d(0, "tingChatRoomItem", "", 8, false, j.class, null)});
        this.f281531f = iAppendAttrs;
        super.set__serialName("appmsg");
        super.set__xmlPrefixTag("msg");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null});
    }

    public j k() {
        return (j) super.getCustom(this.f281531f + 0);
    }
}
