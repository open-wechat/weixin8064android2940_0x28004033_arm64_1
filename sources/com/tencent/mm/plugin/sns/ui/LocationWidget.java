package com.tencent.mm.plugin.sns.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.i24;
import wq4.oh5;
import wq4.qv3;

/* loaded from: classes4.dex */
public class LocationWidget extends LinearLayout {

    /* renamed from: J */
    public static final /* synthetic */ int f156596J = 0;
    public float A;
    public float B;
    public float C;
    public int D;
    public final ru0.e E;
    public f5 F;
    public String G;
    public final ru0.c H;
    public g5 I;

    /* renamed from: d */
    public Activity f156597d;

    /* renamed from: e */
    public View f156598e;

    /* renamed from: f */
    public View f156599f;

    /* renamed from: g */
    public final int[] f156600g;

    /* renamed from: h */
    public final ImageView[] f156601h;

    /* renamed from: i */
    public int f156602i;

    /* renamed from: m */
    public int f156603m;

    /* renamed from: n */
    public TextView f156604n;

    /* renamed from: o */
    public TextView f156605o;

    /* renamed from: p */
    public WeImageView f156606p;

    /* renamed from: q */
    public float f156607q;

    /* renamed from: r */
    public float f156608r;

    /* renamed from: s */
    public byte[] f156609s;

    /* renamed from: t */
    public String f156610t;

    /* renamed from: u */
    public String f156611u;

    /* renamed from: v */
    public String f156612v;

    /* renamed from: w */
    public String f156613w;

    /* renamed from: x */
    public int f156614x;

    /* renamed from: y */
    public qv3 f156615y;

    /* renamed from: z */
    public int f156616z;

    public LocationWidget(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f156600g = new int[]{R.id.mav, R.id.maw, R.id.max, R.id.maz, R.id.mb0};
        this.f156601h = new ImageView[5];
        this.f156607q = -1000.0f;
        this.f156608r = -1000.0f;
        this.f156614x = 0;
        this.f156615y = null;
        this.f156616z = 0;
        this.A = 0.0f;
        this.B = 0.0f;
        this.C = 0.0f;
        this.D = -1;
        ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
        this.E = ru0.p.d();
        this.F = null;
        this.H = new e5(this);
        this.I = null;
        c((MMActivity) context);
    }

