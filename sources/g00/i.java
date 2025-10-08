package g00;

import bv4.n0;
import com.tencent.mm.pluginsdk.model.app.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import hu0.d1;
import hu0.e1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import oh5.f0;
import ph5.h0;
import vr.x1;
import wk5.i0;

/* loaded from: classes13.dex */
public final class i implements d1 {

    /* renamed from: d */
    public final /* synthetic */ l f234508d;

    public i(l lVar) {
        this.f234508d = lVar;
    }

    @Override // hu0.d1
    public void a(int i16, e1 info) {
        f0 f0Var;
        o.g(info, "info");
        String str = info.f264901d;
        l lVar = this.f234508d;
        if (i0.o(str, lVar.f234517g, false, 2, null)) {
            m2.j("MicroMsg.FileRecordMsgDownloadHelper", "CdnMediaListener status: " + i16 + ", mediaId: " + lVar.f234517g, null);
            k kVar = k.f234510d;
            ArrayList arrayList = lVar.f234514d;
            if (i16 == 1) {
                lVar.f234515e = false;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    i00.a aVar = (i00.a) ((WeakReference) it.next()).get();
                    if (aVar != null) {
                        aVar.f();
                    }
                }
                h0.A(arrayList, kVar);
                lVar.e();
                i8 i8Var = lVar.f234519i;
                if (i8Var != null) {
                    String str2 = lVar.f234518h;
                    if (str2 == null) {
                        m2.e("MicroMsg.FileRecordMsgDownloadHelper", "reportDownloadSucceed " + i8Var.getMsgId() + ", " + i8Var.V0() + ", " + i8Var.P0() + ", fileExt is empty", null);
                    } else {
                        m2.j("MicroMsg.FileRecordMsgDownloadHelper", "reportDownloadSucceed " + i8Var.getMsgId() + ", " + i8Var.V0() + ", " + i8Var.P0() + ", downloadFromScene: " + lVar.f234511a.f257194d, null);
                        ((a3) ((x1) n0.c(x1.class))).da(i8Var, str2, lVar.f234511a.f257194d, lVar.f234512b);
                    }
                }
            } else if (i16 == 2) {
                lVar.c(3, -1, "record file failed", false);
            } else if (i16 == 3) {
                lVar.c(3, -1, "record file expired", true);
            } else if (i16 == 4 || i16 != 5) {
                lVar.d(info.f264902e, info.f264903f);
            } else {
                lVar.f234515e = false;
                Iterator it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    i00.a aVar2 = (i00.a) ((WeakReference) it5.next()).get();
                    if (aVar2 != null) {
                        aVar2.c();
                    }
                }
                h0.A(arrayList, kVar);
                lVar.e();
            }
            String str3 = lVar.f234517g;
            if (str3 != null) {
                d00.e eVar = (d00.e) n0.c(d00.e.class);
                f00.j jVar = new f00.j(i16, info.f264902e, info.f264903f);
                eVar.getClass();
                f00.k.f224767g.a().f224768f.put(str3, jVar);
                f0Var = f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                m2.e("MicroMsg.FileRecordMsgDownloadHelper", "mediaId is null", null);
            }
        }
    }
}
