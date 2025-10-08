package o33;

import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.plugin.magicbrush.texture.IPCMBExternalCallbackData;
import l23.w;
import l23.x;
import l23.z;

/* loaded from: classes8.dex */
public final class f implements r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f316333d;

    public f(h hVar) {
        this.f316333d = hVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        z zVar;
        IPCMBExternalCallbackData iPCMBExternalCallbackData = (IPCMBExternalCallbackData) obj;
        int i16 = iPCMBExternalCallbackData.f139401d;
        h hVar = this.f316333d;
        if (i16 == 0) {
            hVar.r().invoke(hVar.k());
            return;
        }
        if (i16 != 0) {
            zVar = x.f295369c;
            if (i16 != 1 && i16 == 2) {
                zVar = w.f295366a;
            }
        } else {
            zVar = x.f295367a;
        }
        hVar.t(zVar, iPCMBExternalCallbackData.f139402e);
    }
}
