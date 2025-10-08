package com.tencent.mm.plugin.record.ui;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.autogen.events.RevokeHistoryInjoinRoomMsgEvent;
import com.tencent.mm.pluginsdk.model.app.l5;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.ui.widget.dialog.r3;
import dl.d4;
import hu0.c3;
import java.lang.ref.WeakReference;
import java.nio.charset.Charset;
import java.util.HashSet;
import java.util.Iterator;
import nt0.n8;
import oh3.g3;
import wq4.bl0;
import wq4.s95;
import wq4.zk0;

/* loaded from: classes7.dex */
public class RecordMsgDetailUI extends RecordMsgBaseUI {
    public static final /* synthetic */ int N = 0;
    public k2 H;
    public boolean I;

    /* renamed from: x */
    public i8 f146059x;

    /* renamed from: w */
    public s95 f146058w = null;

    /* renamed from: y */
    public long f146060y = -1;

    /* renamed from: z */
    public String f146061z = "";
    public String A = null;
    public boolean B = true;
    public boolean C = false;
    public String D = "";
    public String E = "";
    public String F = "";
    public r3 G = null;

    /* renamed from: J */
    public final v f146057J = new v(new WeakReference(this), new LifecycleScope("ForwardRecordMsgDataLogic", this, 1));
    public final IListener K = new AnonymousClass1(com.tencent.mm.app.b0.f50648d);
    public final hu0.d1 L = new hu0.d1() { // from class: com.tencent.mm.plugin.record.ui.RecordMsgDetailUI$$a
        @Override // hu0.d1
        public final void a(int i16, hu0.e1 e1Var) {
            int i17 = RecordMsgDetailUI.N;
            RecordMsgDetailUI recordMsgDetailUI = this.f146062d;
            recordMsgDetailUI.getClass();
            if (e1Var.f264912o == recordMsgDetailUI.f146060y && i16 == 1) {
                g0 g0Var = recordMsgDetailUI.f146048o;
                g0Var.f146172g.post(g0Var.f146185w);
            }
        }
    };
    public final is.j M = new RecordMsgDetailUI$$b(this);

