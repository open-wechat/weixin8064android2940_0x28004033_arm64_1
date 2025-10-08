package bq4;

import android.content.Context;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.feature.exdevice.NetworkDeviceInfo;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.pluginsdk.model.d2;
import com.tencent.mm.pluginsdk.ui.otherway.e0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class l extends b {

    /* renamed from: e, reason: collision with root package name */
    public final String f17426e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(d2 params, a aVar) {
        super(params, aVar);
        kotlin.jvm.internal.o.g(params, "params");
        this.f17426e = "MicroMsg.OpenWayControllerDevice";
    }

    @Override // bq4.b
    public void b() {
        d2 d2Var = this.f17409a;
        if (d2Var.f178981d > 0) {
            if (!a3.q()) {
                Bundle bundle = new Bundle();
                bundle.putLong("msgId", d2Var.f178981d);
                bundle.putString("msgTalker", d2Var.f178982e);
                d0.d(z9.f182649a, bundle, h.class, new k(this));
                return;
            }
            ArrayList<NetworkDeviceInfo> arrayListAa = ((u60.i) ((jz.m) n0.c(jz.m.class))).aa(d2Var.f178981d, d2Var.f178982e);
            ArrayList arrayList = new ArrayList();
            for (NetworkDeviceInfo networkDeviceInfo : arrayListAa) {
                com.tencent.mm.pluginsdk.ui.otherway.u uVar = new com.tencent.mm.pluginsdk.ui.otherway.u();
                uVar.f180580f = networkDeviceInfo;
                arrayList.add(uVar);
            }
            m2.j(this.f17426e, "get device open way count: " + arrayList.size(), null);
            a aVar = this.f17410b;
            if (aVar != null) {
                aVar.a(arrayList);
            }
        }
    }

    @Override // bq4.b
    public void c(Context context, com.tencent.mm.pluginsdk.ui.otherway.u info) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(info, "info");
        a aVar = this.f17410b;
        if (aVar != null) {
            ((com.tencent.mm.pluginsdk.ui.otherway.t) aVar).i();
        }
        e0.f180502a.a(info.b(), this.f17411c);
        boolean zQ = a3.q();
        d2 d2Var = this.f17409a;
        if (zQ) {
            ((u60.i) ((jz.m) n0.c(jz.m.class))).fa(context, d2Var.f178981d, d2Var.f178982e, info.f180580f);
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("msgId", d2Var.f178981d);
            bundle.putString("msgTalker", d2Var.f178982e);
            bundle.putParcelable("deviceInfo", info.f180580f);
            d0.d(z9.f182649a, bundle, i.class, null);
        }
    }
}
