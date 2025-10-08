package qb2;

import wq4.su1;

/* loaded from: classes3.dex */
public final class be {

    /* renamed from: a, reason: collision with root package name */
    public final su1 f334206a;

    /* renamed from: b, reason: collision with root package name */
    public int f334207b;

    /* renamed from: c, reason: collision with root package name */
    public int f334208c;

    /* renamed from: d, reason: collision with root package name */
    public final int f334209d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f334210e;

    public be(su1 musicInfo, int i16, int i17, int i18, boolean z16) {
        kotlin.jvm.internal.o.g(musicInfo, "musicInfo");
        this.f334206a = musicInfo;
        this.f334207b = i16;
        this.f334208c = i17;
        this.f334209d = i18;
        this.f334210e = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof be)) {
            return false;
        }
        be beVar = (be) obj;
        return kotlin.jvm.internal.o.b(this.f334206a, beVar.f334206a) && this.f334207b == beVar.f334207b && this.f334208c == beVar.f334208c && this.f334209d == beVar.f334209d && this.f334210e == beVar.f334210e;
    }

    public int hashCode() {
        return (((((((this.f334206a.hashCode() * 31) + Integer.hashCode(this.f334207b)) * 31) + Integer.hashCode(this.f334208c)) * 31) + Integer.hashCode(this.f334209d)) * 31) + Boolean.hashCode(this.f334210e);
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("musicInfo:");
        su1 su1Var = this.f334206a;
        boolean z16 = true;
        sb6.append(su1Var.getString(1));
        sb6.append(',');
        sb6.append(q.e(su1Var));
        sb6.append(",url is empty:");
        String string = su1Var.getString(7);
        if (string != null && string.length() != 0) {
            z16 = false;
        }
        sb6.append(z16);
        sb6.append(",playStatus:");
        sb6.append(this.f334207b);
        sb6.append(",favState:");
        sb6.append(this.f334208c);
        sb6.append(", type:");
        sb6.append(this.f334209d);
        sb6.append(", select:");
        sb6.append(this.f334210e);
        return sb6.toString();
    }

    public /* synthetic */ be(su1 su1Var, int i16, int i17, int i18, boolean z16, int i19, kotlin.jvm.internal.i iVar) {
        this(su1Var, i16, i17, (i19 & 8) != 0 ? 2 : i18, (i19 & 16) != 0 ? false : z16);
    }
}
