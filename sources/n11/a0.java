package n11;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import java.util.List;
import rg0.j1;

/* loaded from: classes8.dex */
public final class a0 implements com.tencent.mm.plugin.appbrand.utils.a, de5.h {

    /* renamed from: d */
    public di5.a f308152d;

    @Override // de5.h, de5.g
    public String getKey() {
        return "MicroMsg.AppBrand.GetCodeRetryQueueNewImpl.CheckCmdAndSubmitTask";
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        if (!j1.b().f345558p) {
            m2.e("MicroMsg.AppBrand.GetCodeRetryQueueNewImpl.CheckCmdAndSubmitTask", "retry but account not ready", null);
            e0.f308165g.h();
            return;
        }
        x61.y yVarE = x61.z.E(a3.f181960a);
        switch (yVarE) {
            case None:
            case Unknown:
                m2.j("MicroMsg.AppBrand.GetCodeRetryQueueNewImpl.CheckCmdAndSubmitTask", "networkType(" + yVarE + ") invalid, skip", null);
                return;
            case Mobile_2g:
                i16 = 2;
                break;
            case Mobile_3g:
                i16 = 4;
                break;
            case Mobile_4g:
            case Mobile_5g:
                i16 = 8;
                break;
            case Wifi:
                i16 = 1;
                break;
            default:
                i16 = -1;
                break;
        }
        LinkedList<q11.c> linkedList = new LinkedList();
        q11.d dVar = (q11.d) h9.Ma(q11.d.class);
        dVar.getClass();
        boolean z16 = false;
        linkedList.addAll(dVar.O0("networkType=?", String.valueOf(0)));
        q11.d dVar2 = (q11.d) h9.Ma(q11.d.class);
        dVar2.getClass();
        List<q11.c> listO0 = dVar2.O0("networkType<>?", String.valueOf(0));
        kotlin.jvm.internal.o.f(listO0, "getCmdsUnderSpecificNetType(...)");
        for (q11.c cVar : listO0) {
            if ((cVar.field_networkType & i16) > 0) {
                linkedList.add(cVar);
            }
        }
        for (q11.c cVar2 : linkedList) {
            if (cVar2.field_type == 0) {
                e0 e0Var = e0.f308165g;
                e0Var.getClass();
                e0Var.a(new d0(cVar2));
            } else {
                z16 = true;
            }
        }
        di5.a aVar = this.f308152d;
        if (aVar == null) {
            kotlin.jvm.internal.o.o("notifyQueueCallback");
            throw null;
        }
        aVar.invoke();
        if (z16) {
            x._INSTANCE.j();
        }
    }
}
