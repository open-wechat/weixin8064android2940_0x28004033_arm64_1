package com.tencent.mm.plugin.fts.ui;

import android.app.Dialog;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.UpdateFtsSearchDataEvent;
import com.tencent.mm.autogen.events.UpdateSearchIndexAtOnceEvent;
import com.tencent.mm.autogen.mmdata.rpt.UniverSearchStruct;
import com.tencent.mm.autogen.mmdata.rpt.localSearchComfirmActionStruct;
import com.tencent.mm.plugin.fts.ui.widget.FTSActionBarSearchView;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.ui.widget.pulldown.NestedBounceView;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import nt0.kc;
import org.json.JSONException;

@tw4.a(3)
/* loaded from: classes9.dex */
public class FTSBaseMainUI extends FTSBaseVoiceSearchUI implements ru0.c {
    public static final /* synthetic */ int I1 = 0;
    public View A1;
    public TextView B1;
    public View C1;
    public View D1;
    public Dialog E1;

    /* renamed from: r1 */
    public int f129581r1;

    /* renamed from: t1 */
    public String f129583t1;

    /* renamed from: x1 */
    public f2 f129587x1;

    /* renamed from: y1 */
    public View f129588y1;

    /* renamed from: z1 */
    public View f129589z1;

    /* renamed from: s1 */
    public final n0 f129582s1 = new n0(this, null);

    /* renamed from: u1 */
    public boolean f129584u1 = true;

