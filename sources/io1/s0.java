package io1;

/* loaded from: classes5.dex */
public final class s0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f271670a;

    /* renamed from: b, reason: collision with root package name */
    public final int f271671b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f271672c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f271673d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f271674e;

    /* renamed from: f, reason: collision with root package name */
    public final String f271675f;

    public s0(long j16, int i16, boolean z16, boolean z17, boolean z18, String fileExt) {
        kotlin.jvm.internal.o.g(fileExt, "fileExt");
        this.f271670a = j16;
        this.f271671b = i16;
        this.f271672c = z16;
        this.f271673d = z17;
        this.f271674e = z18;
        this.f271675f = fileExt;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) obj;
        return this.f271670a == s0Var.f271670a && this.f271671b == s0Var.f271671b && this.f271672c == s0Var.f271672c && this.f271673d == s0Var.f271673d && this.f271674e == s0Var.f271674e && kotlin.jvm.internal.o.b(this.f271675f, s0Var.f271675f);
    }

    public int hashCode() {
        return (((((((((Long.hashCode(this.f271670a) * 31) + Integer.hashCode(this.f271671b)) * 31) + Boolean.hashCode(this.f271672c)) * 31) + Boolean.hashCode(this.f271673d)) * 31) + Boolean.hashCode(this.f271674e)) * 31) + this.f271675f.hashCode();
    }

    public String toString() {
        return "C2CFileItem(fileSize=" + this.f271670a + ", fileType=" + this.f271671b + ", msgIsSend=" + this.f271672c + ", fileIsUpload=" + this.f271673d + ", isFromChatRoom=" + this.f271674e + ", fileExt=" + this.f271675f + ')';
    }
}
