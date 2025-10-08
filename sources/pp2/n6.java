package pp2;

/* loaded from: classes2.dex */
public final class n6 {

    /* renamed from: a, reason: collision with root package name */
    public int f329517a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f329518b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f329519c;

    public n6(int i16, boolean z16, boolean z17, int i17, kotlin.jvm.internal.i iVar) {
        i16 = (i17 & 1) != 0 ? 0 : i16;
        z16 = (i17 & 2) != 0 ? false : z16;
        z17 = (i17 & 4) != 0 ? false : z17;
        this.f329517a = i16;
        this.f329518b = z16;
        this.f329519c = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n6)) {
            return false;
        }
        n6 n6Var = (n6) obj;
        return this.f329517a == n6Var.f329517a && this.f329518b == n6Var.f329518b && this.f329519c == n6Var.f329519c;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f329517a) * 31) + Boolean.hashCode(this.f329518b)) * 31) + Boolean.hashCode(this.f329519c);
    }

    public String toString() {
        return "AutoScrollTipsStatus(consecutiveCompletePlayCnt=" + this.f329517a + ", enableAutoScrollItemHighLight=" + this.f329518b + ", hasFeedOperate=" + this.f329519c + ')';
    }
}
