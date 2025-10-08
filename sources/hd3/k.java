package hd3;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import java.util.ArrayList;
import java.util.Iterator;
import nt0.n8;
import r53.i3;
import rg0.j1;
import sn0.g0;
import xu4.a0;

/* loaded from: classes4.dex */
public class k extends com.tencent.mm.plugin.notification.base.j {
    @Override // com.tencent.mm.plugin.notification.base.j
    public boolean b(String str, long j16) {
        i8 i8VarCh = g0.ch(str, j16);
        i8VarCh.getMsgId();
        return i8VarCh.getMsgId() != 0;
    }

    @Override // com.tencent.mm.plugin.notification.base.j
    public ArrayList e(Object obj) {
        i8 i8Var = (i8) obj;
        if (i8Var == null) {
            return null;
        }
        ((k8) n8.b().v()).vb(i8Var.getMsgId(), i8Var, true);
        ArrayList arrayListC2 = ((u1) ((i3) j1.s(i3.class))).Ka().c2();
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayListC2.iterator();
        while (it.hasNext()) {
            i8 i8Var2 = (i8) it.next();
            arrayList.add(new g73.a(i8Var2.getMsgId(), i8Var2.V0()));
        }
        return arrayList;
    }

    @Override // com.tencent.mm.plugin.notification.base.j
    public String f(int i16) {
        return this.f143617d.getString(R.string.hac, Integer.valueOf(i16));
    }

    @Override // com.tencent.mm.plugin.notification.base.j
    public long g(Object obj) {
        return ((i8) obj).getMsgId();
    }

    @Override // com.tencent.mm.plugin.notification.base.j
    public g73.a h(Object obj) {
        i8 i8Var = (i8) obj;
        return new g73.a(i8Var.getMsgId(), i8Var.V0());
    }

    @Override // com.tencent.mm.plugin.notification.base.j
    public String i(int i16, int i17, int i18) {
        Context context = this.f143617d;
        return i18 <= 0 ? context.getString(R.string.hbi, Integer.valueOf(i17)) : context.getString(R.string.hbh, Integer.valueOf(i17), Integer.valueOf(i18));
    }

    @Override // com.tencent.mm.plugin.notification.base.j
    public String j(int i16, int i17, int i18) {
        return this.f143617d.getString(R.string.hbl, Integer.valueOf(i17), Integer.valueOf(i16), Integer.valueOf(i18));
    }

    @Override // com.tencent.mm.plugin.notification.base.j
    public String k(int i16, int i17) {
        return this.f143617d.getString(R.string.hbk, Integer.valueOf(i17), Integer.valueOf(i16));
    }

    @Override // com.tencent.mm.plugin.notification.base.j
    public int l() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.notification.base.j
    public void n(ArrayList arrayList) {
        j1.i();
        if (!j1.b().m()) {
            m2.e("MicroMsg.SendNormalMsgFailNotificaiton", "omitAllFailMsgImpl account no initialized", null);
            return;
        }
        k8 k8Var = (k8) n8.b().v();
        a0 a0Var = k8Var.f183579r;
        long jN = a0Var.n();
        try {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                g73.a aVar = (g73.a) it.next();
                String strA = aVar.a();
                long j16 = aVar.f236580a;
                i8 i8VarCh = g0.ch(strA, j16);
                if (i8VarCh != null) {
                    i8VarCh.t1(i8VarCh.F | 32);
                    aVar.toString();
                    k8Var.vb(j16, i8VarCh, true);
                }
            }
        } finally {
            a0Var.h(jN);
        }
    }

    @Override // com.tencent.mm.plugin.notification.base.j
    public void p() {
        m2.j("MicroMsg.SendNormalMsgFailNotificaiton", "onNotificationClick, mMsgList.size:%d", Integer.valueOf(this.f143614a.b()));
        if (!j1.b().m()) {
            m2.s("MicroMsg.SendNormalMsgFailNotificaiton", "account not ready.", null);
            return;
        }
        int iB = this.f143614a.b();
        Context context = this.f143617d;
        if (iB > 1) {
            Intent intent = new Intent();
            intent.addFlags(67108864);
            intent.addFlags(536870912);
            intent.putExtra("From_fail_notify", true);
            oq4.l.u(context, "com.tencent.mm.ui.LauncherUI", intent, null);
            return;
        }
        if (this.f143614a.b() == 1) {
            g73.a aVar = (g73.a) this.f143614a.f143624a.get(0);
            String strV0 = g0.ch(aVar.a(), aVar.f236580a).V0();
            Intent intent2 = new Intent();
            intent2.putExtra("Main_User", strV0);
            intent2.putExtra("From_fail_notify", true);
            intent2.addFlags(67108864);
            intent2.addFlags(536870912);
            oq4.l.u(context, "com.tencent.mm.ui.LauncherUI", intent2, null);
        }
    }

    @Override // com.tencent.mm.plugin.notification.base.j
    public void v(String str, long j16) {
        i8 i8VarCh = g0.ch(str, j16);
        if (i8VarCh != null) {
            x3.h(new j(this, j16, i8VarCh));
        }
    }
}
