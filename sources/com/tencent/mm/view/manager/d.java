package com.tencent.mm.view.manager;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.i0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bq.t;
import bq.v;
import bv4.n0;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.RefreshSmileyPanelEvent;
import com.tencent.mm.autogen.events.SucceedUploadEmotionEvent;
import com.tencent.mm.autogen.mmdata.rpt.EmoticonBoardReddotNotificationStruct;
import com.tencent.mm.emoji.panel.layout.EmojiPanelLayoutManager;
import com.tencent.mm.plugin.emojicapture.api.EmojiCaptureReporter;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pluginsdk.ui.chat.i8;
import com.tencent.mm.pluginsdk.ui.j0;
import com.tencent.mm.pluginsdk.ui.k0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.ui.widget.pulldown.NestedBounceView;
import dq.c1;
import dq.d1;
import dq.o;
import dq.q;
import dq.r;
import dq.t0;
import dq.u;
import dq.x0;
import gq.a0;
import gq.b1;
import gq.e1;
import gq.p;
import gq.w;
import gq.z0;
import ht4.o0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import jq.e0;
import jq.z;
import qt1.s;
import s65.f0;
import vj.b7;

/* loaded from: classes10.dex */
public class d {
    public static boolean Z = true;
    public i8 B;
    public k0 C;
    public i0 E;
    public int F;
    public int G;
    public int I;

    /* renamed from: J */
    public String f200274J;
    public j0 K;
    public final IListener U;
    public final IListener V;
    public final b1 W;
    public final IListener X;
    public final e0 Y;

    /* renamed from: a */
    public final Context f200275a;

    /* renamed from: c */
    public String f200277c;

    /* renamed from: f */
    public RecyclerView f200280f;

    /* renamed from: g */
    public final w f200281g;

    /* renamed from: h */
    public final LinearLayoutManager f200282h;

    /* renamed from: j */
    public p f200284j;

    /* renamed from: k */
    public final f0 f200285k;

    /* renamed from: l */
    public View f200286l;

    /* renamed from: m */
    public ImageView f200287m;

    /* renamed from: n */
    public RecyclerView f200288n;

    /* renamed from: o */
    public NestedBounceView f200289o;

    /* renamed from: p */
    public final e1 f200290p;

    /* renamed from: q */
    public final dq.h f200291q;

    /* renamed from: r */
    public final o f200292r;

    /* renamed from: s */
    public dq.j0 f200293s;

    /* renamed from: t */
    public String f200294t;

    /* renamed from: u */
    public String f200295u;

    /* renamed from: v */
    public boolean f200296v;

    /* renamed from: w */
    public boolean f200297w;

    /* renamed from: y */
    public c1 f200299y;

    /* renamed from: b */
    public boolean f200276b = false;

    /* renamed from: d */
    public int f200278d = 0;

    /* renamed from: e */
    public boolean f200279e = false;

    /* renamed from: i */
    public final hq.i f200283i = new hq.i();

    /* renamed from: x */
    public boolean f200298x = false;

    /* renamed from: z */
    public final a0 f200300z = new a0();
    public final z0 A = new z0();
    public final x0 D = new x0();
    public boolean H = true;
    public Runnable L = null;
    public final iq.e M = new iq.e();
    public final iq.c N = new iq.c();
    public final iq.i O = new iq.i();
    public final iq.j P = new iq.j();
    public final iq.h Q = new iq.h();
    public final oq.l R = new e(this);
    public final o0 S = new l(this);
    public final o0 T = new m(this);

