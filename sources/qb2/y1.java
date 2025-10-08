package qb2;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import com.tencent.mm.ui.MMActivity;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import wq4.hz1;
import wq4.on1;

/* loaded from: classes3.dex */
public final class y1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ rb2.t0 f335149a;

    public y1(rb2.t0 t0Var) {
        this.f335149a = t0Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        dd finderLiveAssistant;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        rb2.t0 t0Var = this.f335149a;
        if (t0Var == null) {
            return null;
        }
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        com.tencent.mm.protobuf.f resp = fVar.f66523d;
        kotlin.jvm.internal.o.f(resp, "resp");
        on1 on1Var = (on1) resp;
        com.tencent.mm.plugin.finder.live.view.hc hcVar = (com.tencent.mm.plugin.finder.live.view.hc) t0Var;
        WeakReference weakReference = hcVar.f109998a;
        final com.tencent.mm.plugin.finder.live.view.k0 k0Var = weakReference != null ? (com.tencent.mm.plugin.finder.live.view.k0) weakReference.get() : null;
        WeakReference weakReference2 = hcVar.f109999b;
        Activity activity = weakReference2 != null ? (Activity) weakReference2.get() : null;
        if (k0Var != null && activity != null) {
            com.tencent.mm.plugin.finder.live.view.k0.Companion.getClass();
            com.tencent.mm.sdk.platformtools.m2.j(com.tencent.mm.plugin.finder.live.view.k0.TAG, "[goGetLuckMoney] errType:" + i16 + "  errCode:" + i17 + ' ', null);
            if (i17 == 0 && i16 == 0) {
                LinkedList list = on1Var.getList(1);
                final LinkedList linkedList = true ^ (list == null || list.isEmpty()) ? list : null;
                if (linkedList != null && (finderLiveAssistant = k0Var.getFinderLiveAssistant()) != null) {
                    Object obj2 = linkedList.get(0);
                    kotlin.jvm.internal.o.f(obj2, "get(...)");
                    final Handler handlerCreateFreeHandler = com.tencent.mm.sdk.platformtools.q3.createFreeHandler(Looper.getMainLooper());
                    ((e4) finderLiveAssistant).S(activity, (hz1) obj2, new ResultReceiver(handlerCreateFreeHandler) { // from class: com.tencent.mm.plugin.finder.live.view.GetLuckMoneyCallback$onCgiBack$1$2$1
                        @Override // android.os.ResultReceiver
                        public void onReceiveResult(int i18, Bundle bundle) {
                            k0.Companion.getClass();
                            com.tencent.mm.sdk.platformtools.m2.j(k0.TAG, "openLuckyMoney result:" + i18, null);
                            LinkedList linkedList2 = linkedList;
                            k0 k0Var2 = k0Var;
                            if (i18 != -1) {
                                if (i18 != 1) {
                                    return;
                                }
                                aj0.b bVar = aj0.b.L3;
                                Bundle bundle2 = new Bundle();
                                hz1 hz1Var = (hz1) linkedList2.get(0);
                                bundle2.putString("PARAM_FINDER_LIVE_LUCKY_MONEY_SEND_ID", hz1Var != null ? hz1Var.getString(0) : null);
                                k0Var2.statusChange(bVar, bundle2);
                                return;
                            }
                            Object context = k0Var2.getContext();
                            long j16 = ((zd2.x0) k0Var2.business(zd2.x0.class)).f444317q.getLong(0);
                            long j17 = ((zd2.x0) k0Var2.business(zd2.x0.class)).f444313m;
                            String str = ((zd2.x0) k0Var2.business(zd2.x0.class)).f444321u;
                            byte[] bArr = ((zd2.x0) k0Var2.business(zd2.x0.class)).f444314n;
                            hz1 hz1Var2 = (hz1) linkedList2.get(0);
                            ma5.g gVarJ = new rb2.f2(j16, j17, str, bArr, hz1Var2 != null ? hz1Var2.getString(0) : null).j();
                            if (context != null && (context instanceof MMActivity)) {
                                gVarJ.m((c65.b) context);
                            }
                            aj0.b bVar2 = aj0.b.L3;
                            Bundle bundle3 = new Bundle();
                            hz1 hz1Var3 = (hz1) linkedList2.get(0);
                            bundle3.putString("PARAM_FINDER_LIVE_LUCKY_MONEY_SEND_ID", hz1Var3 != null ? hz1Var3.getString(0) : null);
                            k0Var2.statusChange(bVar2, bundle3);
                        }
                    }, new com.tencent.mm.plugin.finder.live.view.gc(k0Var));
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