    /* renamed from: v1 */
    public final IListener f129585v1 = new IListener<UpdateFtsSearchDataEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.fts.ui.FTSBaseMainUI.1
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1317958916;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            if (((UpdateFtsSearchDataEvent) iEvent) == null) {
                return false;
            }
            FTSBaseMainUI.this.f7();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSMainUI", "UpdateFtsSearchDataEvent", null);
            return false;
        }
    };

    /* renamed from: w1 */
    public final com.tencent.mm.plugin.fts.ui.widget.s0 f129586w1 = new i0(this);
    public int F1 = -1;
    public o0 G1 = null;
    public int H1 = 1;

    /* renamed from: com.tencent.mm.plugin.fts.ui.FTSBaseMainUI$1 */
    public class AnonymousClass1 extends IListener<UpdateFtsSearchDataEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1317958916;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            if (((UpdateFtsSearchDataEvent) iEvent) == null) {
                return false;
            }
            FTSBaseMainUI.this.f7();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSMainUI", "UpdateFtsSearchDataEvent", null);
            return false;
        }
    }

    public static void i7(FTSBaseMainUI fTSBaseMainUI, String str) throws Resources.NotFoundException {
        com.tencent.mm.ui.tools.v2 v2Var = fTSBaseMainUI.U.f197215h;
        if (v2Var != null) {
            if (v2Var instanceof com.tencent.mm.plugin.fts.ui.widget.n) {
                ((com.tencent.mm.plugin.fts.ui.widget.n) v2Var).setCursorVisible(true);
            } else if (v2Var instanceof FTSActionBarSearchView) {
                ((FTSActionBarSearchView) v2Var).setCursorVisible(true);
            }
        }
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(fTSBaseMainUI).a(ns2.g.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        if (((ns2.g) c1VarA).R3()) {
            fTSBaseMainUI.U.q(fTSBaseMainUI.getString(R.string.nvc));
        } else {
            fTSBaseMainUI.U.q(fTSBaseMainUI.getContext().getString(R.string.nux));
        }
        if (e3.f()) {
            return;
        }
        fTSBaseMainUI.getStateCenter().v(new os2.e(true));
        if (fTSBaseMainUI.isFinishing()) {
            return;
        }
        fTSBaseMainUI.l7(Boolean.TRUE);
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseVoiceSearchUI
    public c0 N6(t0 t0Var) {
        f2 f2Var = new f2(t0Var, this.f129581r1);
        this.f129587x1 = f2Var;
        f2Var.f129744r.f366852y = 2;
        f2Var.f129720p = new j0(this);
        return f2Var;
    }

    @Override // com.tencent.mm.plugin.fts.ui.t0
    public void O4(View view, js2.g gVar, boolean z16) {
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseVoiceSearchUI, com.tencent.mm.ui.tools.j7
    public void P4(String str) {
        if (this.Y && (x8.K0(this.f129583t1) || !this.f129583t1.contentEquals(str))) {
            this.Y = false;
        }
        super.P4(str);
        this.f129582s1.f129813c = false;
        if (this.f129584u1 != x8.K0(str)) {
            boolean zK0 = x8.K0(str);
            this.f129584u1 = zK0;
            View view = this.f129605i;
            if (view != null) {
                int i16 = (!zK0 || this.f129604h <= 0) ? 8 : 0;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i16));
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/FTSBaseMainUI", "onSearchChange", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/fts/ui/FTSBaseMainUI", "onSearchChange", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x01e0  */
    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseVoiceSearchUI, com.tencent.mm.plugin.fts.ui.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Q3(int r29, boolean r30) {
        /*
            Method dump skipped, instructions count: 626
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.fts.ui.FTSBaseMainUI.Q3(int, boolean):void");
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseVoiceSearchUI
    public List Q6() {
        ArrayList arrayList = new ArrayList();
        if (this.f129588y1 == null) {
            View viewInflate = getLayoutInflater().inflate(R.layout.bcz, (ViewGroup) null, false);
            this.f129588y1 = viewInflate;
            View viewFindViewById = viewInflate.findViewById(R.id.mdo);
            this.f129589z1 = viewFindViewById;
            viewFindViewById.setOnClickListener(new l0(this));
            this.A1 = this.f129588y1.findViewById(R.id.mdn);
            this.B1 = (TextView) this.f129588y1.findViewById(R.id.mdq);
        }
        arrayList.add(this.f129588y1);
        if (!((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
            ps2.b0 b0Var = (ps2.b0) d05.z.f207384a.a(this).a(ps2.b0.class);
            ListView parentView = this.V;
            b0Var.getClass();
            kotlin.jvm.internal.o.g(parentView, "parentView");
            if (b0Var.f330518q == null) {
                View viewInflate2 = LayoutInflater.from(this).inflate(R.layout.bcw, (ViewGroup) parentView, false);
                hl.w wVar = new hl.w(viewInflate2);
                b0Var.f330518q = wVar;
                if (wVar.f263021d == null) {
                    wVar.f263021d = (WeImageView) viewInflate2.findViewById(R.id.tro);
                }
                WeImageView weImageView = wVar.f263021d;
                if (qy1.d.g().l("clicfg_android_use_search_global_sug_feedback", false, true, true)) {
                    if (weImageView != null) {
                        weImageView.setVisibility(0);
                    }
                    if (weImageView != null) {
                        weImageView.setOnClickListener(new ps2.w(b0Var));
                    }
                } else if (weImageView != null) {
                    weImageView.setVisibility(8);
                }
            }
            hl.w wVar2 = b0Var.f330518q;
            View view = wVar2 != null ? wVar2.f263018a : null;
            if (view != null) {
                arrayList.add(view);
            }
        }
        if (this.C1 == null) {
            View viewInflate3 = getLayoutInflater().inflate(R.layout.bcc, (ViewGroup) null, false);
            this.C1 = viewInflate3;
            this.D1 = viewInflate3.findViewById(R.id.im7);
        }
        arrayList.add(this.C1);
        return arrayList;
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseVoiceSearchUI
    public void V6() {
        int intExtra = getIntent().getIntExtra("from_tab_index", -1);
        if (intExtra == 0) {
            this.f129581r1 = 1;
            return;
        }
        if (intExtra == 1) {
            this.f129581r1 = 2;
            return;
        }
        if (intExtra == 2) {
            this.f129581r1 = 3;
        } else if (intExtra != 3) {
            this.f129581r1 = 0;
        } else {
            this.f129581r1 = 4;
        }
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseVoiceSearchUI
    public void X6() throws Resources.NotFoundException {
        super.X6();
        getStateCenter().v(new os2.e(true));
        if (!isFinishing()) {
            l7(Boolean.TRUE);
        }
        View view = this.D1;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/FTSBaseMainUI", "setEmptyQueryView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fts/ui/FTSBaseMainUI", "setEmptyQueryView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseVoiceSearchUI
    public void Y6() throws Resources.NotFoundException {
        super.Y6();
        k7();
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseVoiceSearchUI
    public void Z6() {
        View view = this.D1;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/FTSBaseMainUI", "setFooterViewGone", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fts/ui/FTSBaseMainUI", "setFooterViewGone", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseVoiceSearchUI
    public void a7() {
        View view = this.D1;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/FTSBaseMainUI", "setFooterViewVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fts/ui/FTSBaseMainUI", "setFooterViewVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseVoiceSearchUI
    public void c7() throws Resources.NotFoundException {
        super.c7();
        k7();
        View view = this.D1;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/FTSBaseMainUI", "setNoResultView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fts/ui/FTSBaseMainUI", "setNoResultView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.V.setVisibility(0);
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseVoiceSearchUI
    public void d7() throws Resources.NotFoundException {
        k7();
        View view = this.D1;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/FTSBaseMainUI", "setSearchLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fts/ui/FTSBaseMainUI", "setSearchLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseVoiceSearchUI
    public void e7(String str) {
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(com.tencent.mm.sdk.platformtools.a3.f181960a);
        r1Var.g(str);
        r1Var.a(true);
        r1Var.c(null, null);
        r1Var.o();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00d5  */
    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseVoiceSearchUI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f7() {
        /*
            Method dump skipped, instructions count: 345
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.fts.ui.FTSBaseMainUI.f7():void");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        x3.i(new k0(this), !getController().L() ? 0 : 100);
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseVoiceSearchUI
    public void g7() {
        super.g7();
        this.H1 = 1;
        getStateCenter().v(new tc0.m(R6(), es2.p.f223688d));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bcf;
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseVoiceSearchUI, com.tencent.mm.ui.tools.j7
    public boolean h5(String str) {
        super.h5(str);
        if (!this.f129582s1.f129813c || TextUtils.isEmpty(R6()) || mh4.l2.l()) {
            return false;
        }
        f2 f2Var = this.f129587x1;
        f2Var.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = f2Var.f129743q.iterator();
        while (it.hasNext()) {
            arrayList.addAll(((is2.k) it.next()).h());
        }
        if (arrayList.size() == 0 && TextUtils.isEmpty(this.B1.getText())) {
            localSearchComfirmActionStruct localsearchcomfirmactionstruct = new localSearchComfirmActionStruct();
            localsearchcomfirmactionstruct.f60215d = 1L;
            localsearchcomfirmactionstruct.f60216e = 1L;
            localsearchcomfirmactionstruct.f60217f = localsearchcomfirmactionstruct.b("query", R6(), true);
            localsearchcomfirmactionstruct.k();
            return false;
        }
        localSearchComfirmActionStruct localsearchcomfirmactionstruct2 = new localSearchComfirmActionStruct();
        localsearchcomfirmactionstruct2.f60215d = 1L;
        localsearchcomfirmactionstruct2.f60216e = 2L;
        localsearchcomfirmactionstruct2.f60217f = localsearchcomfirmactionstruct2.b("query", R6(), true);
        localsearchcomfirmactionstruct2.k();
        return false;
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseVoiceSearchUI
    public void h7() {
        if (x8.K0(R6())) {
            return;
        }
        getStateCenter().v(new tc0.b(R6(), es2.p.f223688d, true, false));
    }

    public final void k7() throws Resources.NotFoundException {
        getStateCenter().v(new os2.e(false));
        if (isFinishing()) {
            return;
        }
        l7(Boolean.FALSE);
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(this).a(ns2.g.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        ns2.g gVar = (ns2.g) c1VarA;
        com.tencent.mm.plugin.fts.ui.widget.n nVar = gVar.f314031e;
        if (nVar != null) {
            nVar.p();
        }
        com.tencent.mm.plugin.fts.ui.widget.n nVar2 = gVar.f314031e;
        if (nVar2 != null) {
            nVar2.m(gVar.getResources().getDimensionPixelSize(R.dimen.cn));
        }
    }

    public void l7(Boolean bool) throws Resources.NotFoundException {
        boolean zBooleanValue = bool.booleanValue();
        if (isFinishing()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FTS.FTSMainUI", "[fts] setFTSBackgroundColorKt in isFinishing", null);
            return;
        }
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(this).a(ns2.g.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        if (!((ns2.g) c1VarA).O3()) {
            int color = getResources().getColor(R.color.a07);
            View viewFindViewById = findViewById(R.id.t75);
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundColor(color);
            }
            View viewFindViewById2 = findViewById(R.id.mfg);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setBackgroundColor(color);
            }
            setActionbarColor(color);
            return;
        }
        int color2 = getResources().getColor(R.color.aii);
        View viewFindViewById3 = findViewById(R.id.tbc);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setBackgroundColor(color2);
        }
        setActionbarColor(color2);
        if (!zBooleanValue) {
            color2 = getResources().getColor(R.color.aij);
        }
        View viewFindViewById4 = findViewById(R.id.t75);
        if (viewFindViewById4 != null) {
            viewFindViewById4.setBackgroundColor(color2);
        }
        p55.j bounceView = getBounceView();
        if (bounceView != null) {
            bounceView.setBgColor(color2);
        }
        setNavigationbarColor(color2);
        this.U.f197220m = true;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseVoiceSearchUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException, Resources.NotFoundException, UnsupportedEncodingException {
        super.onCreate(bundle);
        Object bounceView = getBounceView();
        if (bounceView != null) {
            ((NestedBounceView) bounceView).f(new f0(this));
        }
        this.U.q(getString(R.string.y8));
        com.tencent.mm.ui.tools.v2 v2Var = this.U.f197215h;
        if (v2Var != null) {
            v2Var.setImeScene(4);
        }
        l7(Boolean.TRUE);
        hideActionbarLine();
        es2.p.f223687c = es2.n.g(3);
        int i16 = this.f129581r1;
        String strP3 = ns2.g.M3(getContext()).P3();
        if (!m2.d(1L)) {
            UniverSearchStruct univerSearchStruct = new UniverSearchStruct();
            univerSearchStruct.f58502d = i16;
            univerSearchStruct.f58537z = univerSearchStruct.b("UniSearchId", String.valueOf(es2.p.f223687c), true);
            univerSearchStruct.f58504e = 1L;
            univerSearchStruct.H = 1L;
            univerSearchStruct.Y = es2.p.f223687c;
            univerSearchStruct.f58515j0 = kc.c();
            univerSearchStruct.f58527p0 = univerSearchStruct.b("extInfo", strP3, true);
            univerSearchStruct.k();
        }
        if (((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ia() == null) {
            finish();
            return;
        }
        ((com.tencent.mm.plugin.fts.n) ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ia()).f129535c = true;
        mh4.i2.f(null, 3, 0L, null, false);
        this.f129585v1.alive();
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseVoiceSearchUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, androidx.activity.ComponentActivity, android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        com.tencent.mm.plugin.fts.ui.widget.u0 u0Var = this.U;
        g0 g0Var = new g0(this);
        com.tencent.mm.ui.tools.v2 v2Var = u0Var.f197215h;
        if (v2Var != null) {
            v2Var.setFocusChangeListener(g0Var);
        }
        if ((com.tencent.mm.sdk.platformtools.k2.j() || com.tencent.mm.sdk.platformtools.k2.d().equals("en")) && e3.f()) {
            this.U.f129984u = new h0(this);
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseVoiceSearchUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        ((rd5.t0) rd5.t0.f344539d).A("FTSMainUI.GetLocation");
        ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
        ru0.p.d().k(this);
        if (((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ia() != null) {
            ((com.tencent.mm.plugin.fts.n) ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ia()).b();
        }
        es2.p.f223689e = "";
        f2 f2Var = this.f129587x1;
        if (f2Var != null) {
            f2Var.f129720p = null;
        }
        this.f129585v1.dead();
        super.onDestroy();
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSMainUI", "onGetLocation %b %f|%f", Boolean.valueOf(z16), Float.valueOf(f16), Float.valueOf(f17));
        ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
        ru0.p.d().k(this);
        return false;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 0 || keyEvent.getKeyCode() != 66) {
            if (keyEvent.getAction() != 0 || keyEvent.getKeyCode() != 4) {
                return false;
            }
            onBackPressed();
            return false;
        }
        if (!this.f129582s1.f129813c || this.f129587x1.f129714g != 0 || x8.K0(R6())) {
            return false;
        }
        getStateCenter().v(new tc0.b(R6(), es2.p.f223688d, this.Y, true));
        return false;
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseVoiceSearchUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        UpdateSearchIndexAtOnceEvent updateSearchIndexAtOnceEvent = new UpdateSearchIndexAtOnceEvent();
        updateSearchIndexAtOnceEvent.f52264g.f212357a = 0L;
        updateSearchIndexAtOnceEvent.e();
        if (!x8.K0(null)) {
            this.f129623y0 = null;
        }
        mh4.l2.o();
        ((sb0.w1) ((mh4.v0) bv4.n0.c(mh4.v0.class))).Fa(3, 0);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        hideVKB();
        super.onStop();
    }
}
