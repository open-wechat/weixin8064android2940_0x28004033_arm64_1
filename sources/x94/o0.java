package x94;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;

/* loaded from: classes10.dex */
public class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final String f421733d;

    public o0(r0 r0Var, String str) {
        this.f421733d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = this.f421733d;
        w6.f(str);
        m2.j("MicroMsg.TopStory.TopStoryPreloadMgr", "DeleteVideoFolderTask %s %d", str, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }
}
