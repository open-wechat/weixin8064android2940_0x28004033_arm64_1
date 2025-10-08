package fk;

import com.eclipsesource.mmv8.ILoadLibraryDelegate;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class w implements ILoadLibraryDelegate {
    @Override // com.eclipsesource.mmv8.ILoadLibraryDelegate
    public void loadLibrary(String str) {
        try {
            boolean z16 = x8.f182599a;
            System.currentTimeMillis();
            x.a();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JSRuntimeCreator", e16, "", new Object[0]);
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JSRuntimeCreator", "load so done", null);
    }
}
