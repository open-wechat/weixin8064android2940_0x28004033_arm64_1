package e70;

import com.tencent.mm.plugin.performance.watchdogs.b0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f219483d;

    public j(k kVar, int i16) {
        this.f219483d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.e("MicroMsg.PluginPerformance", "onTrimMemory level:%d -> dump memory", Integer.valueOf(this.f219483d));
        m2.j("MicroMsg.PluginPerformance", "[onTrimMemory] %s", b0.A.g());
    }
}