    public d(Context context) {
        this.f200277c = null;
        final b0 b0Var = b0.f50648d;
        this.U = new IListener<RefreshSmileyPanelEvent>(b0Var) { // from class: com.tencent.mm.view.manager.SmileyPanelManager$8
            {
                this.__eventId = -1418663662;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                m2.j("MicroMsg.emoji.SmileyPanel.SmileyPanelManager", "REFRESH_PANEL_EVENT", null);
                this.f200262d.f200292r.b();
                return false;
            }
        };
        this.V = new SmileyPanelManager$9(this, b0Var);
        this.W = new f(this);
        this.X = new IListener<SucceedUploadEmotionEvent>(b0Var) { // from class: com.tencent.mm.view.manager.SmileyPanelManager$11
            {
                this.__eventId = -75046574;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                g0.INSTANCE.kvStat(11076, "1," + ((SucceedUploadEmotionEvent) iEvent).f52212g.f212352a);
                this.f200261d.X.dead();
                return true;
            }
        };
        this.Y = new g(this);
        this.f200275a = context;
        if (Z) {
            Z = false;
            for (EmojiInfo emojiInfo : t.g().b(true)) {
                if (b7.STATUS_MIXING == emojiInfo.o1()) {
                    emojiInfo.field_captureStatus = 2;
                    emojiInfo.field_captureUploadErrCode = 13;
                    ((cu1.h) ((gz.g) ((s) n0.c(s.class))).aa()).m(emojiInfo);
                    EmojiCaptureReporter.d(emojiInfo.field_captureEnterTime, 5, emojiInfo.field_captureScene);
                } else if (emojiInfo.o1() == b7.STATUS_UPLOADING) {
                    emojiInfo.field_captureStatus = 4;
                    ((cu1.h) ((gz.g) ((s) n0.c(s.class))).aa()).m(emojiInfo);
                    EmojiCaptureReporter.f(emojiInfo.field_captureEnterTime, 3, emojiInfo.field_captureScene);
                }
            }
        }
        dq.h hVar = new dq.h();
        this.f200291q = hVar;
        f0 f0Var = new f0(context, hVar);
        this.f200285k = f0Var;
        hVar.f215344h = true;
        hVar.f215342f = true;
        hVar.f215347k = v.f17352a.d();
        e1 e1Var = new e1(hVar);
        this.f200290p = e1Var;
        w wVar = new w(hVar, this.D, this.A, this.f200300z, f0Var);
        this.f200281g = wVar;
        this.f200282h = new EmojiPanelLayoutManager(context, 0, false);
        String str = t.g().f17350m;
        this.f200277c = str;
        m2.j("MicroMsg.emoji.SmileyPanel.SmileyPanelManager", "SmileyPanelManager: select %s", str);
        this.f200292r = new o(hVar, new h(this, wVar, e1Var));
    }

    public void a() {
        dq.j0 j0Var;
        int i16;
        m2.j("MicroMsg.emoji.SmileyPanel.SmileyPanelManager", "onResume: ", null);
        this.f200276b = true;
        dq.h hVar = this.f200291q;
        hVar.getClass();
        c1 c1Var = this.f200299y;
        if (c1Var != null) {
            c1Var.e();
        }
        k0 k0Var = this.C;
        if (k0Var != null) {
            k0Var.c(this.f200298x);
        }
        if (this.f200276b) {
            if (x8.D0(this.f200277c, "capture") && hVar.f215344h) {
                g0.INSTANCE.c(15982, 0);
            }
            if (!hVar.f215347k && (j0Var = this.f200293s) != null && (i16 = this.f200278d) >= 0 && i16 < ((q) j0Var).f215386b.size() && (((r) ((q) this.f200293s).f215386b.get(this.f200278d)) instanceof dq.v)) {
                v.f17352a.e();
            }
            iq.d.f271881a.a(1);
        }
        com.tencent.mm.smiley.b0 b0Var = com.tencent.mm.smiley.b0.f182735a;
        if (com.tencent.mm.smiley.b0.f182736b == null) {
            m2.s("MicroMsg.EmojiOcrService", "resume but the recognize job has been stopped", null);
        } else if (com.tencent.mm.smiley.b0.f182741g) {
            m2.j("MicroMsg.EmojiOcrService", "resume", null);
            com.tencent.mm.smiley.b0.f182741g = false;
            kotlinx.coroutines.l.d(com.tencent.mm.smiley.b0.f182737c, null, null, new com.tencent.mm.smiley.w(null), 3, null);
        }
    }

