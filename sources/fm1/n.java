package fm1;

import android.os.Message;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.appbrand.jsapi.finder.e1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import rg0.j1;
import wq4.e45;
import wq4.f45;
import wq4.hq4;

/* loaded from: classes13.dex */
public class n implements com.tencent.mm.modelbase.u0 {

    /* renamed from: e */
    public um1.e f231707e;

    /* renamed from: f */
    public int f231708f;

    /* renamed from: d */
    public List f231706d = new ArrayList();

    /* renamed from: g */
    public final e4 f231709g = new e4(new l(this), false);

    public final gm1.m a(f45 f45Var) {
        gm1.m mVar = new gm1.m();
        mVar.field_card_id = f45Var.f398762d;
        mVar.field_lower_bound = f45Var.f398763e;
        mVar.field_expire_time_interval = f45Var.f398766h;
        mVar.field_need_insert_show_timestamp = f45Var.f398764f;
        mVar.field_show_expire_interval = f45Var.f398767i;
        mVar.field_show_timestamp_encrypt_key = f45Var.f398765g;
        mVar.field_fetch_time = System.currentTimeMillis();
        return mVar;
    }

    public final hq4 b(String str, String str2, um1.e eVar) {
        hq4 hq4Var = new hq4();
        hq4Var.f400971d = str;
        hq4Var.f400972e = str2;
        hq4Var.f400973f = new Long(System.currentTimeMillis() / 1000).intValue();
        hq4Var.f400974g = eVar == null ? -1 : eVar.f374304d;
        return hq4Var;
    }

    public final void c(String str, um1.h0 h0Var) {
        StringBuilder sb6 = new StringBuilder("doNetSceneGetDynamicQrcode, cardId:");
        sb6.append(str);
        sb6.append(",scene :");
        sb6.append(h0Var == null ? 0 : h0Var.f374316d);
        m2.j("MicroMsg.CardDynamicQrcodeOfflineMgr", sb6.toString(), null);
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        gm1.l0 l0Var = new gm1.l0(linkedList, h0Var != null ? h0Var.f374316d : 0);
        j1.n().f345592b.a(1382, this);
        j1.n().f345592b.g(l0Var);
    }

