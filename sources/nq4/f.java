package nq4;

import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXMiniProgramObject;
import com.tencent.mm.pluginsdk.model.app.m;
import com.tencent.mm.pluginsdk.model.app.t0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import h21.b5;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import nt0.n8;
import rj.v;
import rn0.q;

/* loaded from: classes7.dex */
public final class f implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WXMediaMessage f313365a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WXMiniProgramObject f313366b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LinkedList f313367c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f313368d;

    public f(WXMediaMessage wXMediaMessage, WXMiniProgramObject wXMiniProgramObject, LinkedList linkedList, m mVar) {
        this.f313365a = wXMediaMessage;
        this.f313366b = wXMiniProgramObject;
        this.f313367c = linkedList;
        this.f313368d = mVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        b5 b5Var = (b5) obj;
        if (b5Var == null) {
            m2.e("MicroMsg.WxImeHelper", "get wxaAttributes for appbrand info failed", null);
        } else {
            i iVar = i.f313373a;
            WXMediaMessage wXMediaMessage = this.f313365a;
            StringBuilder sb6 = new StringBuilder("1_");
            m mVar = this.f313368d;
            sb6.append(mVar.field_appId);
            sb6.append("_");
            sb6.append(z2.a(v.a(n8.b().D())));
            sb6.append("_");
            sb6.append(x8.i1());
            sb6.append("_0");
            String string = sb6.toString();
            o.f(string, "toString(...)");
            Iterator it = this.f313367c.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                q qVar = new q();
                String field_appId = mVar.field_appId;
                o.f(field_appId, "field_appId");
                qVar.f347415d = field_appId;
                qVar.f347434h2 = b5Var.field_appId;
                qVar.f347494w2 = this.f313366b.miniprogramType;
                qVar.G = mVar.field_appName;
                qVar.f347471r = 2;
                qVar.f347446k2 = string;
                qVar.f347438i2 = 2;
                qVar.f347487v = b5Var.field_username;
                qVar.f347491w = b5Var.field_nickname;
                int i16 = 0;
                qVar.f347474r2 = 0;
                rn0.a aVar = new rn0.a();
                aVar.f347176p = b5Var.D0() != null ? b5Var.D0().f258304q : 0;
                aVar.f347178r = b5Var.D0() != null ? b5Var.D0().f258305r : 0;
                if (b5Var.D0() != null) {
                    i16 = b5Var.D0().f258306s;
                }
                aVar.f347179s = i16;
                qVar.f(aVar);
                com.tencent.mm.pluginsdk.model.app.a aVar2 = new com.tencent.mm.pluginsdk.model.app.a();
                aVar2.f178584a = 1;
                aVar2.f178585b = "net.sourceforge.simcpux";
                aVar2.f178586c = "";
                t0.G(qVar, wXMediaMessage, str, null, 0, aVar2);
            }
        }
        return null;
    }
}