    /* renamed from: com.tencent.mm.plugin.record.ui.RecordMsgDetailUI$1 */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 extends IListener<RevokeHistoryInjoinRoomMsgEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 477570721;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            RevokeHistoryInjoinRoomMsgEvent revokeHistoryInjoinRoomMsgEvent = (RevokeHistoryInjoinRoomMsgEvent) iEvent;
            if (!(revokeHistoryInjoinRoomMsgEvent instanceof RevokeHistoryInjoinRoomMsgEvent) || !x8.B0(revokeHistoryInjoinRoomMsgEvent.f52059g.f212512a, RecordMsgDetailUI.this.f146060y)) {
                return true;
            }
            m2.j("MicroMsg.RecordMsgDetailUI", "msg(%s) history revoked", Long.valueOf(RecordMsgDetailUI.this.f146060y));
            ((rd5.t0) rd5.t0.f344539d).B(new l0(this));
            return true;
        }
    }

    public static void X6(RecordMsgDetailUI recordMsgDetailUI) {
        recordMsgDetailUI.getClass();
        ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
        ds2.r rVar = new ds2.r();
        rVar.f215817b = 1001;
        vy4.a aVar = new vy4.a();
        long j16 = recordMsgDetailUI.f146060y;
        int i16 = aVar.f25376d;
        aVar.set(i16 + 0, Long.valueOf(j16));
        aVar.set(i16 + 1, recordMsgDetailUI.f146059x.V0());
        qn4.c cVar = new qn4.c();
        cVar.fromXml(recordMsgDetailUI.f146059x.X1());
        aVar.p(cVar);
        ((b45.d0) ((ds2.b0) bv4.n0.c(ds2.b0.class))).da(recordMsgDetailUI, aVar, rVar);
        ((tv.y) ((uv.f0) bv4.n0.c(uv.f0.class))).db(5);
    }

    @Override // com.tencent.mm.plugin.record.ui.RecordMsgBaseUI
    public g0 P6() {
        if (getIntent().getIntExtra("from_scene", 0) == 3) {
            return new p(this, new q(this.f146057J));
        }
        w wVar = new w(this, new y());
        wVar.f146379x = getIntent().getIntExtra("from_scene", 0);
        wVar.f146183u = getIntent().getStringExtra("msgUsername");
        wVar.f146169d = getIntent().getIntExtra("chatTypeForAppbrand", -1);
        wVar.f146170e = getIntent().getStringExtra("preChatName");
        String stringExtra = getIntent().getStringExtra("serverMsgID");
        if (x8.K0(stringExtra)) {
            String stringExtra2 = getIntent().getStringExtra("prePublishId");
            if (!x8.K0(stringExtra2)) {
                stringExtra = stringExtra2.replace("msg_", "");
            }
        }
        wVar.f146184v = stringExtra;
        return wVar;
    }

    @Override // com.tencent.mm.plugin.record.ui.RecordMsgBaseUI
    public String Q6() {
        return this.F;
    }

    @Override // com.tencent.mm.plugin.record.ui.RecordMsgBaseUI
    public String R6() {
        return this.E;
    }

    @Override // com.tencent.mm.plugin.record.ui.RecordMsgBaseUI
    public String S6() {
        return this.D;
    }

    @Override // com.tencent.mm.plugin.record.ui.RecordMsgBaseUI
    public void T6() {
        rn0.q qVarU;
        this.f146060y = getIntent().getLongExtra("message_id", -1L);
        this.f146061z = getIntent().getStringExtra("message_talker");
        this.A = getIntent().getStringExtra("record_xml");
        this.B = getIntent().getBooleanExtra("record_show_share", true);
        this.C = getIntent().getBooleanExtra("big_appmsg", false);
        this.I = getIntent().getBooleanExtra("record_nest", false);
        if (x8.K0(getIntent().getStringExtra("pre_username"))) {
            getIntent().getStringExtra("msgUsername");
        }
        getIntent().getStringExtra("serverMsgID");
        this.f146058w = oh3.g2.A(this.A);
        i8 i8VarCh = sn0.g0.ch(this.f146061z, this.f146060y);
        this.f146059x = i8VarCh;
        if (i8VarCh != null) {
            qVarU = rn0.q.u(i8VarCh.X1());
            if (qVarU != null && this.f146058w == null) {
                this.f146058w = oh3.g2.A(qVarU.f347428g0);
            }
        } else {
            qVarU = null;
        }
        s95 s95Var = this.f146058w;
        if (s95Var != null) {
            if (Y6(s95Var) != null) {
                this.D = Y6(this.f146058w);
            } else {
                this.D = this.f146058w.f409733d;
            }
            if (!x8.L0(this.f146058w.f409735f)) {
                this.E = ((zk0) this.f146058w.f409735f.getFirst()).D1;
                this.F = ((zk0) this.f146058w.f409735f.getLast()).D1;
            }
        } else if (this.f146059x != null && qVarU != null) {
            this.D = qVarU.f347423f;
            this.G = r3.g(this, getString(R.string.ggc), true, 0, null);
            m2.j("MicroMsg.RecordMsgDetailUI", "loading", null);
        }
        s95 s95Var2 = this.f146058w;
        if (s95Var2 != null) {
            v vVar = this.f146057J;
            vVar.getClass();
            ah0.v.N("ForwardRecordMsgDataLogic", new u(s95Var2, true, vVar));
            Z6();
            return;
        }
        V6();
        setBackBtn(new m0(this));
        if (!this.C || l5.aa().R0(this.f146060y, this.f146059x.V0()) == null) {
            return;
        }
        i8 i8VarCh2 = sn0.g0.ch(this.f146061z, this.f146060y);
        n8.e().g(new oh3.l0(this.f146060y, i8VarCh2.V0(), i8VarCh2.P0(), qVarU != null ? qVarU.f347435i : 0, new n0(this), true));
    }

    @Override // com.tencent.mm.plugin.record.ui.RecordMsgBaseUI
    public void U6(int i16, int i17, Intent intent) {
        if (-1 != i17) {
            m2.e("MicroMsg.RecordMsgDetailUI", "processResult %d", Integer.valueOf(i17));
            return;
        }
        if (1001 != i16) {
            if (1002 == i16 && intent.getBooleanExtra("kfavorite", false)) {
                DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
                com.tencent.mm.pluginsdk.model.x1.l(doFavoriteEvent, intent);
                d4 d4Var = doFavoriteEvent.f51437g;
                d4Var.f212565i = this;
                d4Var.f212569m = 8;
                doFavoriteEvent.e();
                return;
            }
            return;
        }
        String stringExtra = intent == null ? null : intent.getStringExtra("Select_Conv_User");
        String stringExtra2 = intent == null ? null : intent.getStringExtra("custom_send_text");
        if (x8.K0(stringExtra)) {
            m2.s("MicroMsg.RecordMsgDetailUI", "want to send record msg, but toUser is null", null);
            return;
        }
        i8 i8VarCh = sn0.g0.ch(this.f146061z, this.f146060y);
        if (i8VarCh == null || i8VarCh.getMsgId() != this.f146060y) {
            m2.s("MicroMsg.RecordMsgDetailUI", "want to send record msg, but message info is null", null);
        } else {
            rg0.j1.e().j(new u0(this, stringExtra, stringExtra2, i8VarCh, tw4.e1.P(getContext(), "", getString(R.string.cax), true, false, null)));
        }
    }

    @Override // com.tencent.mm.plugin.record.ui.RecordMsgBaseUI
    public void W6() {
        boolean booleanExtra = getIntent().getBooleanExtra("show_jump_chat", false);
        if (this.B || booleanExtra) {
            addIconOptionMenu(0, R.raw.icons_outlined_more, new s0(this, booleanExtra));
        }
    }

    public final String Y6(s95 s95Var) {
        String str = null;
        if (s95Var == null) {
            return null;
        }
        Iterator it = s95Var.f409735f.iterator();
        String string = null;
        boolean z16 = false;
        String str2 = null;
        while (it.hasNext()) {
            zk0 zk0Var = (zk0) it.next();
            bl0 bl0Var = zk0Var.A1.f394860d;
            if (bl0Var.f395670o != null) {
                string = getContext().getString(R.string.hsy);
                z16 = true;
            } else if (bl0Var.f395664f != null) {
                if (str == null) {
                    str = zk0Var.B1;
                } else {
                    String str3 = zk0Var.B1;
                    if (str != str3) {
                        str2 = str3;
                    }
                }
            }
        }
        return (str == null || str2 != null || z16) ? (str == null || str2 == null || str.equals(str2) || z16) ? string : getContext().getString(R.string.cc5, str, str2) : getContext().getString(R.string.cc6, str);
    }

    public void Z6() {
        x xVar = new x();
        s95 s95Var = this.f146058w;
        if (s95Var != null) {
            xVar.f146120a = s95Var.f409735f;
        }
        xVar.f146385c = this.f146060y;
        xVar.f146388f = this.f146061z;
        xVar.f146386d = this.f146059x;
        xVar.f146387e = this.A;
        xVar.f146121b = new g3();
        i8 i8Var = this.f146059x;
        if (i8Var != null && !this.I && i8Var.c1() != null) {
            try {
                xVar.f146121b.parseFrom(this.f146059x.c1().getBytes(Charset.forName(rv.f32703b)));
            } catch (Exception e16) {
                m2.n("MicroMsg.RecordMsgDetailUI", e16, "", new Object[0]);
            }
        }
        super.T6();
        this.f146048o.h(xVar);
        k2 k2Var = new k2(this, this.f146048o, xVar);
        this.H = k2Var;
        g0 g0Var = this.f146048o;
        g0Var.f146181s = k2Var;
        if (g0Var instanceof w) {
            ((oh3.t1) ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ia()).x0((w) this.f146048o);
        }
        ((wv.j) ((xv.y) bv4.n0.c(xv.y.class))).aa(this.L);
    }

    @Override // com.tencent.mm.plugin.record.ui.RecordMsgBaseUI, com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI, com.tencent.mm.plugin.fav.ui.detail.BaseFavSearchReportUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.K.alive();
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.RecordMsgDetailUI);
        hs.c0 c0Var = (hs.c0) bv4.n0.c(hs.c0.class);
        is.j listener = this.M;
        ((gs.s) c0Var).getClass();
        kotlin.jvm.internal.o.g(listener, "listener");
        oh5.g gVar = gs.s.f255568m;
        ((HashSet) ((oh5.n) gs.s.f255568m).getValue()).add(new zs4.c(listener));
    }

    @Override // com.tencent.mm.plugin.record.ui.RecordMsgBaseUI, com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        i8 i8Var;
        super.onDestroy();
        this.K.dead();
        if (this.f146048o instanceof w) {
            ((oh3.t1) ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ia()).d1((w) this.f146048o);
        }
        ((wv.j) ((xv.y) bv4.n0.c(xv.y.class))).fa(this.L);
        ((wv.j) ((xv.y) bv4.n0.c(xv.y.class))).getClass();
        hu0.c1 c1VarFa = c3.Fa();
        if (c1VarFa != null) {
            us4.i.d((LifecycleScope) ((oh5.n) c1VarFa.f264875i).getValue(), null, new hu0.r0(c1VarFa, null), 1, null);
        }
        hs.c0 c0Var = (hs.c0) bv4.n0.c(hs.c0.class);
        is.j listener = this.M;
        ((gs.s) c0Var).getClass();
        kotlin.jvm.internal.o.g(listener, "listener");
        oh5.g gVar = gs.s.f255568m;
        ((HashSet) ((oh5.n) gs.s.f255568m).getValue()).remove(new zs4.c(listener));
        k2 k2Var = this.H;
        if (k2Var != null) {
            byte[] bArrC = k2Var.c();
            if (this.I || (i8Var = this.f146059x) == null || bArrC == null || bArrC.length <= 0) {
                return;
            }
            i8Var.K1(new String(bArrC, Charset.forName(rv.f32703b)));
            ((k8) n8.b().v()).sb(this.f146060y, this.f146059x);
        }
    }

    @Override // com.tencent.mm.plugin.record.ui.RecordMsgBaseUI, com.tencent.mm.plugin.fav.ui.detail.BaseFavDetailReportUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        k2 k2Var = this.H;
        if (k2Var != null) {
            k2Var.f146216d = false;
        }
    }
}
