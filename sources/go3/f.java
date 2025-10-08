package go3;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Point;
import android.graphics.RectF;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.scanner.model.OfflineScanContext;
import com.tencent.mm.plugin.scanner.ui.BaseScanUI;
import com.tencent.mm.plugin.websearch.ui.MMFTSImageRecognitionUI;
import com.tencent.mm.repairer.config.search.RepairerConfigCircleSearchEmptyImageMock;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.qbar.ScanIdentifyReportInfo;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.TimerTask;
import wq4.uk;

/* loaded from: classes9.dex */
public class f implements com.tencent.mm.modelbase.u0, k {

    /* renamed from: d */
    public ProgressDialog f254888d;

    /* renamed from: e */
    public Activity f254889e;

    /* renamed from: f */
    public Bundle f254890f;

    /* renamed from: g */
    public boolean f254891g;

    /* renamed from: h */
    public boolean f254892h;

    /* renamed from: i */
    public String f254893i;

    /* renamed from: m */
    public String f254894m;

    /* renamed from: n */
    public int f254895n;

    /* renamed from: o */
    public int f254896o;

    /* renamed from: p */
    public boolean f254897p;

    /* renamed from: q */
    public boolean f254898q;

    /* renamed from: r */
    public ArrayList f254899r;

    /* renamed from: s */
    public wn3.h f254900s;

    /* renamed from: t */
    public com.tencent.mm.plugin.scanner.view.s f254901t;

    /* renamed from: u */
    public de5.c f254902u;

    /* renamed from: v */
    public TimerTask f254903v;

    /* renamed from: w */
    public final String f254904w;

    /* renamed from: x */
    public final ScanIdentifyReportInfo f254905x;

    public f(ScanIdentifyReportInfo scanIdentifyReportInfo) {
        this.f254896o = -1;
        this.f254897p = false;
        this.f254898q = false;
        this.f254899r = null;
        this.f254902u = null;
        this.f254903v = null;
        this.f254905x = scanIdentifyReportInfo;
    }

    public final void a() {
        com.tencent.mm.plugin.scanner.view.s sVar = this.f254901t;
        if (sVar != null) {
            ((BaseScanUI) sVar).n7(false, false, null);
        }
        ProgressDialog progressDialog = this.f254888d;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        de5.c cVar = this.f254902u;
        if (cVar != null) {
            cVar.cancel(false);
        }
        TimerTask timerTask = this.f254903v;
        if (timerTask != null) {
            timerTask.cancel();
        }
    }

    public void b(Activity activity, wn3.h hVar, com.tencent.mm.plugin.scanner.view.s sVar, String str, boolean z16, int i16, String str2, Bundle bundle, int i17, boolean z17, int i18, boolean z18, boolean z19, int i19, ArrayList arrayList) {
        boolean z26;
        boolean z27;
        boolean z28;
        boolean z29;
        uk ukVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BarcodeStringHandler", "handleBarCode result: %s, processOfflineScan: %b, selectFromAlbum: %b, codeName: %s, mode: %d, disableJumpScanGoods: %s", str, Boolean.valueOf(z17), Boolean.valueOf(z16), str2, Integer.valueOf(i19), Boolean.valueOf(z19));
        this.f254889e = activity;
        int iA = com.tencent.mm.plugin.scanner.i1.a(str2);
        this.f254890f = bundle;
        this.f254894m = str;
        this.f254893i = str2;
        this.f254895n = i16;
        this.f254891g = z17;
        this.f254892h = z16;
        this.f254896o = i18;
        this.f254897p = z18;
        this.f254900s = hVar;
        this.f254901t = sVar;
        this.f254898q = z19;
        this.f254899r = arrayList;
        Activity activity2 = this.f254889e;
        if (activity2 instanceof BaseScanUI) {
            BaseScanUI baseScanUI = (BaseScanUI) activity2;
            int i26 = baseScanUI.f149850w1;
            if (i26 != 1) {
                i26 = 2;
            }
            com.tencent.mm.plugin.scanner.model.l2.o(iA, 2, i26, baseScanUI.f149848v1, baseScanUI.R);
        }
        if (z17) {
            z26 = 2;
            z27 = true;
        } else {
            z27 = true;
            z26 = 2;
            tn3.c.a(new un3.e(0, 0, str, iA, 0, null, this.f254905x));
        }
        if (rg0.j1.d().o() != 0) {
            z28 = false;
        } else {
            boolean zS = w4.s(activity);
            boolean z36 = zS ? z26 : z27;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BarcodeStringHandler", "handleBarcode network unavailable and deal with offline, isConnected: %b", Boolean.valueOf(zS));
            if (!z17 && z18) {
                if (hVar != null) {
                    hVar.a(zS ? 7 : 6, null);
                }
                o.f254968a.b(new OfflineScanContext(this.f254904w, activity, z36 ? 1 : 0, str, iA, i16, str2, z16, bundle), activity.getString(zS ? R.string.i_t : R.string.i_w), false);
                com.tencent.mm.plugin.scanner.model.o0 o0Var = com.tencent.mm.plugin.scanner.model.o0.f149673a;
                if (z16) {
                    z27 = z26;
                }
                o0Var.a(str, str2, z27 ? 1 : 0, z36 ? 1 : 0, 0, this.f254904w);
                return;
            }
            if (z17 && z18) {
                String showMsg = activity.getString(R.string.i_r);
                kotlin.jvm.internal.o.g(showMsg, "showMsg");
                tw4.e1.x(activity, showMsg, "", activity.getString(R.string.vj), null);
                z28 = false;
            } else {
                z28 = false;
                co.a.makeText(activity, activity.getString(R.string.wu), 0).show();
            }
        }
        rg0.j1.d().a(1061, this);
        if (this.f254891g) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BarcodeStringHandler", "getBizScanTabBarInfo  processOfflineScan is false, return null", null);
            ukVar = null;
        } else {
            LinkedList linkedList = new LinkedList();
            ArrayList arrayList2 = this.f254899r;
            if (arrayList2 == null || arrayList2.size() <= 0) {
                z29 = z28;
            } else {
                linkedList.addAll(this.f254899r);
                z29 = z27;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BarcodeStringHandler", "getBizScanTabBarInfo  hasTabBar:%s, tabBarTypeList:%s", Boolean.valueOf(z29), linkedList);
            uk ukVar2 = new uk();
            ukVar2.f411693d = z29;
            ukVar2.f411694e = linkedList;
            ukVar = ukVar2;
        }
        com.tencent.mm.plugin.scanner.model.k0 k0Var = new com.tencent.mm.plugin.scanner.model.k0(str2, str, i16, i19, i17, ukVar);
        k0Var.f149640g = z16;
        rg0.j1.d().g(k0Var);
        d(activity.getString(R.string.hq_), new d(this, k0Var));
    }