    public void b() {
        m2.j("MicroMsg.emoji.SmileyPanel.SmileyPanelManager", "SmileyPanelManager remove listener. %s", this);
        ((gz.g) ((s) n0.c(s.class))).fa().x(this.S);
        ((gz.g) ((s) n0.c(s.class))).fa().g(this.T);
        this.U.dead();
        this.V.dead();
        z zVar = jq.k0.f281943q;
        jq.b1 b1VarB = zVar.b(false);
        e0 e0Var = this.Y;
        b1VarB.d(e0Var);
        zVar.a(false).d(e0Var);
        this.f200279e = false;
    }

    public void c(String str) {
        m2.j("MicroMsg.emoji.SmileyPanel.SmileyPanelManager", "setCurrentTab: %s", str);
        if (x8.K0(str)) {
            return;
        }
        this.f200277c = str;
        if (this.f200293s == null) {
            return;
        }
        for (int i16 = 0; i16 < ((q) this.f200293s).f215386b.size(); i16++) {
            if (((r) ((q) this.f200293s).f215386b.get(i16)).a(str)) {
                d(i16);
                return;
            }
        }
    }

    public void d(int i16) {
        i(i16, true);
        RecyclerView recyclerView = this.f200280f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/view/manager/SmileyPanelManager", "setGroupSelected", "(I)V", "Undefined", "scrollToPosition", "(I)V");
        recyclerView.Z0(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/view/manager/SmileyPanelManager", "setGroupSelected", "(I)V", "Undefined", "scrollToPosition", "(I)V");
    }

    public void e(boolean z16, boolean z17) {
        m2.j("MicroMsg.emoji.SmileyPanel.SmileyPanelManager", "setShowCapture: %s, %s", Boolean.valueOf(z16), Boolean.valueOf(z17));
        dq.h hVar = this.f200291q;
        boolean z18 = (z16 == hVar.f215343g && z17 == hVar.f215344h) ? false : true;
        hVar.f215343g = z16;
        hVar.f215344h = z17;
        if (z18) {
            this.f200292r.b();
        }
    }

    public void f(boolean z16, boolean z17) {
        m2.j("MicroMsg.emoji.SmileyPanel.SmileyPanelManager", "setShowCustom: %s, %s", Boolean.valueOf(z16), Boolean.valueOf(z17));
        dq.h hVar = this.f200291q;
        boolean z18 = (z16 == hVar.f215340d && z17 == hVar.f215342f) ? false : true;
        hVar.f215340d = z16;
        hVar.f215342f = z17;
        if (z18) {
            this.f200292r.b();
        }
    }

    public void g(boolean z16) {
        m2.j("MicroMsg.emoji.SmileyPanel.SmileyPanelManager", "setShowSearch: %s", Boolean.valueOf(z16));
        dq.h hVar = this.f200291q;
        boolean z17 = z16 != hVar.f215338b;
        hVar.f215338b = z16;
        if (z17) {
            this.f200292r.b();
        }
    }

    public void h(boolean z16) {
        m2.j("MicroMsg.emoji.SmileyPanel.SmileyPanelManager", "setShowStore: %s", Boolean.valueOf(z16));
        dq.h hVar = this.f200291q;
        boolean z17 = z16 != hVar.f215345i;
        hVar.f215345i = z16;
        if (z17) {
            this.f200292r.b();
        }
    }

    public void i(int i16, boolean z16) {
        e1 e1Var;
        m2.j("MicroMsg.emoji.SmileyPanel.SmileyPanelManager", "setTabSelected: %s, last:%s", Integer.valueOf(i16), this.f200277c);
        dq.j0 j0Var = this.f200293s;
        if (j0Var != null && i16 >= 0 && i16 < ((q) j0Var).f215386b.size()) {
            int i17 = ((q) this.f200293s).f215388d + i16;
            if (this.f200288n != null && (e1Var = this.f200290p) != null) {
                e1Var.w(i17);
                this.f200288n.post(new j(this, i17));
            }
            String strC = ((r) ((q) this.f200293s).f215386b.get(i16)).c();
            dq.k0 k0VarB = ((t0) ((q) this.f200293s).f215385a.get(i16)).b();
            if (z16) {
                this.O.a(i17, strC);
            }
            if (k0VarB instanceof d1) {
                d1 d1Var = (d1) k0VarB;
                if (!d1Var.c()) {
                    ((cu1.h) ((gz.g) ((s) n0.c(s.class))).aa()).getClass();
                    com.tencent.mm.plugin.emoji.sync.b bVarDa = ((com.tencent.mm.feature.emoji.b0) n0.c(com.tencent.mm.feature.emoji.b0.class)).da();
                    LinkedList linkedList = new LinkedList();
                    if (x8.D0(strC, String.valueOf(17))) {
                        linkedList.add(new fu1.b("com.tencent.xin.emoticon.tusiji"));
                    } else {
                        linkedList.add(new fu1.a(strC));
                    }
                    bVarDa.f92245a.a(linkedList);
                    com.tencent.mm.plugin.emoji.sync.k kVar = bVarDa.f92245a;
                    if (!kVar.f92261c) {
                        kVar.f();
                    }
                }
                iq.d dVar = iq.d.f271881a;
                EmoticonBoardReddotNotificationStruct emoticonBoardReddotNotificationStruct = iq.d.f271882b;
                emoticonBoardReddotNotificationStruct.f53265f = emoticonBoardReddotNotificationStruct.b("EnterPid", strC, true);
                emoticonBoardReddotNotificationStruct.f53264e = d1Var.f215324f ? 2 : 1;
                emoticonBoardReddotNotificationStruct.f53266g = i16 - 2;
                dVar.a(1);
            } else {
                EmoticonBoardReddotNotificationStruct emoticonBoardReddotNotificationStruct2 = iq.d.f271882b;
                emoticonBoardReddotNotificationStruct2.f53265f = emoticonBoardReddotNotificationStruct2.b("EnterPid", "", true);
                emoticonBoardReddotNotificationStruct2.f53266g = 0;
            }
            k(i16);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:157:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0253 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:181:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j(android.content.Context r24, int r25, java.lang.Runnable r26) {
        /*
            Method dump skipped, instructions count: 768
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.view.manager.d.j(android.content.Context, int, java.lang.Runnable):void");
    }

    public final void k(int i16) {
        c1 c1Var;
        r rVar = (r) ((q) this.f200293s).f215386b.get(i16);
        String strC = rVar.c();
        this.f200277c = strC;
        this.f200278d = i16;
        boolean z16 = rVar instanceof u;
        iq.j jVar = this.P;
        if (z16) {
            jVar.f271901i = rVar.c();
        } else {
            jVar.f271901i = "";
        }
        m2.j("MicroMsg.emoji.SmileyPanel.SmileyPanelManager", "updateSelectTab current %s, %s, %s", Integer.valueOf(i16), this.f200277c, jVar.f271901i);
        boolean z17 = this.f200276b;
        dq.h hVar = this.f200291q;
        if (z17 && !hVar.f215347k && (rVar instanceof dq.v)) {
            v.f17352a.e();
        }
        this.M.f271883a = i16;
        jVar.f271897e = i16;
        jVar.f271896d = x8.D0(strC, "custom") ? 1 : x8.D0(strC, "capture") ? 2 : 3;
        jVar.f271898f = ((t0) ((q) this.f200293s).f215385a.get(i16)).b().a();
        boolean zD0 = x8.D0(strC, "smiley");
        this.f200298x = zD0;
        k0 k0Var = this.C;
        if (k0Var != null) {
            k0Var.c(zD0);
        }
        if (!this.f200298x && (c1Var = this.f200299y) != null) {
            c1Var.e();
        }
        if (this.f200276b && x8.D0(strC, "capture") && hVar.f215344h) {
            g0.INSTANCE.c(15982, 0);
        }
    }
}
