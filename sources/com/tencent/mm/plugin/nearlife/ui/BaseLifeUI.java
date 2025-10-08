package com.tencent.mm.plugin.nearlife.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.BackwardSupportUtil$ExifHelper$LatLongData;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.MMLoadMoreListView;
import com.tencent.mm.ui.tools.k7;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import nt0.n8;
import rg0.j1;
import vn.w0;
import wq4.nh5;
import wq4.rv3;
import yt4.e1;
import yt4.h0;

/* loaded from: classes13.dex */
public abstract class BaseLifeUI extends BaseMvvmActivity implements u0 {
    public static final /* synthetic */ int V = 0;
    public long A;
    public long B;
    public long C;
    public int D;
    public boolean E;
    public boolean F;
    public String G;
    public String H;
    public k7 I;

    /* renamed from: J */
    public boolean f143403J;
    public boolean K;
    public boolean L;
    public int M;
    public boolean N;
    public int P;
    public int Q;
    public boolean R;
    public boolean S;
    public final View.OnClickListener T;
    public final ru0.c U;

    /* renamed from: e */
    public MMLoadMoreListView f143404e;

    /* renamed from: f */
    public View f143405f;

    /* renamed from: g */
    public NearLifeErrorContent f143406g;

    /* renamed from: h */
    public a f143407h;

    /* renamed from: i */
    public a f143408i;

    /* renamed from: m */
    public View f143409m;

    /* renamed from: n */
    public TextView f143410n;

    /* renamed from: o */
    public TextView f143411o;

    /* renamed from: p */
    public String f143412p = "";

    /* renamed from: q */
    public final ru0.e f143413q;

    /* renamed from: r */
    public vb3.k f143414r;

    /* renamed from: s */
    public int f143415s;

    /* renamed from: t */
    public List f143416t;

    /* renamed from: u */
    public rv3 f143417u;

    /* renamed from: v */
    public float f143418v;

    /* renamed from: w */
    public float f143419w;

    /* renamed from: x */
    public int f143420x;

    /* renamed from: y */
    public float f143421y;

    /* renamed from: z */
    public boolean f143422z;

    public BaseLifeUI() {
        ((n20.e) ((o20.g) n0.c(o20.g.class))).getClass();
        this.f143413q = ru0.p.d();
        this.f143417u = null;
        this.f143418v = 0.0f;
        this.f143419w = 0.0f;
        this.f143420x = 0;
        this.f143421y = 0.0f;
        this.f143422z = true;
        this.A = -1L;
        this.B = -1L;
        this.C = -1L;
        this.D = 0;
        this.E = false;
        this.F = false;
        this.G = "";
        this.H = "";
        this.f143403J = false;
        this.K = false;
        this.L = false;
        this.M = 0;
        this.N = false;
        this.P = 1;
        this.Q = -1;
        this.R = true;
        this.T = new b(this);
        this.U = new j(this);
    }

