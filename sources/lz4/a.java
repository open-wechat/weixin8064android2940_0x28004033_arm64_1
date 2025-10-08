package lz4;

import com.tencent.mm.protobuf.j;
import jn4.k;

/* loaded from: classes7.dex */
public class a extends cn.a {

    /* renamed from: e, reason: collision with root package name */
    public final int f301574e;

    public a() {
        int iAppendAttrs = super.appendAttrs(new j[]{j.d(0, "xmlContent", "", 8, false, k.class, null), j.e(0, "thumbPath", "", 1, false, null)});
        this.f301574e = iAppendAttrs;
        super.set__serialName("previewmsg");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, null});
    }

    @Override // cn.a
    public Object clone() {
        return super.clone();
    }

    public k k() {
        return (k) super.getCustom(this.f301574e + 0);
    }

    public void m(k kVar) {
        super.set(this.f301574e + 0, kVar);
    }
}
