package fd4;

import com.tencent.mm.repairer.config.ilink_voip.RepairerConfigVoIPMPAlwaysRefreshTTSFileEnable;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import fm3.y;
import v55.c1;

/* loaded from: classes13.dex */
public final class c implements y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f227947a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f227948b;

    public c(a aVar, String str) {
        this.f227947a = aVar;
        this.f227948b = str;
    }

    @Override // fm3.y
    public void a() {
        m2.j("MicroMsg.VoIPCallingTTSUtil", "krxkli - TTSFilePlayer.OnPlayCompletionListener: onUnLock", null);
        e.f227955e.set(false);
    }

    @Override // fm3.y
    public void b() {
        m2.j("MicroMsg.VoIPCallingTTSUtil", "krxkli - TTSFilePlayer.OnPlayCompletionListener: onLock", null);
        e.f227955e.set(true);
    }

    @Override // fm3.y
    public void onCompletion() {
        m2.j("MicroMsg.VoIPCallingTTSUtil", "krxkli - TTSFilePlayer.OnPlayCompletionListener: onCompletion", null);
        e.f227951a.a();
        a aVar = this.f227947a;
        if (aVar != null) {
            aVar.onDone();
        }
        if (c1.f378898a.g(new RepairerConfigVoIPMPAlwaysRefreshTTSFileEnable()) == 1) {
            String str = this.f227948b;
            m2.j("MicroMsg.VoIPCallingTTSUtil", "Remove TTS cache " + str + " result: " + w6.h(str), null);
        }
    }

    @Override // fm3.y
    public void onStart() {
        m2.j("MicroMsg.VoIPCallingTTSUtil", "krxkli - TTSFilePlayer.OnPlayCompletionListener: onStart", null);
        f fVar = f.f227957a;
        f.f227962f = true;
    }
}
