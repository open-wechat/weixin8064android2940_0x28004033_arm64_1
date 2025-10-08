package fz1;

import com.tencent.mm.plugin.ext.voicecontrol.ExtControlProviderVoiceControl;

/* loaded from: classes9.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f234275d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ExtControlProviderVoiceControl f234276e;

    public c(ExtControlProviderVoiceControl extControlProviderVoiceControl, g gVar) {
        this.f234276e = extControlProviderVoiceControl;
        this.f234275d = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        g gVar = this.f234275d;
        this.f234276e.n(gVar.f234286h, gVar.f234285g, gVar.f234287i);
    }
}
