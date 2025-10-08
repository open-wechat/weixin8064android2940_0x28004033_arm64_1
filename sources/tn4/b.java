package tn4;

import com.tencent.mm.protobuf.j;

/* loaded from: classes7.dex */
public class b extends qn4.a {

    /* renamed from: d, reason: collision with root package name */
    public final int f366044d;

    public b() {
        int iAppendAttrs = super.appendAttrs(new j[]{j.d(0, oa.b.LOCATION, "", 8, false, a.class, null)});
        this.f366044d = iAppendAttrs;
        super.set__serialName("msg");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null});
    }

    public a k() {
        return (a) super.getCustom(this.f366044d + 0);
    }

    public void m(a aVar) {
        super.set(this.f366044d + 0, aVar);
    }
}
