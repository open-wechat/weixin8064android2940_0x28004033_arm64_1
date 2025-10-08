package v6;

import android.graphics.drawable.Drawable;

/* loaded from: classes12.dex */
public final class q extends l {

    /* renamed from: a */
    public final Drawable f379214a;

    /* renamed from: b */
    public final j f379215b;

    /* renamed from: c */
    public final k f379216c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Drawable drawable, j request, k metadata) {
        super(null);
        kotlin.jvm.internal.o.g(drawable, "drawable");
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(metadata, "metadata");
        this.f379214a = drawable;
        this.f379215b = request;
        this.f379216c = metadata;
    }

    @Override // v6.l
    public Drawable a() {
        return this.f379214a;
    }

    @Override // v6.l
    public j b() {
        return this.f379215b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return kotlin.jvm.internal.o.b(this.f379214a, qVar.f379214a) && kotlin.jvm.internal.o.b(this.f379215b, qVar.f379215b) && kotlin.jvm.internal.o.b(this.f379216c, qVar.f379216c);
    }

    public int hashCode() {
        return (((this.f379214a.hashCode() * 31) + this.f379215b.hashCode()) * 31) + this.f379216c.hashCode();
    }

    public String toString() {
        return "SuccessResult(drawable=" + this.f379214a + ", request=" + this.f379215b + ", metadata=" + this.f379216c + ')';
    }
}
