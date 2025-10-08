package com.tencent.mm.plugin.component.editor;

import android.app.ProgressDialog;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.l3;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.component.editor.adapter.EditorLinearLayoutManager;
import com.tencent.mm.plugin.mmsight.SightCaptureResult;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import vz1.d2;
import wq4.bm0;
import wq4.zk0;

/* loaded from: classes13.dex */
public abstract class EditorUI extends MMSecDataActivity implements up1.a, sp1.a, vp1.i {
    public static final /* synthetic */ int K = 0;
    public zk0 A;
    public float C;
    public float D;
    public d2 G;

    /* renamed from: e */
    public RecyclerView f91076e;

    /* renamed from: f */
    public np1.b f91077f;

    /* renamed from: g */
    public LinearLayout f91078g;

    /* renamed from: h */
    public yp1.q f91079h;

    /* renamed from: i */
    public RelativeLayout f91080i;

    /* renamed from: m */
    public vp1.j f91081m;

    /* renamed from: n */
    public vp1.z f91082n;

    /* renamed from: p */
    public int f91084p;

    /* renamed from: q */
    public t2 f91085q;

    /* renamed from: s */
    public boolean f91087s;

    /* renamed from: t */
    public boolean f91088t;

    /* renamed from: u */
    public boolean f91089u;

    /* renamed from: v */
    public String f91090v;

    /* renamed from: w */
    public boolean f91091w;

    /* renamed from: y */
    public boolean f91093y;

    /* renamed from: z */
    public ProgressDialog f91094z;

    /* renamed from: o */
    public final boolean f91083o = true;

    /* renamed from: r */
    public final q3 f91086r = new q3();

    /* renamed from: x */
    public int f91092x = -1;
    public final HashMap B = new HashMap();
    public final View.OnTouchListener E = new b1(this);
    public Runnable F = null;
    public final LinkedList H = new LinkedList();
    public final ConcurrentHashMap I = new ConcurrentHashMap();

    /* renamed from: J */
    public final e f91075J = new h1(this);

