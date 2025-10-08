package wr;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.tencent.mm.app.n7;
import com.tencent.mm.autogen.events.Launch3RdAppEvent;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.sdk.event.IEvent;
import dl.li;
import dl.mi;

/* loaded from: classes15.dex */
public class c4 extends com.tencent.mm.sdk.event.n {
    public c4() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        com.tencent.mm.pluginsdk.model.app.m mVarJ;
        Launch3RdAppEvent launch3RdAppEvent = (Launch3RdAppEvent) iEvent;
        n7 n7Var = n7.f50963f;
        li liVar = launch3RdAppEvent.f51808g;
        Context context = liVar.f213513d;
        if (context == null) {
            context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        }
        Context context2 = context;
        boolean z16 = liVar.f213517h;
        mi miVar = launch3RdAppEvent.f51809h;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WorkerProfile", "callbackOfLaunch3RdAppEvent disableOpenId is true!", null);
            String str = liVar.f213516g;
            if (str == null || str.isEmpty()) {
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
                    String str2 = liVar.f213511b;
                    ((cs.c) i0Var).getClass();
                    mVarJ = com.tencent.mm.pluginsdk.model.app.w.h(str2, Integer.MAX_VALUE);
                } else {
                    ds.i0 i0Var2 = (ds.i0) bv4.n0.c(ds.i0.class);
                    String str3 = liVar.f213511b;
                    ((cs.c) i0Var2).getClass();
                    mVarJ = com.tencent.mm.pluginsdk.model.app.w.j(str3, false);
                }
                if (mVarJ == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WorkerProfile", "get appinfo is null, appid is : [%s]", liVar.f213511b);
                }
                if (mVarJ != null && mVarJ.field_status == 3) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WorkerProfile", "requestAppShow fail, app is in blacklist, packageName = " + mVarJ.field_packageName, null);
                }
                if (mVarJ != null && mVarJ.field_status != 3) {
                    liVar.f213516g = mVarJ.field_packageName;
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WorkerProfile", "requestAppShow success, packageName = " + mVarJ.field_packageName, null);
                }
            }
            ds.i0 i0Var3 = (ds.i0) bv4.n0.c(ds.i0.class);
            String str4 = liVar.f213516g;
            WXMediaMessage wXMediaMessage = liVar.f213510a;
            String str5 = liVar.f213511b;
            int i16 = liVar.f213512c;
            com.tencent.mm.pluginsdk.model.app.t4 t4Var = liVar.f213514e;
            Bundle bundle = liVar.f213515f;
            ((cs.c) i0Var3).getClass();
            miVar.f213589a = com.tencent.mm.pluginsdk.model.app.w.v(context2, str4, wXMediaMessage, str5, "", i16, t4Var, bundle);
        } else {
            miVar.f213589a = ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ma(context2, liVar.f213511b, liVar.f213510a, liVar.f213512c, liVar.f213514e, liVar.f213515f);
        }
        return false;
    }
}
