package com.tencent.mm.ui.chatting.component;

import android.util.Pair;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ExtTranslateVoiceEvent;
import com.tencent.mm.autogen.events.ExtVoiceTransformTextResultEvent;
import com.tencent.mm.autogen.events.RecallVoiceTransTextActEvent;
import com.tencent.mm.repairer.config.chatting.RepairerConfigVoiceTransformScrollOpt;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.chatting.viewitems.kq;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

@ym.c(exportInterface = hx4.y1.class)
/* loaded from: classes7.dex */
public class bj extends a implements hx4.y1 {

    /* renamed from: q */
    public static long f187135q = -1;

    /* renamed from: r */
    public static final HashMap f187136r = new HashMap();

    /* renamed from: s */
    public static final HashMap f187137s = new HashMap();

    /* renamed from: t */
    public static final LinkedHashMap f187138t = new LinkedHashMap();

    /* renamed from: u */
    public static final HashMap f187139u = new HashMap();

    /* renamed from: v */
    public static final ArrayList f187140v = new ArrayList();

    /* renamed from: w */
    public static final HashMap f187141w = new HashMap();

    /* renamed from: e */
    public final IListener f187142e;

    /* renamed from: f */
    public boolean f187143f;

    /* renamed from: g */
    public boolean f187144g;

    /* renamed from: h */
    public boolean f187145h;

    /* renamed from: i */
    public final List f187146i;

    /* renamed from: m */
    public boolean f187147m;

    /* renamed from: n */
    public long f187148n;

    /* renamed from: o */
    public View f187149o;

    /* renamed from: p */
    public int f187150p;