    public static void L6(BaseLifeUI baseLifeUI, a aVar) {
        rv3 rv3Var;
        if (baseLifeUI.f143417u == null) {
            m2.e("MicroMsg.BaseLifeUI", "location is null", null);
            return;
        }
        HashMap map = new HashMap();
        ((ArrayList) baseLifeUI.f143416t).clear();
        if (aVar.f143484q && (rv3Var = baseLifeUI.f143417u) != null) {
            ((ArrayList) baseLifeUI.f143416t).add(rv3Var);
            rv3 rv3Var2 = baseLifeUI.f143417u;
            map.put(new BackwardSupportUtil$ExifHelper$LatLongData(rv3Var2.f409328e, rv3Var2.f409327d), 1);
        }
        Iterator it = aVar.f143479i.iterator();
        while (it.hasNext()) {
            BackwardSupportUtil$ExifHelper$LatLongData backwardSupportUtil$ExifHelper$LatLongData = (BackwardSupportUtil$ExifHelper$LatLongData) it.next();
            if (!map.containsKey(backwardSupportUtil$ExifHelper$LatLongData)) {
                rv3 rv3Var3 = new rv3();
                rv3Var3.f409331h = "";
                rv3Var3.f409332i = 0;
                rv3Var3.f409328e = backwardSupportUtil$ExifHelper$LatLongData.f181919d;
                rv3Var3.f409327d = backwardSupportUtil$ExifHelper$LatLongData.f181920e;
                rv3Var3.f409330g = "";
                rv3Var3.f409329f = 0;
                ((ArrayList) baseLifeUI.f143416t).add(rv3Var3);
                map.put(backwardSupportUtil$ExifHelper$LatLongData, 1);
            }
        }
        baseLifeUI.f143414r = null;
        baseLifeUI.f143415s = -1;
        m2.j("MicroMsg.BaseLifeUI", "list size:" + ((ArrayList) baseLifeUI.f143416t).size() + " show curpos: " + aVar.f143484q, null);
    }

    public boolean M6() {
        return true;
    }

    public final void N6(int i16) {
        this.f143404e.removeFooterView(this.f143405f);
        this.f143404e.removeFooterView(this.f143409m);
        MMLoadMoreListView mMLoadMoreListView = this.f143404e;
        mMLoadMoreListView.removeFooterView(mMLoadMoreListView.f185895d);
        View view = this.f143409m;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/nearlife/ui/BaseLifeUI", "creaetPoiVisble", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/nearlife/ui/BaseLifeUI", "creaetPoiVisble", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f143410n.setVisibility(i16);
        this.f143411o.setVisibility(i16);
        if (i16 == 0) {
            this.f143404e.addFooterView(this.f143409m);
            return;
        }
        MMLoadMoreListView mMLoadMoreListView2 = this.f143404e;
        if (mMLoadMoreListView2.f185895d == null) {
            mMLoadMoreListView2.f();
        }
        try {
            mMLoadMoreListView2.removeFooterView(mMLoadMoreListView2.f185895d);
            mMLoadMoreListView2.addFooterView(mMLoadMoreListView2.f185895d);
        } catch (Exception unused) {
        }
        this.f143404e.addFooterView(this.f143405f);
    }

    public abstract a O6();

    public abstract a P6();

    public void Q6(int i16, boolean z16, String str, boolean z17) {
        int i17;
        String str2;
        String str3;
        String str4;
        String str5 = "";
        String str6 = (str == null || !str.startsWith("mm_")) ? str : "";
        if (i16 >= 0) {
            i17 = z16 ? z17 ? 43 : 3 : z17 ? 41 : 1;
            if (this.F) {
                g0 g0Var = g0.INSTANCE;
                Object[] objArr = new Object[1];
                objArr[0] = Integer.valueOf(z16 ? 5 : 4);
                g0Var.c(11139, objArr);
            }
            if (z16) {
                str4 = this.f143408i.getItem(i16).f380844a;
                if (this.f143408i.getCount() >= 1) {
                    str5 = this.f143408i.getItem(1).f380851h;
                }
            } else {
                str4 = this.f143407h.getItem(i16).f380844a;
                if (this.f143407h.getCount() >= 1) {
                    str5 = this.f143407h.getItem(1).f380851h;
                }
            }
            if (x8.K0(str5)) {
                str5 = this.H;
            }
            str2 = str4;
            str3 = str5;
        } else {
            if (!this.E) {
                i = z17 ? 42 : 2;
            } else if (z17) {
                i = 44;
            }
            i17 = i;
            str2 = "";
            str3 = str2;
        }
        rv3 rv3Var = this.f143417u;
        g0.INSTANCE.c(11135, Integer.valueOf(i17), Integer.valueOf(i16 + 1), Long.valueOf(this.A), Long.valueOf(this.C), Long.valueOf(System.currentTimeMillis()), Long.valueOf(this.B), Integer.valueOf(this.D), rv3Var == null ? "null/null" : String.format("%f/%f", Float.valueOf(rv3Var.f409328e), Float.valueOf(this.f143417u.f409327d)), str6, Integer.valueOf(this.Q), str2, w0.g(true), 0, 0, 0, "", 0, str3);
    }

