package com.tencent.mm.plugin.nearlife.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import bv4.n0;
import com.tencent.map.geolocation.sapp.TencentLocationUtils;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.BackwardSupportUtil$ExifHelper$LatLongData;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import wq4.qv3;
import wq4.rv3;

/* loaded from: classes13.dex */
public class CheckInLifeUI extends BaseLifeUI {
    public k W;
    public k X;
    public ArrayList Y;

    /* renamed from: l1, reason: collision with root package name */
    public String f143423l1;

    /* renamed from: y0, reason: collision with root package name */
    public qv3 f143433y0;
    public o20.f Z = null;

    /* renamed from: p0, reason: collision with root package name */
    public String f143424p0 = "";

    /* renamed from: x0, reason: collision with root package name */
    public String f143432x0 = "";

    /* renamed from: p1, reason: collision with root package name */
    public boolean f143425p1 = false;

    /* renamed from: q1, reason: collision with root package name */
    public boolean f143426q1 = false;

    /* renamed from: r1, reason: collision with root package name */
    public boolean f143427r1 = true;

    /* renamed from: s1, reason: collision with root package name */
    public boolean f143428s1 = false;

    /* renamed from: t1, reason: collision with root package name */
    public final View.OnClickListener f143429t1 = new m(this);

    /* renamed from: u1, reason: collision with root package name */
    public final View.OnClickListener f143430u1 = new n(this);

    /* renamed from: v1, reason: collision with root package name */
    public final o20.e f143431v1 = new o(this);

    public static void W6(CheckInLifeUI checkInLifeUI, View view, boolean z16) {
        BackwardSupportUtil$ExifHelper$LatLongData backwardSupportUtil$ExifHelper$LatLongData;
        int iH;
        checkInLifeUI.getClass();
        if (view.getTag() instanceof l) {
            l lVar = (l) view.getTag();
            vb3.i iVar = lVar.f143507b;
            Intent intent = new Intent();
            try {
                intent.putExtra("get_poi_item_buf", iVar.f380852i.toByteArray());
                intent.putExtra("location_ctx", iVar.f380849f.f405660f.f181696a);
            } catch (Exception e16) {
                m2.n("MicroMsg.CheckInLifeUI", e16, "", new Object[0]);
            }
            if (z16) {
                k kVar = checkInLifeUI.X;
                String str = lVar.f143513h;
                HashMap map = (HashMap) kVar.f143482o;
                backwardSupportUtil$ExifHelper$LatLongData = map.containsKey(str) ? (BackwardSupportUtil$ExifHelper$LatLongData) map.get(str) : null;
                iH = checkInLifeUI.X.h(lVar.f143513h);
                checkInLifeUI.Q6(iH, true, lVar.f143513h, checkInLifeUI.f143425p1);
            } else {
                k kVar2 = checkInLifeUI.W;
                String str2 = lVar.f143513h;
                HashMap map2 = (HashMap) kVar2.f143482o;
                backwardSupportUtil$ExifHelper$LatLongData = map2.containsKey(str2) ? (BackwardSupportUtil$ExifHelper$LatLongData) map2.get(str2) : null;
                iH = checkInLifeUI.W.h(lVar.f143513h);
                checkInLifeUI.Q6(iH, false, lVar.f143513h, checkInLifeUI.f143425p1);
            }
            intent.putExtra("report_index", iH);
            intent.putExtra("first_start_time", checkInLifeUI.A);
            intent.putExtra("lastSuccStamp", checkInLifeUI.C);
            intent.putExtra("firstSuccStamp", checkInLifeUI.B);
            intent.putExtra("reqLoadCnt", checkInLifeUI.D);
            intent.putExtra("entry_time", checkInLifeUI.Q);
            intent.putExtra("search_id", iVar.f380844a);
            intent.putExtra("request_id", iVar.f380851h);
            if (backwardSupportUtil$ExifHelper$LatLongData == null) {
                rv3 rv3Var = checkInLifeUI.f143417u;
                backwardSupportUtil$ExifHelper$LatLongData = rv3Var == null ? new BackwardSupportUtil$ExifHelper$LatLongData(-85.0f, -1000.0f) : new BackwardSupportUtil$ExifHelper$LatLongData(rv3Var.f409328e, rv3Var.f409327d);
            }
            int i16 = iVar.f380848e;
            m2.j("MicroMsg.CheckInLifeUI", "lbs.Type %d", Integer.valueOf(i16));
            int i17 = lVar.f143506a;
            if (i17 == 0) {
                intent.putExtra("get_poi_data_type", 2);
                intent.putExtra("get_lat", backwardSupportUtil$ExifHelper$LatLongData.f181919d);
                intent.putExtra("get_lng", backwardSupportUtil$ExifHelper$LatLongData.f181920e);
                if (!x8.K0(checkInLifeUI.f143424p0)) {
                    intent.putExtra("get_city", checkInLifeUI.f143424p0);
                }
                intent.putExtra("get_poi_classify_type", i16);
                intent.putExtra("get_poi_address", a.f(iVar.f380847d));
                intent.putExtra("get_poi_classify_id", iVar.f380845b);
                intent.putExtra("get_poi_name", iVar.f380846c);
                intent.putExtra("get_poi_showflag", iVar.f380850g);
                intent.putExtra("get_poi_city", iVar.f380855l);
            } else if (i17 == 1) {
                intent.putExtra("get_poi_data_type", 1);
                intent.putExtra("get_lat", backwardSupportUtil$ExifHelper$LatLongData.f181919d);
                intent.putExtra("get_lng", backwardSupportUtil$ExifHelper$LatLongData.f181920e);
                intent.putExtra("get_city", iVar.f380846c);
                intent.putExtra("get_poi_city", iVar.f380846c);
                intent.putExtra("get_ad_code", iVar.f380857n);
            } else if (i17 == 2) {
                intent.putExtra("get_poi_data_type", 0);
            }
            intent.putExtra("get_cur_lat", checkInLifeUI.f143418v);
            intent.putExtra("get_cur_lng", checkInLifeUI.f143419w);
            intent.putExtra("get_accuracy", checkInLifeUI.f143421y);
            intent.putExtra("get_loctype", checkInLifeUI.f143420x);
            intent.putExtra("get_is_mars", checkInLifeUI.f143422z);
            intent.putExtra("get_poi_is_search", z16);
            checkInLifeUI.setResult(-1, intent);
            checkInLifeUI.finish();
        }
        checkInLifeUI.hideVKB();
    }

