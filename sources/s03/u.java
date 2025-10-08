package s03;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.i7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public class u implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f351359d;

    /* renamed from: e */
    public final /* synthetic */ String f351360e;

    /* renamed from: f */
    public final /* synthetic */ long f351361f;

    /* renamed from: g */
    public final /* synthetic */ long f351362g;

    /* renamed from: h */
    public final /* synthetic */ v f351363h;

    public u(v vVar, Context context, String str, long j16, long j17) {
        this.f351363h = vVar;
        this.f351359d = context;
        this.f351360e = str;
        this.f351361f = j16;
        this.f351362g = j17;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f351360e;
        v vVar = this.f351363h;
        vVar.getClass();
        long j16 = this.f351362g;
        long j17 = this.f351361f;
        try {
            if (Math.abs(j16 - j17) > 10 || j16 - vVar.f351364a <= 1 || x8.K0(str) || (!(str.toLowerCase().contains("screenshot") || str.contains("\u622a\u5c4f") || str.contains("\u622a\u56fe")) || str.equals(vVar.f351365b))) {
                j17 = 0;
                str = null;
            } else {
                vVar.f351364a = j16;
                vVar.f351365b = str;
            }
            if (x8.K0(str)) {
                return;
            }
            m2.j("LiteAppUtils", "summerscreenshot added path: " + str + ", time: " + j17, null);
            ((i7) vVar.f351367d.get()).t0(str, j17, false);
        } catch (Throwable th6) {
            m2.s("LiteAppUtils", "summerscreenshot fail e:" + th6.getMessage(), null);
        }
    }
}
