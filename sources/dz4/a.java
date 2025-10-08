package dz4;

import bv4.n0;
import c30.i;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.pluginsdk.model.app.d;
import com.tencent.mm.pluginsdk.model.app.l5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import d30.c0;
import kotlin.jvm.internal.o;
import rn0.q;
import wk5.i0;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a */
    public static final a f217637a = new a();

    public final String a(i8 msg) {
        String attachid;
        o.g(msg, "msg");
        String str = null;
        m2.j("MicroMsg.FTSMultiUtil", "getMidImagePathByMsgInfo", null);
        ((i) ((c0) n0.c(c0.class))).getClass();
        String strP3 = c2.ya().p3(msg, msg.I0(), false);
        if (!x8.K0(strP3)) {
            o.d(strP3);
            if (!i0.l(strP3, "hd", false) && w6.k(strP3.concat("hd"))) {
                strP3 = strP3.concat("hd");
            }
        }
        if (!msg.r2()) {
            return strP3;
        }
        q qVarU = q.u(msg.j());
        if (qVarU != null && (attachid = qVarU.f347459o) != null) {
            o.f(attachid, "attachid");
            if (attachid.length() > 0) {
                d dVarO0 = l5.aa().O0(qVarU.f347459o);
                o.f(dVarO0, "getByMediaId(...)");
                str = dVarO0.field_fileFullPath;
            }
        }
        return str == null ? strP3 : str;
    }
}
