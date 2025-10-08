package jo;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.File;
import tw4.u7;

/* loaded from: classes6.dex */
public final class l implements so4.a {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f281545a = 0;

    static {
        so4.b.b(new l(), "//testnospace");
    }

    public static boolean b(Context context) {
        File file = new File(context.getCacheDir(), ".testnospace");
        if (!file.exists()) {
            return false;
        }
        file.delete();
        return true;
    }

    @Override // so4.a
    public boolean a(Context context, String[] strArr, String str) {
        boolean z16 = false;
        try {
            if (new File(context.getCacheDir(), ".testnospace").createNewFile()) {
                z16 = true;
            } else {
                m2.e("MicroMsg.NoSpaceTest", "Fail to touch nospace marker file.", null);
            }
        } catch (Throwable th6) {
            m2.n("MicroMsg.NoSpaceTest", th6, "[-] Fail to touch nospace marker file.", new Object[0]);
        }
        if (z16) {
            u7.m(a3.f181960a, "Success.");
        } else {
            u7.m(a3.f181960a, "Failure.");
        }
        return true;
    }
}
