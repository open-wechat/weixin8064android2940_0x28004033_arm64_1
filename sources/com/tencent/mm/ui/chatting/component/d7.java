package com.tencent.mm.ui.chatting.component;

import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.msgsubscription.presenter.SubscribeMsgSettingData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

@ym.c(exportInterface = hx4.d0.class)
/* loaded from: classes7.dex */
public class d7 extends a implements hx4.d0 {

    /* renamed from: e */
    public String f187245e;

    /* renamed from: m */
    public int f187250m;

    /* renamed from: o */
    public final Set f187252o;

    /* renamed from: f */
    public final Map f187246f = new HashMap();

    /* renamed from: g */
    public final Map f187247g = new HashMap();

    /* renamed from: h */
    public final Map f187248h = new HashMap();

    /* renamed from: i */
    public final Map f187249i = new HashMap();

    /* renamed from: n */
    public boolean f187251n = false;

    public d7() {
        new HashMap();
        this.f187252o = new HashSet();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void G() {
        Map map;
        if (o0()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingServiceNotifyComponent", "onChattingExitAnimEnd", null);
            this.f186947d.f315264l.removeOptionMenu(4);
            this.f186947d.f315264l.removeOptionMenu(5);
            int count = ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) this.f186947d.f315255c.a(hx4.w.class))).getCount();
            for (int i16 = count - this.f187250m; i16 < count; i16++) {
                com.tencent.mm.storage.i8 item = ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) this.f186947d.f315255c.a(hx4.w.class))).getItem(i16);
                if (item != null && (map = this.f187246f) != null) {
                    if (((HashMap) map).containsKey(Long.valueOf(item.getMsgId()))) {
                        p0(1, item);
                    }
                }
            }
            Map map2 = this.f187246f;
            if (map2 != null) {
                ((HashMap) map2).clear();
            }
            Map map3 = this.f187248h;
            if (map3 != null) {
                ((HashMap) map3).clear();
            }
            Map map4 = this.f187249i;
            if (map4 != null) {
                ((HashMap) map4).clear();
            }
            Set set = this.f187252o;
            if (set != null) {
                ((HashSet) set).clear();
            }
            Map map5 = this.f187247g;
            if (map5 != null) {
                ((HashMap) map5).clear();
            }
            if (this.f187251n || n0()) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingServiceNotifyComponent", "check record", null);
            un0.e eVarW = nt0.n8.b().w();
            if (eVarW == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingServiceNotifyComponent", "get message notify storage return null", null);
            } else {
                ((rd5.t0) rd5.t0.f344539d).a(new c7(this, eVarW));
            }
            this.f187251n = true;
        }
    }

    @Override // ym.d
    public void K(int i16, int i17, Intent intent) {
        if (n0() && i16 == 100 && intent != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingServiceNotifyComponent", "receive data from subscribe msg", null);
            SubscribeMsgSettingData subscribeMsgSettingData = (SubscribeMsgSettingData) intent.getParcelableExtra("key_biz_data");
            if (subscribeMsgSettingData != null) {
                ww0.m.f417756a.b(this.f187245e, subscribeMsgSettingData, new com.tencent.mm.ui.oh(this.f186947d.g(), this.f187245e));
            }
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void a() {
        this.f187245e = this.f186947d.f315264l.getStringExtra("key_notify_message_real_username");
        if (n0() || o0()) {
            this.f187250m = 0;
        }
    }

    @Override // ym.d
    public void f0(View view, int i16, int i17, int i18, int i19) {
        if (o0()) {
            this.f187250m = Math.max(this.f187250m, i18 - i16);
        }
    }

    public final boolean i0(com.tencent.mm.storage.i8 i8Var, com.tencent.mm.storage.i8 i8Var2) {
        long msgId = i8Var.getMsgId();
        long msgId2 = i8Var2.getMsgId();
        String strJ = i8Var.j();
        String strJ2 = i8Var2.j();
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strJ) && !com.tencent.mm.sdk.platformtools.x8.K0(strJ2)) {
            vn0.c cVarA = vn0.c.a(strJ);
            vn0.c cVarA2 = vn0.c.a(strJ2);
            if (com.tencent.mm.sdk.platformtools.x8.K0(cVarA.f385001j) || com.tencent.mm.sdk.platformtools.x8.K0(cVarA2.f385001j) || !cVarA.f385001j.equals(cVarA2.f385001j)) {
                return false;
            }
            String str = cVarA.f384993b;
            if (str == null) {
                str = "";
            }
            if (str.equals(cVarA2.f384993b)) {
                return (msgId2 > msgId ? 1 : (msgId2 == msgId ? 0 : -1)) > 0;
            }
            return false;
        }
        return false;
    }

    public long j0(long j16) {
        Long l16;
        if (!o0()) {
            return -1L;
        }
        Long l17 = (Long) ((HashMap) this.f187246f).get(Long.valueOf(j16));
        if (l17 == null || (l16 = (Long) ((HashMap) this.f187247g).get(l17)) == null || l16.longValue() != j16) {
            return -1L;
        }
        return l17.longValue();
    }

    public List k0(long j16) {
        ArrayList arrayList = new ArrayList();
        if (!o0()) {
            return arrayList;
        }
        Set setL0 = null;
        if (o0()) {
            long jJ0 = j0(j16);
            if (jJ0 > 0) {
                setL0 = l0(jJ0);
            }
        }
        if (setL0 == null) {
            return arrayList;
        }
        Iterator it = setL0.iterator();
        while (it.hasNext()) {
            com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) ((HashMap) this.f187249i).get((Long) it.next());
            if (i8Var != null) {
                arrayList.add(i8Var);
            }
        }
        return arrayList;
    }

    public Set l0(long j16) {
        if (!o0()) {
            return null;
        }
        return (Set) ((HashMap) this.f187248h).get(Long.valueOf(j16));
    }

    public boolean m0(long j16) {
        if (o0()) {
            return ((HashMap) this.f187249i).get(Long.valueOf(j16)) != null;
        }
        return false;
    }

    public boolean n0() {
        return (com.tencent.mm.sdk.platformtools.x8.K0(this.f186947d.v()) || !com.tencent.mm.storage.d3.F4(this.f186947d.v()) || com.tencent.mm.sdk.platformtools.x8.K0(this.f187245e)) ? false : true;
    }

    public boolean o0() {
        String strJ = qy1.d.g().j("clicfg_wcpay_message_folder_android", "", false, false);
        if (!((com.tencent.mm.sdk.platformtools.x8.K0(strJ) || com.tencent.mm.sdk.platformtools.x8.O(strJ, 0) == 0) ? false : true)) {
            return false;
        }
        String strV = this.f186947d.v();
        if (com.tencent.mm.sdk.platformtools.x8.K0(strV)) {
            return false;
        }
        return com.tencent.mm.storage.d3.F4(strV);
    }

    public void p0(int i16, com.tencent.mm.storage.i8 i8Var) {
        if (o0()) {
            long jJ0 = j0(i8Var.getMsgId());
            Map map = this.f187248h;
            int size = ((HashMap) map).get(Long.valueOf(jJ0)) == null ? 0 : ((Set) ((HashMap) map).get(Long.valueOf(jJ0))).size();
            if (jJ0 < 0) {
                return;
            }
            vn0.c cVarA = vn0.c.a(i8Var.j());
            int i17 = cVarA.f384998g;
            int i18 = i17 != 2 ? i17 != 3 ? 0 : 3 : 2;
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr = new Object[6];
            objArr[0] = Integer.valueOf(i16);
            objArr[1] = cVarA.f384993b;
            objArr[2] = cVarA.f384995d;
            objArr[3] = Integer.valueOf(i18);
            objArr[4] = Integer.valueOf(size);
            objArr[5] = Integer.valueOf((cVarA.f384992a != 1 || TextUtils.isEmpty(cVarA.f384996e)) ? 1 : 2);
            g0Var.c(22906, objArr);
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
        if (o0()) {
            rd5.u0 u0Var = rd5.t0.f344539d;
            b7 b7Var = new b7(this);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(b7Var, 128L, false);
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
        if (o0()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingServiceNotifyComponent", "onChattingEnterAnimStart", null);
        }
    }
}
