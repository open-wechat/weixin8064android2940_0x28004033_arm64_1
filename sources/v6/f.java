package v6;

import android.graphics.drawable.Drawable;

/* loaded from: classes12.dex */
public final class f extends l {

    /* renamed from: a */
    public final Drawable f379148a;

    /* renamed from: b */
    public final j f379149b;

    /* renamed from: c */
    public final Throwable f379150c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Drawable drawable, j request, Throwable throwable) {
        super(null);
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(throwable, "throwable");
        this.f379148a = drawable;
        this.f379149b = request;
        this.f379150c = throwable;
    }

    @Override // v6.l
    public Drawable a() {
        return this.f379148a;
    }

    @Override // v6.l
    public j b() {
        return this.f379149b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return kotlin.jvm.internal.o.b(this.f379148a, fVar.f379148a) && kotlin.jvm.internal.o.b(this.f379149b, fVar.f379149b) && kotlin.jvm.internal.o.b(this.f379150c, fVar.f379150c);
    }

    public int hashCode() {
        Drawable drawable = this.f379148a;
        return ((((drawable == null ? 0 : drawable.hashCode()) * 31) + this.f379149b.hashCode()) * 31) + this.f379150c.hashCode();
    }

    public String toString() {
        return "ErrorResult(drawable=" + this.f379148a + ", request=" + this.f379149b + ", throwable=" + this.f379150c + ')';
    }
}
