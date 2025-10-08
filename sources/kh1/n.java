package kh1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.app.x;
import com.tencent.mm.plugin.backup.roambackup.q0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.v1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.f0;
import ph5.n0;
import rd5.t0;

/* loaded from: classes7.dex */
public final class n implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ f0 f289481d;

    /* renamed from: e */
    public final /* synthetic */ List f289482e;

    /* renamed from: f */
    public final /* synthetic */ List f289483f;

    public n(f0 f0Var, List list, List list2) {
        this.f289481d = f0Var;
        this.f289482e = list;
        this.f289483f = list2;
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException {
        boolean z16;
        Context contextN = x.INSTANCE.n();
        if (contextN == null) {
            f0 f0Var = this.f289481d;
            int i16 = f0Var.f292775d;
            f0Var.f292775d = i16 + 1;
            if (i16 < 3) {
                t0 t0Var = (t0) t0.f344539d;
                t0Var.getClass();
                t0Var.z(this, 120L, false);
                return;
            }
        }
        if (contextN == null) {
            m2.e("MicroMsg.RoamBackup.UsbDevicesDiscover", "Try " + this.f289481d.f292775d + " count, but all failed.", null);
            return;
        }
        if (!(!this.f289482e.isEmpty())) {
            t tVar = t.f289494d;
            ih1.d dVar = (ih1.d) n0.g0(this.f289483f);
            m2.j("MicroMsg.RoamBackup.UsbDevicesDiscover", "showBindDeviceDialog, uuid=" + dVar.f270026f, null);
            v1 v1Var = new v1(contextN);
            View viewInflate = LayoutInflater.from(contextN).inflate(R.layout.dq4, (ViewGroup) null);
            ((TextView) viewInflate.findViewById(R.id.rir)).setText(dVar.b());
            ((Button) viewInflate.findViewById(R.id.rim)).setOnClickListener(new r(contextN, v1Var, dVar));
            ((TextView) viewInflate.findViewById(R.id.riq)).setOnClickListener(new s(v1Var));
            v1Var.k(viewInflate);
            v1Var.q();
            return;
        }
        t tVar2 = t.f289494d;
        List list = this.f289482e;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m2.j("MicroMsg.RoamBackup.UsbDevicesDiscover", "showBoundDeviceDialog, device=" + ((ih1.d) it.next()), null);
        }
        ArrayList arrayListH = q0.f87256a.h(false);
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListH) {
            com.tencent.wechat.aff.affroam.g gVar = (com.tencent.wechat.aff.affroam.g) obj;
            if (list.isEmpty()) {
                z16 = false;
            } else {
                Iterator it5 = list.iterator();
                while (it5.hasNext()) {
                    if (kotlin.jvm.internal.o.b(((ih1.d) it5.next()).f270021a, gVar.f202443g.f202604e)) {
                        z16 = true;
                        break;
                    }
                }
                z16 = false;
            }
            if (z16) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it6 = arrayList.iterator();
        while (it6.hasNext()) {
            Object next = it6.next();
            com.tencent.wechat.aff.affroam.g gVar2 = (com.tencent.wechat.aff.affroam.g) next;
            kotlin.jvm.internal.o.g(gVar2, "<this>");
            if ((gVar2.f202446m & 1) != 0) {
                arrayList2.add(next);
            }
        }
        boolean zIsEmpty = arrayList.isEmpty();
        ih1.d dVar2 = (ih1.d) list.get(0);
        m2.j("MicroMsg.RoamBackup.UsbDevicesDiscover", "Using device=" + dVar2 + " show dialog, gotoCreate=" + zIsEmpty + '.', null);
        v1 v1Var2 = new v1(contextN);
        View viewInflate2 = LayoutInflater.from(contextN).inflate(R.layout.dq5, (ViewGroup) null);
        ((TextView) viewInflate2.findViewById(R.id.czu)).setText(contextN.getString(R.string.mfa, dVar2.b()));
        ((TextView) viewInflate2.findViewById(R.id.rik)).setOnClickListener(new p(contextN, v1Var2, dVar2, zIsEmpty));
        ((TextView) viewInflate2.findViewById(R.id.riv)).setOnClickListener(new q(v1Var2));
        v1Var2.k(viewInflate2);
        v1Var2.q();
    }
}
