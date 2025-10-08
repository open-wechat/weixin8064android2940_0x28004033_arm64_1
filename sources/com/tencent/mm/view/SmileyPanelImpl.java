package com.tencent.mm.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.app.n;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import androidx.lifecycle.v;
import androidx.lifecycle.y;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bq.t;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.api.SmileyPanel;
import com.tencent.mm.autogen.mmdata.rpt.EmoticonBoardExpandStruct;
import com.tencent.mm.emoji.panel.EmojiPanelGroupView;
import com.tencent.mm.pluginsdk.ui.chat.i8;
import com.tencent.mm.pluginsdk.ui.chat.u5;
import com.tencent.mm.pluginsdk.ui.j0;
import com.tencent.mm.pluginsdk.ui.m1;
import com.tencent.mm.pluginsdk.ui.n1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.smiley.b0;
import com.tencent.mm.smiley.u;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.pb;
import com.tencent.mm.ui.tools.w3;
import com.tencent.mm.ui.widget.pulldown.NestedBounceView;
import com.tencent.mm.view.manager.k;
import dq.h;
import dq.q;
import dq.r;
import gq.a0;
import gq.e1;
import gq.p;
import gq.w;
import gq.z0;
import gz.g;
import iq.i;
import iq.j;
import java.util.Iterator;
import jq.b1;
import jq.e0;
import jq.k0;
import jq.z;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import qt1.s;
import rg0.j1;
import s65.c0;
import s65.f0;
import s65.z4;

/* loaded from: classes10.dex */
public class SmileyPanelImpl extends SmileyPanel implements v {

    /* renamed from: f */
    public final com.tencent.mm.view.manager.d f200134f;

    /* renamed from: g */
    public boolean f200135g;

    /* renamed from: h */
    public boolean f200136h;