    public bj() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f187142e = new IListener<RecallVoiceTransTextActEvent>(b0Var) { // from class: com.tencent.mm.ui.chatting.component.TransformComponent$1
            {
                this.__eventId = 2127530956;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                RecallVoiceTransTextActEvent recallVoiceTransTextActEvent = (RecallVoiceTransTextActEvent) iEvent;
                aj ajVar = (aj) bj.f187141w.get(Long.valueOf(recallVoiceTransTextActEvent.f51997g.f214118a));
                if (ajVar == null) {
                    return false;
                }
                Long lValueOf = Long.valueOf(recallVoiceTransTextActEvent.f51997g.f214118a);
                int i16 = ajVar.f186994b;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TransformComponent", "RecallVoiceTransTextActEvent %s %s", lValueOf, Integer.valueOf(i16));
                this.f186936d.q0(ajVar.f186993a, i16);
                return false;
            }
        };
        this.f187143f = false;
        this.f187144g = false;
        this.f187145h = false;
        this.f187146i = new ArrayList();
        this.f187147m = false;
        this.f187149o = null;
        this.f187150p = -1;
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void G() {
        LinkedHashMap linkedHashMap;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TransformComponent", "clear VoiceTransTextAct", null);
        synchronized (this) {
            linkedHashMap = f187138t;
            linkedHashMap.clear();
        }
        f187137s.clear();
        linkedHashMap.clear();
        f187139u.clear();
        if (this.f187147m) {
            ExtTranslateVoiceEvent extTranslateVoiceEvent = new ExtTranslateVoiceEvent();
            extTranslateVoiceEvent.f51561g.f214561c = 3;
            extTranslateVoiceEvent.e();
            this.f187147m = false;
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() {
        this.f187142e.dead();
    }

    @Override // ym.d
    public void f0(View view, int i16, int i17, int i18, int i19) {
        View view2;
        int top;
        if (i16 < this.f187150p) {
            this.f187144g = false;
        }
        this.f187150p = i16;
        RecyclerView recyclerView = (RecyclerView) view;
        if (qy1.d.g().c(new RepairerConfigVoiceTransformScrollOpt()) != 0 && (view2 = this.f187149o) != null && (top = view2.getTop()) > 0 && top - i19 <= 0) {
            recyclerView.e1();
            recyclerView.scrollBy(0, top);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TransformComponent", "onScroll top:%s dy:%s", Integer.valueOf(top), Integer.valueOf(i19));
        }
    }

    @Override // ym.d
    public void g0(View view, int i16) {
        if (i16 == 1) {
            this.f187149o = null;
        }
    }

    public final void i0(int i16) {
        if (this.f187143f) {
            List list = this.f187146i;
            if (((ArrayList) list).size() > 0) {
                String string = ((Long) ((ArrayList) list).get(0)).toString();
                for (int i17 = 1; i17 < ((ArrayList) list).size(); i17++) {
                    string = string + ":" + ((ArrayList) list).get(i17);
                }
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16128, Integer.valueOf(i16), Integer.valueOf(((ArrayList) list).size()), Integer.valueOf(!this.f187144g ? 1 : 0), 0, string);
                this.f187143f = false;
                ((ArrayList) list).clear();
            }
        }
    }

    public synchronized void j0(long j16, String str, kq kqVar) {
        f187136r.put(Long.valueOf(j16), str);
        f187137s.put(Long.valueOf(j16), kqVar);
        if (kqVar == kq.Transformed) {
            f187139u.put(Long.valueOf(j16), Boolean.TRUE);
        }
    }

    public boolean k0(long j16) {
        return qy1.d.g().c(new RepairerConfigVoiceTransformScrollOpt()) == 0 || j16 == f187135q;
    }

    public void l0(com.tencent.mm.storage.i8 i8Var, boolean z16, int i16, int i17) {
        RelativeLayout relativeLayout;
        if (i8Var == null) {
            return;
        }
        com.tencent.mm.storage.i8 i8VarS1 = sn0.g0.S1(i8Var.V0(), i8Var.getMsgId());
        if (i8VarS1 != null && i8VarS1.V2()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TransformComponent", "go VoiceTransTextAct  msg is revoke", null);
            return;
        }
        if (i8Var.d2()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TransformComponent", "go VoiceTransTextAct unsetflag MsgId:%s,isVoiceTransforming:%s", Long.valueOf(i8Var.getMsgId()), Boolean.valueOf(this.f187147m));
            i8Var.t1(i8Var.F & (-65));
            long msgId = i8Var.getMsgId();
            synchronized (this) {
                f187139u.put(Long.valueOf(msgId), Boolean.FALSE);
            }
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().vb(i8Var.getMsgId(), i8Var, true);
            n0();
            return;
        }
        if (m0(i8Var.getMsgId()) && z16) {
            if (p0(i8Var.getMsgId()) == kq.PreTransform) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TransformComponent", "go VoiceTransTextAct unsetflag removeCache", null);
                r0(i8Var.getMsgId());
                s0(i8Var.getMsgId());
                u0(5, i8Var);
            } else if (this.f187147m) {
                ExtTranslateVoiceEvent extTranslateVoiceEvent = new ExtTranslateVoiceEvent();
                extTranslateVoiceEvent.f51561g.f214561c = 3;
                extTranslateVoiceEvent.e();
                r0(i8Var.getMsgId());
                s0(i8Var.getMsgId());
                i8Var.t1(i8Var.F & (-65));
                ((com.tencent.mm.storage.k8) nt0.n8.b().v()).vb(i8Var.getMsgId(), i8Var, true);
                this.f187147m = false;
                q0(i8Var, -1);
            }
            n0();
            if (z16) {
                i0(i17);
                return;
            }
            return;
        }
        String strDa = ((ht.o0) ((jt.c1) bv4.n0.c(jt.c1.class))).da(i8Var);
        com.tencent.mm.storage.ea eaVarX0 = dw0.r0.da().x0(strDa);
        if (eaVarX0 != null && !com.tencent.mm.sdk.platformtools.x8.K0(eaVarX0.field_content)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TransformComponent", "VoiceTransformText has TransContent MsgId:%s, clientMsgId: %s", Long.valueOf(i8Var.getMsgId()), i8Var.I0());
            i8Var.t1(i8Var.F | 64);
            j0(i8Var.getMsgId(), eaVarX0.field_content, kq.Transformed);
            ((com.tencent.mm.storage.k8) nt0.n8.b().v()).vb(i8Var.getMsgId(), i8Var, true);
            this.f187143f = false;
            v0(i16);
            return;
        }
        int iO = nt0.n8.e().o();
        int i18 = 6;
        if (iO != 4 && iO != 6) {
            nx4.c cVar = this.f186947d;
            tw4.e1.i(cVar != null ? cVar.g() : com.tencent.mm.sdk.platformtools.a3.f181960a, R.string.b6b, R.string.yv);
            u0(2, i8Var);
            this.f187143f = false;
            return;
        }
        if (this.f187147m) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TransformComponent", "go VoiceTransformText insert transformQueue", null);
            long msgId2 = i8Var.getMsgId();
            synchronized (this) {
                f187138t.put(Long.valueOf(msgId2), new Pair(i8Var, Integer.valueOf(i16)));
            }
            j0(i8Var.getMsgId(), "", kq.PreTransform);
            n0();
        } else {
            ExtTranslateVoiceEvent extTranslateVoiceEvent2 = new ExtTranslateVoiceEvent();
            extTranslateVoiceEvent2.f51561g.f214561c = 1;
            extTranslateVoiceEvent2.e();
            hx4.e2 e2Var = (hx4.e2) this.f186947d.f315255c.a(hx4.e2.class);
            long msgId3 = i8Var.getMsgId();
            vk vkVar = (vk) e2Var;
            vkVar.f188264q.set(true);
            if (vkVar.f188268u == msgId3) {
                View viewJ0 = ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) vkVar.f186947d.f315255c.a(hx4.w.class))).J0(vkVar.f188268u);
                if (viewJ0 != null && (relativeLayout = (RelativeLayout) viewJ0.findViewById(R.id.blv)) != null) {
                    vkVar.f188268u = -1L;
                    relativeLayout.setVisibility(8);
                }
            }
            ExtTranslateVoiceEvent extTranslateVoiceEvent3 = new ExtTranslateVoiceEvent();
            extTranslateVoiceEvent3.f51561g.f214560b = String.valueOf(i8Var.getMsgId());
            extTranslateVoiceEvent3.f51561g.f214565g = i8Var.V0();
            dl.x8 x8Var = extTranslateVoiceEvent3.f51561g;
            x8Var.f214559a = strDa;
            x8Var.f214562d = 1;
            x8Var.f214561c = 0;
            if (nt0.b2.E(this.f186947d.v())) {
                boolean z17 = ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) this.f186947d.f315255c.a(hx4.g.class))).f187076s;
                if (((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) this.f186947d.f315255c.a(hx4.g.class))).f187075r) {
                    i18 = z17 ? 5 : 4;
                } else if (bu0.z.g(this.f186947d.v())) {
                    i18 = 3;
                } else {
                    yt.u2 u2Var = (yt.u2) bv4.n0.c(yt.u2.class);
                    String strV = this.f186947d.v();
                    ((xt.o) u2Var).getClass();
                    if (bu0.z.i(strV)) {
                        i18 = 0;
                    } else if (!bu0.z.l(this.f186947d.v())) {
                        i18 = 7;
                    }
                }
            } else {
                i18 = this.f186947d.A() ? 2 : 1;
            }
            x8Var.f214564f = i18;
            extTranslateVoiceEvent3.f51561g.f214563e = new xi(this, extTranslateVoiceEvent3, i16, i8Var);
            if (34 == i8Var.getType()) {
                f187140v.add(Long.valueOf(i8Var.getMsgId()));
            }
            j0(Long.valueOf(extTranslateVoiceEvent3.f51561g.f214560b).longValue(), "", kq.Transforming);
            long msgId4 = i8Var.getMsgId();
            synchronized (this) {
                f187138t.put(Long.valueOf(msgId4), new Pair(i8Var, Integer.valueOf(i16)));
            }
            this.f187147m = true;
            this.f187148n = i8Var.getMsgId();
            n0();
            v0(i16);
            if (extTranslateVoiceEvent3.e()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TransformComponent", "go VoiceTransTextAct publish ExtTranslateVoiceEvent", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TransformComponent", "go VoiceTransTextAct publish ExtTranslateVoiceEvent fail", null);
                nx4.c cVar2 = this.f186947d;
                String string = (cVar2 != null ? cVar2.g() : com.tencent.mm.sdk.platformtools.a3.f181960a).getString(R.string.b6a);
                nx4.c cVar3 = this.f186947d;
                if (cVar3 != null && cVar3.g() != null) {
                    nx4.c cVar4 = this.f186947d;
                    tw4.u7.g(cVar4 != null ? cVar4.g() : com.tencent.mm.sdk.platformtools.a3.f181960a, string);
                }
                s0(Long.valueOf(extTranslateVoiceEvent3.f51561g.f214560b).longValue());
                r0(Long.valueOf(extTranslateVoiceEvent3.f51561g.f214560b).longValue());
                this.f187147m = false;
                q0(i8Var, i16);
            }
        }
        if (z16) {
            this.f187144g = true;
        }
    }

    public synchronized boolean m0(long j16) {
        LinkedHashMap linkedHashMap;
        linkedHashMap = f187138t;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TransformComponent", "isInMsgTransformQueue[%s]:%s", Long.valueOf(j16), Boolean.valueOf(linkedHashMap.containsKey(Long.valueOf(j16))));
        return linkedHashMap.containsKey(Long.valueOf(j16));
    }

    public final void n0() {
        nx4.c cVar = this.f186947d;
        if (cVar != null) {
            cVar.G();
        }
    }

    public String o0(long j16, String str) {
        String str2;
        com.tencent.mm.storage.ea eaVarX0;
        synchronized (this) {
            str2 = (String) f187136r.get(Long.valueOf(j16));
        }
        return (!com.tencent.mm.sdk.platformtools.x8.K0(str2) || (eaVarX0 = dw0.r0.da().x0(str)) == null || com.tencent.mm.sdk.platformtools.x8.K0(eaVarX0.field_content)) ? str2 : eaVarX0.field_content;
    }

    public synchronized kq p0(long j16) {
        kq kqVar;
        kqVar = (kq) f187137s.get(Long.valueOf(j16));
        if (kqVar == null) {
            kqVar = kq.NoTransform;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TransformComponent", "queryMsgTransformStatus[%s]:%s", Long.valueOf(j16), kqVar.name());
        return kqVar;
    }

    public final synchronized void q0(com.tencent.mm.storage.i8 i8Var, int i16) {
        nx4.c cVar = this.f186947d;
        com.tencent.mm.sdk.platformtools.q3 q3VarP = cVar != null ? cVar.p() : null;
        if (q3VarP != null) {
            q3VarP.post(new zi(this, i16, i8Var));
        }
    }

    public final synchronized void r0(long j16) {
        f187138t.remove(Long.valueOf(j16));
    }

    public final synchronized void s0(long j16) {
        f187136r.remove(Long.valueOf(j16));
        f187137s.remove(Long.valueOf(j16));
    }

    public final void u0(int i16, com.tencent.mm.storage.i8 i8Var) {
        if (i8Var == null) {
            return;
        }
        ExtVoiceTransformTextResultEvent extVoiceTransformTextResultEvent = new ExtVoiceTransformTextResultEvent();
        dl.e9 e9Var = extVoiceTransformTextResultEvent.f51568g;
        e9Var.getClass();
        e9Var.f212688a = ((ht.o0) ((jt.c1) bv4.n0.c(jt.c1.class))).da(i8Var);
        e9Var.f212689b = i16;
        extVoiceTransformTextResultEvent.e();
    }

    public final void v0(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TransformComponent", "scrollTo isAutoScroll:%s, pos:%s", Boolean.valueOf(this.f187144g), Integer.valueOf(i16));
        if (i16 != -1) {
            new com.tencent.mm.sdk.platformtools.q3().postDelayed(new yi(this, i16), 200L);
        }
    }

    public void w0(int i16) {
        com.tencent.mm.storage.i8 i8Var;
        if (i16 == 2) {
            this.f187145h = true;
            return;
        }
        if (this.f187147m) {
            long j16 = this.f187148n;
            synchronized (this) {
                Pair pair = (Pair) f187138t.get(Long.valueOf(j16));
                i8Var = pair == null ? null : (com.tencent.mm.storage.i8) pair.first;
            }
            l0(i8Var, true, -1, i16);
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TransformComponent", "[onChattingPause]", null);
        w0(3);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
        this.f187142e.alive();
    }
}