    public final void c(Bundle extra) {
        com.tencent.mm.protobuf.g gVarB;
        Activity activity = this.f254889e;
        xn3.y yVar = activity instanceof BaseScanUI ? ((BaseScanUI) activity).G1 : null;
        kotlin.jvm.internal.o.g(extra, "extra");
        byte[] byteArray = extra.getByteArray("key_scan_bar_code_circle_search_image_data");
        int i16 = extra.getInt("key_scan_bar_code_circle_search_image_format");
        int i17 = extra.getInt("key_scan_bar_code_circle_search_image_width");
        int i18 = extra.getInt("key_scan_bar_code_circle_search_image_height");
        int i19 = extra.getInt("key_scan_bar_code_circle_search_image_source");
        float[] floatArray = extra.getFloatArray("key_scan_bar_code_circle_search_normal_rect");
        RectF rectF = (floatArray == null || floatArray.length != 4) ? null : new RectF(floatArray[0], floatArray[1], floatArray[2], floatArray[3]);
        String string = extra.getString("key_scan_bar_code_circle_search_query");
        String string2 = extra.getString("key_scan_bar_code_circle_search_ext");
        if (string2 != null) {
            byte[] bytes = string2.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            gVarB = com.tencent.mm.protobuf.g.b(bytes);
        } else {
            gVarB = null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BarcodeStringHandler", "69Scene ScanProductDistributeResult, link " + string + " ,code " + this.f254894m + " ,to action MM_SCAN_GOODS_DISTRIBUTE_TO_CIRCLE_SEARCH", null);
        tb0.p0 p0Var = (tb0.p0) bv4.n0.c(tb0.p0.class);
        Activity context = this.f254889e;
        int i26 = i19 == 1 ? 6 : 7;
        Point point = new Point(i17, i18);
        e eVar = new e(this, yVar);
        sb0.e eVar2 = (sb0.e) p0Var;
        eVar2.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        eVar2.sa(13, i26, tb0.o0.f362982e);
        Intent intent = new Intent(context, (Class<?>) MMFTSImageRecognitionUI.class);
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 13);
        intent.putExtra("entrance", i26);
        String strG = byteArray != null ? i16 != 0 ? i16 != 1 ? i16 != 2 ? "" : si4.b.f356657a.g(byteArray, point, true) : si4.b.f356657a.h(byteArray, point, true) : si4.b.f356657a.f(byteArray, true) : null;
        if (qy1.d.g().c(new RepairerConfigCircleSearchEmptyImageMock()) == 1) {
            intent.putExtra("image_url", "");
        } else {
            intent.putExtra("image_url", strG != null ? strG : "");
        }
        intent.putExtra("image_rect", rectF);
        intent.putExtra("scan_query", string);
        m45.d.b(intent, "ui_status", new sb0.a(eVar), new m45.h());
        if (gVarB != null) {
            intent.putExtra("ext_info", gVarB.i());
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/feature/websearch/CircleToSearchFeatureService", "enterCircleToSearchUIFromScanBarCode", "(Landroid/content/Context;I[BLandroid/graphics/Point;ILandroid/graphics/RectF;Ljava/lang/String;Lcom/tencent/mm/protobuf/ByteString;Lcom/tencent/mm/feature/websearch/api/ICircleToSearchUIStatusListener;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/feature/websearch/CircleToSearchFeatureService", "enterCircleToSearchUIFromScanBarCode", "(Landroid/content/Context;I[BLandroid/graphics/Point;ILandroid/graphics/RectF;Ljava/lang/String;Lcom/tencent/mm/protobuf/ByteString;Lcom/tencent/mm/feature/websearch/api/ICircleToSearchUIStatusListener;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void d(String str, com.tencent.mm.plugin.scanner.view.r rVar) {
        if (this.f254901t == null || !this.f254897p) {
            ProgressDialog progressDialog = this.f254888d;
            if (progressDialog != null) {
                progressDialog.dismiss();
            }
            this.f254888d = tw4.e1.P(this.f254889e, "", str, true, true, new b(this, rVar));
            return;
        }
        a();
        this.f254903v = new h2(this.f254901t, new a(this), rVar);
        this.f254902u = ((rd5.t0) rd5.t0.f344539d).j(this.f254903v, 500L);
    }

    /* JADX WARN: Removed duplicated region for block: B:292:0x0122 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x055e  */
    @Override // com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r34, int r35, java.lang.String r36, com.tencent.mm.modelbase.n1 r37) {
        /*
            Method dump skipped, instructions count: 1448
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: go3.f.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }

    public f(String str, ScanIdentifyReportInfo scanIdentifyReportInfo) {
        this(scanIdentifyReportInfo);
        this.f254904w = str;
    }
}
