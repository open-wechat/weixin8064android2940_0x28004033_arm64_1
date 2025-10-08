package fz1;

import com.tencent.mm.plugin.ext.voicecontrol.ExtControlProviderVoiceControl;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.l9;

/* loaded from: classes9.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f234272d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l9 f234273e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ExtControlProviderVoiceControl f234274f;

    public b(ExtControlProviderVoiceControl extControlProviderVoiceControl, g gVar, l9 l9Var) {
        this.f234274f = extControlProviderVoiceControl;
        this.f234272d = gVar;
        this.f234273e = l9Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.ext.ExtControlProviderVoiceControl", "[voiceControl] getResultMode getVoiceControlResult", null);
        int i16 = this.f234273e.f403854e;
        g gVar = this.f234272d;
        gVar.getClass();
        m2.j("MicroMsg.ext.NetSceneAppVoiceControl", "[voiceControl] setGetResultTimeOut %s", Integer.valueOf(i16));
        gVar.f234294s = i16;
        this.f234274f.n(gVar.f234286h, gVar.f234285g, gVar.f234287i);
    }
}