    public abstract void R6(double d16, double d17);

    public abstract void S6(double d16, double d17);

    public void T6() {
        View viewInflate = View.inflate(this, R.layout.a39, null);
        this.f143409m = viewInflate;
        this.f143410n = (TextView) viewInflate.findViewById(R.id.olz);
        this.f143411o = (TextView) this.f143409m.findViewById(R.id.oly);
        this.f143409m.setOnClickListener(this.T);
        View viewInflate2 = View.inflate(this, R.layout.c_b, null);
        this.f143405f = viewInflate2;
        this.f143404e.addFooterView(viewInflate2);
        View view = this.f143405f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/nearlife/ui/BaseLifeUI", "preAddHeader", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/nearlife/ui/BaseLifeUI", "preAddHeader", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean U6(boolean z16) {
        byte b16;
        if (this.f143414r != null) {
            return false;
        }
        int size = ((ArrayList) this.f143416t).size() - 1;
        int i16 = this.f143415s;
        nh5 nh5Var = null;
        if (size <= i16) {
            this.f143415s = -1;
            m2.j("MicroMsg.BaseLifeUI", "index inc to end, ret", null);
            return false;
        }
        int i17 = i16 + 1;
        this.f143415s = i17;
        rv3 rv3Var = (rv3) ((ArrayList) this.f143416t).get(i17);
        if (this.f143415s == 0) {
            this.D++;
        }
        if ((this.f143403J ? this.f143408i.g(new BackwardSupportUtil$ExifHelper$LatLongData(rv3Var.f409328e, rv3Var.f409327d)) : this.f143407h.g(new BackwardSupportUtil$ExifHelper$LatLongData(rv3Var.f409328e, rv3Var.f409327d))) <= 0) {
            return U6(z16);
        }
        if (this.f143403J) {
            a aVar = this.f143408i;
            BackwardSupportUtil$ExifHelper$LatLongData backwardSupportUtil$ExifHelper$LatLongData = new BackwardSupportUtil$ExifHelper$LatLongData(rv3Var.f409328e, rv3Var.f409327d);
            HashMap map = (HashMap) aVar.f143480m;
            if (map.containsKey(backwardSupportUtil$ExifHelper$LatLongData)) {
                nh5Var = (nh5) map.get(backwardSupportUtil$ExifHelper$LatLongData);
            }
        } else {
            a aVar2 = this.f143407h;
            BackwardSupportUtil$ExifHelper$LatLongData backwardSupportUtil$ExifHelper$LatLongData2 = new BackwardSupportUtil$ExifHelper$LatLongData(rv3Var.f409328e, rv3Var.f409327d);
            HashMap map2 = (HashMap) aVar2.f143480m;
            if (map2.containsKey(backwardSupportUtil$ExifHelper$LatLongData2)) {
                nh5Var = (nh5) map2.get(backwardSupportUtil$ExifHelper$LatLongData2);
            }
        }
        nh5 nh5Var2 = nh5Var;
        boolean z17 = this.f143403J;
        Vector vector = vb3.k.f380861p;
        String str = (z17 ? 1 : 0) + "";
        Vector vector2 = vb3.k.f380861p;
        if (vector2.contains(str)) {
            b16 = false;
        } else {
            vector2.add(str);
            b16 = true;
        }
        if (b16 != true) {
            this.f143415s = -1;
            return false;
        }
        if (-1 == this.A) {
            this.A = System.currentTimeMillis();
        }
        this.f143414r = new vb3.k(z17 ? 1 : 0, this.M, rv3Var.f409327d, rv3Var.f409328e, rv3Var.f409329f, rv3Var.f409332i, rv3Var.f409330g, rv3Var.f409331h, nh5Var2, this.f143403J ? this.f143408i.f143485r : "", this.Q, z16, false, this.N);
        n8.e().g(this.f143414r);
        m2.j("MicroMsg.BaseLifeUI", "start get lbs life list, index:%d, lat:%f, long:%f", Integer.valueOf(this.f143415s), Float.valueOf(rv3Var.f409328e), Float.valueOf(rv3Var.f409327d));
        return true;
    }

    public final void V6() {
        if (!this.f143403J) {
            m2.j("MicroMsg.BaseLifeUI", "is not Search mode pass createpoi", null);
            return;
        }
        if (M6()) {
            boolean z16 = true;
            try {
                int iIntValue = Integer.valueOf(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("POICreateForbiden")).intValue();
                m2.j("MicroMsg.BaseLifeUI", "getDynamicConfig createpoi %d", Integer.valueOf(iIntValue));
                if (iIntValue == 1) {
                    return;
                }
            } catch (Exception unused) {
            }
            a aVar = this.f143408i;
            String str = aVar.f143485r;
            aVar.getClass();
            String strTrim = str.trim();
            Iterator it = aVar.f143477g.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z16 = false;
                    break;
                }
                vb3.i iVar = (vb3.i) it.next();
                if (!x8.K0(iVar.f380846c) && strTrim.equals(iVar.f380846c.trim())) {
                    break;
                }
            }
            if (z16) {
                N6(8);
            } else {
                this.f143410n.setText(String.format(getResources().getString(R.string.h9j), this.f143408i.f143485r));
                N6(0);
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c5y;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        MMLoadMoreListView mMLoadMoreListView = (MMLoadMoreListView) findViewById(R.id.k5a);
        this.f143404e = mMLoadMoreListView;
        mMLoadMoreListView.setFooterTips(getString(this.N ? R.string.m22 : R.string.h5t));
        this.f143406g = (NearLifeErrorContent) findViewById(R.id.k5_);
        T6();
        this.f143407h = O6();
        this.f143408i = P6();
        this.f143404e.setAdapter((ListAdapter) this.f143407h);
        this.f143406g.setListView(this.f143404e);
        this.f143407h.notifyDataSetChanged();
        setBackBtn(new c(this));
        setToTop(new d(this));
        k7 k7Var = new k7(true, true);
        this.I = k7Var;
        k7Var.f197216i = new f(this);
        this.f143404e.setOnLoadMoreListener(new g(this));
        this.f143404e.g();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i17 == -1 && i16 == 1) {
            setResult(-1, intent);
            finish();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.R = getIntent().getBooleanExtra("poi_show_none", true);
        this.Q = (int) (System.currentTimeMillis() / 1000);
        vb3.k.f380861p.clear();
        n8.e().a(603, this);
        this.M = getIntent().getIntExtra("near_life_scene", 0);
        this.H = getIntent().getStringExtra("request_id");
        this.N = getIntent().getBooleanExtra("search_all", false);
        this.f143416t = new ArrayList();
        initView();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        n8.e().s(603, this);
        super.onDestroy();
        ru0.e eVar = this.f143413q;
        if (eVar != null) {
            ((ru0.p) eVar).k(this.U);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ((ru0.p) this.f143413q).k(this.U);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        ru0.e eVar;
        super.onResume();
        this.f143407h.notifyDataSetChanged();
        this.f143404e.c();
        if (((e1) ((yt4.n0) n0.c(yt4.n0.class))).ma(h0.LOCAION, new h(this)) || (eVar = this.f143413q) == null) {
            return;
        }
        ((ru0.p) eVar).j(this.U, true, false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:225:0x0280  */
    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r22, int r23, java.lang.String r24, com.tencent.mm.modelbase.n1 r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 928
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.nearlife.ui.BaseLifeUI.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }
}
