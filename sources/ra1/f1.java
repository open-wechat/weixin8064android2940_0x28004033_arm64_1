package ra1;

import android.view.ContextMenu;

/* loaded from: classes6.dex */
public final class f1 implements ContextMenu.ContextMenuInfo {

    /* renamed from: a, reason: collision with root package name */
    public final String f343737a;

    /* renamed from: b, reason: collision with root package name */
    public final String f343738b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f343739c;

    /* renamed from: d, reason: collision with root package name */
    public final String f343740d;

    public f1(String line1, String str, boolean z16) {
        kotlin.jvm.internal.o.g(line1, "line1");
        this.f343737a = line1;
        this.f343738b = str;
        this.f343739c = z16;
        if (str != null) {
            line1 = line1 + '\n' + str;
        }
        this.f343740d = line1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f1)) {
            return false;
        }
        f1 f1Var = (f1) obj;
        return kotlin.jvm.internal.o.b(this.f343737a, f1Var.f343737a) && kotlin.jvm.internal.o.b(this.f343738b, f1Var.f343738b) && this.f343739c == f1Var.f343739c;
    }

    public int hashCode() {
        int iHashCode = this.f343737a.hashCode() * 31;
        String str = this.f343738b;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.f343739c);
    }

    public String toString() {
        return "RawFunctionName2Show(line1=" + this.f343737a + ", line2=" + this.f343738b + ", needEllipsize=" + this.f343739c + ')';
    }

    public /* synthetic */ f1(String str, String str2, boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        this(str, (i16 & 2) != 0 ? null : str2, (i16 & 4) != 0 ? false : z16);
    }
}
