package on0;

import android.app.ActivityManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tinker.loader.hotplug.EnvConsts;

/* loaded from: classes10.dex */
public class a {

    /* renamed from: c */
    public static final a f321069c = new a();

    /* renamed from: a */
    public int f321070a;

    /* renamed from: b */
    public String f321071b = "default";

    public a() {
        this.f321070a = 10485760;
        int largeMemoryClass = ((ActivityManager) a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getLargeMemoryClass();
        m2.j("MicroMsg.CacheInvoke", "BitmapPool %dMB", Integer.valueOf(largeMemoryClass));
        if (largeMemoryClass >= 512) {
            this.f321070a = 62914560;
        } else if (largeMemoryClass >= 256) {
            this.f321070a = 31457280;
        } else {
            this.f321070a = 15728640;
        }
    }

    public boolean equals(Object obj) {
        return obj instanceof a ? this.f321071b.equals(((a) obj).f321071b) : super.equals(obj);
    }
}
