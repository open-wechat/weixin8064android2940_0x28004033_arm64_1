package com.tencent.mm.ui.chatting.component;

import android.content.Intent;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.msgsubscription.presenter.SubscribeMsgSettingData;
import com.tencent.mm.ui.chatting.viewitems.jm;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Vector;

@ym.c(exportInterface = hx4.a0.class)
/* loaded from: classes7.dex */
public class l6 extends a implements hx4.a0 {

    /* renamed from: e */
    public String f187714e;

    /* renamed from: f */
    public Map f187715f;

    /* renamed from: g */
    public Map f187716g;

    /* renamed from: h */
    public List f187717h;

    /* renamed from: m */
    public int f187719m;

    /* renamed from: p */
    public int f187722p;

    /* renamed from: r */
    public hx4.n1 f187724r;

    /* renamed from: s */
    public hx4.p1 f187725s;

    /* renamed from: t */
    public tw4.d5 f187726t;

    /* renamed from: i */
    public List f187718i = null;

    /* renamed from: n */
    public boolean f187720n = false;

    /* renamed from: o */
    public final Map f187721o = new HashMap();

    /* renamed from: q */
    public final Set f187723q = new HashSet();

    /* renamed from: u */
    public final com.tencent.mm.ui.ub f187727u = new m6(this);

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void G() {
        Map map;
        ((HashSet) this.f187723q).clear();
        if (p0()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingServiceNotifyComponent", "onChattingExitAnimEnd", null);
            this.f186947d.f315264l.removeOptionMenu(4);
            this.f186947d.f315264l.removeOptionMenu(5);
            int count = ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) this.f186947d.f315255c.a(hx4.w.class))).getCount();
            for (int i16 = count - this.f187719m; i16 < count; i16++) {
                com.tencent.mm.storage.i8 item = ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) this.f186947d.f315255c.a(hx4.w.class))).getItem(i16);
                if (item != null && (map = this.f187715f) != null && map.containsKey(Long.valueOf(item.getMsgId()))) {
                    q0(1, item);
                }
            }
            Map map2 = this.f187715f;
            if (map2 != null) {
                map2.clear();
            }
            this.f187715f = null;
            Map map3 = this.f187716g;
            if (map3 != null) {
                map3.clear();
            }
            this.f187716g = null;
            List list = this.f187717h;
            if (list != null) {
                list.clear();
            }
            this.f187717h = null;
            synchronized ("MicroMsg.ChattingServiceNotifyComponent") {
                List list2 = this.f187718i;
                if (list2 != null) {
                    list2.clear();
                }
                this.f187718i = null;
            }
            if (!this.f187720n && !o0()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingServiceNotifyComponent", "check record", null);
                un0.e eVarW = nt0.n8.b().w();
                if (eVarW == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingServiceNotifyComponent", "get message notify storage return null", null);
                } else {
                    ((rd5.t0) rd5.t0.f344539d).a(new p6(this, eVarW));
                }
                this.f187720n = true;
            }
            ((Vector) jm.f191593a).clear();
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() {
        tw4.d5 d5Var = this.f187726t;
        if (d5Var != null) {
            d5Var.dismiss();
        }
    }

    @Override // ym.d
    public void K(int i16, int i17, Intent intent) {
        if (o0() && i16 == 100 && intent != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingServiceNotifyComponent", "receive data from subscribe msg", null);
            SubscribeMsgSettingData subscribeMsgSettingData = (SubscribeMsgSettingData) intent.getParcelableExtra("key_biz_data");
            if (subscribeMsgSettingData != null) {
                ww0.m.f417756a.b(this.f187714e, subscribeMsgSettingData, new com.tencent.mm.ui.oh(this.f186947d.g(), this.f187714e));
            }
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void a() {
        this.f187714e = this.f186947d.f315264l.getStringExtra("key_notify_message_real_username");
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f187722p = (int) (jCurrentTimeMillis / 1000);
        pz4.o0.a(jCurrentTimeMillis, this.f186947d.f315264l.getArguments());
        if (o0() || p0()) {
            this.f187719m = 0;
        }
    }

    @Override // ym.d
    public void f0(View view, int i16, int i17, int i18, int i19) {
        if (p0()) {
            this.f187719m = Math.max(this.f187719m, i18 - i16);
        }
    }

    public final boolean i0(com.tencent.mm.storage.i8 i8Var, com.tencent.mm.storage.i8 i8Var2) {
        List list = this.f187718i;
        if (list == null || list.isEmpty()) {
            return false;
        }
        List list2 = this.f187718i;
        long msgId = ((com.tencent.mm.storage.i8) list2.get(list2.size() - 1)).getMsgId();
        long msgId2 = i8Var.getMsgId();
        long msgId3 = i8Var2.getMsgId();
        String strJ = i8Var.j();
        String strJ2 = i8Var2.j();
        if (com.tencent.mm.sdk.platformtools.x8.K0(strJ) || com.tencent.mm.sdk.platformtools.x8.K0(strJ2)) {
            return false;
        }
        vn0.c cVarA = vn0.c.a(strJ);
        vn0.c cVarA2 = vn0.c.a(strJ2);
        String str = cVarA.f384993b;
        if (str == null) {
            str = "";
        }
        if (!str.equals(cVarA2.f384993b)) {
            return false;
        }
        String str2 = cVarA.f384994c;
        return (str2 != null ? str2 : "").equals(cVarA2.f384994c) && msgId2 >= msgId && msgId3 > msgId2;
    }

    public hx4.n1 j0() {
        if (!pz4.l0.f331997a.a()) {
            return null;
        }
        if (this.f187724r == null) {
            this.f187724r = new k6();
        }
        return this.f187724r;
    }

    public long k0(long j16) {
        if (!p0()) {
            return -1L;
        }
        m0();
        Long l16 = (Long) this.f187715f.get(Long.valueOf(j16));
        if (l16 == null) {
            return -1L;
        }
        return l16.longValue();
    }

    public Set l0(long j16) {
        if (!p0()) {
            return null;
        }
        m0();
        return (Set) this.f187716g.get(Long.valueOf(j16));
    }

    public final void m0() {
        int iMin;
        if (this.f187715f == null || this.f187716g == null || this.f187717h == null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            synchronized ("MicroMsg.ChattingServiceNotifyComponent") {
                if (this.f187715f == null || this.f187716g == null || this.f187717h == null) {
                    this.f187715f = new HashMap();
                    this.f187716g = new HashMap();
                    this.f187717h = new ArrayList();
                    com.tencent.mm.storage.p3 p3VarP = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().p(this.f186947d.v());
                    if (p3VarP != null && p3VarP.g1() > 0 && (iMin = Math.min(p3VarP.g1(), 100)) > 0) {
                        this.f187718i = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().e6(this.f186947d.v(), iMin);
                    }
                    List list = this.f187718i;
                    if (list != null && !list.isEmpty()) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingServiceNotifyComponent", "unread msg count: %d", Integer.valueOf(this.f187718i.size()));
                        HashMap map = new HashMap();
                        long msgId = 0;
                        com.tencent.mm.storage.i8 i8Var = null;
                        HashSet hashSet = null;
                        int i16 = 0;
                        boolean z16 = false;
                        while (i16 < Math.min(this.f187718i.size(), 200)) {
                            com.tencent.mm.storage.i8 i8Var2 = (com.tencent.mm.storage.i8) this.f187718i.get(i16);
                            int i17 = i16 + 1;
                            com.tencent.mm.storage.i8 i8Var3 = i17 < this.f187718i.size() ? (com.tencent.mm.storage.i8) this.f187718i.get(i17) : null;
                            if (i8Var3 != null) {
                                if (i0(i8Var3, i8Var2)) {
                                    if (!z16) {
                                        msgId = i8Var2.getMsgId();
                                        hashSet = new HashSet();
                                        z16 = true;
                                    }
                                    map.put(Long.valueOf(msgId), Long.valueOf(i8Var3.getMsgId()));
                                    hashSet.add(Long.valueOf(i8Var3.getMsgId()));
                                    hashSet.add(Long.valueOf(msgId));
                                    if (hashSet.size() >= 10) {
                                        this.f187716g.put(Long.valueOf(i8Var3.getMsgId()), hashSet);
                                        hashSet = null;
                                        i16 = i17;
                                        i8Var = i8Var3;
                                        z16 = false;
                                    } else {
                                        i8Var = i8Var2;
                                    }
                                    if (!this.f187717h.contains(Long.valueOf(i8Var2.getMsgId()))) {
                                        this.f187717h.add(Long.valueOf(i8Var2.getMsgId()));
                                    }
                                    if (!this.f187717h.contains(Long.valueOf(i8Var3.getMsgId()))) {
                                        this.f187717h.add(Long.valueOf(i8Var3.getMsgId()));
                                    }
                                } else {
                                    if (hashSet != null) {
                                        this.f187716g.put(Long.valueOf(i8Var2.getMsgId()), hashSet);
                                    }
                                    hashSet = null;
                                    i8Var = i8Var2;
                                    z16 = false;
                                }
                            } else if (i8Var != null) {
                                if (i0(i8Var2, i8Var) && z16) {
                                    map.put(Long.valueOf(msgId), Long.valueOf(i8Var2.getMsgId()));
                                    if (hashSet == null) {
                                        hashSet = new HashSet();
                                    }
                                    this.f187716g.put(Long.valueOf(i8Var2.getMsgId()), hashSet);
                                    hashSet.add(Long.valueOf(i8Var2.getMsgId()));
                                    hashSet.add(Long.valueOf(msgId));
                                    if (!this.f187717h.contains(Long.valueOf(i8Var2.getMsgId()))) {
                                        this.f187717h.add(Long.valueOf(i8Var2.getMsgId()));
                                    }
                                } else {
                                    z16 = false;
                                }
                            }
                            i16++;
                        }
                        this.f187715f.putAll(map);
                        map.clear();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingServiceNotifyComponent", "initMessageGroupInfo cost: %dms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingServiceNotifyComponent", "end to head msg id size: %d, group by info size: %d, msg in group total size: %d", Integer.valueOf(this.f187715f.size()), Integer.valueOf(this.f187716g.size()), Integer.valueOf(this.f187717h.size()));
                    }
                }
            }
        }
    }

    public boolean n0(long j16) {
        if (!p0()) {
            return false;
        }
        m0();
        return this.f187717h.contains(Long.valueOf(j16));
    }

    public boolean o0() {
        return (com.tencent.mm.sdk.platformtools.x8.K0(this.f186947d.v()) || !com.tencent.mm.storage.d3.a4(this.f186947d.v()) || com.tencent.mm.sdk.platformtools.x8.K0(this.f187714e)) ? false : true;
    }

    public boolean p0() {
        String strV = this.f186947d.v();
        if (com.tencent.mm.sdk.platformtools.x8.K0(strV)) {
            return false;
        }
        return com.tencent.mm.storage.d3.a4(strV);
    }

    public void q0(int i16, com.tencent.mm.storage.i8 i8Var) {
        if (p0()) {
            long jK0 = k0(i8Var.getMsgId());
            int size = this.f187716g.get(Long.valueOf(jK0)) == null ? 0 : ((Set) this.f187716g.get(Long.valueOf(jK0))).size();
            if (jK0 < 0) {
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

    public final void r0(int i16, int i17, int i18, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        if (this.f186947d.f315264l.findMenuInfo(i16) == null) {
            this.f186947d.f315264l.addIconOptionMenu(i16, i17, i18, onMenuItemClickListener);
        } else {
            this.f186947d.f315264l.updateOptionMenu(i16, i17, i18, onMenuItemClickListener);
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
        if (p0()) {
            rd5.u0 u0Var = rd5.t0.f344539d;
            n6 n6Var = new n6(this);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(n6Var, 128L, false);
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
        if (p0()) {
            hx4.p1 p1Var = null;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingServiceNotifyComponent", "onChattingEnterAnimStart", null);
            if (pz4.l0.f331997a.a()) {
                if (this.f187725s == null) {
                    this.f187725s = new eh();
                }
                p1Var = this.f187725s;
            }
            if (p1Var != null) {
                nx4.c cVar = this.f186947d;
                eh ehVar = (eh) p1Var;
                ehVar.f187327a = cVar.f315264l.getStringExtra("key_notify_message_real_username");
                ehVar.f187328b = cVar.f315264l.getStringExtra("key_notify_message_title");
            }
            m0();
        }
    }
}
