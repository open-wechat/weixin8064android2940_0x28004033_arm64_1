package lw;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f301120a;

    /* renamed from: b, reason: collision with root package name */
    public final String f301121b;

    /* renamed from: c, reason: collision with root package name */
    public final String f301122c;

    /* renamed from: d, reason: collision with root package name */
    public final String f301123d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f301124e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f301125f;

    public g0(boolean z16, String upBtnText, String downBtnText, String defaultAppName, boolean z17, boolean z18) {
        kotlin.jvm.internal.o.g(upBtnText, "upBtnText");
        kotlin.jvm.internal.o.g(downBtnText, "downBtnText");
        kotlin.jvm.internal.o.g(defaultAppName, "defaultAppName");
        this.f301120a = z16;
        this.f301121b = upBtnText;
        this.f301122c = downBtnText;
        this.f301123d = defaultAppName;
        this.f301124e = z17;
        this.f301125f = z18;
    }

    public final int a() {
        Context context = a3.f181960a;
        String string = context.getString(R.string.brt);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        Object[] objArr = new Object[1];
        String str = this.f301123d;
        objArr[0] = str.length() == 0 ? context.getString(R.string.lc9) : str;
        String str2 = String.format(string, Arrays.copyOf(objArr, 1));
        kotlin.jvm.internal.o.f(str2, "format(...)");
        String string2 = context.getString(R.string.lc9);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        String string3 = context.getString(R.string.ho6);
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        String string4 = context.getString(R.string.ho7);
        kotlin.jvm.internal.o.f(string4, "getString(...)");
        boolean z16 = this.f301120a;
        if (z16 || z16) {
            return 1;
        }
        String str3 = this.f301121b;
        boolean z17 = this.f301125f;
        boolean z18 = this.f301124e;
        if (z18 && z17 && kotlin.jvm.internal.o.b(str3, str2)) {
            if (str.length() == 0) {
                return 2;
            }
        }
        String str4 = this.f301122c;
        if (!z18 && z17 && kotlin.jvm.internal.o.b(str4, string3)) {
            return 3;
        }
        if (z18 && z17 && kotlin.jvm.internal.o.b(str3, str2) && !kotlin.jvm.internal.o.b(str, string2)) {
            return 4;
        }
        if (z18 && z17 && kotlin.jvm.internal.o.b(str3, str2) && kotlin.jvm.internal.o.b(str, string2)) {
            return 5;
        }
        return (!z18 && z17 && kotlin.jvm.internal.o.b(str4, string4)) ? 6 : 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return this.f301120a == g0Var.f301120a && kotlin.jvm.internal.o.b(this.f301121b, g0Var.f301121b) && kotlin.jvm.internal.o.b(this.f301122c, g0Var.f301122c) && kotlin.jvm.internal.o.b(this.f301123d, g0Var.f301123d) && this.f301124e == g0Var.f301124e && this.f301125f == g0Var.f301125f;
    }

    public int hashCode() {
        return (((((((((Boolean.hashCode(this.f301120a) * 31) + this.f301121b.hashCode()) * 31) + this.f301122c.hashCode()) * 31) + this.f301123d.hashCode()) * 31) + Boolean.hashCode(this.f301124e)) * 31) + Boolean.hashCode(this.f301125f);
    }

    public String toString() {
        return "PageType(isMiniQbPage=" + this.f301120a + ", upBtnText=" + this.f301121b + ", downBtnText=" + this.f301122c + ", defaultAppName=" + this.f301123d + ", upBtnVisitable=" + this.f301124e + ", downBtnVisitable=" + this.f301125f + ')';
    }
}
