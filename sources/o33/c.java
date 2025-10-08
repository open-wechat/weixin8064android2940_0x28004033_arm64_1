package o33;

import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.plugin.magicbrush.texture.IPCMBExternalCallbackData;
import di5.l;
import l23.w;
import l23.x;
import l23.z;

/* loaded from: classes8.dex */
public final class c implements r {

    /* renamed from: d */
    public final /* synthetic */ d f316328d;

    public c(d dVar) {
        this.f316328d = dVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        z zVar;
        IPCMBExternalCallbackData iPCMBExternalCallbackData = (IPCMBExternalCallbackData) obj;
        int i16 = iPCMBExternalCallbackData.f139401d;
        d dVar = this.f316328d;
        if (i16 == 0) {
            dVar.r().invoke(dVar.k());
            return;
        }
        l lVarR = dVar.r();
        int i17 = iPCMBExternalCallbackData.f139401d;
        if (i17 != 0) {
            zVar = x.f295369c;
            if (i17 != 1 && i17 == 2) {
                zVar = w.f295366a;
            }
        } else {
            zVar = x.f295367a;
        }
        String str = iPCMBExternalCallbackData.f139402e;
        if (str == null) {
            str = "";
        }
        lVarR.invoke(dVar.j(zVar, str));
    }
}
