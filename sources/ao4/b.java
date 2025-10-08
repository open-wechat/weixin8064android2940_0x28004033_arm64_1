package ao4;

import com.tencent.mm.protobuf.j;

/* loaded from: classes7.dex */
public class b extends qn4.a {

    /* renamed from: d, reason: collision with root package name */
    public final int f8311d;

    public b() {
        int iAppendAttrs = super.appendAttrs(new j[]{j.d(0, "videomsg", "", 8, false, a.class, null), j.d(0, "extcommoninfo", "", 8, false, wn4.b.class, null)});
        this.f8311d = iAppendAttrs;
        super.set__serialName("msg");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{new a(), null});
    }

    public a k() {
        return (a) super.getCustom(this.f8311d + 0);
    }
}
