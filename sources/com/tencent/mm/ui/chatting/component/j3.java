package com.tencent.mm.ui.chatting.component;

import android.graphics.Rect;
import android.os.Looper;
import android.view.View;
import com.tencent.mm.ui.chatting.BaseChattingUIFragment;
import com.tencent.mm.ui.chatting.ChattingUIFragment;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

@ym.c(exportInterface = hx4.s.class)
/* loaded from: classes9.dex */
public final class j3 extends a implements hx4.s, s53.z {

    /* renamed from: e, reason: collision with root package name */
    public boolean f187561e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f187562f;

    /* renamed from: g, reason: collision with root package name */
    public Long f187563g;

    /* renamed from: h, reason: collision with root package name */
    public y00.i0 f187564h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f187565i;

    /* renamed from: m, reason: collision with root package name */
    public JSONObject f187566m;

    /* renamed from: n, reason: collision with root package name */
    public String f187567n = "";

    /* renamed from: o, reason: collision with root package name */
    public final Rect f187568o = new Rect();

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() {
        ((com.tencent.mm.storage.k8) nt0.n8.b().v()).s0(this, Looper.getMainLooper());
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
        if (rg0.j1.a()) {
            ((com.tencent.mm.storage.k8) nt0.n8.b().v()).cb(this);
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void G() {
        if (l0()) {
            k0(true);
            y00.i0 i0Var = this.f187564h;
            if (i0Var != null) {
                ((fg2.i0) i0Var).o();
            }
            this.f187565i = false;
            v52.b2 b2Var = (v52.b2) ((ph0.e) bv4.n0.c(ph0.e.class));
            b2Var.f378411d = false;
            b2Var.f378415h.clear();
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() {
        if (rg0.j1.a()) {
            ((com.tencent.mm.storage.k8) nt0.n8.b().v()).cb(this);
        }
    }

    @Override // s53.z
    public void T0(s53.e0 msgstg, s53.d0 notifyInfo) {
        kotlin.jvm.internal.o.g(msgstg, "msgstg");
        kotlin.jvm.internal.o.g(notifyInfo, "notifyInfo");
        com.tencent.mm.sdk.platformtools.m2.j("ChattingFinderLiveNotifyComponent", "[onNotifyChange]", null);
        if (kotlin.jvm.internal.o.b(notifyInfo.f351945b, "delete")) {
            ArrayList msgList = notifyInfo.f351946c;
            kotlin.jvm.internal.o.f(msgList, "msgList");
            if (!msgList.isEmpty()) {
                Iterator it = msgList.iterator();
                while (it.hasNext()) {
                    com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) it.next();
                    s00.y0 y0Var = (s00.y0) bv4.n0.c(s00.y0.class);
                    long msgId = i8Var.getMsgId();
                    ((com.tencent.mm.feature.finder.live.f5) y0Var).getClass();
                    ((com.tencent.mm.feature.finder.live.v4) bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class)).dd().x0(msgId);
                }
            }
        }
    }

    @Override // ym.d
    public void g0(View view, int i16) {
        kotlin.jvm.internal.o.g(view, "view");
        if (l0() && i16 == 0) {
            ((rd5.t0) rd5.t0.f344539d).g(new i3(this));
            i0("scrollIdle");
            j0("scrollIdle");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x0242 A[EDGE_INSN: B:149:0x0242->B:96:0x0242 BREAK  A[LOOP:0: B:21:0x006d->B:94:0x0237], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0237 A[LOOP:0: B:21:0x006d->B:94:0x0237, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i0(java.lang.String r26) {
        /*
            Method dump skipped, instructions count: 1118
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.j3.i0(java.lang.String):void");
    }

    public final void j0(String str) {
        if (l0()) {
            int iM = this.f186947d.m();
            int iJ = this.f186947d.j() - iM;
            int iN = this.f186947d.n() - iM;
            if (iJ < 0 || iJ > iN) {
                com.tencent.mm.sdk.platformtools.m2.e("ChattingFinderLiveNotifyComponent", "checkGetMoreLive: error, source=" + str + ", index start:%d,end:%d", Integer.valueOf(iJ), Integer.valueOf(iN));
                return;
            }
            BaseChattingUIFragment baseChattingUIFragment = this.f186947d.f315264l;
            ChattingUIFragment chattingUIFragment = baseChattingUIFragment instanceof ChattingUIFragment ? (ChattingUIFragment) baseChattingUIFragment : null;
            if (chattingUIFragment == null) {
                return;
            }
            hx4.w wVar = chattingUIFragment.f186639s;
            ArrayList<com.tencent.mm.storage.i8> arrayList = new ArrayList();
            if (iJ <= iN) {
                while (true) {
                    com.tencent.mm.storage.i8 item = ((com.tencent.mm.ui.chatting.adapter.k) wVar).getItem(iN);
                    if (item != null && item.getType() == 1075839025) {
                        arrayList.add(item);
                    }
                    if (iN == iJ) {
                        break;
                    } else {
                        iN--;
                    }
                }
            }
            v52.b2 b2Var = (v52.b2) ((ph0.e) bv4.n0.c(ph0.e.class));
            b2Var.getClass();
            if (arrayList.isEmpty()) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveNotifyGetMoreLiveService", "notifyVisibleMsgInfo: ", null);
                return;
            }
            ArrayList arrayList2 = b2Var.f378414g;
            arrayList2.clear();
            for (com.tencent.mm.storage.i8 i8Var : arrayList) {
                String str2 = (String) com.tencent.mm.sdk.platformtools.da.c(i8Var.j(), "msg", null).get(".msg.appmsg.extinfo.notifymsg.tipsinfo.object_id");
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                if (str2 == null) {
                    str2 = "";
                }
                long jY = ah0.v.Y(str2);
                if (jY != 0) {
                    arrayList2.add(Long.valueOf(jY));
                    b2Var.f378415h.put(Long.valueOf(jY), i8Var);
                }
            }
            b2Var.da("notifyVisibleMsgInfo");
        }
    }

    public final void k0(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("ChattingFinderLiveNotifyComponent", "clearAllPlayer: isClearAll=" + z16, null);
        y00.i0 i0Var = this.f187564h;
        if (i0Var != null) {
            d3 d3Var = new d3(this);
            fg2.i0 i0Var2 = (fg2.i0) i0Var;
            i0Var2.m();
            i0Var2.K(d3Var);
        }
        if (z16) {
            this.f187563g = null;
        }
    }

    public final boolean l0() {
        return kotlin.jvm.internal.o.b("notifymessage", this.f186947d.s().h1());
    }

    public void m0(hy4.m action) {
        kotlin.jvm.internal.o.g(action, "action");
        if (l0() && this.f187562f) {
            com.tencent.mm.sdk.platformtools.m2.j("ChattingFinderLiveNotifyComponent", "onDataSetChangeFinish: action=" + action, null);
            com.tencent.mm.pluginsdk.ui.tools.m3 m3VarO = this.f186947d.o();
            if (m3VarO != null) {
                ah0.v.b(m3VarO.d(), new h3(this));
                this.f187562f = false;
            }
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
        this.f187561e = true;
        if (l0()) {
            ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).getClass();
            v52.g2.f378481h = new f3(this);
            ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).getClass();
            v52.g2.f378479f = true;
            ((rd5.t0) rd5.t0.f344539d).g(new i3(this));
            j0("onResume");
            ah0.v.T(0L, new g3(this));
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
        this.f187561e = false;
        if (l0()) {
            ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).getClass();
            v52.g2 g2Var = v52.g2.f378474a;
            v52.g2.f378481h = null;
            ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).getClass();
            v52.g2.f378479f = false;
            v52.g2.f378482i.removeMessages(v52.g2.f378477d);
            k0(true);
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
        if (l0()) {
            v52.b2 b2Var = (v52.b2) ((ph0.e) bv4.n0.c(ph0.e.class));
            b2Var.f378411d = true;
            b2Var.f378412e = b2Var.f378413f;
        }
    }
}
