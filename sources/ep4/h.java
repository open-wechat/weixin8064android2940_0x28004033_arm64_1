package ep4;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import oh3.l0;
import oh3.p0;
import oh5.f0;
import rn0.q;

/* loaded from: classes7.dex */
public final class h implements p0 {

    /* renamed from: a, reason: collision with root package name */
    public static final h f223017a;

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f223018b;

    /* renamed from: c, reason: collision with root package name */
    public static final g f223019c;

    static {
        h hVar = new h();
        f223017a = hVar;
        l0.C = hVar;
        f223018b = new HashMap();
        f223019c = new g();
    }

    public void a(i8 i8Var) {
        f0 f0Var;
        if (i8Var != null) {
            String mediaid = f223017a.b(i8Var);
            m2.j("MicroMsg.FileLanDownloadMgr", "cancelLanDownloadFile " + mediaid, null);
            o.g(mediaid, "mediaid");
            m2.j("MicroMsg.FileLanDownloadMgr", "cancelLanDownloadFile ".concat(mediaid), null);
            ((zv.a) ((aw.e) n0.c(aw.e.class))).getClass();
            qn1.d.e().d().s(mediaid);
            HashMap map = f223018b;
            oh5.l lVar = (oh5.l) map.get(mediaid);
            if (lVar != null) {
                w6.h((String) lVar.f319908e);
                ql3.f.INSTANCE.idkeyStat(1680L, 16L, 1L, false);
            }
            map.remove(mediaid);
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e("MicroMsg.FileLanDownloadMgr", "cancelLanDownloadFile msginfo is null", null);
        }
    }

    public final String b(i8 i8Var) {
        return "lan_" + i8Var.V0() + '_' + i8Var.getMsgId();
    }

    public final void c(i8 msgInfo) {
        o.g(msgInfo, "msgInfo");
        d(msgInfo, q.u(msgInfo.j()));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(com.tencent.mm.storage.i8 r17, rn0.q r18) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ep4.h.d(com.tencent.mm.storage.i8, rn0.q):void");
    }
}
