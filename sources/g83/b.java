package g83;

import e83.g;
import f83.e;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class b extends w73.a {

    /* renamed from: a, reason: collision with root package name */
    public final f83.a f236761a;

    /* renamed from: b, reason: collision with root package name */
    public final g f236762b;

    /* renamed from: c, reason: collision with root package name */
    public final e f236763c;

    public b(f83.a data, g renderInfo, e yuvTextureGroupWrapper) {
        o.g(data, "data");
        o.g(renderInfo, "renderInfo");
        o.g(yuvTextureGroupWrapper, "yuvTextureGroupWrapper");
        this.f236761a = data;
        this.f236762b = renderInfo;
        this.f236763c = yuvTextureGroupWrapper;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return o.b(this.f236761a, bVar.f236761a) && o.b(this.f236762b, bVar.f236762b) && o.b(this.f236763c, bVar.f236763c);
    }

    public int hashCode() {
        return (((this.f236761a.hashCode() * 31) + this.f236762b.hashCode()) * 31) + this.f236763c.hashCode();
    }

    public String toString() {
        return "GLUploadMTRTaskInput(data=" + this.f236761a + ", renderInfo=" + this.f236762b + ", yuvTextureGroupWrapper=" + this.f236763c + ')';
    }
}
