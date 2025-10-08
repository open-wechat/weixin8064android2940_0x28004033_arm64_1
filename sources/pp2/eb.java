package pp2;

import android.widget.ImageView;
import wq4.jp1;

/* loaded from: classes3.dex */
public final class eb {

    /* renamed from: a, reason: collision with root package name */
    public final String f329436a;

    /* renamed from: b, reason: collision with root package name */
    public final long f329437b;

    /* renamed from: c, reason: collision with root package name */
    public final String f329438c;

    /* renamed from: d, reason: collision with root package name */
    public final jp1 f329439d;

    /* renamed from: e, reason: collision with root package name */
    public final String f329440e;

    /* renamed from: f, reason: collision with root package name */
    public final String f329441f;

    /* renamed from: g, reason: collision with root package name */
    public final ImageView f329442g;

    /* renamed from: h, reason: collision with root package name */
    public final y00.y0 f329443h;

    public eb(String objectUserName, long j16, String objectNonceId, jp1 jp1Var, String sessionBuffer, String nickName, ImageView imageView, y00.y0 y0Var, int i16, kotlin.jvm.internal.i iVar) {
        imageView = (i16 & 64) != 0 ? null : imageView;
        y0Var = (i16 & 128) != 0 ? null : y0Var;
        kotlin.jvm.internal.o.g(objectUserName, "objectUserName");
        kotlin.jvm.internal.o.g(objectNonceId, "objectNonceId");
        kotlin.jvm.internal.o.g(sessionBuffer, "sessionBuffer");
        kotlin.jvm.internal.o.g(nickName, "nickName");
        this.f329436a = objectUserName;
        this.f329437b = j16;
        this.f329438c = objectNonceId;
        this.f329439d = jp1Var;
        this.f329440e = sessionBuffer;
        this.f329441f = nickName;
        this.f329442g = imageView;
        this.f329443h = y0Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eb)) {
            return false;
        }
        eb ebVar = (eb) obj;
        return kotlin.jvm.internal.o.b(this.f329436a, ebVar.f329436a) && this.f329437b == ebVar.f329437b && kotlin.jvm.internal.o.b(this.f329438c, ebVar.f329438c) && kotlin.jvm.internal.o.b(this.f329439d, ebVar.f329439d) && kotlin.jvm.internal.o.b(this.f329440e, ebVar.f329440e) && kotlin.jvm.internal.o.b(this.f329441f, ebVar.f329441f) && kotlin.jvm.internal.o.b(this.f329442g, ebVar.f329442g) && kotlin.jvm.internal.o.b(this.f329443h, ebVar.f329443h);
    }

    public int hashCode() {
        int iHashCode = ((((this.f329436a.hashCode() * 31) + Long.hashCode(this.f329437b)) * 31) + this.f329438c.hashCode()) * 31;
        jp1 jp1Var = this.f329439d;
        int iHashCode2 = (((((iHashCode + (jp1Var == null ? 0 : jp1Var.hashCode())) * 31) + this.f329440e.hashCode()) * 31) + this.f329441f.hashCode()) * 31;
        ImageView imageView = this.f329442g;
        int iHashCode3 = (iHashCode2 + (imageView == null ? 0 : imageView.hashCode())) * 31;
        y00.y0 y0Var = this.f329443h;
        return iHashCode3 + (y0Var != null ? y0Var.hashCode() : 0);
    }

    public String toString() {
        return "LiveFluentFeedData(objectUserName=" + this.f329436a + ", feedId=" + this.f329437b + ", objectNonceId=" + this.f329438c + ", liveInfo=" + this.f329439d + ", sessionBuffer=" + this.f329440e + ", nickName=" + this.f329441f + ", thumbView=" + this.f329442g + ", config=" + this.f329443h + ')';
    }
}
