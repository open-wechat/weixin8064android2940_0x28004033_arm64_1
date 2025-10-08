package vk;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f383655d;

    public f(g gVar) {
        this.f383655d = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        g gVar = this.f383655d;
        if (gVar.f383656d.f383657d.f383658a.f383675p == null) {
            m2.e("MicroMsg.SceneVoicePlayer", "intOnCompletion is null!!!", null);
        } else {
            m2.j("MicroMsg.SceneVoicePlayer", "intOnCompletion onCompletion()", null);
            gVar.f383656d.f383657d.f383658a.f383675p.onCompletion();
        }
    }
}