    public SmileyPanelImpl(Context context, boolean z16) {
        this(context, null, z16);
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void a() {
        if (this.f200136h) {
            m2.j("MicroMsg.emoji.SmileyPanel.SmileyPanel", "destroy: has destroyed", null);
            return;
        }
        this.f200136h = true;
        m2.j("MicroMsg.emoji.SmileyPanel.SmileyPanel", "destroy: ", null);
        com.tencent.mm.view.manager.d dVar = this.f200134f;
        dVar.X.dead();
        m2.j("MicroMsg.emoji.SmileyPanel.SmileyPanelManager", "onDestroy %s", dVar);
        dVar.b();
        dVar.D.a();
        ((g) ((s) n0.c(s.class))).fa().a();
        ((g) ((s) n0.c(s.class))).fa().onDestroy();
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void b() {
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void c() {
        com.tencent.mm.view.manager.d dVar = this.f200134f;
        dVar.f(false, false);
        dVar.e(false, false);
        dVar.h(false);
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void d(boolean z16) {
        h hVar = this.f200134f.f200291q;
        hVar.f215353q = false;
        Iterator it = hVar.f215356t.iterator();
        while (it.hasNext()) {
            ((di5.a) it.next()).invoke();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void e(boolean z16, boolean z17) {
        m2.j("MicroMsg.emoji.SmileyPanel.SmileyPanel", "hideSmiley: %B, hideEmojiSmiley: %B", Boolean.valueOf(z16), Boolean.valueOf(z17));
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void f(boolean z16) {
        RecyclerView recyclerView = this.f200134f.f200280f;
        if (recyclerView instanceof EmojiPanelGroupView) {
            ((EmojiPanelGroupView) recyclerView).W1 = z16;
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void g(int i16, boolean z16) {
        n nVar = this.f200134f.E;
        if (nVar instanceof w3) {
            ((w3) nVar).n2(i16, z16);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public n1 getPanelSlideIndicator() {
        return this.f200134f.f200285k;
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void h() {
        ((g) ((s) n0.c(s.class))).fa().a();
        com.tencent.mm.view.manager.d dVar = this.f200134f;
        m2.j("MicroMsg.emoji.SmileyPanel.SmileyPanelManager", "saveSelectedTab: %s", dVar.f200277c);
        t tVarG = t.g();
        tVarG.f17350m = dVar.f200277c;
        if (a3.q()) {
            j1.u().d().w(-29414086, tVarG.f17350m);
        } else {
            hs4.c.f264708b.a(-29414086, tVarG.f17350m);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void i() {
        if (this.f200135g) {
            return;
        }
        this.f200135g = true;
        com.tencent.mm.view.manager.d dVar = this.f200134f;
        dVar.f200292r.b();
        dVar.f200291q.getClass();
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void j() {
        this.f200134f.a();
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void k() {
        com.tencent.mm.view.manager.d dVar = this.f200134f;
        dVar.getClass();
        dVar.f200291q.f215347k = bq.v.f17352a.d();
        dVar.f200292r.b();
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void l() {
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void m() {
        com.tencent.mm.view.manager.d dVar = this.f200134f;
        dVar.getClass();
        boolean z16 = !((ea0.e) ((fa0.e) n0.c(fa0.e.class))).isTeenMode();
        h hVar = dVar.f200291q;
        hVar.f215338b = z16;
        hVar.f215339c = true;
        hVar.f215340d = true;
        hVar.f215341e = true;
        hVar.f215343g = true;
        hVar.f215345i = true;
        hVar.f215351o = null;
        hVar.f215344h = true;
        hVar.f215342f = true;
        hVar.f215347k = bq.v.f17352a.d();
        dVar.f200292r.b();
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void n() {
        this.f200134f.d(0);
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void o(boolean z16, boolean z17) {
        this.f200134f.e(z16, z17);
    }

    @l0(m.ON_DESTROY)
    public void onActivityDestroy() {
        m2.j("MicroMsg.emoji.SmileyPanel.SmileyPanel", "onActivityDestroy:%s", getContext());
        a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m2.j("MicroMsg.emoji.SmileyPanel.SmileyPanel", "onAttachedToWindow", null);
        com.tencent.mm.view.manager.d dVar = this.f200134f;
        if (dVar.f200279e) {
            m2.j("MicroMsg.emoji.SmileyPanel.SmileyPanelManager", "listener added %s", dVar);
            return;
        }
        dVar.f200279e = true;
        ((g) ((s) n0.c(s.class))).fa().d(dVar.S);
        ((g) ((s) n0.c(s.class))).fa().q(dVar.T);
        dVar.U.alive();
        dVar.V.alive();
        z zVar = k0.f281943q;
        b1 b1VarB = zVar.b(false);
        e0 e0Var = dVar.Y;
        b1VarB.f(e0Var);
        zVar.a(false).f(e0Var);
        m2.j("MicroMsg.emoji.SmileyPanel.SmileyPanelManager", "SmileyPanelManager add listener. %s", dVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m2.j("MicroMsg.emoji.SmileyPanel.SmileyPanel", "onDetachedFromWindow", null);
        this.f200134f.b();
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) throws Resources.NotFoundException {
        m1 m1Var;
        m2.j("MicroMsg.emoji.SmileyPanel.SmileyPanel", "onSizeChanged: %s, %s; %s, %s", Integer.valueOf(i18), Integer.valueOf(i19), Integer.valueOf(i16), Integer.valueOf(i17));
        super.onSizeChanged(i16, i17, i18, i19);
        com.tencent.mm.view.manager.d dVar = this.f200134f;
        if (dVar != null) {
            Context context = dVar.f200275a;
            boolean z16 = context.getResources().getConfiguration().orientation == 1;
            z0 z0Var = dVar.A;
            z0Var.d(i16);
            a0 a0Var = dVar.f200300z;
            a0Var.d(i16);
            int i26 = z0Var.f255235b;
            h hVar = dVar.f200291q;
            hVar.f215355s = i26;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.w_);
            ViewGroup.LayoutParams layoutParams = dVar.f200288n.getLayoutParams();
            m2.j("MicroMsg.emoji.SmileyPanel.SmileyPanelManager", "updateViewSize: %s, %s, %s, canShowIntro:%s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(dimensionPixelSize), Boolean.valueOf(z16));
            if (i17 >= dimensionPixelSize * 4) {
                dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.w9);
            }
            if (layoutParams.height != dimensionPixelSize) {
                layoutParams.height = dimensionPixelSize;
                dVar.f200288n.setLayoutParams(layoutParams);
                dVar.f200288n.post(new k(dVar));
            }
            if (hVar.f215346j != z16) {
                hVar.f215346j = z16;
                dVar.f200292r.b();
            }
            dVar.N.f271877d = z0Var.f255235b;
            dVar.P.f271899g = a0Var.f255235b;
            f0 f0Var = dVar.f200285k;
            if (f0Var == null || (m1Var = f0Var.f352417e) == null) {
                return;
            }
            m1Var.c(i18, i19, i16, i17);
        }
    }

    @Override // androidx.lifecycle.v
    public void onStateChanged(y yVar, m mVar) {
        if (mVar == m.ON_DESTROY) {
            onActivityDestroy();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void p(boolean z16, boolean z17) {
        this.f200134f.f(z16, z17);
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void q(Context context, int i16, Runnable runnable) {
        this.f200134f.j(context, i16, runnable);
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void setCallback(u5 u5Var) {
        super.setCallback(u5Var);
        i8 i8Var = (i8) u5Var;
        com.tencent.mm.view.manager.d dVar = this.f200134f;
        dVar.B = i8Var;
        dVar.f200284j.f255247d = i8Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void setDefaultEmojiByDetail(String str) {
        com.tencent.mm.view.manager.d dVar = this.f200134f;
        dVar.c(str);
        dVar.X.alive();
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void setEmojiPanelBackground(int i16) {
        this.f200134f.f200289o.setBackgroundResource(i16);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x003a  */
    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setEntranceScene(int r7) {
        /*
            r6 = this;
            com.tencent.mm.view.manager.d r0 = r6.f200134f
            iq.j r1 = r0.P
            r1.f271895c = r7
            iq.c r1 = r0.N
            r1.f271876c = r7
            iq.h r1 = r0.Q
            r1.f271888b = r7
            iq.i r1 = r0.O
            r1.f271891b = r7
            dq.h r1 = r0.f200291q
            int r2 = r1.f215337a
            r1.f215337a = r7
            int r3 = r0.I
            java.lang.Class<qt1.s> r4 = qt1.s.class
            bv4.m r4 = bv4.n0.c(r4)
            qt1.s r4 = (qt1.s) r4
            gz.g r4 = (gz.g) r4
            uo4.b r4 = r4.fa()
            boolean r4 = r4.p()
            if (r4 == 0) goto L3a
            r4 = 1
            if (r7 == r4) goto L3b
            if (r3 == r4) goto L3b
            r5 = 2
            if (r3 == r5) goto L3b
            r5 = 3
            if (r3 != r5) goto L3a
            goto L3b
        L3a:
            r4 = 0
        L3b:
            r1.f215344h = r4
            if (r2 == r7) goto L44
            dq.o r1 = r0.f200292r
            r1.b()
        L44:
            gq.p r1 = r0.f200284j
            r1.f255244a = r7
            r0.F = r7
            iq.e r7 = r0.M
            r7.getClass()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.view.SmileyPanelImpl.setEntranceScene(int):void");
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void setExpandedForReport(boolean z16) {
        com.tencent.mm.view.manager.d dVar = this.f200134f;
        j jVar = dVar.P;
        jVar.getClass();
        jVar.f271903k = z16 ? 1 : 2;
        iq.c cVar = dVar.N;
        cVar.getClass();
        cVar.f271879f = z16 ? 1 : 2;
    }

    @Override // com.tencent.mm.api.SmileyPanel
    public void setExtraInfoForReport(String str) {
        com.tencent.mm.view.manager.d dVar = this.f200134f;
        i iVar = dVar.O;
        iVar.getClass();
        o.g(str, "<set-?>");
        iVar.f271892c = str;
        dVar.N.f271880g = str;
        dVar.P.f271900h = str;
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void setFinishButtonTitle(String value) {
        h hVar = this.f200134f.f200291q;
        hVar.getClass();
        o.g(value, "value");
        hVar.f215352p = value;
        Iterator it = hVar.f215356t.iterator();
        while (it.hasNext()) {
            ((di5.a) it.next()).invoke();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void setHBScene(int i16) {
        this.f200134f.I = i16;
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void setHideSearchJumpMoreEntrance(boolean z16) {
        com.tencent.mm.view.manager.d dVar = this.f200134f;
        dVar.getClass();
        m2.j("MicroMsg.emoji.SmileyPanel.SmileyPanelManager", "setHideSearchDialogJumpMoreEntrance: %b", Boolean.valueOf(z16));
        dVar.f200297w = z16;
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void setInitSelectTab(String str) {
        com.tencent.mm.view.manager.d dVar = this.f200134f;
        dVar.getClass();
        m2.j("MicroMsg.emoji.SmileyPanel.SmileyPanelManager", "setInitSelectTab: %s", str);
        dVar.f200274J = str;
        dVar.c(str);
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void setOnEmojiSelectTabChangeListener(j0 j0Var) {
        super.setOnEmojiSelectTabChangeListener(j0Var);
        this.f200134f.K = j0Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void setOnTextOperationListener(com.tencent.mm.pluginsdk.ui.k0 k0Var) {
        super.setOnTextOperationListener(k0Var);
        com.tencent.mm.view.manager.d dVar = this.f200134f;
        dVar.C = k0Var;
        dVar.f200284j.f255248e = k0Var;
        dVar.f200281g.f255284p = k0Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void setPanelBackgroundColor(int i16) {
        this.f200134f.f200289o.setBackgroundColor(i16);
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void setPanelForeground(Drawable drawable) {
        this.f200134f.f200289o.setForeground(drawable);
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void setPortHeightPx(int i16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void setSearchDialogForceDarkMode(boolean z16) {
        com.tencent.mm.view.manager.d dVar = this.f200134f;
        dVar.getClass();
        m2.j("MicroMsg.emoji.SmileyPanel.SmileyPanelManager", "setSearchDialogForceDarkMode: %b", Boolean.valueOf(z16));
        dVar.f200296v = z16;
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void setSearchIncludeCustom(boolean z16) {
        this.f200134f.H = z16;
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void setSearchSource(int i16) {
        this.f200134f.G = i16;
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void setSendButtonEnable(boolean z16) {
        h hVar = this.f200134f.f200291q;
        hVar.f215354r = z16;
        Iterator it = hVar.f215356t.iterator();
        while (it.hasNext()) {
            ((di5.a) it.next()).invoke();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void setShowClose(boolean z16) {
        com.tencent.mm.view.manager.d dVar = this.f200134f;
        dVar.f200287m.setVisibility(z16 ? 0 : 8);
        if (z16) {
            dVar.f200286l.setBackgroundResource(R.drawable.emoji_panel_tab_bg_corner);
            return;
        }
        View view = dVar.f200286l;
        o.g(view, "<this>");
        TypedValue typedValue = new TypedValue();
        view.getContext().getTheme().resolveAttribute(R.attr.en, typedValue, true);
        dVar.f200286l.setBackgroundResource(typedValue.resourceId);
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void setShowGame(boolean z16) {
        com.tencent.mm.view.manager.d dVar = this.f200134f;
        h hVar = dVar.f200291q;
        boolean z17 = z16 != hVar.f215341e;
        hVar.f215341e = z16;
        if (z17) {
            dVar.f200292r.b();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void setShowSearch(boolean z16) {
        boolean zIsTeenMode = ((ea0.e) ((fa0.e) n0.c(fa0.e.class))).isTeenMode();
        com.tencent.mm.view.manager.d dVar = this.f200134f;
        if (zIsTeenMode) {
            dVar.g(false);
        } else {
            dVar.g(z16);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void setShowSend(boolean z16) {
        h hVar = this.f200134f.f200291q;
        hVar.f215353q = z16;
        Iterator it = hVar.f215356t.iterator();
        while (it.hasNext()) {
            ((di5.a) it.next()).invoke();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void setShowSmiley(boolean z16) {
        com.tencent.mm.view.manager.d dVar = this.f200134f;
        dVar.getClass();
        m2.j("MicroMsg.emoji.SmileyPanel.SmileyPanelManager", "setShowSmiley: %s", Boolean.valueOf(z16));
        dVar.f200291q.f215339c = z16;
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void setShowStore(boolean z16) {
        this.f200134f.h(z16);
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void setSmileyPanelExpandable(boolean z16) {
        m2.j("MicroMsg.emoji.SmileyPanel.SmileyPanel", "setSmileyPanelExpandable: %s", String.valueOf(z16));
        com.tencent.mm.view.manager.d dVar = this.f200134f;
        h hVar = dVar.f200291q;
        if (z16 != hVar.f215349m) {
            hVar.f215349m = z16;
            dVar.f200281g.notifyDataSetChanged();
        }
        f0 f0Var = dVar.f200285k;
        if (f0Var == null) {
            return;
        }
        if (z16) {
            f0Var.f352425m = null;
            f0Var.f352426n = true;
            return;
        }
        if (!f0Var.c()) {
            f0Var.f352426n = false;
            return;
        }
        f0Var.f352425m = new c0(f0Var);
        m1 m1Var = f0Var.f352417e;
        if (m1Var != null) {
            m1Var.d();
        }
        EmoticonBoardExpandStruct emoticonBoardExpandStruct = new EmoticonBoardExpandStruct();
        emoticonBoardExpandStruct.f53260d = System.currentTimeMillis();
        f0Var.e(0, 500);
        emoticonBoardExpandStruct.f53261e = 2L;
        emoticonBoardExpandStruct.f53262f = (f0Var.f352432t != null ? r3.f271883a : 0) + 1;
        emoticonBoardExpandStruct.k();
        m1 m1Var2 = f0Var.f352417e;
        if (m1Var2 != null) {
            m1Var2.f(f0Var.f352431s == f0Var.f352428p);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void setSmileyPanelExpandableOnSimpleMode(boolean z16) {
        setSmileyPanelExpandable(z16);
        f0 f0Var = this.f200134f.f200285k;
        if (f0Var != null) {
            if (z16) {
                f0Var.f352417e = new com.tencent.mm.view.manager.c(f0Var, this);
            } else {
                f0Var.f352417e = null;
            }
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void setTabBackgroundColor(int i16) {
        this.f200134f.f200286l.setBackgroundColor(i16);
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void setTabBackgroundResource(int i16) {
        this.f200134f.f200286l.setBackgroundResource(i16);
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void setTalkerName(String str) {
        com.tencent.mm.view.manager.d dVar = this.f200134f;
        dVar.f200294t = str;
        dVar.f200284j.f255249f = str;
        boolean z16 = x8.K0(str) || !(d3.d4(str) || d3.h4(str) || d3.G3(str));
        h hVar = dVar.f200291q;
        boolean z17 = hVar.f215341e;
        dq.o oVar = dVar.f200292r;
        if (z17 != z16) {
            hVar.f215341e = z16;
            oVar.b();
        }
        if (d3.T3(dVar.f200294t) && hVar.f215343g) {
            hVar.f215343g = false;
            oVar.b();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel
    public void setToSendText(String str) {
        this.f200134f.f200295u = str;
    }

    @Override // com.tencent.mm.pluginsdk.ui.ChatFooterPanel, android.view.View
    public void setVisibility(int i16) {
        int i17;
        super.setVisibility(i16);
        com.tencent.mm.view.manager.d dVar = this.f200134f;
        if (i16 == 0) {
            dVar.a();
            dVar.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            iq.c cVar = dVar.N;
            cVar.getClass();
            m2.j("EmojiClickReport", "panelShow", null);
            cVar.f271874a = jCurrentTimeMillis;
            cVar.f271875b = 1;
            j jVar = dVar.P;
            jVar.f271893a = jCurrentTimeMillis;
            jVar.f271894b = 1;
            iq.h hVar = dVar.Q;
            hVar.f271887a = jCurrentTimeMillis;
            hVar.f271889c = 1;
            i iVar = dVar.O;
            iVar.f271890a = jCurrentTimeMillis;
            Object[] objArr = new Object[1];
            objArr[0] = Boolean.valueOf(dVar.f200293s == null);
            m2.j("MicroMsg.emoji.SmileyPanel.SmileyPanelManager", "panelData is null: %b", objArr);
            dq.j0 j0Var = dVar.f200293s;
            if (j0Var != null && (i17 = dVar.f200278d) >= 0 && i17 < ((q) j0Var).f215386b.size()) {
                dq.j0 j0Var2 = dVar.f200293s;
                int i18 = dVar.f200278d;
                q qVar = (q) j0Var2;
                iVar.a(qVar.f215388d + i18, ((r) qVar.f215386b.get(i18)).c());
            }
        } else {
            dVar.getClass();
            m2.j("MicroMsg.emoji.SmileyPanel.SmileyPanelManager", "onPause: ", null);
            dVar.f200276b = false;
            dVar.D.a();
            if (!b0.f182741g) {
                b0.f182741g = true;
                m2.j("MicroMsg.EmojiOcrService", "pause", null);
                l.d(b0.f182737c, null, null, new u(null), 3, null);
            }
        }
        f0 f0Var = dVar.f200285k;
        if (f0Var != null) {
            boolean z16 = i16 == 0;
            m1 m1Var = f0Var.f352417e;
            if (m1Var != null) {
                m1Var.e(z16);
            }
        }
    }

    public SmileyPanelImpl(Context context, AttributeSet attributeSet, boolean z16) {
        super(new pb(context, z16 ? R.style.fo : R.style.fn), attributeSet);
        this.f200135g = false;
        this.f200136h = false;
        final com.tencent.mm.view.manager.d dVar = new com.tencent.mm.view.manager.d(getContext());
        this.f200134f = dVar;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.a77, this);
        f0 f0Var = dVar.f200285k;
        f0Var.f352415c = viewInflate;
        dVar.f200280f = (RecyclerView) viewInflate.findViewById(R.id.dcv);
        dVar.f200289o = (NestedBounceView) viewInflate.findViewById(R.id.dcb);
        p pVar = new p(dVar.f200291q.f215337a, dVar.P, dVar.N);
        dVar.f200284j = pVar;
        pVar.f255251h = dVar.I;
        w wVar = dVar.f200281g;
        wVar.f255283o = pVar;
        dVar.f200280f.setLayoutManager(dVar.f200282h);
        dVar.f200280f.setAdapter(wVar);
        dVar.f200280f.setHasFixedSize(true);
        dVar.f200280f.setFocusable(false);
        hq.i iVar = dVar.f200283i;
        iVar.f264329n = new hq.a() { // from class: com.tencent.mm.view.manager.d$$b
            @Override // hq.a
            public final void onPageSelected(int i16) {
                dVar.i(i16, true);
            }
        };
        iVar.b(dVar.f200280f);
        dVar.f200288n = (RecyclerView) viewInflate.findViewById(R.id.n0t);
        gq.b1 onItemClickListener = dVar.W;
        e1 e1Var = dVar.f200290p;
        e1Var.getClass();
        o.g(onItemClickListener, "onItemClickListener");
        e1Var.f255193f = onItemClickListener;
        RecyclerView recyclerView = dVar.f200288n;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        dVar.f200288n.setAdapter(e1Var);
        dVar.f200288n.setItemAnimator(null);
        dVar.f200286l = viewInflate.findViewById(R.id.dcy);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.dcc);
        dVar.f200287m = imageView;
        imageView.setOnClickListener(new com.tencent.mm.view.manager.i(dVar));
        f0Var.f352432t = dVar.M;
        pVar.f255250g = new di5.a() { // from class: com.tencent.mm.view.manager.d$$c
            @Override // di5.a
            public final Object invoke() {
                d dVar2 = dVar;
                String str = dVar2.f200277c;
                dq.h hVar = dVar2.f200291q;
                hVar.f215351o = str;
                hVar.f215347k = bq.v.f17352a.d();
                dVar2.f200292r.b();
                return oh5.f0.f319900a;
            }
        };
        if (context instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) context;
            fragmentActivity.runOnUiThread(new z4(this, fragmentActivity));
        }
        if (a3.q()) {
            z zVar = k0.f281943q;
            zVar.b(false).b(true);
            zVar.a(false).b(true);
            if (a3.q()) {
                ah0.v.K("EmojiPackSyncManager_checkStart", true, jq.l.f281964d);
            }
            if (a3.q()) {
                ah0.v.K("EmojiSuggestWordsSync_checkWordListUpdate", true, eq.k.f223057d);
            }
            ((cu1.h) ((g) ((s) n0.c(s.class))).aa()).getClass();
            ((com.tencent.mm.feature.emoji.b0) n0.c(com.tencent.mm.feature.emoji.b0.class)).da().b();
        }
    }
}
