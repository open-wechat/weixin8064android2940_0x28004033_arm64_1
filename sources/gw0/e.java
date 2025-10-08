package gw0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f256479d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f256480e;

    public e(g gVar, y yVar) {
        this.f256480e = gVar;
        this.f256479d = yVar;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        y yVar = this.f256479d;
        m2.j("MicroMsg.NetSceneNewVoiceInput", "real doLastScene voiceId:%s, voiceFileMarkEnd:%s,hashCode:%s", yVar.f256601a, Integer.valueOf(yVar.f256604d), Integer.valueOf(this.f256480e.hashCode()));
        com.tencent.mm.network.s sVarDispatcher = this.f256480e.dispatcher();
        if (sVarDispatcher != null) {
            g gVar = this.f256480e;
            gVar.doScene(sVarDispatcher, gVar.f256513d);
        }
    }
}
