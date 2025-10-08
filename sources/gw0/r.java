package gw0;

import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes13.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f256578d;

    public r(v vVar) {
        this.f256578d = vVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        v vVar = this.f256578d;
        m2.j("MicroMsg.SceneVoiceInputAddr", "run NetSceneNewVoiceInput mWroteBytesCnt %s time %s", Integer.valueOf(vVar.f256581e), Long.valueOf(System.currentTimeMillis()));
        if (vVar.f256583g || vVar.f256597x == null || vVar.f256581e == 0) {
            m2.s("MicroMsg.SceneVoiceInputAddr", "WorkerThread too busy can not do work", null);
            return;
        }
        j1.d().a(vVar.E ? 12220 : 235, vVar);
        if (vVar.f256589p) {
            m2.s("MicroMsg.SceneVoiceInputAddr", "onFilteredSpeakVoice disableTrans", null);
        } else {
            if (((g) vVar.f256597x).V() && j1.d().h(vVar.f256597x, 0)) {
                return;
            }
            vVar.b(13, 131, -1);
        }
    }
}