    public static /* synthetic */ Activity a(LocationWidget locationWidget) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.LocationWidget");
        Activity activity = locationWidget.f156597d;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.LocationWidget");
        return activity;
    }

    public void b() {
        SnsMethodCalculate.markStartTimeMs("doClickAfterPermission", "com.tencent.mm.plugin.sns.ui.LocationWidget");
        Intent intent = new Intent();
        intent.putExtra("near_life_scene", 1);
        try {
            qv3 qv3Var = this.f156615y;
            if (qv3Var != null) {
                intent.putExtra("get_poi_item_buf", qv3Var.toByteArray());
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LocationWidget", e16, "", new Object[0]);
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f156613w)) {
            intent.putExtra("get_poi_classify_id", this.f156613w);
        }
        intent.putExtra("get_lat", this.f156607q);
        intent.putExtra("get_lng", this.f156608r);
        intent.putExtra("request_id", this.G);
        intent.putExtra("show_distance", true);
        f5 f5Var = this.F;
        if (f5Var != null) {
            SnsUploadUI snsUploadUI = (SnsUploadUI) f5Var;
            snsUploadUI.getClass();
            SnsMethodCalculate.markStartTimeMs("reqPicLatLongList", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            z4 z4Var = snsUploadUI.f157811v;
            if (z4Var instanceof o7) {
                o7 o7Var = (o7) z4Var;
                o7Var.getClass();
                SnsMethodCalculate.markStartTimeMs("getPicLatLongList", "com.tencent.mm.plugin.sns.ui.PicWidget");
                ArrayList arrayListD = o7Var.f160086g.d();
                ArrayList arrayList = new ArrayList();
                Iterator it = arrayListD.iterator();
                while (it.hasNext()) {
                    eo.n nVar = (eo.n) ((HashMap) o7Var.f160089j).get((String) it.next());
                    if (nVar != null) {
                        arrayList.add(nVar);
                    }
                }
                SnsMethodCalculate.markEndTimeMs("getPicLatLongList", "com.tencent.mm.plugin.sns.ui.PicWidget");
                SnsMethodCalculate.markEndTimeMs("reqPicLatLongList", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            } else if (z4Var instanceof t04.a) {
                t04.a aVar = (t04.a) z4Var;
                aVar.getClass();
                SnsMethodCalculate.markStartTimeMs("getPicLatLongList", "com.tencent.mm.plugin.sns.ui.widget.multi_image.MultiPicWidget");
                u04.z0 z0Var = (u04.z0) aVar.k(u04.z0.class);
                z0Var.getClass();
                SnsMethodCalculate.markStartTimeMs("getPicLatLongList", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
                List listD = z0Var.f368903n.d();
                ArrayList arrayList2 = new ArrayList();
                Iterator it5 = ((ArrayList) listD).iterator();
                while (it5.hasNext()) {
                    eo.n nVar2 = (eo.n) z0Var.f368904o.get((String) it5.next());
                    if (nVar2 != null) {
                        arrayList2.add(nVar2);
                    }
                }
                SnsMethodCalculate.markEndTimeMs("getPicLatLongList", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicModelPc");
                SnsMethodCalculate.markEndTimeMs("getPicLatLongList", "com.tencent.mm.plugin.sns.ui.widget.multi_image.MultiPicWidget");
                SnsMethodCalculate.markEndTimeMs("reqPicLatLongList", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            } else {
                SnsMethodCalculate.markEndTimeMs("reqPicLatLongList", "com.tencent.mm.plugin.sns.ui.SnsUploadUI");
            }
        }
        oq4.l.n(getContext(), "nearlife", "com.tencent.mm.plugin.nearlife.ui.CheckInLifeUI", intent, 10);
        com.tencent.mm.plugin.report.service.c1.e(12, 10);
        SnsMethodCalculate.markEndTimeMs("doClickAfterPermission", "com.tencent.mm.plugin.sns.ui.LocationWidget");
    }

    public final void c(MMActivity mMActivity) {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.LocationWidget");
        this.f156597d = mMActivity;
        View viewInflate = View.inflate(mMActivity, getLayoutResource(), this);
        View viewFindViewById = viewInflate.findViewById(R.id.in5);
        this.f156598e = viewFindViewById;
        this.f156604n = (TextView) viewFindViewById.findViewById(R.id.inx);
        this.f156605o = (TextView) this.f156598e.findViewById(R.id.inm);
        this.f156606p = (WeImageView) this.f156598e.findViewById(R.id.inc);
        this.f156599f = viewInflate.findViewById(R.id.mat);
        for (int i16 = 0; i16 < 5; i16++) {
            ImageView imageView = (ImageView) this.f156599f.findViewById(this.f156600g[i16]);
            ImageView[] imageViewArr = this.f156601h;
            imageViewArr[i16] = imageView;
            imageViewArr[i16].setOnClickListener(new c5(this, i16));
        }
        viewInflate.setOnClickListener(new d5(this));
        String stringExtra = mMActivity.getIntent().getStringExtra("kpoi_id");
        this.f156613w = stringExtra;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            this.f156607q = mMActivity.getIntent().getFloatExtra("k_lat", -1000.0f);
            this.f156608r = mMActivity.getIntent().getFloatExtra("k_lng", -1000.0f);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LocationWidget", "init: classifyId:%s, lat:%f, lng:%f", this.f156613w, Float.valueOf(this.f156607q), Float.valueOf(this.f156608r));
            this.f156611u = mMActivity.getIntent().getStringExtra("kpoi_name");
            this.f156610t = mMActivity.getIntent().getStringExtra("Kpoi_address");
            e();
        }
        if (rg0.j1.b().m()) {
            this.f156603m = com.tencent.mm.sdk.platformtools.x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("SnsPostPOICommentSwitch"), 0);
        } else {
            this.f156603m = 0;
        }
        f();
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.LocationWidget");
    }

    public boolean d(int i16, int i17, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.LocationWidget");
        if (intent == null) {
            SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.LocationWidget");
            return true;
        }
        this.f156614x = intent.getIntExtra("get_poi_classify_type", 0);
        this.f156616z = intent.getIntExtra("get_poi_showflag", 0);
        String stringExtra = intent.getStringExtra("get_poi_name");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f156611u = stringExtra;
        String stringExtra2 = intent.getStringExtra("get_poi_city");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f156612v = stringExtra2;
        this.f156607q = intent.getFloatExtra("get_lat", -1000.0f);
        this.f156608r = intent.getFloatExtra("get_lng", -1000.0f);
        this.A = intent.getFloatExtra("get_cur_lat", 0.0f);
        this.B = intent.getFloatExtra("get_cur_lng", 0.0f);
        this.D = intent.getIntExtra("get_loctype", -1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LocationWidget", "onActivityResult: lat:%f lng:%f curlat:%f curlng:%f", Float.valueOf(this.f156607q), Float.valueOf(this.f156608r), Float.valueOf(this.A), Float.valueOf(this.B));
        this.C = intent.getFloatExtra("get_accuracy", 0.0f);
        intent.getBooleanExtra("get_is_mars", true);
        this.G = intent.getStringExtra("request_id");
        this.f156609s = intent.getByteArrayExtra("location_ctx");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f156611u)) {
            String stringExtra3 = intent.getStringExtra("get_poi_address");
            if (stringExtra3 == null) {
                stringExtra3 = "";
            }
            this.f156610t = stringExtra3;
            String stringExtra4 = intent.getStringExtra("get_poi_classify_id");
            if (stringExtra4 == null) {
                stringExtra4 = "";
            }
            this.f156613w = stringExtra4;
            qv3 qv3Var = new qv3();
            this.f156615y = qv3Var;
            double d16 = this.f156607q;
            double d17 = this.f156608r;
            try {
                qv3 qv3Var2 = (qv3) qv3Var.parseFrom(intent.getByteArrayExtra("get_poi_item_buf"));
                this.f156615y = qv3Var2;
                d16 = qv3Var2.f408545z;
                d17 = qv3Var2.f408544y;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LocationWidget", e16, "", new Object[0]);
                this.f156615y = null;
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f156613w)) {
                qv3 qv3Var3 = new qv3();
                this.f156615y = qv3Var3;
                qv3Var3.f408526d = this.f156613w;
                qv3Var3.f408535p = this.f156614x;
                qv3Var3.f408527e = this.f156611u;
                qv3Var3.A = this.f156612v;
                qv3Var3.f408545z = d16;
                qv3Var3.f408544y = d17;
                LinkedList linkedList = qv3Var3.f408532m;
                oh5 oh5Var = new oh5();
                oh5Var.f406577d = this.f156610t;
                oh5Var.f406578e = true;
                linkedList.add(oh5Var);
            }
        } else if (com.tencent.mm.sdk.platformtools.x8.K0(this.f156612v)) {
            this.f156607q = -1000.0f;
            this.f156608r = -1000.0f;
            this.f156611u = "";
            this.f156610t = "";
            this.f156612v = "";
            this.f156613w = "";
            this.f156615y = null;
        } else {
            this.f156611u = "";
            this.f156610t = "";
            this.f156613w = "";
            this.f156615y = null;
        }
        e();
        f();
        g5 g5Var = new g5(this);
        this.I = g5Var;
        SnsMethodCalculate.markStartTimeMs("feed", "com.tencent.mm.plugin.sns.ui.LocationWidget$ReportInfo");
        g5Var.f158607a = intent.getIntExtra("report_index", -1);
        g5Var.f158608b = intent.getLongExtra("first_start_time", 0L);
        g5Var.f158609c = intent.getLongExtra("lastSuccStamp", 0L);
        g5Var.f158610d = intent.getLongExtra("firstSuccStamp", 0L);
        g5Var.f158611e = intent.getIntExtra("reqLoadCnt", 0);
        g5Var.f158612f = intent.getIntExtra("entry_time", 0);
        g5Var.f158613g = intent.getStringExtra("search_id");
        SnsMethodCalculate.markEndTimeMs("feed", "com.tencent.mm.plugin.sns.ui.LocationWidget$ReportInfo");
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.LocationWidget");
        return true;
    }

    public final void e() {
        SnsMethodCalculate.markStartTimeMs("updatePoiName", "com.tencent.mm.plugin.sns.ui.LocationWidget");
        if (this.f156604n != null && this.f156605o != null) {
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f156611u)) {
                if (com.tencent.mm.sdk.platformtools.x8.K0(this.f156612v)) {
                    this.f156604n.setText(this.f156611u);
                } else {
                    this.f156604n.setText(this.f156612v + "\u00b7" + this.f156611u);
                }
                this.f156604n.setTextColor(getResources().getColor(R.color.su));
                this.f156605o.setVisibility(8);
            } else if (com.tencent.mm.sdk.platformtools.x8.K0(this.f156612v)) {
                this.f156604n.setText(R.string.jce);
                this.f156604n.setTextColor(getResources().getColor(R.color.a0c));
                this.f156605o.setVisibility(8);
            } else {
                this.f156604n.setText(this.f156612v);
                this.f156604n.setTextColor(getResources().getColor(R.color.su));
                this.f156605o.setVisibility(8);
            }
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f156611u) && com.tencent.mm.sdk.platformtools.x8.K0(this.f156612v)) {
            this.f156606p.s(R.raw.album_location_icon_normal, R.color.ui);
        } else {
            this.f156606p.s(R.raw.album_location_icon_pressed, R.color.aaq);
        }
        SnsMethodCalculate.markEndTimeMs("updatePoiName", "com.tencent.mm.plugin.sns.ui.LocationWidget");
    }

    public final void f() {
        int i16;
        ImageView[] imageViewArr;
        SnsMethodCalculate.markStartTimeMs("updateScoreItem", "com.tencent.mm.plugin.sns.ui.LocationWidget");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LocationWidget", "updateScoreItem scoreSwtich:%d, classifyId:%s, poiClassifyType:%d, showFlag:%d, isOverSea:%b", Integer.valueOf(this.f156603m), this.f156613w, Integer.valueOf(this.f156614x), Integer.valueOf(this.f156616z), Boolean.valueOf(com.tencent.mm.sdk.platformtools.x9.a()));
        int i17 = 0;
        if (com.tencent.mm.sdk.platformtools.x9.a() || this.f156603m == 0 || com.tencent.mm.sdk.platformtools.x8.K0(this.f156613w) || this.f156614x == 1 || (this.f156616z & 1) == 0) {
            View view = this.f156599f;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/LocationWidget", "updateScoreItem", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/LocationWidget", "updateScoreItem", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            SnsMethodCalculate.markEndTimeMs("updateScoreItem", "com.tencent.mm.plugin.sns.ui.LocationWidget");
            return;
        }
        View view2 = this.f156599f;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/LocationWidget", "updateScoreItem", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/LocationWidget", "updateScoreItem", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        while (true) {
            i16 = this.f156602i;
            imageViewArr = this.f156601h;
            if (i17 >= i16) {
                break;
            }
            imageViewArr[i17].setImageResource(getSelectedStarImageResource());
            i17++;
        }
        while (i16 < 5) {
            imageViewArr[i16].setImageResource(getNormalStarImageResource());
            i16++;
        }
        SnsMethodCalculate.markEndTimeMs("updateScoreItem", "com.tencent.mm.plugin.sns.ui.LocationWidget");
    }

    public i24 getCurLocation() {
        SnsMethodCalculate.markStartTimeMs("getCurLocation", "com.tencent.mm.plugin.sns.ui.LocationWidget");
        i24 i24Var = new i24();
        i24Var.f401271e = this.A;
        i24Var.f401270d = this.B;
        i24Var.f401281r = this.C;
        i24Var.f401280q = this.D;
        SnsMethodCalculate.markEndTimeMs("getCurLocation", "com.tencent.mm.plugin.sns.ui.LocationWidget");
        return i24Var;
    }

    public int getLayoutResource() {
        SnsMethodCalculate.markStartTimeMs("getLayoutResource", "com.tencent.mm.plugin.sns.ui.LocationWidget");
        SnsMethodCalculate.markEndTimeMs("getLayoutResource", "com.tencent.mm.plugin.sns.ui.LocationWidget");
        return R.layout.bss;
    }

    public i24 getLocation() {
        SnsMethodCalculate.markStartTimeMs(com.tencent.mm.plugin.appbrand.jsapi.lbs.e0.NAME, "com.tencent.mm.plugin.sns.ui.LocationWidget");
        i24 i24Var = new i24();
        i24Var.f401271e = this.f156607q;
        i24Var.f401270d = this.f156608r;
        i24Var.f401279p = 0;
        i24Var.f401283t = this.f156602i;
        if (this.f156609s != null) {
            i24Var.f401282s = new com.tencent.mm.protobuf.g(this.f156609s);
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f156611u)) {
            i24Var.f401274h = this.f156610t;
            i24Var.f401273g = this.f156611u;
            i24Var.f401275i = this.f156613w;
            i24Var.f401272f = this.f156612v;
            int i16 = this.f156614x;
            if (i16 != 0 && i16 == 1) {
                i24Var.f401276m = 2;
            } else {
                i24Var.f401276m = 1;
            }
        } else if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f156612v)) {
            i24Var.f401272f = this.f156612v;
        }
        SnsMethodCalculate.markStartTimeMs("reportDirectly", "com.tencent.mm.plugin.sns.ui.LocationWidget");
        if (this.I == null) {
            SnsMethodCalculate.markEndTimeMs("reportDirectly", "com.tencent.mm.plugin.sns.ui.LocationWidget");
        } else {
            String str = String.format("%f/%f", Float.valueOf(i24Var.f401271e), Float.valueOf(i24Var.f401270d));
            new StringBuilder("index ").append(this.I.f158607a);
            new StringBuilder("firstStartStamp ").append(this.I.f158608b);
            new StringBuilder("lastSuccStamp ").append(this.I.f158610d);
            new StringBuilder("firstSuccStamp ").append(this.I.f158609c);
            new StringBuilder("reqLoadCnt ").append(this.I.f158611e);
            new StringBuilder("classifyId ").append(this.f156613w);
            new StringBuilder("entryTime ").append(this.I.f158612f);
            new StringBuilder("searchId").append(this.I.f158613g);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11135, 5, Integer.valueOf(this.I.f158607a + 1), Long.valueOf(this.I.f158608b), Long.valueOf(this.I.f158610d), Long.valueOf(System.currentTimeMillis()), Long.valueOf(this.I.f158609c), Integer.valueOf(this.I.f158611e), str, this.f156613w, Integer.valueOf(this.I.f158612f), this.I.f158613g, vn.w0.g(true));
            SnsMethodCalculate.markEndTimeMs("reportDirectly", "com.tencent.mm.plugin.sns.ui.LocationWidget");
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LocationWidget", "getLocation: lat:%f lng:%f", Float.valueOf(this.f156607q), Float.valueOf(this.f156608r));
        SnsMethodCalculate.markEndTimeMs(com.tencent.mm.plugin.appbrand.jsapi.lbs.e0.NAME, "com.tencent.mm.plugin.sns.ui.LocationWidget");
        return i24Var;
    }

    public int getNormalStarImageResource() {
        SnsMethodCalculate.markStartTimeMs("getNormalStarImageResource", "com.tencent.mm.plugin.sns.ui.LocationWidget");
        SnsMethodCalculate.markEndTimeMs("getNormalStarImageResource", "com.tencent.mm.plugin.sns.ui.LocationWidget");
        return R.raw.sns_shoot_star_normal;
    }

    public int getNormalStateImageResource() {
        SnsMethodCalculate.markStartTimeMs("getNormalStateImageResource", "com.tencent.mm.plugin.sns.ui.LocationWidget");
        SnsMethodCalculate.markEndTimeMs("getNormalStateImageResource", "com.tencent.mm.plugin.sns.ui.LocationWidget");
        return R.raw.album_location_icon_normal;
    }

    public int getSelectedStarImageResource() {
        SnsMethodCalculate.markStartTimeMs("getSelectedStarImageResource", "com.tencent.mm.plugin.sns.ui.LocationWidget");
        SnsMethodCalculate.markEndTimeMs("getSelectedStarImageResource", "com.tencent.mm.plugin.sns.ui.LocationWidget");
        return R.raw.sns_shoot_star_selected;
    }

    public int getSelectedStateImageResource() {
        SnsMethodCalculate.markStartTimeMs("getSelectedStateImageResource", "com.tencent.mm.plugin.sns.ui.LocationWidget");
        SnsMethodCalculate.markEndTimeMs("getSelectedStateImageResource", "com.tencent.mm.plugin.sns.ui.LocationWidget");
        return R.raw.album_location_icon_pressed;
    }

    public int getShowFlag() {
        SnsMethodCalculate.markStartTimeMs("getShowFlag", "com.tencent.mm.plugin.sns.ui.LocationWidget");
        int i16 = this.f156616z;
        SnsMethodCalculate.markEndTimeMs("getShowFlag", "com.tencent.mm.plugin.sns.ui.LocationWidget");
        return i16;
    }

    public void setLocationWidgetListener(f5 f5Var) {
        SnsMethodCalculate.markStartTimeMs("setLocationWidgetListener", "com.tencent.mm.plugin.sns.ui.LocationWidget");
        this.F = f5Var;
        SnsMethodCalculate.markEndTimeMs("setLocationWidgetListener", "com.tencent.mm.plugin.sns.ui.LocationWidget");
    }

    public LocationWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f156600g = new int[]{R.id.mav, R.id.maw, R.id.max, R.id.maz, R.id.mb0};
        this.f156601h = new ImageView[5];
        this.f156607q = -1000.0f;
        this.f156608r = -1000.0f;
        this.f156614x = 0;
        this.f156615y = null;
        this.f156616z = 0;
        this.A = 0.0f;
        this.B = 0.0f;
        this.C = 0.0f;
        this.D = -1;
        ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
        this.E = ru0.p.d();
        this.F = null;
        this.H = new e5(this);
        this.I = null;
        c((MMActivity) context);
    }
}
