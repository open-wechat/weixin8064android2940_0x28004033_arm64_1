package e14;

import android.content.Context;
import bv4.w;
import com.tencent.mm.sdk.platformtools.e4;
import i14.g0;

@cv4.b
/* loaded from: classes10.dex */
public class g extends w {

    /* renamed from: e, reason: collision with root package name */
    public static String f217713e = "";

    /* renamed from: d, reason: collision with root package name */
    public int f217714d = 0;

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        g0.f();
        new e4(new f(this), true).c(100L, 1000L);
    }
}
