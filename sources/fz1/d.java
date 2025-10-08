package fz1;

import com.tencent.mm.plugin.ext.voicecontrol.ExtControlProviderVoiceControl;

/* loaded from: classes9.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f234277d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ExtControlProviderVoiceControl f234278e;

    public d(ExtControlProviderVoiceControl extControlProviderVoiceControl, g gVar) {
        this.f234278e = extControlProviderVoiceControl;
        this.f234277d = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        g gVar = this.f234277d;
        this.f234278e.n(gVar.f234286h, gVar.f234285g, gVar.f234287i);
    }
}
