package o33;

import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.plugin.magicbrush.texture.IPCMBExternalCallbackData;
import di5.l;
import l23.x;
import l23.z;

/* loaded from: classes8.dex */
public final class i implements r {

    /* renamed from: d */
    public final /* synthetic */ j f316339d;

    public i(j jVar) {
        this.f316339d = jVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        IPCMBExternalCallbackData iPCMBExternalCallbackData = (IPCMBExternalCallbackData) obj;
        int i16 = iPCMBExternalCallbackData.f139401d;
        j jVar = this.f316339d;
        if (i16 == 0) {
            jVar.r().invoke(jVar.k());
            return;
        }
        l lVarR = jVar.r();
        z zVar = x.f295369c;
        String str = iPCMBExternalCallbackData.f139402e;
        if (str == null) {
            str = "";
        }
        lVarR.invoke(jVar.j(zVar, str));
    }
}
