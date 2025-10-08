package g00;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import cs.q0;
import hu0.i1;
import hu0.j1;
import hu0.m0;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class a implements m0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f234481a;

    public a(g gVar) {
        this.f234481a = gVar;
    }

    @Override // hu0.m0
    public void a(j1 event) {
        i00.b bVar;
        i00.b bVar2;
        i00.b bVar3;
        o.g(event, "event");
        if (event.f264993a == i1.f264975q) {
            g gVar = this.f234481a;
            m2.j("MicroMsg.FileMsgDownloadHelper", "onTask cancel mediaId:%s", gVar.f234499f);
            i8 i8Var = gVar.f234498e;
            if (i8Var == null) {
                m2.e("MicroMsg.FileMsgDownloadHelper", "onTask cancel MsgInfo is null", null);
                WeakReference weakReference = gVar.f234505l;
                if (weakReference == null || (bVar3 = (i00.b) weakReference.get()) == null) {
                    return;
                }
                bVar3.a(3, -2, "can not find msgInfo");
                return;
            }
            gVar.f234497d = ((com.tencent.mm.pluginsdk.model.app.e) ((q0) ((ds.q0) n0.c(ds.q0.class))).aa()).R0(i8Var.getMsgId(), i8Var.V0());
            if (gVar.f234497d == null) {
                m2.j("MicroMsg.FileMsgDownloadHelper", "pause get by msgid  %s null then get by mediaId %s", Long.valueOf(i8Var.getMsgId()), gVar.f234496c);
                gVar.f234497d = ((com.tencent.mm.pluginsdk.model.app.e) ((q0) ((ds.q0) n0.c(ds.q0.class))).aa()).O0(gVar.f234496c);
            }
            com.tencent.mm.pluginsdk.model.app.d dVar = gVar.f234497d;
            if (dVar == null) {
                m2.e("MicroMsg.FileMsgDownloadHelper", "onTask cancel AppAttachInfo is null", null);
                WeakReference weakReference2 = gVar.f234505l;
                if (weakReference2 == null || (bVar2 = (i00.b) weakReference2.get()) == null) {
                    return;
                }
                bVar2.a(3, -2, "can not find appAttachInfo");
                return;
            }
            dVar.field_status = 102L;
            m2.j("MicroMsg.FileMsgDownloadHelper", "pause done %s", Boolean.valueOf(((com.tencent.mm.pluginsdk.model.app.e) ((q0) ((ds.q0) n0.c(ds.q0.class))).aa()).update(dVar, new String[0])));
            WeakReference weakReference3 = gVar.f234505l;
            if (weakReference3 != null && (bVar = (i00.b) weakReference3.get()) != null) {
                bVar.b();
            }
            gVar.f234504k = null;
        }
    }
}
