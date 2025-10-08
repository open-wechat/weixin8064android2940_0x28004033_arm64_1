package q60;

import android.content.Context;
import kotlin.jvm.internal.o;
import o60.f0;
import ox0.e0;
import wk5.n0;

/* loaded from: classes.dex */
public final class e extends d {

    /* renamed from: i, reason: collision with root package name */
    public final String f333468i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context, String str, int i16, byte[] bArr, String str2, boolean z16, f0 f0Var) {
        super(context, i16, bArr, str2, z16, f0Var);
        o.g(context, "context");
        this.f333468i = str;
    }

    @Override // q60.d
    public e0 b() {
        String str = this.f333468i;
        if (!(str == null || n0.K(str))) {
            return new e0(str, this.f333461b, this.f333462c, this.f333463d);
        }
        c(false, "url is nullOrBlank:" + str, null);
        return null;
    }
}
