package p42;

import android.graphics.drawable.Drawable;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f324208a;

    /* renamed from: b, reason: collision with root package name */
    public final int f324209b;

    /* renamed from: c, reason: collision with root package name */
    public Object f324210c;

    /* renamed from: d, reason: collision with root package name */
    public final int f324211d;

    /* renamed from: e, reason: collision with root package name */
    public final float f324212e;

    /* renamed from: f, reason: collision with root package name */
    public final int f324213f;

    /* renamed from: g, reason: collision with root package name */
    public String f324214g;

    public b0(int i16, int i17, Object data, int i18, float f16, int i19) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f324208a = i16;
        this.f324209b = i17;
        this.f324210c = data;
        this.f324211d = i18;
        this.f324212e = f16;
        this.f324213f = i19;
        this.f324214g = "";
    }

    public final void a(String tag, String replaceChar, float f16) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(replaceChar, "replaceChar");
        Object obj = this.f324210c;
        if (obj instanceof CharSequence) {
            this.f324214g = obj.toString();
        } else if (obj instanceof Drawable) {
            if (f16 > 0.0f) {
                StringBuilder sb6 = new StringBuilder();
                kotlin.jvm.internal.o.e(this.f324210c, "null cannot be cast to non-null type android.graphics.drawable.Drawable");
                int iCeil = (int) Math.ceil(((Drawable) r1).getBounds().width() / f16);
                for (int i16 = 0; i16 < iCeil; i16++) {
                    sb6.append(replaceChar);
                }
                replaceChar = sb6.toString();
                kotlin.jvm.internal.o.d(replaceChar);
            }
            this.f324214g = replaceChar;
        }
        m2.j(tag, "GlobalCapsuleItem " + this + ',' + this.f324214g, null);
    }

    public final void b(Object obj) {
        kotlin.jvm.internal.o.g(obj, "<set-?>");
        this.f324210c = obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return this.f324208a == b0Var.f324208a && this.f324209b == b0Var.f324209b && kotlin.jvm.internal.o.b(this.f324210c, b0Var.f324210c) && this.f324211d == b0Var.f324211d && Float.compare(this.f324212e, b0Var.f324212e) == 0 && this.f324213f == b0Var.f324213f;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.f324208a) * 31) + Integer.hashCode(this.f324209b)) * 31) + this.f324210c.hashCode()) * 31) + Integer.hashCode(this.f324211d)) * 31) + Float.hashCode(this.f324212e)) * 31) + Integer.hashCode(this.f324213f);
    }

    public String toString() {
        return "GlobalCapsuleItem(style=" + this.f324208a + ", index=" + this.f324209b + ", data=" + this.f324210c + ", color=" + this.f324211d + ", size=" + this.f324212e + ", fontWeight=" + this.f324213f + ')';
    }
}
