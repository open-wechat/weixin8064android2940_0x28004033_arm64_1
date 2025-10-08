package v91;

import com.tencent.mm.sdk.platformtools.m2;
import di5.q;
import kotlin.jvm.internal.o;
import l23.x;
import oh5.f0;

/* loaded from: classes8.dex */
public final class a implements q {

    /* renamed from: d */
    public final /* synthetic */ b f380342d;

    public a(b bVar) {
        this.f380342d = bVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        pk0.a errCode = (pk0.a) obj;
        String errMsg = (String) obj2;
        o.g(errCode, "errCode");
        o.g(errMsg, "errMsg");
        m2.j("MicroMsg.MBJsApiPostMessageToWeApp", "errCode: " + errCode + ", errMsg: " + errMsg, null);
        pk0.a aVar = pk0.a.f327853d;
        b bVar = this.f380342d;
        if (errCode == aVar) {
            bVar.r().invoke(bVar.k());
        } else {
            bVar.r().invoke(bVar.j(x.f295369c, errMsg));
        }
        return f0.f319900a;
    }
}