    @Override // com.tencent.mm.plugin.nearlife.ui.BaseLifeUI
    public boolean M6() {
        return getIntent().getBooleanExtra("can_show_create_poi_tips", true);
    }

    @Override // com.tencent.mm.plugin.nearlife.ui.BaseLifeUI
    public a O6() {
        if (this.Y == null) {
            this.Y = X6(getIntent().getStringArrayListExtra("lat_long_list"));
        }
        if (getIntent().getStringExtra("select_radio_icon_color") != null) {
            this.f143423l1 = getIntent().getStringExtra("select_radio_icon_color");
        }
        if (getIntent().getStringExtra("select_radio_icon_color") != null && getIntent().getStringExtra("get_poi_from_scene").equals("story")) {
            this.f143425p1 = true;
            this.K = true;
        }
        k kVar = this.W;
        if (kVar != null) {
            return kVar;
        }
        this.W = new k(this, this.f143429t1, "viewlist", this.R, false, this.f143423l1, this.f143426q1);
        ArrayList arrayList = this.Y;
        if (arrayList != null && arrayList.size() != 0) {
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = this.Y;
            arrayList2.add((BackwardSupportUtil$ExifHelper$LatLongData) arrayList3.get(arrayList3.size() - 1));
            k kVar2 = this.W;
            kVar2.f143479i = arrayList2;
            kVar2.f143484q = false;
        }
        return this.W;
    }

    @Override // com.tencent.mm.plugin.nearlife.ui.BaseLifeUI
    public a P6() {
        if (this.Y == null) {
            this.Y = X6(getIntent().getStringArrayListExtra("lat_long_list"));
        }
        k kVar = this.X;
        if (kVar != null) {
            return kVar;
        }
        k kVar2 = new k(this, this.f143430u1, "searchlist", this.R, true, this.f143423l1, this.f143426q1);
        this.X = kVar2;
        ArrayList arrayList = this.Y;
        if (arrayList != null) {
            kVar2.f143479i = arrayList;
        }
        k kVar3 = this.X;
        kVar3.f143484q = true;
        return kVar3;
    }

    @Override // com.tencent.mm.plugin.nearlife.ui.BaseLifeUI
    public void R6(double d16, double d17) {
        m2.j("MicroMsg.CheckInLifeUI", "checkinLife got address %f %f", Double.valueOf(d16), Double.valueOf(d17));
        if (this.Z == null || !x8.K0(this.f143424p0)) {
            return;
        }
        o20.h hVar = new o20.h(d16, d17);
        ((ru0.g) this.Z).b(hVar, this.f143431v1);
    }

