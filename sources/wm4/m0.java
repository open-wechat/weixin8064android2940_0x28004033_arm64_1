package wm4;

import com.tencent.mm.vfs.w6;

/* loaded from: classes3.dex */
public final class m0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f393856a;

    /* renamed from: b, reason: collision with root package name */
    public final String f393857b;

    /* renamed from: c, reason: collision with root package name */
    public final String f393858c;

    public m0(int i16, String giftImgPath, String luaResPath) {
        kotlin.jvm.internal.o.g(giftImgPath, "giftImgPath");
        kotlin.jvm.internal.o.g(luaResPath, "luaResPath");
        this.f393856a = i16;
        this.f393857b = giftImgPath;
        this.f393858c = luaResPath;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        return this.f393856a == m0Var.f393856a && kotlin.jvm.internal.o.b(this.f393857b, m0Var.f393857b) && kotlin.jvm.internal.o.b(this.f393858c, m0Var.f393858c);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f393856a) * 31) + this.f393857b.hashCode()) * 31) + this.f393858c.hashCode();
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("cnt = ");
        sb6.append(this.f393856a);
        sb6.append(", giftImgPath = ");
        sb6.append(this.f393857b);
        sb6.append(", giftImgExist = ");
        String str = this.f393858c;
        sb6.append(w6.k(str));
        sb6.append(", luaResPath = ");
        sb6.append(str);
        sb6.append(", luaFileExist = ");
        sb6.append(w6.k(str));
        return sb6.toString();
    }
}