    public final void d(String str, String str2, um1.e eVar) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(b(str, str2, eVar));
        m2.j("MicroMsg.CardDynamicQrcodeOfflineMgr", "doNetSceneReport, operate_list=%d,refreshAction=%d", Integer.valueOf(linkedList.size()), Integer.valueOf(eVar.f374304d));
        f(linkedList);
    }

    public final void e(String str, List list, um1.e eVar) {
        if (eVar == null) {
            m2.e("MicroMsg.CardDynamicQrcodeOfflineMgr", "doNetSceneReport error! CardCodeRefreshAction is null! cannot report!", null);
            return;
        }
        LinkedList linkedList = new LinkedList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            linkedList.add(b(str, ((gm1.o) it.next()).field_code_id, eVar));
        }
        f(linkedList);
    }

    public final void f(LinkedList linkedList) {
        j1.n().f345592b.a(e1.CTRL_INDEX, this);
        j1.n().f345592b.g(new gm1.o0(linkedList));
    }

    public final void g(cm1.j jVar, um1.h0 h0Var) {
        if (!i(jVar)) {
            m2.e("MicroMsg.CardDynamicQrcodeOfflineMgr", "cannot  get qrCode !", null);
            k(2, "");
            return;
        }
        if (!um1.a0.x(a3.f181960a)) {
            m2.e("MicroMsg.CardDynamicQrcodeOfflineMgr", "isNetworkAvailable false cannot connet network!", null);
            k(-1, "");
        } else if (this.f231708f < 3) {
            c(jVar.g(), h0Var);
            this.f231708f++;
        } else {
            m2.e("MicroMsg.CardDynamicQrcodeOfflineMgr", "doRequestNetSceneGetDynamicQrcode is  limit requestcount:" + this.f231708f + ",cannot request!", null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x010e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00fb A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(um1.h0 r10) {
        /*
            Method dump skipped, instructions count: 311
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fm1.n.h(um1.h0):void");
    }

    public final boolean i(cm1.j jVar) {
        if (jVar == null) {
            return false;
        }
        if (jVar.q0() != null && jVar.q0().E) {
            return true;
        }
        m2.j("MicroMsg.CardDynamicQrcodeOfflineMgr", "get cardInfo is_commom_card is false!", null);
        return false;
    }

    public final boolean j(gm1.m mVar) {
        if (System.currentTimeMillis() - mVar.field_fetch_time <= mVar.field_expire_time_interval * 1000) {
            return false;
        }
        m2.j("MicroMsg.CardDynamicQrcodeOfflineMgr", "code  expire time is true! currentTime= %s,codeFetchTime=%s,field_expire_time_interval=%s", Long.valueOf(System.currentTimeMillis()), Long.valueOf(mVar.field_fetch_time), Integer.valueOf(mVar.field_expire_time_interval));
        return true;
    }

    public final void k(int i16, String str) {
        m mVar;
        m2.j("MicroMsg.CardDynamicQrcodeOfflineMgr", "onFail()", null);
        if (this.f231706d == null) {
            return;
        }
        for (int i17 = 0; i17 < this.f231706d.size(); i17++) {
            WeakReference weakReference = (WeakReference) this.f231706d.get(i17);
            if (weakReference != null && (mVar = (m) weakReference.get()) != null) {
                com.tencent.mm.plugin.card.ui.b0 b0Var = (com.tencent.mm.plugin.card.ui.b0) mVar;
                m2.e("MicroMsg.CardDetailUIContoller", "onGetCodeFail! errCode = %d, errMsg=%s", Integer.valueOf(i16), str);
                Message messageObtain = Message.obtain();
                com.tencent.mm.plugin.card.ui.r0 r0Var = new com.tencent.mm.plugin.card.ui.r0(null);
                r0Var.f89764a = com.tencent.mm.plugin.card.ui.q0.onGetCodeFail;
                r0Var.f89765b = i16 == -1 ? b0Var.g(R.string.ase) : i16 == 2 ? b0Var.g(R.string.ars) : b0Var.g(R.string.asd);
                messageObtain.obj = r0Var;
                b0Var.W.sendMessage(messageObtain);
            }
        }
    }

    public final void l(um1.e eVar) {
        m mVar;
        m2.j("MicroMsg.CardDynamicQrcodeOfflineMgr", "onReceiveCodeUnavailable()", null);
        if (this.f231706d == null) {
            return;
        }
        for (int i16 = 0; i16 < this.f231706d.size(); i16++) {
            WeakReference weakReference = (WeakReference) this.f231706d.get(i16);
            if (weakReference != null && (mVar = (m) weakReference.get()) != null) {
                m2.j("MicroMsg.CardDetailUIContoller", "on onReceiveCodeUnavailable! do update refresh code view!", null);
                Message messageObtain = Message.obtain();
                com.tencent.mm.plugin.card.ui.r0 r0Var = new com.tencent.mm.plugin.card.ui.r0(null);
                r0Var.f89764a = com.tencent.mm.plugin.card.ui.q0.onReceiveCodeUnavailable;
                r0Var.f89766c = eVar;
                messageObtain.obj = r0Var;
                ((com.tencent.mm.plugin.card.ui.b0) mVar).W.sendMessage(messageObtain);
            }
        }
    }

    public void m() {
        m2.j("MicroMsg.CardDynamicQrcodeOfflineMgr", "stopRefreshCodeTimer!", null);
        e4 e4Var = this.f231709g;
        if (e4Var.e()) {
            return;
        }
        e4Var.d();
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m mVar;
        String strC;
        um1.e eVar;
        StringBuilder sb6 = new StringBuilder("onSceneEnd, errType = ");
        sb6.append(i16);
        sb6.append(" errCode = ");
        sb6.append(i17);
        sb6.append(",NetSceneBase=");
        sb6.append(n1Var != null ? n1Var.getClass() : "");
        m2.j("MicroMsg.CardDynamicQrcodeOfflineMgr", sb6.toString(), null);
        if (i16 != 0 || i17 != 0) {
            StringBuilder sb7 = new StringBuilder("onSceneEnd, errType = ");
            sb7.append(i16);
            sb7.append(" errCode = ");
            sb7.append(i17);
            sb7.append(" cmd:");
            sb7.append(n1Var != null ? n1Var.getType() : 0);
            sb7.append("  NetSceneBase=");
            sb7.append(n1Var != null ? n1Var.getClass() : "");
            m2.e("MicroMsg.CardDynamicQrcodeOfflineMgr", sb7.toString(), null);
            if (!(n1Var instanceof gm1.l0)) {
                j1.n().f345592b.s(e1.CTRL_INDEX, this);
                return;
            } else {
                k(i17, str);
                j1.n().f345592b.s(1382, this);
                return;
            }
        }
        if (!(n1Var instanceof gm1.l0)) {
            j1.n().f345592b.s(e1.CTRL_INDEX, this);
            return;
        }
        f45 f45Var = ((gm1.l0) n1Var).f254465f;
        if (f45Var == null) {
            m2.e("MicroMsg.CardDynamicQrcodeOfflineMgr", "onSceneEnd, resp  qr_code_item_list is null ", null);
            return;
        }
        String str2 = f45Var.f398762d;
        if (gm1.t0.Ca().x0(str2) == null) {
            gm1.t0.Ca().insert(a(f45Var));
        } else {
            gm1.t0.Ca().update(a(f45Var), new String[0]);
        }
        List listG0 = gm1.t0.Fa().G0(str2);
        if (!((ArrayList) listG0).isEmpty() && gm1.t0.Fa().e(str2) && (eVar = this.f231707e) != null) {
            e(str2, listG0, eVar);
        }
        Iterator it = f45Var.f398768m.iterator();
        while (it.hasNext()) {
            e45 e45Var = (e45) it.next();
            gm1.o oVar = new gm1.o();
            oVar.field_card_id = str2;
            oVar.field_code_id = e45Var.f397915d;
            String str3 = e45Var.f397916e;
            if (str3 == null || str3.length() <= 0) {
                strC = null;
            } else {
                try {
                    strC = um1.s.c("CbW9HMPiil38ldOjZp5WkwlIfzvLwiX6_" + j1.b().h() + "_" + str2, str3);
                } catch (Exception e16) {
                    m2.n("MicroMsg.CardDymanicQrcodeOfflineHelper", e16, "", new Object[0]);
                }
            }
            oVar.field_code = strC;
            gm1.t0.Fa().insert(oVar);
        }
        um1.e eVar2 = this.f231707e;
        m2.j("MicroMsg.CardDynamicQrcodeOfflineMgr", "onSuccess()", null);
        if (this.f231706d != null) {
            while (i < ((ArrayList) this.f231706d).size()) {
                WeakReference weakReference = (WeakReference) ((ArrayList) this.f231706d).get(i);
                if (weakReference != null && (mVar = (m) weakReference.get()) != null) {
                    m2.j("MicroMsg.CardDetailUIContoller", "onGetCodeSuccess! do update code view!", null);
                    Message messageObtain = Message.obtain();
                    com.tencent.mm.plugin.card.ui.r0 r0Var = new com.tencent.mm.plugin.card.ui.r0(null);
                    r0Var.f89764a = com.tencent.mm.plugin.card.ui.q0.onGetCodeSuccess;
                    r0Var.f89766c = eVar2;
                    messageObtain.obj = r0Var;
                    ((com.tencent.mm.plugin.card.ui.b0) mVar).W.sendMessage(messageObtain);
                }
                i++;
            }
        }
        j1.n().f345592b.s(1382, this);
    }
}