    @Override // com.tencent.mm.plugin.nearlife.ui.BaseLifeUI
    public void S6(double d16, double d17) {
        if (this.f143428s1) {
            double[] dArr = {d16, d17};
            double[] dArr2 = new double[2];
            TencentLocationUtils.wgs84ToGcj02(dArr, dArr2);
            m2.j("MicroMsg.CheckInLifeUI", "onSelfLatLng: wgs[%f,%f] -> gcj[%f,%f]", Double.valueOf(dArr[0]), Double.valueOf(dArr[1]), Double.valueOf(dArr2[0]), Double.valueOf(dArr2[1]));
            double d18 = dArr2[0];
            double d19 = dArr2[1];
            this.W.m(d18, d19);
            this.X.m(d18, d19);
        }
    }

    @Override // com.tencent.mm.plugin.nearlife.ui.BaseLifeUI
    public void T6() {
        super.T6();
    }

    public final ArrayList X6(ArrayList arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String[] strArrSplit = ((String) it.next()).split("\n");
            if (2 == strArrSplit.length) {
                try {
                    arrayList2.add(new BackwardSupportUtil$ExifHelper$LatLongData(Float.valueOf(strArrSplit[0]).floatValue(), Float.valueOf(strArrSplit[1]).floatValue()));
                } catch (NumberFormatException unused) {
                }
            }
        }
        m2.j("MicroMsg.CheckInLifeUI", "parse list end, size: " + arrayList2.size(), null);
        return arrayList2;
    }

    @Override // com.tencent.mm.plugin.nearlife.ui.BaseLifeUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c5y;
    }

    @Override // com.tencent.mm.plugin.nearlife.ui.BaseLifeUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f143426q1 = getIntent().getBooleanExtra("is_force_dark_mode", false);
        this.f143427r1 = getIntent().getBooleanExtra("show_city", true);
        this.f143428s1 = getIntent().getBooleanExtra("show_distance", false);
        super.onCreate(bundle);
        setMMTitle(R.string.h5n);
        this.Z = ((n20.e) ((o20.g) n0.c(o20.g.class))).aa();
        this.f143433y0 = new qv3();
        this.f143432x0 = getIntent().getStringExtra("get_poi_classify_id");
        try {
            qv3 qv3Var = (qv3) this.f143433y0.parseFrom(getIntent().getByteArrayExtra("get_poi_item_buf"));
            this.f143433y0 = qv3Var;
            if (qv3Var != null) {
                this.f143432x0 = qv3Var.f408526d;
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.CheckInLifeUI", e16, "", new Object[0]);
            this.f143433y0 = null;
        }
        if (x8.K0(this.f143432x0)) {
            this.f143424p0 = getIntent().getStringExtra("get_city");
        }
        if (!x8.K0(this.f143424p0) && this.f143427r1) {
            this.f143432x0 = this.W.l(this.f143424p0, "", "").f380845b;
        }
        this.W.f143500v = this.f143432x0;
        qv3 qv3Var2 = this.f143433y0;
        if (qv3Var2 != null && !x8.K0(qv3Var2.f408526d)) {
            k kVar = this.W;
            vb3.i iVar = new vb3.i("", this.f143433y0);
            if (kVar.f143499u == null) {
                kVar.a(iVar, 1);
            } else {
                kVar.a(iVar, 2);
            }
        }
        if (this.f143426q1) {
            setActionbarColor(getContext().getResources().getColor(R.color.f35693j7));
            setBackBtnColorFilter(R.color.f35393an);
            setMMTitleColor(R.color.f35393an);
            this.f143404e.setBackgroundColor(getContext().getResources().getColor(R.color.f35353u));
            setBackGroundColorResource(R.color.f35353u);
            setIsDarkActionbarBg(true);
            this.I.f197219l = true;
        }
    }

    @Override // com.tencent.mm.plugin.nearlife.ui.BaseLifeUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        o20.f fVar = this.Z;
        if (fVar != null) {
            ((ru0.g) fVar).c(this.f143431v1);
        }
        lp1.g.f299044a.j("SnsPublishProcess", "poiPageStaytime_", Long.valueOf(getActivityBrowseTimeMs()), jp1.u.f281697e);
    }

    @Override // com.tencent.mm.plugin.nearlife.ui.BaseLifeUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.plugin.nearlife.ui.BaseLifeUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }
}
