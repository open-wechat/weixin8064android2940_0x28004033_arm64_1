package vk;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x5;

/* loaded from: classes13.dex */
public class e implements x5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f383654a;

    public e(g gVar) {
        this.f383654a = gVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.x5
    public void onCompletion() {
        m2.j("MicroMsg.SceneVoicePlayer", "play sound end onCompletion", null);
        g gVar = this.f383654a;
        if (gVar.f383656d.f383657d.f383658a.b()) {
            return;
        }
        m2.j("MicroMsg.SceneVoicePlayer", "onCompletion() continuousPlay:%s", Boolean.valueOf(gVar.f383656d.f383657d.f383658a.f383662c));
        j jVar = gVar.f383656d.f383657d.f383658a;
        jVar.f383672m.D(jVar.f383662c);
        j jVar2 = gVar.f383656d.f383657d.f383658a;
        jVar2.f383662c = false;
        Boolean boolValueOf = Boolean.valueOf(jVar2.f383668i);
        gVar.f383656d.f383657d.f383658a.getClass();
        m2.j("MicroMsg.SceneVoicePlayer", "onCompletion() abandon focus, needFocusOnPlay: %s, hasAudioFocus: %s", boolValueOf, Boolean.FALSE);
        m2.j("MicroMsg.SceneVoicePlayer", "onCompletion() resetSpeaker", null);
    }
}
