package com.tencent.mm.plugin.aa.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.mapsdk.internal.km;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.LaunchAAEvent;
import com.tencent.mm.autogen.mmdata.rpt.GroupPayPfClickReportStruct;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.plugin.aa.model.cgi.NetSceneNewAAQueryPFInfo$AALaunchItemParcel;
import com.tencent.mm.plugin.aa.model.cgi.NetSceneNewAAQueryPFInfo$PfInfoParcel;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.wallet_core.ui.WcPayBannerView;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import dl.ni;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public class LaunchAAUI extends BaseAAPresenterActivity implements com.tencent.mm.ui.tools.w3 {
    public static final /* synthetic */ int K1 = 0;
    public ImageView A;
    public TextView B;
    public ViewGroup B1;
    public ViewGroup C;
    public TextView C1;
    public WalletFormView D;
    public TextView E;
    public com.tencent.mm.ui.tools.z3 E1;
    public ViewGroup F;
    public ViewGroup G;
    public ScrollView H1;
    public ViewGroup I;
    public View I1;

    /* renamed from: J */
    public ViewGroup f68320J;
    public WcPayBannerView J1;
    public ViewGroup K;
    public ViewGroup L;
    public ViewGroup M;
    public TextView N;
    public TextView P;
    public ViewGroup Q;
    public Button T;
    public Dialog U;
    public TextView V;
    public String Z;

    /* renamed from: l1 */
    public int f68323l1;

    /* renamed from: p0 */
    public long f68328p0;

    /* renamed from: q */
    public MMEditText f68330q;

    /* renamed from: q1 */
    public String f68331q1;

    /* renamed from: r */
    public TextView f68332r;

    /* renamed from: s */
    public TextView f68334s;

    /* renamed from: s1 */
    public String f68335s1;

    /* renamed from: t */
    public TextView f68336t;

    /* renamed from: t1 */
    public Dialog f68337t1;

    /* renamed from: u */
    public TextView f68338u;

    /* renamed from: v */
    public LinearLayout f68340v;

    /* renamed from: w */
    public RelativeLayout f68342w;

    /* renamed from: x */
    public LinearLayout f68344x;

    /* renamed from: x0 */
    public String f68345x0;

    /* renamed from: x1 */
    public hx2.a f68346x1;

    /* renamed from: y */
    public ImageView f68347y;

    /* renamed from: y0 */
    public int f68348y0;

    /* renamed from: z */
    public TextView f68350z;

    /* renamed from: h */
    public final lz0.m f68321h = (lz0.m) this.f68293f.a(this, lz0.m.class);

    /* renamed from: i */
    public int f68322i = 2;

    /* renamed from: m */
    public int f68324m = 4;

    /* renamed from: n */
    public String f68325n = null;

    /* renamed from: o */
    public boolean f68326o = false;

    /* renamed from: p */
    public boolean f68327p = false;
    public List H = new ArrayList();
    public final Map R = new HashMap();
    public final Map S = new HashMap();
    public iz0.i W = new iz0.i();
    public boolean X = false;
    public long Y = 0;

    /* renamed from: p1 */
    public String f68329p1 = "";

    /* renamed from: r1 */
    public NetSceneNewAAQueryPFInfo$PfInfoParcel f68333r1 = null;

    /* renamed from: u1 */
    public boolean f68339u1 = false;

    /* renamed from: v1 */
    public Dialog f68341v1 = null;

    /* renamed from: w1 */
    public int f68343w1 = 0;

    /* renamed from: y1 */
    public final ArrayList f68349y1 = new ArrayList();

    /* renamed from: z1 */
    public final ArrayList f68351z1 = new ArrayList();
    public List A1 = new ArrayList();
    public final IListener D1 = new IListener<LaunchAAEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.aa.ui.LaunchAAUI.1
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1137642263;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            LaunchAAEvent launchAAEvent = (LaunchAAEvent) iEvent;
            if (launchAAEvent != null) {
                ni niVar = launchAAEvent.f51810g;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "launchAAEventIListener %s", niVar.f213672c);
                Context context = niVar.f213670a;
                String str = niVar.f213672c;
                ArrayList arrayList = niVar.f213671b;
                int i16 = LaunchAAUI.K1;
                LaunchAAUI.this.j7(context, str, true, arrayList);
            }
            return true;
        }
    };
    public int F1 = 0;
    public int G1 = 0;

    /* renamed from: com.tencent.mm.plugin.aa.ui.LaunchAAUI$1 */
    public class AnonymousClass1 extends IListener<LaunchAAEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1137642263;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            LaunchAAEvent launchAAEvent = (LaunchAAEvent) iEvent;
            if (launchAAEvent != null) {
                ni niVar = launchAAEvent.f51810g;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "launchAAEventIListener %s", niVar.f213672c);
                Context context = niVar.f213670a;
                String str = niVar.f213672c;
                ArrayList arrayList = niVar.f213671b;
                int i16 = LaunchAAUI.K1;
                LaunchAAUI.this.j7(context, str, true, arrayList);
            }
            return true;
        }
    }

    public static void X6(LaunchAAUI launchAAUI, int i16, List list) throws ClassNotFoundException {
        int iMin;
        launchAAUI.getClass();
        Intent intent = new Intent(launchAAUI, (Class<?>) AASelectContactUI.class);
        intent.putExtra("titile", launchAAUI.getString(R.string.gaq));
        intent.putExtra("list_type", 12);
        intent.putExtra("chatroomName", launchAAUI.f68325n);
        intent.putExtra("enter_scene", launchAAUI.f68348y0);
        intent.putExtra("enter_mode", launchAAUI.f68322i);
        intent.putExtra("enter_sub_mode", launchAAUI.f68324m);
        intent.putExtra("group_solitatire_flag", launchAAUI.f68343w1);
        if (launchAAUI.i7()) {
            intent.putStringArrayListExtra("group_solitatire_username_list", launchAAUI.f68349y1);
            intent.putStringArrayListExtra("group_solitatire_desc_list", launchAAUI.f68351z1);
        }
        if (list != null) {
            intent.putExtra("already_select_contact", x8.c1(list, ","));
        }
        if (launchAAUI.Z6() && launchAAUI.f68333r1.f68237f != null) {
            ArrayList<String> arrayList = new ArrayList<>();
            Iterator it = launchAAUI.f68333r1.f68237f.iterator();
            while (it.hasNext()) {
                arrayList.add(((NetSceneNewAAQueryPFInfo$AALaunchItemParcel) it.next()).f68226d);
            }
            intent.putStringArrayListExtra("third_party_usernamelist", arrayList);
        }
        if (launchAAUI.Z6()) {
            iMin = launchAAUI.f68333r1.f68237f.size();
        } else if (com.tencent.mm.storage.d3.E4(launchAAUI.f68325n)) {
            iMin = Math.min(launchAAUI.W.c(), launchAAUI.b7(launchAAUI.f68322i == 3 && launchAAUI.f68324m == 4).size());
        } else {
            iMin = Math.min(launchAAUI.W.c(), 2);
        }
        intent.putExtra("max_select_num", iMin);
        intent.putExtra("select_type", 1);
        launchAAUI.startActivityForResult(intent, i16);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13721, 2, 2);
    }

    public static void Y6(LaunchAAUI launchAAUI, String str) {
        if (!launchAAUI.Z6()) {
            str = launchAAUI.getIntent().getStringExtra("chatroom_name");
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "[goToChattingUI] username:%s", str);
        Intent intentPutExtra = new Intent().putExtra("Main_User", str);
        intentPutExtra.putExtra("From_fail_notify", true);
        intentPutExtra.addFlags(67108864);
        intentPutExtra.addFlags(536870912);
        oq4.l.u(launchAAUI, "com.tencent.mm.ui.LauncherUI", intentPutExtra, null);
    }

    public static boolean f7(List list) {
        if (list == null) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (x8.D0((String) it.next(), nt0.w1.s())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void A7() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 341
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.aa.ui.LaunchAAUI.A7():void");
    }

    public void W6(int i16) {
        if (Z6()) {
            GroupPayPfClickReportStruct groupPayPfClickReportStruct = new GroupPayPfClickReportStruct();
            groupPayPfClickReportStruct.f55559d = i16;
            groupPayPfClickReportStruct.k();
        }
    }

    public final boolean Z6() {
        return this.f68348y0 == 6;
    }

    public String a7() {
        return new com.tencent.mm.vfs.r6(getContext().getCacheDir() + "/aaTempPho", "aa_share_bitmap.jpg").o();
    }

    public ArrayList b7(boolean z16) {
        ArrayList arrayList = new ArrayList();
        if (i7()) {
            arrayList.addAll(iz0.o.k(c7(), this.f68325n, z16, true));
        } else {
            arrayList.addAll(c7());
        }
        return arrayList;
    }

    public final List c7() {
        ArrayList arrayList = new ArrayList();
        if (i7()) {
            arrayList.addAll(this.f68349y1);
        } else {
            arrayList.addAll(iz0.o.i(this.f68325n));
        }
        return arrayList;
    }

    public final void d7(ArrayList arrayList) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "go to contact", null);
        Intent intent = new Intent();
        intent.putExtra("key_from_scene", 3);
        intent.putExtra("Select_Conv_Type", 3);
        intent.putExtra("select_is_ret", false);
        intent.putExtra("mutil_select_is_ret", false);
        intent.putExtra("Select_block_List", nt0.w1.s());
        if (arrayList != null) {
            StringBuilder sb6 = new StringBuilder();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                sb6.append((String) it.next());
                sb6.append(",");
            }
            if (sb6.length() - 1 >= 0) {
                sb6.deleteCharAt(sb6.length() - 1);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "gotoSelectContactUI %s", sb6.toString());
            intent.putExtra("recent_remittance_contact_list", sb6.toString());
        }
        if (this.f68322i == 2) {
            StringBuilder sb7 = new StringBuilder();
            Iterator it5 = this.H.iterator();
            while (it5.hasNext()) {
                sb7.append((String) it5.next());
                sb7.append(",");
            }
            if (sb7.length() - 1 >= 0) {
                sb7.deleteCharAt(sb7.length() - 1);
            }
            intent.putExtra("key_include_username_list", sb7.toString());
        } else {
            StringBuilder sb8 = new StringBuilder();
            Iterator it6 = ((HashMap) this.R).keySet().iterator();
            while (it6.hasNext()) {
                sb8.append((String) it6.next());
                sb8.append(",");
            }
            if (sb8.length() - 1 >= 0) {
                sb8.deleteCharAt(sb8.length() - 1);
            }
            intent.putExtra("key_include_username_list", sb8.toString());
        }
        if (Z6()) {
            intent.putExtra("key_title", this.f68330q.getText().toString());
        }
        oq4.l.n(getContext(), "remittance", ".ui.SelectRemittanceContactUI", intent, km.f31538e);
        W6(10);
    }

    public final void e7() {
        this.X = false;
        if (this.V.getVisibility() != 8) {
            this.V.startAnimation(AnimationUtils.loadAnimation(this, R.anim.cs));
            this.V.setVisibility(8);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        try {
            hideVKB();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Aa.LaunchAAUI", "%s %s", e16.getClass().getSimpleName(), e16.getMessage());
        }
    }

    public final void g7(ArrayList arrayList) {
        Map map = this.R;
        ((HashMap) map).clear();
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String[] strArrSplit = ((String) it.next()).split(",");
            HashMap map2 = (HashMap) map;
            map2.put(strArrSplit[0], Double.valueOf(x8.F(strArrSplit[1], 0.0d)));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bnn;
    }

    public final void h7() {
        String string = this.f68322i == 3 ? this.f68324m == 4 ? getString(R.string.gal) : getString(R.string.gak) : getString(R.string.gaj);
        oj.o0(this.B.getPaint(), 0.8f);
        this.B.setText(string);
        this.f68340v.setContentDescription(getString(R.string.gam) + ((Object) this.B.getText()));
        this.f68340v.setClickable(true);
        this.f68340v.setOnClickListener(new s3(this));
        this.f68340v.post(new t3(this));
    }

    public final boolean i7() {
        return this.f68343w1 == 1;
    }

    public final void j7(Context context, String str, boolean z16, ArrayList arrayList) {
        List list;
        int size;
        double dF;
        int i16;
        com.tencent.mm.plugin.report.service.g0 g0Var;
        W6(9);
        if (this.f68322i != 2) {
            e7();
            Dialog dialog = this.U;
            if (dialog != null) {
                dialog.dismiss();
            }
            this.U = com.tencent.mm.wallet_core.ui.b2.e(context, false, false, null);
            if (!x8.K0(this.f68331q1)) {
                if (this.f68323l1 == 2 && n7(this.f68331q1) && com.tencent.mm.vfs.w6.k(a7())) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "set local imagePath :%s", a7());
                    this.f68331q1 = a7();
                }
                new iz0.h(this.f68331q1, new g4(this, context, str, z16, arrayList)).a();
                return;
            }
            if (this.f68324m != 4) {
                l7(context, str, "", "", z16, arrayList);
                return;
            } else if (i7()) {
                m7(context, str, "", "", z16, this.A1);
                return;
            } else {
                m7(context, str, "", "", z16, arrayList);
                return;
            }
        }
        if (x8.K0(this.D.getText()) || (list = this.H) == null || list.size() == 0) {
            return;
        }
        e7();
        com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var2.c(13721, 2, 3);
        try {
            if (z16) {
                size = arrayList != null ? arrayList.size() : 0;
                dF = x8.F(this.f68334s.getText().toString(), 0.0d) * size;
            } else {
                List list2 = this.H;
                size = list2 != null ? list2.size() : 0;
                dF = x8.F(this.D.getText(), 0.0d);
            }
            int i17 = size;
            double d16 = dF;
            String string = this.f68330q.getText().toString();
            if (x8.K0(string)) {
                string = getString(R.string.g_z);
            }
            String str2 = string;
            if (i17 > 0) {
                Dialog dialog2 = this.U;
                if (dialog2 != null) {
                    dialog2.dismiss();
                }
                this.U = com.tencent.mm.wallet_core.ui.b2.e(context, false, false, null);
                if (x8.K0(this.f68331q1)) {
                    i16 = 1;
                    g0Var = g0Var2;
                    if (z16) {
                        k7(context, str, i17, str2, d16, arrayList, "", "");
                    } else {
                        k7(context, str, i17, str2, d16, this.H, "", "");
                    }
                } else {
                    if (this.f68323l1 == 2 && n7(this.f68331q1) && com.tencent.mm.vfs.w6.k(a7())) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "set local imagePath :%s", a7());
                        this.f68331q1 = a7();
                    }
                    i16 = 1;
                    g0Var = g0Var2;
                    new iz0.h(this.f68331q1, new d4(this, z16, context, str, i17, str2, d16, arrayList)).a();
                }
            } else {
                i16 = 1;
                g0Var = g0Var2;
            }
            Object[] objArr = new Object[5];
            objArr[0] = Integer.valueOf(i16);
            objArr[i16] = c7();
            objArr[2] = Integer.valueOf(i17);
            objArr[3] = Double.valueOf(d16 * 100.0d);
            objArr[4] = str2;
            g0Var.c(13723, objArr);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Aa.LaunchAAUI", "launchAAByMoney mode: %s error: %s", Integer.valueOf(this.f68322i), e16.getMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void k7(android.content.Context r19, java.lang.String r20, int r21, java.lang.String r22, double r23, java.util.List r25, java.lang.String r26, java.lang.String r27) {
        /*
            Method dump skipped, instructions count: 440
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.aa.ui.LaunchAAUI.k7(android.content.Context, java.lang.String, int, java.lang.String, double, java.util.List, java.lang.String, java.lang.String):void");
    }

    public final void l7(Context context, String str, String str2, String str3, boolean z16, List list) {
        Iterator it;
        ((d73.g) ((mq4.r) bv4.n0.c(mq4.r.class))).ma(this, 7, 5);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13721, 3, 3);
        HashMap map = new HashMap();
        try {
            String string = this.f68330q.getText().toString();
            if (x8.K0(string)) {
                string = getString(R.string.g_z);
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            HashMap map2 = new HashMap();
            Map map3 = this.R;
            Iterator it5 = ((HashMap) map3).keySet().iterator();
            long j16 = 0;
            while (it5.hasNext()) {
                String str4 = (String) it5.next();
                if (!z16 || list.contains(str4)) {
                    double dDoubleValue = ((Double) ((HashMap) map3).get(str4)).doubleValue();
                    wq4.o oVar = new wq4.o();
                    oVar.f406163e = com.tencent.mm.wallet_core.ui.r1.l0(String.valueOf(dDoubleValue), "100");
                    oVar.f406162d = str4;
                    arrayList.add(oVar);
                    j16 += oVar.f406163e;
                    arrayList2.add("" + oVar.f406163e);
                    map2.put(oVar.f406162d, oVar);
                    map3 = map3;
                    it5 = it5;
                }
            }
            wq4.o oVar2 = new wq4.o();
            oVar2.f406162d = nt0.w1.s();
            oVar2.f406163e = j16;
            map.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, string);
            map.put("totalPayAmount", Long.valueOf(j16));
            map.put("payerlist", arrayList);
            if (i7()) {
                map.put("isGroupSolitatire", Boolean.TRUE);
                List listC7 = c7();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it6 = ((ArrayList) listC7).iterator();
                while (it6.hasNext()) {
                    String str5 = (String) it6.next();
                    if (map2.containsKey(str5)) {
                        it = it6;
                        arrayList3.add((wq4.o) map2.get(str5));
                        arrayList4.add(str5);
                    } else {
                        it = it6;
                    }
                    it6 = it;
                }
                map.put("payerlist", arrayList3);
                map.put("payerlistGroupSolitatire", iz0.o.g(this.f68346x1, arrayList4));
            } else {
                map.put("isGroupSolitatire", Boolean.FALSE);
                map.put("payerlistGroupSolitatire", new ArrayList());
            }
            map.put("chatRoomName", str);
            map.put(AppMeasurement.Param.TIMESTAMP, Long.valueOf(this.Y));
            map.put("pic_cdn_url", str2);
            map.put("pic_cdn_thumb_url", str3);
            if (!x8.K0(this.f68331q1)) {
                map.put("pic_cdn_md5", rj.k.e(this.f68331q1));
            }
            if (Z6()) {
                map.put("pf_order_no", this.f68335s1);
            }
            lz0.l lVar = this.f68321h.f301448c;
            lVar.getClass();
            ((e65.q) ((e65.q) e65.u.e(map)).u(lVar).s(new o4(this, str, context))).p(new n4(this, context));
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13723, 2, Integer.valueOf(((ArrayList) c7()).size()), Integer.valueOf(arrayList.size() + 1), Long.valueOf(j16), string, x8.c1(arrayList2, ","));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Aa.LaunchAAUI", "launchAAByPerson error: %s", e16.getMessage());
        }
    }

    public final void m7(Context context, String str, String str2, String str3, boolean z16, List list) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "launchAAByPersonCustomize", null);
        ((d73.g) ((mq4.r) bv4.n0.c(mq4.r.class))).ma(this, 7, 5);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13721, 8, 2);
        HashMap map = new HashMap();
        try {
            String string = this.f68330q.getText().toString();
            if (x8.K0(string)) {
                string = getString(R.string.g_z);
            }
            map.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, string);
            map.put("chatRoomName", str);
            map.put(AppMeasurement.Param.TIMESTAMP, Long.valueOf(this.Y));
            map.put("pic_cdn_url", str2);
            map.put("pic_cdn_thumb_url", str3);
            if (!x8.K0(this.f68331q1)) {
                map.put("pic_cdn_md5", rj.k.e(this.f68331q1));
            }
            if (Z6()) {
                map.put("pf_order_no", this.f68335s1);
            }
            if (i7()) {
                map.put("isGroupSolitatire", Boolean.TRUE);
                map.put("payerlistGroupSolitatire", iz0.o.g(this.f68346x1, list));
            } else {
                map.put("isGroupSolitatire", Boolean.FALSE);
                map.put("payerlistGroupSolitatire", new ArrayList());
            }
            lz0.k kVar = this.f68321h.f301449d;
            kVar.getClass();
            ((e65.q) ((e65.q) e65.u.e(map)).u(kVar).s(new t4(this, str, context))).p(new s4(this, context));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Aa.LaunchAAUI", "launchAAByPersonCustomize error: %s", e16.getMessage());
        }
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) {
        if (i16 > 0 && this.F1 <= 0) {
            this.G1 = i16;
            this.F1 = i16;
            s7();
        }
        if (i16 > 0 || this.F1 <= 0) {
            return;
        }
        this.F1 = i16;
        this.I1.postDelayed(new g5(this), 50L);
        this.I1.postDelayed(new h5(this), 100L);
    }

    public final boolean n7(String str) throws Throwable {
        BitmapFactory.Options options;
        BitmapFactory.Options options2;
        int i16;
        int i17;
        try {
            options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            com.tencent.mm.sdk.platformtools.x.F(str, options);
            options2 = new BitmapFactory.Options();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "bitmap width\uff1a %s , height\uff1a %s", Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight));
            i16 = options.outWidth;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Aa.LaunchAAUI", "decode file to bitmap error! " + e16.getMessage(), null);
        }
        if (i16 > 4 && (i17 = options.outHeight) > 4) {
            if (i16 * i17 < 5242880) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "dont handle\uff1asizeOption.outWidth * sizeOption.outHeight * 2 < MAX_BITMAP_SIZE", null);
                return false;
            }
            int iCeil = (int) Math.ceil((i16 * i17) / 5242880);
            options2.inSampleSize = iCeil;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "need handle\uff1abitmap too large sample:%s", Integer.valueOf(iCeil));
            Bitmap bitmapS0 = com.tencent.mm.sdk.platformtools.x.s0(com.tencent.mm.sdk.platformtools.x.F(str, options2), Exif.fromFile(str).getOrientationInDegree());
            if (com.tencent.mm.vfs.w6.k(a7())) {
                com.tencent.mm.vfs.w6.h(a7());
            }
            com.tencent.mm.sdk.platformtools.x.z0(bitmapS0, 80, Bitmap.CompressFormat.JPEG, a7(), true);
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "dont handle\uff1asizeOption.outWidth <= MIN_IMAGE_SIZE || sizeOption.outHeight <= MIN_IMAGE_SIZE", null);
        return false;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean needExecuteBackListener() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v34, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v35, types: [java.util.List] */
    public final void o7() {
        ?? arrayList;
        if (x8.K0(this.Z)) {
            this.D.setText("");
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "default amount: %s", this.Z);
        }
        this.D.b(new x3(this));
        setEditFocusListener(this.D, 2, false, true);
        this.D.setmContentAbnormalMoneyCheck(true);
        if (Z6()) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = ((HashMap) this.R).keySet().iterator();
            while (it.hasNext()) {
                arrayList2.add((String) it.next());
            }
            this.E.setText(getString(R.string.g_h, Integer.valueOf(arrayList2.size())));
            this.H = arrayList2;
        } else {
            if (!com.tencent.mm.storage.d3.E4(this.f68325n)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "is single chat: %s", this.f68325n);
                arrayList = new ArrayList();
                arrayList.add(nt0.w1.s());
                arrayList.add(this.f68325n);
            } else if (nt0.b2.P(this.f68325n)) {
                arrayList = new ArrayList();
                ArrayList arrayList3 = (ArrayList) c7();
                if (arrayList3.size() > 0) {
                    Iterator it5 = arrayList3.iterator();
                    while (it5.hasNext()) {
                        String str = (String) it5.next();
                        if (!com.tencent.mm.storage.d3.d4(str)) {
                            arrayList.add(str);
                        }
                    }
                }
            } else {
                arrayList = c7();
            }
            this.H = arrayList;
            if (arrayList.size() > this.W.c()) {
                this.H.clear();
                this.E.setText(getString(R.string.hgk));
                z7();
            } else if (!com.tencent.mm.storage.d3.E4(this.f68325n) || nt0.b2.P(this.f68325n)) {
                this.E.setText(getString(R.string.g_h, Integer.valueOf(arrayList.size())));
            } else if (i7()) {
                int size = b7(false).size();
                if (size == arrayList.size()) {
                    this.E.setText(getString(R.string.g_e, Integer.valueOf(arrayList.size())));
                } else {
                    this.E.setText(getString(R.string.g_h, Integer.valueOf(size)));
                }
            } else {
                this.E.setText(getString(R.string.g_d, Integer.valueOf(arrayList.size())));
            }
        }
        this.F.setOnClickListener(new y3(this));
        this.f68326o = false;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws Resources.NotFoundException {
        super.onActivityResult(i16, i17, intent);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "onActivityResult requestCode:%s", Integer.valueOf(i16));
        if (i16 == 233) {
            if (i17 == -1) {
                String stringExtra = intent.getStringExtra("Select_Contact");
                if (this.f68322i == 2) {
                    if (!x8.K0(stringExtra)) {
                        String[] strArrSplit = stringExtra.split(",");
                        this.H.clear();
                        this.H.addAll(Arrays.asList(strArrSplit));
                    }
                    List listC7 = c7();
                    List list = this.H;
                    if (list == null || list.size() != ((ArrayList) listC7).size() || !com.tencent.mm.storage.d3.E4(this.f68325n)) {
                        TextView textView = this.E;
                        Object[] objArr = new Object[1];
                        List list2 = this.H;
                        objArr[0] = Integer.valueOf(list2 != null ? list2.size() : 0);
                        textView.setText(getString(R.string.g_h, objArr));
                    } else if (i7()) {
                        TextView textView2 = this.E;
                        Object[] objArr2 = new Object[1];
                        List list3 = this.H;
                        objArr2[0] = Integer.valueOf(list3 != null ? list3.size() : 0);
                        textView2.setText(getString(R.string.g_e, objArr2));
                    } else {
                        TextView textView3 = this.E;
                        Object[] objArr3 = new Object[1];
                        List list4 = this.H;
                        objArr3[0] = Integer.valueOf(list4 != null ? list4.size() : 0);
                        textView3.setText(getString(R.string.g_d, objArr3));
                    }
                }
                e7();
                List list5 = this.H;
                if (list5 == null || list5.size() <= this.W.c()) {
                    this.f68326o = false;
                } else {
                    this.f68326o = true;
                }
                double dF = x8.F(this.D.getText(), 0.0d);
                if (this.H == null || (dF * 100.0d) / r0.size() <= this.W.b()) {
                    this.f68327p = false;
                } else {
                    this.f68327p = true;
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13722, 2);
                }
                z7();
                y7();
                x7();
                return;
            }
            return;
        }
        if (i16 == 330) {
            if (i17 == -1 && i7() && this.f68322i == 3 && this.f68324m == 4) {
                String stringExtra2 = intent.getStringExtra("Select_Contact");
                if (!x8.K0(stringExtra2)) {
                    String[] strArrSplit2 = stringExtra2.split(",");
                    ((ArrayList) this.A1).clear();
                    ((ArrayList) this.A1).addAll(Arrays.asList(strArrSplit2));
                }
                List listC72 = c7();
                List list6 = this.A1;
                if (list6 != null && ((ArrayList) list6).size() == ((ArrayList) listC72).size() && com.tencent.mm.storage.d3.E4(this.f68325n)) {
                    TextView textView4 = this.C1;
                    Object[] objArr4 = new Object[2];
                    objArr4[0] = Integer.valueOf(((ArrayList) c7()).size());
                    List list7 = this.A1;
                    objArr4[1] = Integer.valueOf(list7 != null ? ((ArrayList) list7).size() : 0);
                    textView4.setText(getString(R.string.g_c, objArr4));
                } else {
                    TextView textView5 = this.C1;
                    Object[] objArr5 = new Object[1];
                    List list8 = this.A1;
                    objArr5[0] = Integer.valueOf(list8 != null ? ((ArrayList) list8).size() : 0);
                    textView5.setText(getString(R.string.g_h, objArr5));
                }
                e7();
                List list9 = this.A1;
                if (list9 == null || ((ArrayList) list9).size() <= this.W.c()) {
                    this.f68326o = false;
                } else {
                    this.f68326o = true;
                }
                double dF2 = x8.F(this.D.getText(), 0.0d);
                if (this.A1 == null || (dF2 * 100.0d) / ((ArrayList) r0).size() <= this.W.b()) {
                    this.f68327p = false;
                } else {
                    this.f68327p = true;
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13722, 2);
                }
                z7();
                y7();
                x7();
                return;
            }
            return;
        }
        if (i16 == 236) {
            if (i17 == -1) {
                try {
                    g7(intent.getStringArrayListExtra("selectUI"));
                    A7();
                    return;
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Aa.LaunchAAUI", "onActivityResult, SELECT_AMOUNT_SELECT_REQUEST_CODE error: %s", e16.getMessage());
                    return;
                }
            }
            return;
        }
        if (i16 != 300) {
            if (i16 == 310) {
                if (i17 == -1) {
                    this.f68323l1 = 2;
                    this.f68331q1 = "";
                    this.A.setVisibility(8);
                    this.f68347y.setVisibility(0);
                    this.f68350z.setVisibility(0);
                    W6(7);
                }
                if (this.A.getVisibility() == 0) {
                    this.f68344x.setClickable(false);
                    return;
                } else {
                    this.f68344x.setClickable(true);
                    return;
                }
            }
            return;
        }
        if (i17 == -1 && intent != null) {
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("key_select_image_list");
            if (stringArrayListExtra == null || stringArrayListExtra.size() == 0) {
                String strB = com.tencent.mm.ui.tools.p0.b(this, intent, py2.a.a());
                if (!x8.K0(strB)) {
                    this.f68331q1 = strB;
                }
            } else {
                this.f68331q1 = stringArrayListExtra.get(0);
            }
            if (!x8.K0(this.f68331q1)) {
                this.f68323l1 = 2;
                this.A.setVisibility(0);
                this.f68347y.setVisibility(8);
                this.f68350z.setVisibility(8);
                com.tencent.mm.graphics.e.c(this.f68331q1);
                this.A.post(new u4(this));
                W6(8);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "SELECT_IMAGE_REQUEST_CODE imagePath:%s", this.f68331q1);
        }
        if (this.A.getVisibility() == 0) {
            this.f68344x.setClickable(false);
        } else {
            this.f68344x.setClickable(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x00da  */
    @Override // com.tencent.mm.plugin.aa.ui.BaseAAPresenterActivity, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r13) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1427
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.aa.ui.LaunchAAUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.plugin.aa.ui.BaseAAPresenterActivity, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        IListener iListener;
        super.onDestroy();
        if (!Z6() || (iListener = this.D1) == null) {
            return;
        }
        iListener.dead();
    }

    @Override // com.tencent.mm.plugin.aa.ui.BaseAAPresenterActivity, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        com.tencent.mm.ui.tools.z3 z3Var = this.E1;
        if (z3Var != null) {
            z3Var.d();
        }
    }

    @Override // com.tencent.mm.plugin.aa.ui.BaseAAPresenterActivity, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.tencent.mm.ui.tools.z3 z3Var = this.E1;
        if (z3Var != null) {
            z3Var.e();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        Map map = this.S;
        if (map != null) {
            ((HashMap) map).clear();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        com.tencent.mm.ui.tools.z3 z3Var = this.E1;
        if (z3Var == null || !z16) {
            return;
        }
        z3Var.e();
    }

    public final void p7() throws Resources.NotFoundException {
        boolean zZ6 = Z6();
        Map map = this.R;
        if (!zZ6) {
            if (i7()) {
                ((HashMap) map).clear();
                A7();
                return;
            }
            return;
        }
        try {
            ArrayList arrayList = this.f68333r1.f68237f;
            ((HashMap) map).clear();
            if (arrayList != null && arrayList.size() > 0) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((HashMap) map).put(((NetSceneNewAAQueryPFInfo$AALaunchItemParcel) it.next()).f68226d, Double.valueOf(r2.f68227e / 100.0d));
                }
            }
            A7();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Aa.LaunchAAUI", "initPersonLaunchView error:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
        }
    }

    public final void q7(View view, View view2) {
        this.f68320J.postDelayed(new f5(this, view2, view), 100L);
    }

    public final void r7() {
        if (Z6()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "fromThirdParty(),user launch by person mode", null);
            this.f68322i = 3;
            this.f68324m = 5;
            return;
        }
        if (this.f68348y0 == 5) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "fromOrderDetail(),user launch by money mode", null);
            this.f68322i = 2;
            return;
        }
        this.W.getClass();
        rg0.j1.i();
        int iIntValue = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_AA_DEFAULT_INT, 2)).intValue();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "defaultMode is \uff1a%s", Integer.valueOf(iIntValue));
        if (iIntValue == 1) {
            this.f68322i = 3;
            this.f68324m = 4;
        } else if (iIntValue != 3) {
            this.f68322i = 2;
        } else {
            this.f68322i = 3;
            this.f68324m = 5;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "aaPayCustomizeOpen switch is \uff1a%s", Boolean.TRUE);
        if (this.f68322i == 3 && Z6()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "mode == AAConstants.MODE_LAUNCH_BY_PERSON && fromThirdParty()", null);
            this.f68324m = 5;
        }
    }

    public final void s7() {
        int i16 = nk.b(getContext()).y;
        int[] iArr = new int[2];
        this.C.getLocationOnScreen(iArr);
        int height = i16 - (iArr[1] + this.C.getHeight());
        int iB = is4.a.b(getContext(), 48);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.I1.getLayoutParams();
        int iB2 = is4.a.b(getContext(), 5) + height;
        int i17 = this.G1;
        if (iB2 >= i17 + iB) {
            q7(this.L, this.M);
            return;
        }
        int iB3 = ((i17 + iB) - height) + is4.a.b(getContext(), 10);
        layoutParams.height = is4.a.b(getContext(), 500);
        this.I1.setLayoutParams(layoutParams);
        this.I1.postDelayed(new i5(this, iB3), 100L);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(iz0.b.class);
    }

    public final void t7(boolean z16) {
        this.T.setEnabled(z16);
        if (z16) {
            this.f68332r.setTextColor(getResources().getColor(R.color.FG_1));
            this.f68334s.setTextColor(getResources().getColor(R.color.a0c));
            this.f68336t.setTextColor(getResources().getColor(R.color.a0c));
        } else {
            this.f68332r.setTextColor(getResources().getColor(R.color.FG_1));
            this.f68334s.setTextColor(getResources().getColor(R.color.ar));
            this.f68336t.setTextColor(getResources().getColor(R.color.ar));
        }
    }

    public final void u7(String str) throws Resources.NotFoundException {
        this.X = true;
        this.V.setVisibility(0);
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this, R.anim.c8);
        animationLoadAnimation.setAnimationListener(new z3(this));
        this.V.startAnimation(animationLoadAnimation);
        this.V.setText(str);
    }

    public final void v7(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "showLaunchComfirmDialog() from scene:%s", Integer.valueOf(this.f68348y0));
        String string = this.f68330q.getText().toString();
        if (x8.K0(string)) {
            string = getString(R.string.g_z);
        }
        if (i7()) {
            string = string.replaceAll("\n", "");
        }
        qo4.o1 o1Var = (qo4.o1) bv4.n0.c(qo4.o1.class);
        ((xp4.j1) o1Var).da(getController(), str, getString(R.string.a1) + string, getString(R.string.a0), new a4(this, str));
        W6(11);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13721, 8, 3);
    }

    public final void w7() throws Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "switchMode", null);
        this.f68326o = false;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.C.getLayoutParams();
        layoutParams.addRule(3, R.id.hua);
        this.C.setLayoutParams(layoutParams);
        if (this.f68322i == 3) {
            if (this.f68324m == 4) {
                this.I.setVisibility(8);
                this.Q.setVisibility(8);
                this.K.setVisibility(0);
                List listC7 = c7();
                if (i7()) {
                    if (this.A1.size() == 0) {
                        this.A1 = b7(true);
                    }
                    this.B1.setVisibility(0);
                    this.C1.setText(getString(R.string.g_c, Integer.valueOf(((ArrayList) listC7).size()), Integer.valueOf(this.A1.size())));
                    this.P.setVisibility(8);
                    RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.C.getLayoutParams();
                    layoutParams2.addRule(3, R.id.hu9);
                    this.C.setLayoutParams(layoutParams2);
                    this.B1.setOnClickListener(new u3(this));
                } else {
                    this.B1.setVisibility(8);
                    this.P.setVisibility(0);
                    this.P.setText(getString(R.string.g_t, Integer.valueOf(((ArrayList) listC7).size())));
                }
            } else {
                this.I.setVisibility(0);
                this.P.setVisibility(8);
                this.Q.setVisibility(0);
                this.K.setVisibility(8);
                this.B1.setVisibility(8);
            }
            this.f68338u.setText(R.string.g_m);
            this.F.setVisibility(8);
            this.G.setVisibility(8);
            this.f68332r.setText(getString(R.string.g_u, 0));
            Map map = this.R;
            if (map != null && ((HashMap) map).size() > this.W.a()) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13722, 8);
                this.f68326o = true;
            }
            if (this.f68326o) {
                u7(getString(R.string.g_s, Integer.valueOf(this.W.a())));
            } else {
                e7();
            }
            W6(5);
        } else {
            this.f68322i = 2;
            this.F.setVisibility(0);
            this.G.setVisibility(0);
            this.I.setVisibility(8);
            this.K.setVisibility(8);
            this.P.setVisibility(8);
            this.B1.setVisibility(8);
            this.f68332r.setText(R.string.g_g);
            q7(this.L, this.M);
            this.f68326o = false;
            if (this.H.size() > this.W.c()) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13722, 8);
                this.f68326o = true;
            }
            x7();
            W6(4);
        }
        hideTenpayKB();
        hideVKB();
        h7();
        y7();
        z7();
        q7(this.L, this.M);
    }

    public final void x7() throws Resources.NotFoundException {
        boolean z16 = this.f68326o;
        if (z16 && !this.X) {
            if (this.f68322i == 2) {
                u7(getString(R.string.g_s, Integer.valueOf(this.W.c())));
                return;
            } else {
                u7(getString(R.string.g_s, Integer.valueOf(this.W.a())));
                return;
            }
        }
        boolean z17 = this.f68327p;
        if (z17 && !this.X) {
            u7(getString(R.string.gae, Float.valueOf(this.W.b() / 100.0f)));
        } else {
            if (z16 || z17) {
                return;
            }
            e7();
        }
    }

    public final void y7() {
        if (this.f68322i == 2) {
            List list = this.H;
            if (list == null || list.size() <= 0) {
                this.f68334s.setText(getString(R.string.u));
            } else {
                this.f68334s.setText(getString(R.string.p, Double.valueOf(iz0.o.d(this.D.getText(), "" + this.H.size(), 2, 2))));
            }
            this.f68332r.setText(R.string.g_g);
            this.f68334s.setVisibility(0);
            this.f68336t.setVisibility(0);
            this.f68332r.setVisibility(0);
            return;
        }
        if (this.f68324m == 4) {
            this.f68334s.setVisibility(4);
            this.f68336t.setVisibility(4);
            this.f68332r.setVisibility(4);
            return;
        }
        Map map = this.R;
        if (map == null || ((HashMap) map).size() == 0) {
            this.f68332r.setText(getString(R.string.g_u, 0));
            this.f68334s.setText(getString(R.string.u));
            this.f68334s.setVisibility(0);
            this.f68336t.setVisibility(0);
            this.f68332r.setVisibility(0);
            return;
        }
        Iterator it = ((HashMap) map).values().iterator();
        double dDoubleValue = 0.0d;
        while (it.hasNext()) {
            dDoubleValue += ((Double) it.next()).doubleValue();
        }
        this.f68334s.setText(getString(R.string.p, Double.valueOf(dDoubleValue)));
        this.f68332r.setText(getString(R.string.g_u, Integer.valueOf(((HashMap) map).size())));
        this.L.setVisibility(0);
        this.f68334s.setVisibility(0);
        this.f68336t.setVisibility(0);
        this.f68332r.setVisibility(0);
    }

    public final void z7() {
        if (this.f68322i == 2) {
            if (x8.K0(this.D.getText())) {
                t7(false);
                return;
            }
            if (this.f68327p) {
                t7(false);
                return;
            }
            List list = this.H;
            if (list == null || list.size() == 0) {
                t7(false);
                return;
            }
            if (this.H.size() > this.W.c() || this.f68326o) {
                t7(false);
                return;
            }
            if (i7()) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(iz0.o.k(this.H, this.f68325n, false, true));
                if (arrayList.size() == 1 && ((String) arrayList.get(0)).equals(nt0.w1.s())) {
                    t7(false);
                    return;
                }
            }
            double d16 = iz0.o.d(this.D.getText(), "" + this.H.size(), 5, 4);
            this.D.getText();
            this.H.size();
            if (d16 < 0.01d) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "less than 0.01", null);
                t7(false);
                return;
            }
        } else {
            if (this.f68324m == 4) {
                if (!i7()) {
                    t7(true);
                    return;
                }
                List list2 = this.A1;
                if (list2 == null || list2.size() == 0) {
                    t7(false);
                    return;
                } else if (this.A1.size() > this.W.c() || this.f68326o) {
                    t7(false);
                    return;
                } else {
                    t7(true);
                    return;
                }
            }
            Map map = this.R;
            if (map == null || ((HashMap) map).size() == 0) {
                t7(false);
                return;
            } else if (((HashMap) map).size() > this.W.c() || this.f68326o) {
                t7(false);
                return;
            }
        }
        t7(true);
    }
}
