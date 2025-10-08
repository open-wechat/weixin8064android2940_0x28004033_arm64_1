package y62;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class u7 {

    /* renamed from: a, reason: collision with root package name */
    public final String f431891a;

    /* renamed from: b, reason: collision with root package name */
    public final String f431892b;

    /* renamed from: c, reason: collision with root package name */
    public final String f431893c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f431894d;

    /* renamed from: e, reason: collision with root package name */
    public final int f431895e;

    /* renamed from: f, reason: collision with root package name */
    public final int f431896f;

    public u7(String str, String str2, String str3, Integer num, int i16, int i17) {
        this.f431891a = str;
        this.f431892b = str2;
        this.f431893c = str3;
        this.f431894d = num;
        this.f431895e = i16;
        this.f431896f = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u7)) {
            return false;
        }
        u7 u7Var = (u7) obj;
        return kotlin.jvm.internal.o.b(this.f431891a, u7Var.f431891a) && kotlin.jvm.internal.o.b(this.f431892b, u7Var.f431892b) && kotlin.jvm.internal.o.b(this.f431893c, u7Var.f431893c) && kotlin.jvm.internal.o.b(this.f431894d, u7Var.f431894d) && this.f431895e == u7Var.f431895e && this.f431896f == u7Var.f431896f;
    }

    public int hashCode() {
        String str = this.f431891a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f431892b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f431893c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.f431894d;
        return ((((iHashCode3 + (num != null ? num.hashCode() : 0)) * 31) + Integer.hashCode(this.f431895e)) * 31) + Integer.hashCode(this.f431896f);
    }

    public String toString() {
        return "GuideBubbleInfo(title=" + this.f431891a + ", desc=" + this.f431892b + ", btnText=" + this.f431893c + ", btnIconResId=" + this.f431894d + ", btnBgRes=" + this.f431895e + ", btnTextColorRes=" + this.f431896f + ')';
    }

    public /* synthetic */ u7(String str, String str2, String str3, Integer num, int i16, int i17, int i18, kotlin.jvm.internal.i iVar) {
        this(str, str2, str3, num, (i18 & 16) != 0 ? R.drawable.csa : i16, (i18 & 32) != 0 ? R.color.UN_BW_0_Alpha_0_9 : i17);
    }
}
