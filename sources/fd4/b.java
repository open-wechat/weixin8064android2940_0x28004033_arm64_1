package fd4;

import com.tencent.mm.repairer.config.ilink_voip.RepairerConfigVoIPMPAlwaysRefreshTTSFileEnable;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import fm3.y;
import v55.c1;

/* loaded from: classes13.dex */
public final class b implements y {

    /* renamed from: a */
    public final /* synthetic */ a f227945a;

    /* renamed from: b */
    public final /* synthetic */ String f227946b;

    public b(a aVar, String str) {
        this.f227945a = aVar;
        this.f227946b = str;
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
        a aVar = this.f227945a;
        if (aVar != null) {
            aVar.onDone();
        }
        if (c1.f378898a.g(new RepairerConfigVoIPMPAlwaysRefreshTTSFileEnable()) == 1) {
            String str = this.f227946b;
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
