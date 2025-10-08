package vk;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import vn.v1;

/* loaded from: classes13.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f383657d;

    public h(i iVar) {
        this.f383657d = iVar;
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException {
        i iVar = this.f383657d;
        try {
            if (v1.f384935c.f384719j == 1) {
                Thread.sleep(300L);
            }
            m2.j("MicroMsg.SceneVoicePlayer", "onCompletion, intOnCompletion: %s, shouldPlayComplete: %s", iVar.f383658a.f383675p, Boolean.TRUE);
            x3.h(new g(this));
            wk.h hVar = iVar.f383658a.f383660a;
            if (hVar != null) {
                hVar.b(null);
            }
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.SceneVoicePlayer", "exception:%s", c4.c(e16));
        }
    }
}
