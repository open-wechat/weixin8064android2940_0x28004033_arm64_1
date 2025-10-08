package jn4;

/* loaded from: classes7.dex */
public class k extends qn4.a {

    /* renamed from: d, reason: collision with root package name */
    public final int f281533d;

    public k() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.d(0, "appmsg", "", 8, false, i.class, null)});
        this.f281533d = iAppendAttrs;
        super.set__serialName("msg");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null});
    }

    public i k() {
        return (i) super.getCustom(this.f281533d + 0);
    }
}
