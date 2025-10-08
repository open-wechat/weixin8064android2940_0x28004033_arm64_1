package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.GalleryPhotoInfoEvent;
import com.tencent.mm.plugin.sns.config.RCSnsCmtEmoFooterHeight;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class SnsWsFoldDetailUI extends MMActivity implements q4, com.tencent.mm.modelbase.u0 {
    public static final /* synthetic */ int E = 0;
    public uy3.b A;

    /* renamed from: s */
    public com.tencent.mm.storage.d3 f157909s;

    /* renamed from: t */
    public Map f157910t;

    /* renamed from: u */
    public Map f157911u;

    /* renamed from: v */
    public List f157912v;

    /* renamed from: w */
    public TextView f157913w;

    /* renamed from: x */
    public View f157914x;

    /* renamed from: y */
    public View f157915y;

    /* renamed from: e */
    public ListView f157898e = null;

    /* renamed from: f */
    public ProgressBar f157899f = null;

    /* renamed from: g */
    public fy3.i0 f157900g = null;

    /* renamed from: h */
    public com.tencent.mm.storage.h7 f157901h = null;

    /* renamed from: i */
    public l1 f157902i = null;

    /* renamed from: m */
    public long f157903m = 0;

    /* renamed from: n */
    public long f157904n = 0;

    /* renamed from: o */
    public long f157905o = 0;

    /* renamed from: p */
    public String f157906p = "";

    /* renamed from: q */
    public final List f157907q = new ArrayList();

    /* renamed from: r */
    public String f157908r = "";

    /* renamed from: z */
    public boolean f157916z = false;
    public final mt3.a1 B = new mt3.a1(this, 0);
    public final bw C = new bw();
    public final IListener D = new IListener<GalleryPhotoInfoEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI.1
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1036677180;
        }

        /* JADX WARN: Removed duplicated region for block: B:81:0x00ed  */
        @Override // com.tencent.mm.sdk.event.IListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean callback(com.tencent.mm.sdk.event.IEvent r14) {
            /*
                Method dump skipped, instructions count: 249
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI.AnonymousClass1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
        }
    };

    /* renamed from: com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI$1 */
    public class AnonymousClass1 extends IListener<GalleryPhotoInfoEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1036677180;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent v16) {
            /*
                Method dump skipped, instructions count: 249
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI.AnonymousClass1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
        }
    }

    @Override // com.tencent.mm.plugin.sns.ui.q4
    public boolean F5(View view) {
        SnsMethodCalculate.markStartTimeMs("addCommentView", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
        boolean zA = this.f157902i.f159704s.a(view);
        SnsMethodCalculate.markEndTimeMs("addCommentView", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
        return zA;
    }

    public final void K6() {
        SnsMethodCalculate.markStartTimeMs("setUnfoldFooterView", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
        if (this.f157913w != null && this.f157914x != null && this.f157915y != null) {
            String string = getString(R.string.ji4);
            com.tencent.mm.storage.d3 d3Var = this.f157909s;
            if (d3Var != null) {
                int i16 = d3Var.I;
                if (i16 == 1) {
                    string = getString(R.string.ji3);
                } else if (i16 == 2) {
                    string = getString(R.string.ji2);
                }
            }
            this.f157913w.setText(string);
            this.f157913w.setTextColor(getResources().getColor(R.color.tk));
            View view = this.f157914x;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsWsFoldDetailUI", "setUnfoldFooterView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/SnsWsFoldDetailUI", "setUnfoldFooterView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f157915y;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/SnsWsFoldDetailUI", "setUnfoldFooterView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/SnsWsFoldDetailUI", "setUnfoldFooterView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f157913w.setOnClickListener(null);
        }
        SnsMethodCalculate.markEndTimeMs("setUnfoldFooterView", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.q4
    public boolean d1() {
        SnsMethodCalculate.markStartTimeMs("removeCommentView", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
        boolean zD = this.f157902i.f159704s.d();
        SnsMethodCalculate.markEndTimeMs("removeCommentView", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
        return zD;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
        return R.layout.cv0;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int keyboardState() {
        SnsMethodCalculate.markStartTimeMs("keyboardState", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
        uy3.b bVar = this.A;
        if (bVar == null || !bVar.b()) {
            int iKeyboardState = super.keyboardState();
            SnsMethodCalculate.markEndTimeMs("keyboardState", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
            return iKeyboardState;
        }
        uy3.b bVar2 = this.A;
        bVar2.getClass();
        SnsMethodCalculate.markStartTimeMs("getDelegateKeyBoardState", "com.tencent.mm.plugin.sns.ui.helper.SnsCommentAdjustNothingKeyboardStateDelegate");
        int i16 = bVar2.f376911g;
        SnsMethodCalculate.markEndTimeMs("getDelegateKeyBoardState", "com.tencent.mm.plugin.sns.ui.helper.SnsCommentAdjustNothingKeyboardStateDelegate");
        SnsMethodCalculate.markEndTimeMs("keyboardState", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
        return i16;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
        super.onActivityResult(i16, i17, intent);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsWsFoldDetailUI", "on ActivityResult, requestCode %d, resultCode %d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 == 26) {
            this.f157902i.f159697l.G(i17, intent);
        }
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
        qo4.l1.f(this);
        super.onCreate(bundle);
        boolean zNa = true;
        com.tencent.mm.ui.t0.a(this, true);
        SnsMethodCalculate.markStartTimeMs("initData", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
        this.f157916z = false;
        this.f157903m = getIntent().getLongExtra("key_ws_group_id", 0L);
        this.f157904n = getIntent().getLongExtra("key_ws_detail_max_id", 0L);
        this.f157905o = getIntent().getLongExtra("key_ws_detail_min_id", 0L);
        this.f157906p = getIntent().getStringExtra("key_ws_detail_username");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsWsFoldDetailUI", "groupId:%s", Long.valueOf(this.f157903m));
        ArrayList<String> stringArrayListExtra = getIntent().getStringArrayListExtra("key_ws_str_sns_id_list");
        boolean zL0 = com.tencent.mm.sdk.platformtools.x8.L0(stringArrayListExtra);
        List list = this.f157907q;
        if (!zL0) {
            for (String str : stringArrayListExtra) {
                long jE0 = pw3.x0.E0(str);
                ((ArrayList) list).add(Long.valueOf(jE0));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsWsFoldDetailUI", "snsId:%s-%s", str, Long.valueOf(jE0));
            }
        }
        rg0.j1.i();
        com.tencent.mm.storage.o3 o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa();
        this.f157901h = o3VarFa;
        if (o3VarFa != null) {
            this.f157909s = o3VarFa.n(this.f157906p, true);
        }
        this.f157908r = com.tencent.mm.plugin.sns.model.l4.lb();
        this.f157910t = new HashMap();
        this.f157911u = new HashMap();
        this.f157912v = new ArrayList();
        SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
        SnsMethodCalculate.markStartTimeMs("initActionBar", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
        setMMTitle(R.string.jhz);
        setActionbarColor(getContext().getResources().getColor(R.color.a07));
        setBackBtn(new cw(this), R.raw.actionbar_icon_dark_back);
        SnsMethodCalculate.markEndTimeMs("initActionBar", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
        SnsMethodCalculate.markStartTimeMs("initViews", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
        xy xyVar = new xy(this);
        this.f157902i = xyVar;
        xyVar.f159698m = (FrameLayout) findViewById(R.id.nd2);
        this.f157902i.f159700o = new mh(this);
        this.f157902i.l(this.B);
        this.f157898e = (ListView) findViewById(R.id.ncz);
        this.f157899f = (ProgressBar) findViewById(R.id.nd0);
        ListView listView = this.f157898e;
        l1 l1Var = this.f157902i;
        fy3.i0 i0Var = new fy3.i0(this, listView, l1Var.f159709x, l1Var, 10, com.tencent.mm.plugin.sns.model.l4.lb(), null);
        this.f157900g = i0Var;
        this.f157898e.setAdapter((ListAdapter) i0Var);
        this.f157902i.f159706u = new ex3.b(this, this.f157900g.a().f160248f, this.f157902i.f159698m, null);
        l1 l1Var2 = this.f157902i;
        com.tencent.mm.plugin.sns.ui.listener.i iVar = this.f157900g.a().f160248f;
        l1 l1Var3 = this.f157902i;
        l1Var2.f159705t = new j(this, iVar, l1Var3.f159698m, null, l1Var3.f159706u);
        this.f157902i.f159708w = new iy(this, this.f157900g.a().f160248f, this.f157902i.f159698m, null);
        this.f157902i.f159707v = new m7(this, this.f157900g.a().f160248f, this.f157902i.f159698m, (View) null);
        this.f157902i.f159704s = new dy(this, this.f157900g.a(), this.f157902i.f159698m, null);
        this.f157902i.f159696k = this.f157900g.a();
        this.f157902i.f159697l = (SnsCommentFooter) findViewById(R.id.c76);
        this.f157902i.f159697l.setEnlargeEmoticonSmileyHeight(qy1.d.g().c(new RCSnsCmtEmoFooterHeight()) == 1);
        this.f157902i.f159697l.setUseTransAniToLargeFooter(false);
        this.A = new uy3.b(this, this.f157902i.f159697l);
        l1 l1Var4 = this.f157902i;
        ListView listView2 = this.f157898e;
        l1Var4.f159687b = listView2;
        l1Var4.f159699n = new hy(listView2, l1Var4.f159697l);
        SnsMethodCalculate.markStartTimeMs("setFooterView", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
        if (this.f157898e == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsWsFoldDetailUI", "updateFooterView listview error", null);
            SnsMethodCalculate.markEndTimeMs("setFooterView", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
        } else {
            boolean zNa2 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_sns_ws_unfold_enable, false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsWsFoldDetailUI", "setUnfoldBtn enable%s", Boolean.valueOf(zNa2));
            if (zNa2) {
                View viewInflate = getLayoutInflater().inflate(R.layout.cuz, (ViewGroup) null);
                viewInflate.setMinimumHeight(is4.a.h(getContext(), R.dimen.c1));
                this.f157913w = (TextView) viewInflate.findViewById(R.id.ncc);
                this.f157914x = viewInflate.findViewById(R.id.i09);
                this.f157915y = viewInflate.findViewById(R.id.m3u);
                e8 e8VarCb = com.tencent.mm.plugin.sns.model.l4.cb();
                String str2 = this.f157906p;
                e8VarCb.getClass();
                SnsMethodCalculate.markStartTimeMs("isUnfold", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
                boolean zContains = e8VarCb.f158468m.contains(str2);
                SnsMethodCalculate.markEndTimeMs("isUnfold", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
                if (zContains) {
                    K6();
                } else {
                    String string = getString(R.string.ji9);
                    com.tencent.mm.storage.d3 d3Var = this.f157909s;
                    if (d3Var != null) {
                        int i16 = d3Var.I;
                        if (i16 == 1) {
                            string = getString(R.string.ji1);
                        } else if (i16 == 2) {
                            string = getString(R.string.ji0);
                        }
                    }
                    this.f157913w.setText(string);
                    this.f157913w.setTextColor(getResources().getColor(R.color.a5));
                    View view = this.f157914x;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsWsFoldDetailUI", "setFooterView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/SnsWsFoldDetailUI", "setFooterView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View view2 = this.f157915y;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/SnsWsFoldDetailUI", "setFooterView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/SnsWsFoldDetailUI", "setFooterView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    this.f157913w.setOnClickListener(new fw(this));
                }
                this.f157898e.addFooterView(viewInflate);
            }
            SnsMethodCalculate.markEndTimeMs("setFooterView", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
        }
        this.f157898e.setOnTouchListener(new dw(this));
        this.f157898e.setOnScrollListener(new ew(this));
        SnsMethodCalculate.markStartTimeMs("showLoading", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
        this.f157899f.setVisibility(0);
        this.f157898e.setVisibility(8);
        SnsMethodCalculate.markEndTimeMs("showLoading", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
        this.f157900g.d(this);
        SnsMethodCalculate.markStartTimeMs("loadRemoteData", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
        rg0.j1.n().f345592b.g(new com.tencent.mm.plugin.sns.model.l2(list));
        SnsMethodCalculate.markEndTimeMs("loadRemoteData", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
        SnsMethodCalculate.markEndTimeMs("initViews", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
        rg0.j1.n().f345592b.a(5987, this);
        rg0.j1.n().f345592b.a(213, this);
        rg0.j1.n().f345592b.a(218, this);
        rg0.j1.n().f345592b.a(com.tencent.mm.plugin.appbrand.jsapi.bio.face.b.CTRL_INDEX, this);
        qo4.l1.c(this);
        bw bwVar = this.C;
        bwVar.getClass();
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.SnsWsFoldAutoPlayManager");
        zv zvVar = new zv(bwVar);
        yk ykVar = bwVar.f158244a;
        ykVar.getClass();
        SnsMethodCalculate.markStartTimeMs("setListener", "com.tencent.mm.plugin.sns.ui.SnsNetworkMgr");
        ykVar.f161745a = zvVar;
        SnsMethodCalculate.markEndTimeMs("setListener", "com.tencent.mm.plugin.sns.ui.SnsNetworkMgr");
        bwVar.f158245b = z04.b.f440987a.a(ykVar);
        SnsMethodCalculate.markStartTimeMs("getSnsWsFoldAutoPlayConfig", "com.tencent.mm.plugin.sns.model.SnsConfig");
        int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_SNS_WS_FOLD_AUTOPLAY_INT_SYNC, 0);
        if (iR == 0) {
            zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_sns_ws_fold_auto_play, false);
            SnsMethodCalculate.markEndTimeMs("getSnsWsFoldAutoPlayConfig", "com.tencent.mm.plugin.sns.model.SnsConfig");
        } else if (iR != 1) {
            SnsMethodCalculate.markEndTimeMs("getSnsWsFoldAutoPlayConfig", "com.tencent.mm.plugin.sns.model.SnsConfig");
            zNa = false;
        } else {
            SnsMethodCalculate.markEndTimeMs("getSnsWsFoldAutoPlayConfig", "com.tencent.mm.plugin.sns.model.SnsConfig");
        }
        bwVar.f158246c = zNa;
        bwVar.f158247d = getSupportActionBar();
        bwVar.f158248e = this;
        bwVar.f158249f = (int) (getResources().getDisplayMetrics().heightPixels * 0.4d);
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.SnsWsFoldAutoPlayManager");
        this.D.alive();
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
        super.onDestroy();
        this.f157916z = true;
        l1 l1Var = this.f157902i;
        if (l1Var != null) {
            l1Var.c();
        }
        this.f157901h = null;
        ((HashMap) this.f157910t).clear();
        ((HashMap) this.f157911u).clear();
        ((ArrayList) this.f157912v).clear();
        rg0.j1.n().f345592b.s(5987, this);
        rg0.j1.n().f345592b.s(213, this);
        rg0.j1.n().f345592b.s(218, this);
        rg0.j1.n().f345592b.s(com.tencent.mm.plugin.appbrand.jsapi.bio.face.b.CTRL_INDEX, this);
        fy3.i0 i0Var = this.f157900g;
        if (i0Var != null) {
            i0Var.a().getClass();
            SnsMethodCalculate.markStartTimeMs("clearDownloadCallBack", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
            SnsMethodCalculate.markEndTimeMs("clearDownloadCallBack", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        }
        com.tencent.mm.plugin.sns.statistics.l0.f155111l0.S();
        bw bwVar = this.C;
        bwVar.getClass();
        SnsMethodCalculate.markStartTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ui.SnsWsFoldAutoPlayManager");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsWsFoldAutoPlayManager", "onUIDestroy", null);
        bwVar.f158244a.c();
        SnsMethodCalculate.markEndTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ui.SnsWsFoldAutoPlayManager");
        this.D.dead();
        oz3.b0 b0Var = oz3.b0.f323496a;
        SnsMethodCalculate.markStartTimeMs("markExitWsDetail", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
        oz3.b0.f323499d = oz3.b0.f323497b;
        SnsMethodCalculate.markEndTimeMs("markExitWsDetail", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onKeyboardStateChanged() {
        l1 l1Var;
        SnsCommentFooter snsCommentFooter;
        SnsMethodCalculate.markStartTimeMs("onKeyboardStateChanged", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
        super.onKeyboardStateChanged();
        com.tencent.mm.sdk.platformtools.x3.h(new gw(this));
        if (keyboardState() == 2) {
            l1 l1Var2 = this.f157902i;
            if (l1Var2 != null && (snsCommentFooter = l1Var2.f159697l) != null && !snsCommentFooter.u()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsWsFoldDetailUI", "onKeyBoardStateChange find", null);
            }
        } else if (keyboardState() == 1 && (l1Var = this.f157902i) != null) {
            SnsMethodCalculate.markStartTimeMs("onKeyBoardUp", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
            if (l1Var.f159690e) {
                l1Var.f159690e = false;
                l1Var.f159699n.e();
            }
            SnsMethodCalculate.markEndTimeMs("onKeyBoardUp", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
        }
        SnsMethodCalculate.markEndTimeMs("onKeyboardStateChanged", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
        super.onPause();
        this.f157900g.a().u();
        bw bwVar = this.C;
        bwVar.getClass();
        SnsMethodCalculate.markStartTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ui.SnsWsFoldAutoPlayManager");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsWsFoldAutoPlayManager", "onUIPause", null);
        if (bwVar.f158245b && bwVar.f158246c) {
            n04.e0.d().j();
            n04.g.a().c();
        }
        SnsMethodCalculate.markEndTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ui.SnsWsFoldAutoPlayManager");
        uy3.b bVar = this.A;
        if (bVar != null) {
            bVar.a();
        }
        com.tencent.mm.plugin.sns.ui.widget.u1.f161409a.h();
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
        super.onResume();
        this.f157900g.a().v();
        bw bwVar = this.C;
        bwVar.getClass();
        SnsMethodCalculate.markStartTimeMs("onUIResume", "com.tencent.mm.plugin.sns.ui.SnsWsFoldAutoPlayManager");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsWsFoldAutoPlayManager", "onUIResume", null);
        yk ykVar = bwVar.f158244a;
        ykVar.getClass();
        SnsMethodCalculate.markStartTimeMs("onUIResume", "com.tencent.mm.plugin.sns.ui.SnsNetworkMgr");
        ykVar.f161746b = ykVar.b();
        SnsMethodCalculate.markEndTimeMs("onUIResume", "com.tencent.mm.plugin.sns.ui.SnsNetworkMgr");
        SnsMethodCalculate.markEndTimeMs("onUIResume", "com.tencent.mm.plugin.sns.ui.SnsWsFoldAutoPlayManager");
        ListView listView = this.f157898e;
        SnsMethodCalculate.markStartTimeMs("startAutoPlayWithDelay", "com.tencent.mm.plugin.sns.ui.SnsWsFoldAutoPlayManager");
        kotlin.jvm.internal.o.g(listView, "listView");
        listView.postDelayed(new aw(bwVar, listView), 15L);
        SnsMethodCalculate.markEndTimeMs("startAutoPlayWithDelay", "com.tencent.mm.plugin.sns.ui.SnsWsFoldAutoPlayManager");
        uy3.b bVar = this.A;
        if (bVar != null) {
            bVar.c();
        }
        SnsCommentFooter snsCommentFooter = this.f157902i.f159697l;
        if (snsCommentFooter != null) {
            snsCommentFooter.x();
        }
        oz3.b0.f323496a.a();
        com.tencent.mm.plugin.sns.ui.widget.u1.f161409a.c();
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.ui.widget.dialog.r3 r3Var;
        SnsMethodCalculate.markStartTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsWsFoldDetailUI", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str + " type = " + n1Var.getType(), null);
        if (n1Var.getType() == 5987) {
            SnsMethodCalculate.markStartTimeMs("getResp", "com.tencent.mm.plugin.sns.model.NetSceneSnsBatchObjectDetail");
            wq4.xe xeVar = ((com.tencent.mm.plugin.sns.model.l2) n1Var).f154622f;
            SnsMethodCalculate.markEndTimeMs("getResp", "com.tencent.mm.plugin.sns.model.NetSceneSnsBatchObjectDetail");
            if (xeVar != null) {
                LinkedList linkedList = xeVar.f414235d;
                if (!com.tencent.mm.sdk.platformtools.x8.L0(linkedList)) {
                    com.tencent.mm.plugin.sns.model.s5.h("@__batch", 128, linkedList, pw3.x0.B(pw3.x0.t0(((SnsObject) linkedList.getFirst()).Id)));
                }
            }
        }
        if (n1Var.getType() == 218) {
            com.tencent.mm.plugin.sns.model.q2 q2Var = (com.tencent.mm.plugin.sns.model.q2) n1Var;
            if ((q2Var.O() == 1 || q2Var.O() == 6 || q2Var.O() == 4) && (r3Var = this.f157902i.f159710y) != null) {
                r3Var.dismiss();
            }
        }
        fy3.i0 i0Var = this.f157900g;
        if (i0Var != null) {
            i0Var.d(this);
        }
        SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onWindowFocusChanged", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
        super.onWindowFocusChanged(z16);
        uy3.b bVar = this.A;
        if (bVar != null && z16) {
            bVar.c();
        }
        SnsMethodCalculate.markEndTimeMs("onWindowFocusChanged", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI");
    }
}