    public boolean L6() {
        this.F = null;
        yp1.q qVar = this.f91079h;
        if (qVar != null && qVar.f438336i) {
            Z6();
            return true;
        }
        ConcurrentHashMap concurrentHashMap = this.I;
        if (concurrentHashMap.size() <= 0) {
            return false;
        }
        for (c cVar : concurrentHashMap.values()) {
            boolean z16 = cVar.f91121j;
            String str = cVar.f91113b;
            if (z16) {
                ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).ma(str);
                m2.j("MicroMsg.EditorActivityUI", "cancelCurTask send: %s", str);
            } else {
                ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).ga(str);
                m2.j("MicroMsg.EditorActivityUI", "cancelCurTask recv: %s", str);
            }
        }
        concurrentHashMap.clear();
        return true;
    }

    public final void M6(ArrayList arrayList) {
        if (vp1.d.q().f(0, arrayList.size())) {
            X6();
        } else {
            this.f91094z = tw4.e1.P(getContext(), getString(R.string.yv), getString(R.string.zq), true, true, new k1(this));
            rg0.j1.e().j(new l1(this, arrayList));
        }
    }

    public final void N6(String str) {
        ((n90.e) ((com.tencent.mm.feature.sight.api.o) bv4.n0.c(com.tencent.mm.feature.sight.api.o.class))).getClass();
        com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(str, true);
        if (bVarC == null) {
            Object[] objArr = new Object[1];
            if (str == null) {
                str = "";
            }
            objArr[0] = str;
            m2.e("MicroMsg.EditorActivityUI", "mediaInfo is null, videoPath is %s", objArr);
            return;
        }
        int iA = bVarC.a();
        qp1.m mVar = new qp1.m();
        mVar.f338714q = true;
        mVar.f338732s = "";
        mVar.f338715r = str;
        mVar.f338733t = iA;
        mVar.f338713p = 6;
        mVar.f338709l = vp1.d.q().k();
        mVar.f338734u = w6.o(str);
        mVar.f338712o = w6.l(str);
        mVar.f338697a = pp1.b.a(mVar.toString(), 18);
        zk0 zk0Var = new zk0();
        this.A = zk0Var;
        zk0Var.k0(4);
        this.A.h0(mVar.f338697a);
        this.A.l0(mVar.f338734u);
        zk0 zk0Var2 = this.A;
        mVar.f338711n = zk0Var2;
        String strE = pp1.b.e(zk0Var2);
        String strC = pp1.b.c(this.A);
        if (x8.K0(str)) {
            m2.e("MicroMsg.EditorActivityUI", "video is null", null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        mr.e eVar = (mr.e) bv4.n0.c(mr.e.class);
        m1 m1Var = new m1(this);
        ((lr.a) eVar).getClass();
        vp1.n nVar = new vp1.n(arrayList, strE, strC, mVar, m1Var);
        this.B.put(mVar.f338697a, nVar);
        ot4.d.b(nVar, "NoteEditor_importVideo");
    }

    public abstract long O6();

    public abstract bm0 P6(d2 d2Var);

    public void Q6() {
        qp1.l lVar = new qp1.l();
        lVar.f338724s = "";
        lVar.f338698b = true;
        lVar.f338703g = false;
        lVar.f338699c = 0;
        vp1.d.q().h(false);
        vp1.d.q().b(lVar, false);
        V6();
        c7(true, 50L);
        b7(1, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:396:0x047d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void R6() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.component.editor.EditorUI.R6():void");
    }

    public void S6() {
        int i16;
        vp1.d dVarQ = vp1.d.q();
        synchronized (dVarQ) {
            if (dVarQ.f385312a != null) {
                i16 = 0;
                while (i16 < dVarQ.f385312a.size()) {
                    if (((qp1.a) dVarQ.f385312a.get(i16)).f338698b) {
                        break;
                    } else {
                        i16++;
                    }
                }
                i16 = -1;
            } else {
                i16 = -1;
            }
        }
        qp1.a aVarL = vp1.d.q().l(i16);
        if (aVarL != null) {
            aVarL.f338698b = false;
            aVarL.f338703g = false;
            f3(i16, 0L);
        }
        this.f91086r.post(new x0(this));
        c7(false, 0L);
        b7(0, 0L);
    }

    public void T3() {
    }

    public abstract void T6(String str, String str2, boolean z16);

    public int U6() {
        LinearLayout linearLayout = this.f91078g;
        int i16 = (linearLayout == null || linearLayout.getVisibility() != 0) ? 0 : this.f91084p + 0;
        return this.f91079h.f438331d.getVisibility() == 0 ? i16 + this.f91084p : i16;
    }

    public void V6() {
        this.f91086r.post(new o1(this));
    }

    public void W6(int i16, int i17) {
        try {
            this.f91077f.notifyItemRangeChanged(i16, i17);
        } catch (Exception unused) {
            m2.e("MicroMsg.EditorActivityUI", "onNotifyItemRangeChanged error,positionStart:%d,count:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        }
    }

    public void X6() {
        S6();
        if (this.f91083o) {
            wp1.s.h().c();
        }
        ProgressDialog progressDialog = this.f91094z;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.f91094z = null;
        }
        this.f91086r.postDelayed(new q0(this), 100L);
    }

    public void Y6() {
        tw4.e1.B(this, getString(R.string.hhn), getString(R.string.hht), getString(R.string.g6z), getString(R.string.sg), false, new r0(this), new s0(this));
    }

    public void Z4(int i16) {
        try {
            this.f91077f.notifyItemInserted(i16);
        } catch (Exception e16) {
            m2.n("MicroMsg.EditorActivityUI", e16, "", new Object[0]);
            m2.e("MicroMsg.EditorActivityUI", "onNotifyItemInserted error,positionStart:%d", Integer.valueOf(i16));
        }
    }

    public void Z6() {
        tw4.e1.r(getContext(), getString(R.string.ht3), null);
    }

    public void a3(TextView textView) {
        ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
        LinkedList linkedList = com.tencent.mm.pluginsdk.ui.span.a0.f180718a;
        com.tencent.mm.pluginsdk.ui.span.a0.r(textView.getContext(), textView, (int) textView.getTextSize(), null, null, 0);
    }

    public void a7(boolean z16) {
        vp1.z zVar = this.f91082n;
        this.f91089u = z16;
        zVar.f385364d = z16;
        wp1.s.h().f394198a = z16;
        qp1.a aVarL = vp1.d.q().l(0);
        if (aVarL != null) {
            vp1.d.q().i();
            aVarL.f338698b = true;
            aVarL.f338703g = false;
            aVarL.f338699c = -1;
        } else {
            qp1.l lVar = new qp1.l();
            lVar.f338724s = "";
            lVar.f338698b = true;
            lVar.f338703g = false;
            vp1.d.q().b(lVar, false);
        }
        c7(true, 300L);
        b7(1, 0L);
        this.f91076e.setOnTouchListener(this.E);
        V6();
    }

    public void b7(int i16, long j16) {
        if (this.f91089u) {
            this.f91079h.c(i16, j16);
        }
    }

    public void c7(boolean z16, long j16) {
        if (this.f91089u) {
            this.f91086r.postDelayed(new v0(this, z16), j16);
        }
    }

    public final void d7(zk0 zk0Var, a aVar) {
        if (x8.K0(zk0Var.f416111u)) {
            String strAa = ((wv.a) ((xv.w) bv4.n0.c(xv.w.class))).aa();
            zk0Var.d0(strAa);
            zk0Var.f0(((wv.a) ((xv.w) bv4.n0.c(xv.w.class))).aa());
            m2.j("MicroMsg.EditorActivityUI", "local not exist cdn data key, generate CDNkey:%s, thumbKey:%s", strAa, zk0Var.f416093m);
        }
        c cVar = new c(zk0Var, true, aVar, 0);
        this.I.put(cVar.f91113b, cVar);
        f.f91130d.c(cVar);
    }

    public void f3(int i16, long j16) {
        this.f91086r.postDelayed(new n1(this, i16), j16);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a5v;
    }

    public void l0(int i16, int i17) {
        try {
            this.f91077f.notifyItemRangeInserted(i16, i17);
        } catch (Exception e16) {
            m2.n("MicroMsg.EditorActivityUI", e16, "", new Object[0]);
            m2.e("MicroMsg.EditorActivityUI", "onNotifyItemRangeInserted error,positionStart:%d,count:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        m2.j("MicroMsg.EditorActivityUI", "onActivityResult reqCode: %d, retCod: %d", Integer.valueOf(i16), Integer.valueOf(i17));
        this.f91092x = i16;
        if (i17 != -1) {
            this.f91091w = false;
        }
        this.f91091w = true;
        switch (i16) {
            case 4096:
                m2.j("MicroMsg.EditorActivityUI", "onActivityResult back from gallery", null);
                ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("CropImage_OutputPath_List");
                if (stringArrayListExtra == null || stringArrayListExtra.size() <= 0) {
                    m2.j("MicroMsg.EditorActivityUI", "no pic selected", null);
                } else {
                    M6(stringArrayListExtra);
                }
                ArrayList<String> stringArrayListExtra2 = intent.getStringArrayListExtra("key_select_video_list");
                String stringExtra = intent.getStringExtra("K_SEGMENTVIDEOPATH");
                if (!x8.K0(stringExtra) && stringArrayListExtra2 == null) {
                    stringArrayListExtra2 = new ArrayList<>();
                    stringArrayListExtra2.add(stringExtra);
                }
                if (stringArrayListExtra2 == null || stringArrayListExtra2.size() <= 0) {
                    m2.j("MicroMsg.EditorActivityUI", "no video selected", null);
                    break;
                } else if (vp1.d.q().f(0, stringArrayListExtra2.size())) {
                    X6();
                    break;
                } else {
                    N6(stringArrayListExtra2.get(0));
                    break;
                }
                break;
            case 4098:
                if (vp1.d.q().f(0, 1)) {
                    X6();
                    break;
                } else {
                    qp1.e eVar = new qp1.e();
                    eVar.f338717t = (float) intent.getDoubleExtra("kwebmap_slat", 0.0d);
                    eVar.f338718u = (float) intent.getDoubleExtra("kwebmap_lng", 0.0d);
                    eVar.f338719v = intent.getIntExtra("kwebmap_scale", 0);
                    String stringExtra2 = intent.getStringExtra("Kwebmap_locaion");
                    boolean z16 = x8.f182599a;
                    if (stringExtra2 == null) {
                        stringExtra2 = "";
                    }
                    eVar.f338720w = stringExtra2;
                    eVar.f338716s = intent.getStringExtra("kPoiName");
                    eVar.f338709l = vp1.d.q().k();
                    eVar.f338713p = 3;
                    eVar.f338714q = true;
                    eVar.f338715r = "";
                    String stringExtra3 = intent.getStringExtra("kPoiid");
                    eVar.f338721x = stringExtra3;
                    if (x8.K0(stringExtra3)) {
                        eVar.f338721x = intent.getStringExtra("kNearByPoiid");
                    }
                    eVar.f338722y = intent.getBooleanExtra("KIsFromPoiList", false);
                    eVar.f338723z = intent.getStringExtra("KPoiCategoryTips");
                    eVar.A = intent.getStringExtra("kPoiBusinessHour");
                    eVar.B = intent.getStringExtra("KPoiPhone");
                    eVar.C = intent.getFloatExtra("KPoiPriceTips", 0.0f);
                    eVar.D = intent.getStringExtra("kBuildingID");
                    eVar.E = intent.getStringExtra("kFloorName");
                    vp1.d.q().r(eVar, this.f91082n.c(), true, true, false, false, false);
                    break;
                }
            case 4099:
                ArrayList<String> stringArrayListExtra3 = intent.getStringArrayListExtra("selected_file_lst");
                ArrayList<String> stringArrayListExtra4 = intent.getStringArrayListExtra("selected_file_title_lst");
                if (!x8.L0(stringArrayListExtra3) && stringArrayListExtra3.size() != 0) {
                    for (int i18 = 0; i18 < stringArrayListExtra3.size(); i18++) {
                        String str = stringArrayListExtra3.get(i18);
                        r6 r6Var = new r6(str);
                        if (!r6Var.m()) {
                            break;
                        } else if (r6Var.z() >= ho.c.g()) {
                            m2.e("MicroMsg.EditorActivityUI", "exceed MaxFileSize", null);
                            X6();
                            break;
                        } else if (vp1.d.q().f(0, stringArrayListExtra3.size())) {
                            X6();
                            break;
                        } else {
                            String str2 = stringArrayListExtra4.get(i18);
                            if (this.f91094z == null) {
                                this.f91094z = tw4.e1.P(getContext(), getString(R.string.yv), getString(R.string.zq), true, true, new i1(this));
                            }
                            rg0.j1.e().j(new j1(this, str, str2));
                        }
                    }
                    break;
                }
                break;
            case 4100:
                CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel = (CaptureDataManager$CaptureVideoNormalModel) intent.getParcelableExtra("KSEGMENTMEDIAINFO");
                if (captureDataManager$CaptureVideoNormalModel == null) {
                    m2.e("MicroMsg.EditorActivityUI", "sight capture result is null!", null);
                    break;
                } else {
                    String str3 = captureDataManager$CaptureVideoNormalModel.f146447e;
                    if (!x8.K0(str3)) {
                        N6(str3);
                    }
                    if (captureDataManager$CaptureVideoNormalModel.f146450h.booleanValue() && !x8.K0(captureDataManager$CaptureVideoNormalModel.f146448f)) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(captureDataManager$CaptureVideoNormalModel.f146448f);
                        M6(arrayList);
                        break;
                    }
                }
                break;
            case 4101:
                SightCaptureResult sightCaptureResult = (SightCaptureResult) intent.getParcelableExtra("key_req_result");
                if (sightCaptureResult == null) {
                    m2.e("MicroMsg.EditorActivityUI", "sight capture result is null!", null);
                    break;
                } else {
                    String str4 = sightCaptureResult.f140006g;
                    if (!x8.K0(str4)) {
                        N6(str4);
                    }
                    if (sightCaptureResult.f140004e && !x8.K0(sightCaptureResult.f140012p)) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(sightCaptureResult.f140012p);
                        M6(arrayList2);
                        break;
                    }
                }
                break;
        }
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, y45.u2
    public void onCancel() {
        super.onCancel();
        if (this.f91083o) {
            wp1.s.h().x(false);
            wp1.s.h().z(false);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException, IOException {
        customfixStatusbar(true);
        super.onCreate(bundle);
        this.f91089u = getIntent().getBooleanExtra("KEY_EDITABLE", true);
        this.f91090v = getIntent().getStringExtra("KEY_CONTENT_XML");
        boolean booleanExtra = getIntent().getBooleanExtra("KEY_CONTENT_PURE_TEXT", false);
        if (x8.K0(this.f91090v)) {
            this.f91090v = "";
        }
        m2.j("MicroMsg.EditorActivityUI", "mCollectEditable: %s, mCollectContentXml: %s, pureText:%b", Boolean.valueOf(this.f91089u), this.f91090v, Boolean.valueOf(booleanExtra));
        vp1.d dVarQ = vp1.d.q();
        dVarQ.getClass();
        dVarQ.f385312a = new ArrayList();
        dVarQ.f385313b = this;
        dVarQ.f385314c = new zk0();
        dVarQ.f385315d = 0;
        dVarQ.f385316e = 0;
        dVarQ.f385317f = 0;
        f.f91130d.b(this.f91075J);
        getContentView().getRootView().setBackgroundColor(getContext().getResources().getColor(R.color.aaw));
        vp1.z zVar = new vp1.z(this);
        this.f91082n = zVar;
        zVar.f385364d = this.f91089u;
        this.f91076e = (RecyclerView) findViewById(R.id.d7x);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.c2m);
        this.f91078g = linearLayout;
        this.f91079h = new yp1.q(this.f91082n, linearLayout, this, O6());
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.d8m);
        this.f91080i = relativeLayout;
        relativeLayout.setOnClickListener(new y0(this));
        this.f91081m = new vp1.j(this, this.f91080i, this);
        EditorLinearLayoutManager editorLinearLayoutManager = new EditorLinearLayoutManager(this);
        editorLinearLayoutManager.f91100w = com.tencent.mm.sdk.platformtools.d2.f(this)[1];
        this.f91076e.setLayoutManager(editorLinearLayoutManager);
        this.f91076e.setHasFixedSize(true);
        this.f91076e.f(new q1(this));
        np1.b bVar = new np1.b(this.f91082n);
        this.f91077f = bVar;
        this.f91076e.setAdapter(bVar);
        this.f91076e.getItemAnimator().f7809c = 0L;
        this.f91076e.getItemAnimator().f7812f = 0L;
        this.f91076e.getItemAnimator().f7811e = 0L;
        this.f91076e.getItemAnimator().f7810d = 120L;
        ((l3) this.f91076e.getItemAnimator()).f7827g = false;
        this.f91084p = is4.a.b(this, 48);
        if (this.f91083o) {
            m2.j("MicroMsg.EditorActivityUI", "use multiselect", null);
            int color = getResources().getColor(R.color.kd);
            wp1.s sVarH = wp1.s.h();
            boolean z16 = this.f91089u;
            sVarH.getClass();
            m2.j("MicroMsg.Editor.EditorSelectManager", "onInit start", null);
            sVarH.f394198a = z16;
            sVarH.f394201d = 14;
            sVarH.f394202e = 32;
            sVarH.f394203f = is4.a.b(this, 21) - sVarH.f394202e;
            sVarH.f394204g = is4.a.b(this, 40) + (sVarH.f394202e * 2);
            sVarH.f394205h = is4.a.b(this, 240) + (sVarH.f394202e * 2);
            sVarH.f394199b = is4.a.b(this, 22);
            sVarH.f394200c = is4.a.b(this, 2);
            sVarH.f394207j = getResources().getDisplayMetrics().heightPixels;
            sVarH.f394208k = getResources().getDisplayMetrics().widthPixels;
            sVarH.f394211n = new int[]{-1, -1};
            sVarH.f394212o = new int[]{-1, -1};
            sVarH.f394213p = new int[]{-1, -1};
            sVarH.f394214q = new int[]{-1, -1};
            wp1.b bVar2 = new wp1.b(this, 2, sVarH.f394199b, sVarH.f394200c, color, sVarH);
            PopupWindow popupWindow = new PopupWindow((View) bVar2, bVar2.getViewWidth(), bVar2.getViewHeight(), false);
            sVarH.f394215r = popupWindow;
            popupWindow.setClippingEnabled(false);
            sVarH.f394215r.setAnimationStyle(R.style.vu);
            sVarH.f394209l = bVar2.getOffsetForCursorMid();
            sVarH.f394210m = is4.a.b(this, 6);
            wp1.b bVar3 = new wp1.b(this, 3, sVarH.f394199b, sVarH.f394200c, color, sVarH);
            PopupWindow popupWindow2 = new PopupWindow((View) bVar3, bVar3.getViewWidth(), bVar2.getViewHeight(), false);
            sVarH.f394216s = popupWindow2;
            popupWindow2.setClippingEnabled(false);
            sVarH.f394216s.setAnimationStyle(R.style.vt);
            wp1.b bVar4 = new wp1.b(this, 4, sVarH.f394199b, sVarH.f394200c, color, sVarH);
            PopupWindow popupWindow3 = new PopupWindow((View) bVar4, bVar4.getViewWidth(), bVar2.getViewHeight(), false);
            sVarH.f394217t = popupWindow3;
            popupWindow3.setClippingEnabled(false);
            sVarH.f394217t.setAnimationStyle(R.style.vv);
            View viewInflate = LayoutInflater.from(this).inflate(R.layout.a5m, (ViewGroup) null);
            viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            PopupWindow popupWindow4 = new PopupWindow(viewInflate, -2, -2, false);
            sVarH.f394218u = popupWindow4;
            popupWindow4.setBackgroundDrawable(getResources().getDrawable(R.drawable.cfs));
            sVarH.f394218u.setClippingEnabled(false);
            sVarH.f394218u.setAnimationStyle(R.style.vx);
            sVarH.B = (TextView) viewInflate.findViewById(R.id.ke7);
            sVarH.C = (TextView) viewInflate.findViewById(R.id.kf2);
            sVarH.D = (TextView) viewInflate.findViewById(R.id.kex);
            sVarH.E = (TextView) viewInflate.findViewById(R.id.kew);
            sVarH.F = (TextView) viewInflate.findViewById(R.id.keg);
            sVarH.G = (TextView) viewInflate.findViewById(R.id.kef);
            sVarH.H = (TextView) viewInflate.findViewById(R.id.kee);
            sVarH.I = (TextView) viewInflate.findViewById(R.id.kes);
            sVarH.w(sVarH.B, sVarH.f394201d);
            sVarH.w(sVarH.C, sVarH.f394201d);
            sVarH.w(sVarH.D, sVarH.f394201d);
            sVarH.w(sVarH.E, sVarH.f394201d);
            sVarH.w(sVarH.F, sVarH.f394201d);
            sVarH.w(sVarH.G, sVarH.f394201d);
            sVarH.w(sVarH.H, sVarH.f394201d);
            sVarH.w(sVarH.I, sVarH.f394201d);
            sVarH.B.setOnClickListener(new wp1.o(sVarH));
            sVarH.C.setOnClickListener(new wp1.p(sVarH));
            sVarH.D.setOnClickListener(new wp1.q(sVarH));
            sVarH.E.setOnClickListener(new wp1.r(sVarH));
            sVarH.F.setOnClickListener(new wp1.f(sVarH));
            sVarH.G.setOnClickListener(new wp1.g(sVarH));
            sVarH.H.setOnClickListener(new wp1.h(sVarH));
            sVarH.I.setOnClickListener(new wp1.i(sVarH));
            sVarH.f394206i = bVar2.getViewPadding();
            sVarH.f394219v = this;
            sVarH.f394220w = new wp1.e();
            sVarH.f394221x = new wp1.c();
            sVarH.A = new q3();
            wp1.s.K = true;
            m2.j("MicroMsg.Editor.EditorSelectManager", "onInit end", null);
            d1 d1Var = new d1(this);
            this.f91085q = d1Var;
            this.f91076e.f(d1Var);
        }
        if (isSupportNavigationSwipeBack()) {
            getSwipeBackLayout().setEnableGesture(false);
        }
        if (booleanExtra || this.f91090v.isEmpty()) {
            if (!this.f91090v.isEmpty()) {
                qp1.l lVar = new qp1.l();
                lVar.f338724s = this.f91090v;
                lVar.f338698b = false;
                lVar.f338703g = false;
                vp1.d.q().b(lVar, false);
                V6();
            }
        } else if (this.f91090v.isEmpty()) {
            m2.j("MicroMsg.EditorActivityUI", "no need update ui by xml!!! xml is empty.", null);
        } else {
            this.G = vz1.o1.A(this.f91090v, 18);
            LinkedList linkedList = this.H;
            linkedList.clear();
            linkedList.addAll(this.G.field_favProto.f410838f);
            if (linkedList.size() != 0) {
                this.I.clear();
                Iterator it = linkedList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        R6();
                        break;
                    }
                    zk0 zk0Var = (zk0) it.next();
                    if ("WeNoteHtmlFile".equals(zk0Var.G1)) {
                        String strC = pp1.b.c(zk0Var);
                        if (!x8.K0(strC) && !w6.k(strC)) {
                            f.f91130d.c(new c((zk0) linkedList.get(0), false, a.TYPE_FILE, -1));
                            break;
                        }
                    }
                }
            }
        }
        if (this.f91089u) {
            a7(true);
        } else {
            this.f91078g.setVisibility(8);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f91083o) {
            RecyclerView recyclerView = this.f91076e;
            if (recyclerView != null) {
                recyclerView.U0(this.f91085q);
            }
            wp1.s sVarH = wp1.s.h();
            sVarH.getClass();
            m2.j("MicroMsg.Editor.EditorSelectManager", "onDestroy", null);
            wp1.s.K = false;
            e4 e4Var = sVarH.f394222y;
            if (e4Var != null) {
                e4Var.d();
            }
            e4 e4Var2 = sVarH.f394223z;
            if (e4Var2 != null) {
                e4Var2.d();
            }
            PopupWindow popupWindow = sVarH.f394215r;
            if (popupWindow != null) {
                popupWindow.dismiss();
            }
            PopupWindow popupWindow2 = sVarH.f394216s;
            if (popupWindow2 != null) {
                popupWindow2.dismiss();
            }
            PopupWindow popupWindow3 = sVarH.f394217t;
            if (popupWindow3 != null) {
                popupWindow3.dismiss();
            }
            PopupWindow popupWindow4 = sVarH.f394218u;
            if (popupWindow4 != null) {
                popupWindow4.dismiss();
            }
            wp1.s.f394197J = null;
        }
        zp1.d dVarB = zp1.d.b();
        dVarB.e();
        dVarB.f446667o = null;
        dVarB.f446664i = null;
        ((LinkedList) dVarB.f446668p).clear();
        zp1.d.f446658q = null;
        if (pp1.g.f329379q != null) {
            pp1.g.f329379q = null;
        }
        vp1.d dVarQ = vp1.d.q();
        dVarQ.f385313b = null;
        ArrayList arrayList = dVarQ.f385312a;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                qp1.a aVar = (qp1.a) it.next();
                aVar.f338702f = null;
                aVar.f338700d = null;
                aVar.f338701e = null;
            }
        }
        f fVar = f.f91130d;
        ((ArrayList) fVar.f91131a).remove(this.f91075J);
        fVar.d();
        fVar.d();
        fVar.f91132b.clear();
        ((ArrayList) fVar.f91131a).clear();
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, y45.u2
    public void onDrag() {
        super.onDrag();
        if (this.f91083o) {
            wp1.s.h().n();
            wp1.s.h().p();
        }
        if (this.f91088t) {
            m2.j("MicroMsg.EditorActivityUI", "onSwipeBack close vkb", null);
            hideVKB();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onKeyboardStateChanged() {
        super.onKeyboardStateChanged();
        boolean z16 = keyboardState() == 1;
        this.f91088t = z16;
        if (z16) {
            b7(1, 0L);
        }
        if (this.f91083o) {
            this.f91086r.postDelayed(new c1(this), 200L);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        yp1.q qVar = this.f91079h;
        if (qVar != null) {
            qVar.d(this);
        }
        if (zp1.d.b().c()) {
            zp1.d.b().e();
        }
        this.f91093y = this.f91088t;
        c7(false, 0L);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        if (iArr.length <= 0) {
            m2.j("MicroMsg.EditorActivityUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            return;
        }
        m2.j("MicroMsg.EditorActivityUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 != 64) {
            if (i16 == 80 && iArr[0] != 0) {
                Y6();
                return;
            }
            return;
        }
        if (!cv0.c.f((String) rg0.j1.u().d().l(274436, null)) || iArr[0] == 0) {
            return;
        }
        tw4.e1.B(getContext(), getString(R.string.hhm), getString(R.string.hht), getString(R.string.g6z), getString(R.string.sg), false, new t0(this), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0020  */
    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onResume() {
        /*
            r8 = this;
            super.onResume()
            boolean r0 = r8.f91089u
            r1 = -1
            if (r0 == 0) goto L35
            int r0 = r8.f91092x
            r2 = 0
            r4 = 100
            r6 = 1
            if (r0 == r1) goto L2b
            r7 = 4096(0x1000, float:5.74E-42)
            if (r0 == r7) goto L20
            switch(r0) {
                case 4098: goto L19;
                case 4099: goto L19;
                case 4100: goto L20;
                default: goto L18;
            }
        L18:
            goto L35
        L19:
            r8.c7(r6, r4)
            r8.b7(r6, r2)
            goto L35
        L20:
            boolean r0 = r8.f91091w
            if (r0 != 0) goto L35
            r8.c7(r6, r4)
            r8.b7(r6, r2)
            goto L35
        L2b:
            boolean r0 = r8.f91093y
            if (r0 == 0) goto L35
            r8.c7(r6, r4)
            r8.b7(r6, r2)
        L35:
            r8.f91092x = r1
            r0 = 0
            r8.f91091w = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.component.editor.EditorUI.onResume():void");
    }

    @Override // com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(s1.class);
    }

    public void u0(long j16) {
    }

    public void y1(int i16) {
        try {
            this.f91077f.notifyItemRemoved(i16);
        } catch (Exception unused) {
            m2.e("MicroMsg.EditorActivityUI", "onNotifyItemRemoved error,positionStart:%d", Integer.valueOf(i16));
        }
    }
}
