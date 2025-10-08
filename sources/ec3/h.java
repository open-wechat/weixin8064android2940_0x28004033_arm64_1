package ec3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.aff.newlife.SyncCppToNativeOnLoader;
import f60.u;
import ug0.o;

@cv4.b
/* loaded from: classes9.dex */
public final class h extends o implements u {
    public void Ca() {
        m2.j("MicroMsg.NewLifeAffService", "registerAffFinderSyncCppToNativeManager", null);
        SyncCppToNativeOnLoader.getInstance().registerAffFinderCppToNativeManager(a.class);
    }

    public void Fa() {
        m2.j("MicroMsg.NewLifeAffService", "registerAffSyncCppToNativeManager", null);
        SyncCppToNativeOnLoader.getInstance().registerAffSyncCppToNativeManager(c.class);
    }
}
