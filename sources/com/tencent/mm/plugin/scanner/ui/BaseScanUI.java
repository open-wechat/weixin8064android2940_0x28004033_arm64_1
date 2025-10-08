package com.tencent.mm.plugin.scanner.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Looper;
import android.os.MessageQueue;
import android.os.Vibrator;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderLivePauseActionEvent;
import com.tencent.mm.autogen.events.PublishScanCodeResultEvent;
import com.tencent.mm.autogen.events.ScanDarkDetectEvent;
import com.tencent.mm.autogen.events.ScanFlashSwitchEvent;
import com.tencent.mm.autogen.events.VoipEvent;
import com.tencent.mm.autogen.mmdata.rpt.android_scanner_performanceStruct;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.scanner.api.BaseScanRequest;
import com.tencent.mm.plugin.scanner.api.ScanGoodsRequest;
import com.tencent.mm.plugin.scanner.box.BaseBoxDialogView;
import com.tencent.mm.plugin.scanner.model.ScanProductInfo;
import com.tencent.mm.plugin.scanner.ui.ScanUIRectView;
import com.tencent.mm.plugin.scanner.ui.component.ScanUITopOpButtonComponent;
import com.tencent.mm.plugin.scanner.ui.scangoods.widget.ScanGoodsMaskView;
import com.tencent.mm.plugin.scanner.ui.widget.ScanCodeMaskView;
import com.tencent.mm.plugin.scanner.ui.widget.ScanCodeProductMergeMaskView;
import com.tencent.mm.plugin.scanner.ui.widget.ScanInfoMaskView;
import com.tencent.mm.plugin.scanner.ui.widget.ScanOpenCameraFailView;
import com.tencent.mm.plugin.scanner.ui.widget.ScanProductMaskDecorView;
import com.tencent.mm.plugin.scanner.ui.widget.ScanScrollTabView;
import com.tencent.mm.plugin.scanner.ui.widget.ScanSharedMaskView;
import com.tencent.mm.plugin.scanner.util.ScanCameraLightDetector;
import com.tencent.mm.plugin.scanner.view.BaseScanMaskView;
import com.tencent.mm.plugin.scanner.view.ScanProductDetectRectView;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.plugin.websearch.ui.MMFTSImageRecognitionUI;
import com.tencent.mm.pluginsdk.ui.tools.g7;
import com.tencent.mm.repairer.config.search.RepairerConfigCircleSearchEmptyImageMock;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z5;
import com.tencent.mm.ui.oj;
import com.tencent.qbar.ScanDecodeFrameData;
import com.tencent.qbar.ScanIdentifyReportInfo;
import com.tencent.qbar.WxQBarPoint;
import com.tencent.qbar.WxQBarResult;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dl.zo;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import tw4.o4;
import tw4.t4;

@rg0.a2
@tw4.a(3)
@p55.d(0)
/* loaded from: classes13.dex */
public class BaseScanUI extends MMSecDataActivity implements wn3.f, com.tencent.mm.plugin.scanner.view.s, com.tencent.mm.plugin.scanner.model.y {
    public static final /* synthetic */ int R1 = 0;
    public Bundle A1;
    public long B;
    public int C;
    public int[] I;

    /* renamed from: J */
    public boolean f149824J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public BaseScanRequest P;
    public final IListener P1;
    public boolean Q;
    public final IListener Q1;
    public int R;
    public int Y;

    /* renamed from: e */
    public FrameLayout f149825e;

    /* renamed from: f */
    public ScanUIRectView f149826f;

    /* renamed from: g */
    public ScannerFlashSwitcher f149827g;

    /* renamed from: h */
    public ScanProductMaskDecorView f149828h;

    /* renamed from: i */
    public View f149829i;

    /* renamed from: m */
    public ScanSharedMaskView f149831m;

    /* renamed from: n */
    public ScanInfoMaskView f149832n;

    /* renamed from: o */
    public ScanOpenCameraFailView f149833o;

    /* renamed from: q */
    public ScanUITopOpButtonComponent f149837q;

    /* renamed from: r */
    public com.tencent.mm.ui.widget.dialog.i1 f149839r;

    /* renamed from: u */
    public wn3.j f149845u;

    /* renamed from: v */
    public Vibrator f149847v;

    /* renamed from: w */
    public fo3.s1 f149849w;

    /* renamed from: p */
    public final go3.o1 f149834p = new go3.o1();

    /* renamed from: s */
    public an3.j0 f149841s = null;

    /* renamed from: t */
    public int f149843t = 0;

    /* renamed from: x */
    public boolean f149851x = false;

    /* renamed from: y */
    public boolean f149854y = true;

    /* renamed from: z */
    public boolean f149857z = true;
    public boolean A = true;
    public boolean D = true;
    public boolean E = true;
    public boolean F = true;
    public boolean G = true;
    public boolean H = false;
    public boolean S = false;
    public boolean T = true;
    public boolean U = true;
    public final com.tencent.mm.plugin.scanner.model.w1 V = new com.tencent.mm.plugin.scanner.model.w1();
    public boolean W = true;
    public final android_scanner_performanceStruct X = new android_scanner_performanceStruct();
    public boolean Z = false;

    /* renamed from: p0 */
    public boolean f149835p0 = false;

    /* renamed from: x0 */
    public boolean f149852x0 = false;

    /* renamed from: y0 */
    public boolean f149855y0 = false;

    /* renamed from: l1 */
    public boolean f149830l1 = false;

    /* renamed from: p1 */
    public boolean f149836p1 = false;

    /* renamed from: q1 */
    public boolean f149838q1 = false;

    /* renamed from: r1 */
    public boolean f149840r1 = true;

    /* renamed from: s1 */
    public boolean f149842s1 = true;

    /* renamed from: t1 */
    public int f149844t1 = 4;

    /* renamed from: u1 */
    public final ArrayList f149846u1 = new ArrayList();

    /* renamed from: v1 */
    public int f149848v1 = 0;

    /* renamed from: w1 */
    public int f149850w1 = 0;

    /* renamed from: x1 */
    public String f149853x1 = "";

    /* renamed from: y1 */
    public boolean f149856y1 = false;

    /* renamed from: z1 */
    public boolean f149858z1 = false;
    public final lc5.e B1 = new lc5.e();
    public final xn3.q C1 = new AnonymousClass1();
    public final com.tencent.mm.plugin.scanner.model.g2 D1 = new com.tencent.mm.plugin.scanner.model.g2(new an3.v() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.2
        public AnonymousClass2() {
        }

        @Override // an3.v
        public void a(DialogInterface dialogInterface, int i16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "scanProductDialog onDismiss exitType: %d", Integer.valueOf(i16));
            BaseScanUI baseScanUI = BaseScanUI.this;
            baseScanUI.U = true;
            if (baseScanUI.I1 == 0) {
                ScanUITopOpButtonComponent scanUITopOpButtonComponent = baseScanUI.f149837q;
                scanUITopOpButtonComponent.getClass();
                go3.z2.b(scanUITopOpButtonComponent, true, null);
                baseScanUI.g7();
            }
            baseScanUI.G = true;
            baseScanUI.f149842s1 = true;
            baseScanUI.S6(true);
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.tencent.mm.plugin.scanner.model.i2 i2VarG = com.tencent.mm.plugin.scanner.model.l2.f149650a.g(12);
            if (i2VarG != null) {
                i2VarG.f149601d = jCurrentTimeMillis;
            }
            com.tencent.mm.plugin.scanner.model.l2.C(baseScanUI.f149843t, 12, i16, baseScanUI.P);
        }

        @Override // an3.v
        public void onCancel(DialogInterface dialogInterface) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "scanProductDialog onCancel", null);
            BaseScanUI baseScanUI = BaseScanUI.this;
            baseScanUI.S = false;
            baseScanUI.U = true;
            baseScanUI.G = true;
            baseScanUI.f149842s1 = true;
        }

        @Override // an3.v
        public void onShow(DialogInterface dialogInterface) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "scanProductDialog onShow", null);
            BaseScanUI baseScanUI = BaseScanUI.this;
            ScanUITopOpButtonComponent scanUITopOpButtonComponent = baseScanUI.f149837q;
            scanUITopOpButtonComponent.getClass();
            go3.z2.b(scanUITopOpButtonComponent, false, null);
            baseScanUI.S6(false);
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.tencent.mm.plugin.scanner.model.i2 i2VarG = com.tencent.mm.plugin.scanner.model.l2.f149650a.g(12);
            if (i2VarG == null) {
                return;
            }
            i2VarG.f149600c = jCurrentTimeMillis;
        }
    });
    public com.tencent.mm.plugin.scanner.model.b2 E1 = null;
    public final com.tencent.mm.plugin.scanner.model.y1 F1 = new com.tencent.mm.plugin.scanner.model.y1() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.3

        /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$3$1 */
        class AnonymousClass1 implements DialogInterface.OnClickListener {
            public AnonymousClass1() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i16) {
                AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                BaseScanUI.this.g7();
                com.tencent.mm.plugin.scanner.model.l2.E(BaseScanUI.this.C);
            }
        }

        public AnonymousClass3() {
        }

        @Override // com.tencent.mm.plugin.scanner.model.y1
        public void a(xn3.a0 a0Var, int i16, long j16, int i17, String str) throws Resources.NotFoundException {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ScanUI", "onScanFailed session: %d, source: %d, errCode: %d, errMsg: %s", Long.valueOf(j16), Integer.valueOf(i16), Integer.valueOf(i17), str);
            boolean zK0 = x8.K0(str);
            BaseScanUI baseScanUI = BaseScanUI.this;
            if (zK0) {
                str = baseScanUI.getResources().getString(R.string.ib4);
            }
            tw4.e1.x(baseScanUI, str, "", baseScanUI.getResources().getString(R.string.x1), new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.3.1
                public AnonymousClass1() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i162) {
                    AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                    BaseScanUI.this.g7();
                    com.tencent.mm.plugin.scanner.model.l2.E(BaseScanUI.this.C);
                }
            });
            com.tencent.mm.plugin.scanner.model.l2.u(baseScanUI.C, baseScanUI.R, 14, baseScanUI.B, a0Var.f425489b);
            int i18 = a0Var.f425488a;
            if (i18 == 4) {
                com.tencent.mm.plugin.scanner.model.l2.w(false, i18);
            }
        }

        @Override // com.tencent.mm.plugin.scanner.model.y1
        public void b(xn3.a0 a0Var) {
            xn3.z zVar;
            if (a0Var.f425491d.isEmpty()) {
                zVar = null;
            } else {
                zVar = (xn3.z) a0Var.f425491d.get(0);
                xn3.c0 c0Var = zVar.f425602d;
                BaseScanUI.M6(BaseScanUI.this, zVar, true, -1, -1, 4, c0Var.f425513e, c0Var.f425515g, c0Var.f425517i, c0Var.f425516h);
            }
            BaseScanUI baseScanUI = BaseScanUI.this;
            com.tencent.mm.plugin.scanner.model.l2.u(baseScanUI.C, baseScanUI.R, 15, baseScanUI.B, a0Var.f425489b);
            com.tencent.mm.plugin.scanner.model.i.a(42, a0Var.f425492e);
            int i16 = a0Var.f425488a;
            if (i16 == 4) {
                com.tencent.mm.plugin.scanner.model.l2.w(true, i16);
            }
            int i17 = zVar.f425612n;
            String str = zVar.f425609k;
            if (str == null || str.isEmpty()) {
                i17 = i17 > 0 ? 99999 : 99998;
            } else if (i17 == 0) {
                i17 = 100000;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "onScanProductExpose:2 id:" + i17, null);
            com.tencent.mm.plugin.scanner.model.l2.y(2, baseScanUI.f149848v1, baseScanUI.R, i17);
            com.tencent.mm.plugin.scanner.model.l2.v(2, baseScanUI.f149848v1, baseScanUI.R, i17, zVar.f425611m - 1);
        }
    };
    public final xn3.y G1 = new AnonymousClass6();
    public final fo3.l1 H1 = new fo3.l1() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.7
        public AnonymousClass7() {
        }

        @Override // fo3.l1
        public void a(View view, xn3.z zVar, int i16, int i17) {
            xn3.c0 c0Var = zVar.f425602d;
            if (c0Var != null) {
                com.tencent.mm.plugin.scanner.model.h hVar = c0Var.f425519k;
                if (hVar != null) {
                    hVar.f149551c = zVar.f425611m;
                    hVar.f149552d = zVar.f425612n;
                }
                com.tencent.mm.plugin.scanner.model.i.a(3, hVar);
                com.tencent.mm.plugin.scanner.model.i.a(38, hVar);
                BaseScanUI baseScanUI = BaseScanUI.this;
                com.tencent.mm.plugin.scanner.model.l2.v(1, baseScanUI.f149848v1, baseScanUI.R, zVar.f425612n, zVar.f425611m - 1);
            }
            BaseScanUI.M6(BaseScanUI.this, zVar, false, i16, i17, 1, c0Var.f425514f, c0Var.f425515g, c0Var.f425517i, c0Var.f425516h);
        }
    };
    public int I1 = 0;
    public final fo3.k1 J1 = new fo3.k1() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.8

        /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$8$1 */
        class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                AnonymousClass8 anonymousClass8 = AnonymousClass8.this;
                BaseScanUI baseScanUI = BaseScanUI.this;
                if (baseScanUI.isFinishing() || baseScanUI.isDestroyed()) {
                    return;
                }
                BaseScanUI baseScanUI2 = BaseScanUI.this;
                if (baseScanUI2.isDestroyed()) {
                    return;
                }
                baseScanUI2.g7();
                baseScanUI2.k7(true);
                ScanUITopOpButtonComponent scanUITopOpButtonComponent = baseScanUI2.f149837q;
                scanUITopOpButtonComponent.getClass();
                go3.z2.b(scanUITopOpButtonComponent, true, null);
            }
        }

        public AnonymousClass8() {
        }

        @Override // fo3.k1
        public void a(int i16, long j16, int i17) {
            BaseScanUI baseScanUI = BaseScanUI.this;
            BaseScanUI.N6(baseScanUI);
            com.tencent.mm.plugin.scanner.model.l2.r(baseScanUI.C, baseScanUI.R, 1, 1, i17, baseScanUI.B, j16, i16);
            com.tencent.mm.plugin.scanner.model.i.a(35, null);
            if (i17 == 1) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1259, 84);
                com.tencent.mm.plugin.scanner.model.l2.r(baseScanUI.C, baseScanUI.R, 2, 1, i17, baseScanUI.B, j16, i16);
            }
        }

        @Override // fo3.k1
        public void b(int i16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "onProductListStateChange:" + i16, null);
            BaseScanUI baseScanUI = BaseScanUI.this;
            baseScanUI.I1 = i16;
            if (i16 == 0) {
                baseScanUI.f149826f.E();
                return;
            }
            if (i16 == 6) {
                rd5.u0 u0Var = rd5.t0.f344539d;
                AnonymousClass1 anonymousClass1 = new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.8.1
                    public AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass8 anonymousClass8 = AnonymousClass8.this;
                        BaseScanUI baseScanUI2 = BaseScanUI.this;
                        if (baseScanUI2.isFinishing() || baseScanUI2.isDestroyed()) {
                            return;
                        }
                        BaseScanUI baseScanUI22 = BaseScanUI.this;
                        if (baseScanUI22.isDestroyed()) {
                            return;
                        }
                        baseScanUI22.g7();
                        baseScanUI22.k7(true);
                        ScanUITopOpButtonComponent scanUITopOpButtonComponent = baseScanUI22.f149837q;
                        scanUITopOpButtonComponent.getClass();
                        go3.z2.b(scanUITopOpButtonComponent, true, null);
                    }
                };
                rd5.t0 t0Var = (rd5.t0) u0Var;
                t0Var.getClass();
                t0Var.z(anonymousClass1, 250L, false);
                return;
            }
            if (i16 == 2) {
                baseScanUI.f149826f.F(com.tencent.wechat.aff.iam_scan.h0.DEFAULT);
                return;
            }
            if (i16 != 3) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "pauseScan", null);
            ScanUIRectView scanUIRectView = baseScanUI.f149826f;
            if (scanUIRectView != null) {
                scanUIRectView.e();
                scanUIRectView.j();
            }
            BaseScanUI.this.f149826f.getScanMaskView().setScanSource(3);
            BaseScanUI.this.f149826f.getScanMaskView().i(BaseScanUI.this.f149826f.getTextrueView());
            BaseScanUI.this.k7(false);
            ScanUITopOpButtonComponent scanUITopOpButtonComponent = BaseScanUI.this.f149837q;
            scanUITopOpButtonComponent.getClass();
            go3.z2.b(scanUITopOpButtonComponent, false, null);
        }

        @Override // fo3.k1
        public void c(int i16, int i17) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "onScanProductExpose:" + i16 + " id:" + i17, null);
            BaseScanUI baseScanUI = BaseScanUI.this;
            if (i16 != 1) {
                com.tencent.mm.plugin.scanner.model.l2.y(1, baseScanUI.f149848v1, baseScanUI.R, i17);
                return;
            }
            int i18 = baseScanUI.f149848v1;
            int i19 = baseScanUI.R;
            com.tencent.mm.plugin.scanner.model.l2 l2Var = com.tencent.mm.plugin.scanner.model.l2.f149650a;
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_scan_service_new_report_close_android, false)) {
                return;
            }
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("scan_goods_kv_identify", ph5.c1.j(new oh5.l("pic_from", Integer.valueOf(com.tencent.mm.plugin.scanner.model.l2.f149650a.f(1))), new oh5.l("result_id", com.tencent.mm.plugin.scanner.model.l2.d(i18)), new oh5.l("entrance_start_ms", com.tencent.mm.plugin.scanner.model.l2.f149652c), new oh5.l("tab_session_id", com.tencent.mm.plugin.scanner.model.l2.e(i18)), new oh5.l("entrance_id", com.tencent.mm.plugin.scanner.model.l2.f149651b), new oh5.l("scan_entrance", Integer.valueOf(i19)), new oh5.l("goods_type", Integer.valueOf(i17))), 33924);
        }
    };
    public final ScanUIRectView.ScanCallBack K1 = new ScanUIRectView.ScanCallBack() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.9

        /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$9$1 */
        class AnonymousClass1 implements com.tencent.mm.plugin.scanner.model.m2 {

            /* renamed from: a */
            public final /* synthetic */ ArrayList f149929a;

            /* renamed from: b */
            public final /* synthetic */ int f149930b;

            /* renamed from: c */
            public final /* synthetic */ long f149931c;

            /* renamed from: d */
            public final /* synthetic */ Bundle f149932d;

            public AnonymousClass1(ArrayList arrayList, int i16, long j16, Bundle bundle) {
                arrayList = arrayList;
                i = i16;
                j = j16;
                bundle = bundle;
            }

            @Override // com.tencent.mm.plugin.scanner.model.m2
            public void a(int i16, View view) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "onScanSuccess onClick mark index: %d", Integer.valueOf(i16));
                ArrayList arrayList = arrayList;
                if (i16 >= arrayList.size() || i <= 1) {
                    return;
                }
                AnonymousClass9 anonymousClass9 = AnonymousClass9.this;
                BaseScanUI.this.S = false;
                WxQBarResult wxQBarResult = (WxQBarResult) arrayList.get(i16);
                if (!BaseScanUI.O6(BaseScanUI.this, wxQBarResult, true)) {
                    BaseScanUI.P6(BaseScanUI.this, j, bundle, wxQBarResult);
                }
                com.tencent.mm.plugin.scanner.model.l2.l(2, i16, BaseScanUI.this.f149852x0);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1259, !com.tencent.mm.plugin.scanner.model.l2.f149658i ? 63 : 83);
            }
        }

        /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$9$2 */
        class AnonymousClass2 implements com.tencent.mm.plugin.scanner.view.w0 {

            /* renamed from: a */
            public final /* synthetic */ int f149934a;

            /* renamed from: b */
            public final /* synthetic */ ArrayList f149935b;

            /* renamed from: c */
            public final /* synthetic */ WxQBarResult f149936c;

            /* renamed from: d */
            public final /* synthetic */ long f149937d;

            /* renamed from: e */
            public final /* synthetic */ Bundle f149938e;

            public AnonymousClass2(int i16, ArrayList arrayList, WxQBarResult wxQBarResult, long j16, Bundle bundle) {
                i = i16;
                arrayList = arrayList;
                wxQBarResult = wxQBarResult;
                j = j16;
                bundle = bundle;
            }

            @Override // com.tencent.mm.plugin.scanner.view.w0
            public void b(boolean z16) {
                AnonymousClass9 anonymousClass9 = AnonymousClass9.this;
                if (!z16 && i != 1 && arrayList.size() != 1) {
                    BaseScanUI.this.f149849w.b(false);
                    return;
                }
                BaseScanUI baseScanUI = BaseScanUI.this;
                baseScanUI.S = false;
                WxQBarResult wxQBarResult = wxQBarResult;
                if (!BaseScanUI.O6(baseScanUI, wxQBarResult, true)) {
                    BaseScanUI.P6(BaseScanUI.this, j, bundle, wxQBarResult);
                }
                com.tencent.mm.plugin.scanner.model.l2.l(1, 0, BaseScanUI.this.f149852x0);
            }

            @Override // com.tencent.mm.plugin.scanner.view.w0
            public void c() {
            }
        }

        public AnonymousClass9() {
        }

        @Override // com.tencent.mm.plugin.scanner.ui.ScanUIRectView.ScanCallBack
        public void a(long j16, Bundle bundle) {
            BaseScanUI baseScanUI = BaseScanUI.this;
            if (!baseScanUI.T) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ScanUI", "onScanSuccess can not process code result currentMode: %d", Integer.valueOf(baseScanUI.C));
                return;
            }
            if (baseScanUI.f149845u == null || bundle == null) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "scan code cost time: %d", Long.valueOf(System.currentTimeMillis() - baseScanUI.B));
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("result_qbar_result_list");
            if (parcelableArrayList == null || parcelableArrayList.size() <= 0) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ScanUI", "onScanSuccess qbarResult invalid", null);
                return;
            }
            int i16 = bundle.getInt("result_code_point_count", 0);
            long j17 = bundle.getLong("decode_success_cost_time", 0L);
            com.tencent.mm.plugin.scanner.model.l2.q(baseScanUI.C, true, baseScanUI.f149852x0 ? 3 : 1, i16);
            com.tencent.mm.plugin.scanner.model.i.a(1, null);
            baseScanUI.e7();
            baseScanUI.c7(true, i16 > 1);
            baseScanUI.i7(false);
            int i17 = baseScanUI.C;
            com.tencent.mm.plugin.scanner.model.h2 h2Var = new com.tencent.mm.plugin.scanner.model.h2(parcelableArrayList, j17);
            com.tencent.mm.plugin.scanner.model.l2.f149659j = h2Var;
            try {
                String strE = com.tencent.mm.plugin.scanner.model.l2.e(i17);
                h2Var.f149587c = strE != null ? Long.parseLong(strE) : System.currentTimeMillis();
                com.tencent.mm.plugin.scanner.model.h2 h2Var2 = com.tencent.mm.plugin.scanner.model.l2.f149659j;
                if (h2Var2 != null) {
                    String strD = com.tencent.mm.plugin.scanner.model.l2.d(i17);
                    h2Var2.f149588d = strD != null ? Long.parseLong(strD) : System.currentTimeMillis();
                }
                com.tencent.mm.plugin.scanner.model.h2 h2Var3 = com.tencent.mm.plugin.scanner.model.l2.f149659j;
                if (h2Var3 != null) {
                    h2Var3.f149589e = Long.parseLong(com.tencent.mm.plugin.scanner.model.l2.f149651b);
                }
                com.tencent.mm.plugin.scanner.model.h2 h2Var4 = com.tencent.mm.plugin.scanner.model.l2.f149659j;
                if (h2Var4 != null) {
                    h2Var4.f149590f = System.currentTimeMillis();
                }
            } catch (Exception unused) {
            }
            boolean z16 = baseScanUI.f149827g.f150135g;
            WxQBarResult wxQBarResult = (WxQBarResult) parcelableArrayList.get(0);
            if (wxQBarResult == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "firstQBarResult is null", null);
                return;
            }
            if (BaseScanUI.O6(baseScanUI, wxQBarResult, parcelableArrayList.size() <= 1)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ScanUI", "scan code has deal with", null);
                return;
            }
            com.tencent.mm.plugin.scanner.model.l2.p(com.tencent.mm.plugin.scanner.i1.b(com.tencent.mm.plugin.scanner.i1.a(wxQBarResult.f237464e)) ? 1 : 2, 1, baseScanUI.f149848v1, baseScanUI.R);
            bundle.putInt("qbar_string_scan_source", 0);
            if (i16 <= 0 || baseScanUI.f149826f == null) {
                baseScanUI.i7(true);
                if (BaseScanUI.O6(baseScanUI, wxQBarResult, true)) {
                    return;
                }
                BaseScanUI.P6(baseScanUI, j16, bundle, wxQBarResult);
                return;
            }
            ScanDecodeFrameData scanDecodeFrameData = (ScanDecodeFrameData) bundle.getParcelable("decode_success_frame_data");
            if (scanDecodeFrameData != null) {
                baseScanUI.f149826f.setDecodeSuccessFrameData(scanDecodeFrameData);
            }
            baseScanUI.f149836p1 = i16 > 1;
            if (i16 > 1) {
                baseScanUI.f149837q.a(false);
                baseScanUI.f149837q.b(true, null);
                baseScanUI.k7(false);
            }
            baseScanUI.S = true;
            baseScanUI.f149826f.setSuccessMarkClickListener(new com.tencent.mm.plugin.scanner.model.m2() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.9.1

                /* renamed from: a */
                public final /* synthetic */ ArrayList f149929a;

                /* renamed from: b */
                public final /* synthetic */ int f149930b;

                /* renamed from: c */
                public final /* synthetic */ long f149931c;

                /* renamed from: d */
                public final /* synthetic */ Bundle f149932d;

                public AnonymousClass1(ArrayList parcelableArrayList2, int i162, long j162, Bundle bundle2) {
                    arrayList = parcelableArrayList2;
                    i = i162;
                    j = j162;
                    bundle = bundle2;
                }

                @Override // com.tencent.mm.plugin.scanner.model.m2
                public void a(int i162, View view) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "onScanSuccess onClick mark index: %d", Integer.valueOf(i162));
                    ArrayList arrayList = arrayList;
                    if (i162 >= arrayList.size() || i <= 1) {
                        return;
                    }
                    AnonymousClass9 anonymousClass9 = AnonymousClass9.this;
                    BaseScanUI.this.S = false;
                    WxQBarResult wxQBarResult2 = (WxQBarResult) arrayList.get(i162);
                    if (!BaseScanUI.O6(BaseScanUI.this, wxQBarResult2, true)) {
                        BaseScanUI.P6(BaseScanUI.this, j, bundle, wxQBarResult2);
                    }
                    com.tencent.mm.plugin.scanner.model.l2.l(2, i162, BaseScanUI.this.f149852x0);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1259, !com.tencent.mm.plugin.scanner.model.l2.f149658i ? 63 : 83);
                }
            });
            baseScanUI.Q6(2);
            baseScanUI.l7(false, false);
            BaseScanUI.N6(baseScanUI);
            baseScanUI.f149826f.getClass();
            go3.a2 a2Var = go3.a2.f254818a;
            baseScanUI.f149826f.u(parcelableArrayList2, new com.tencent.mm.plugin.scanner.view.w0() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.9.2

                /* renamed from: a */
                public final /* synthetic */ int f149934a;

                /* renamed from: b */
                public final /* synthetic */ ArrayList f149935b;

                /* renamed from: c */
                public final /* synthetic */ WxQBarResult f149936c;

                /* renamed from: d */
                public final /* synthetic */ long f149937d;

                /* renamed from: e */
                public final /* synthetic */ Bundle f149938e;

                public AnonymousClass2(int i162, ArrayList parcelableArrayList2, WxQBarResult wxQBarResult2, long j162, Bundle bundle2) {
                    i = i162;
                    arrayList = parcelableArrayList2;
                    wxQBarResult = wxQBarResult2;
                    j = j162;
                    bundle = bundle2;
                }

                @Override // com.tencent.mm.plugin.scanner.view.w0
                public void b(boolean z162) {
                    AnonymousClass9 anonymousClass9 = AnonymousClass9.this;
                    if (!z162 && i != 1 && arrayList.size() != 1) {
                        BaseScanUI.this.f149849w.b(false);
                        return;
                    }
                    BaseScanUI baseScanUI2 = BaseScanUI.this;
                    baseScanUI2.S = false;
                    WxQBarResult wxQBarResult2 = wxQBarResult;
                    if (!BaseScanUI.O6(baseScanUI2, wxQBarResult2, true)) {
                        BaseScanUI.P6(BaseScanUI.this, j, bundle, wxQBarResult2);
                    }
                    com.tencent.mm.plugin.scanner.model.l2.l(1, 0, BaseScanUI.this.f149852x0);
                }

                @Override // com.tencent.mm.plugin.scanner.view.w0
                public void c() {
                }
            }, z16, true);
        }
    };
    public final jn3.f L1 = new jn3.f() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.11

        /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$11$1 */
        class AnonymousClass1 implements DialogInterface.OnClickListener {
            public AnonymousClass1() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i16) {
                AnonymousClass11 anonymousClass11 = AnonymousClass11.this;
                BaseScanUI.this.g7();
                com.tencent.mm.plugin.scanner.model.l2.E(BaseScanUI.this.C);
            }
        }

        public AnonymousClass11() {
        }

        @Override // com.tencent.mm.plugin.scanner.ui.ScanUIRectView.ScanCallBack
        public void a(long j16, Bundle bundle) {
            BaseScanUI baseScanUI = BaseScanUI.this;
            if (baseScanUI.f149851x) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ScanUI", "onScanSuccess isScrolling and ignore", null);
                return;
            }
            if (baseScanUI.f149845u == null || bundle == null) {
                return;
            }
            baseScanUI.Y++;
            int i16 = bundle.getInt("scan_source", 0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "onScanSuccess cost time %d, scanImageCount: %d, source: %d, session: %d", Long.valueOf(System.currentTimeMillis() - baseScanUI.B), Integer.valueOf(baseScanUI.Y), Integer.valueOf(i16), Long.valueOf(j16));
            if (i16 == 1 && !baseScanUI.S) {
                BaseScanRequest baseScanRequest = baseScanUI.P;
                if (baseScanRequest instanceof ScanGoodsRequest) {
                    bundle.putParcelable("key_scan_request", baseScanRequest);
                    bundle.putInt("key_scan_goods_mode", ((ScanGoodsRequest) baseScanUI.P).f149329m);
                }
                baseScanUI.f149845u.b(j16, bundle);
                return;
            }
            if (i16 == 2) {
                BaseScanRequest baseScanRequest2 = baseScanUI.P;
                if (baseScanRequest2 instanceof ScanGoodsRequest) {
                    bundle.putParcelable("key_scan_request", baseScanRequest2);
                }
                baseScanUI.f149845u.b(j16, bundle);
            }
        }

        @Override // jn3.f
        public void b(long j16, int i16, int i17, String str) throws Resources.NotFoundException {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ScanUI", "onScanFailed session: %d, source: %d, errCode: %d, errMsg: %s", Long.valueOf(j16), Integer.valueOf(i16), Integer.valueOf(i17), str);
            boolean zK0 = x8.K0(str);
            BaseScanUI baseScanUI = BaseScanUI.this;
            if (zK0) {
                str = baseScanUI.getResources().getString(R.string.ib4);
            }
            tw4.e1.x(baseScanUI, str, "", baseScanUI.getResources().getString(R.string.x1), new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.11.1
                public AnonymousClass1() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i162) {
                    AnonymousClass11 anonymousClass11 = AnonymousClass11.this;
                    BaseScanUI.this.g7();
                    com.tencent.mm.plugin.scanner.model.l2.E(BaseScanUI.this.C);
                }
            });
            com.tencent.mm.plugin.scanner.model.l2.b(i16, false, System.currentTimeMillis(), false);
        }
    };
    public final wn3.b M1 = new wn3.b() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.12

        /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$12$1 */
        class AnonymousClass1 implements DialogInterface.OnClickListener {
            public AnonymousClass1() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i16) {
                AnonymousClass12 anonymousClass12 = AnonymousClass12.this;
                BaseScanUI.this.g7();
                com.tencent.mm.plugin.scanner.model.l2.E(BaseScanUI.this.C);
            }
        }

        /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$12$2 */
        class AnonymousClass2 implements DialogInterface.OnClickListener {
            public AnonymousClass2() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i16) {
                AnonymousClass12 anonymousClass12 = AnonymousClass12.this;
                BaseScanUI.this.g7();
                com.tencent.mm.plugin.scanner.model.l2.E(BaseScanUI.this.C);
            }
        }

        public AnonymousClass12() {
        }

        @Override // wn3.b
        public void a(int i16, long j16, int i17) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "notifyEvent source: %d, session: %d, event: %d", Integer.valueOf(i16), Long.valueOf(j16), Integer.valueOf(i17));
        }

        @Override // wn3.b
        public void b(int i16, long j16, int i17, String str) throws Resources.NotFoundException {
            BaseScanUI baseScanUI = BaseScanUI.this;
            if (i16 == 2) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ScanUI", "onScanResultFailed scan from gallery failed errCode: %d, errMsg: %s", Integer.valueOf(i17), str);
                com.tencent.mm.plugin.scanner.model.l2.b(i16, false, System.currentTimeMillis(), false);
                com.tencent.mm.plugin.scanner.model.l2.w(false, i16);
                baseScanUI.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "pauseScan", null);
                ScanUIRectView scanUIRectView = baseScanUI.f149826f;
                if (scanUIRectView != null) {
                    scanUIRectView.e();
                    scanUIRectView.j();
                }
                baseScanUI.e7();
                BaseScanMaskView baseScanMaskView = baseScanUI.f149826f.f150055r;
                if (baseScanMaskView != null) {
                    baseScanMaskView.s(false, null);
                }
                if (x8.K0(str)) {
                    str = baseScanUI.getResources().getString(R.string.ib4);
                }
                tw4.e1.x(baseScanUI, str, "", baseScanUI.getResources().getString(R.string.x1), new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.12.1
                    public AnonymousClass1() {
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i162) {
                        AnonymousClass12 anonymousClass12 = AnonymousClass12.this;
                        BaseScanUI.this.g7();
                        com.tencent.mm.plugin.scanner.model.l2.E(BaseScanUI.this.C);
                    }
                });
                return;
            }
            if (i16 == 1 && i17 == 1003) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ScanUI", "onScanResultFailed stop upload and show alert", null);
                wn3.j jVar = baseScanUI.f149845u;
                if (jVar != null) {
                    jVar.c(j16, false);
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "pauseScan", null);
                ScanUIRectView scanUIRectView2 = baseScanUI.f149826f;
                if (scanUIRectView2 != null) {
                    scanUIRectView2.e();
                    scanUIRectView2.j();
                }
                baseScanUI.e7();
                if (x8.K0(str)) {
                    str = baseScanUI.getResources().getString(R.string.ib5);
                }
                tw4.e1.x(baseScanUI, str, "", baseScanUI.getResources().getString(R.string.x1), new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.12.2
                    public AnonymousClass2() {
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i162) {
                        AnonymousClass12 anonymousClass12 = AnonymousClass12.this;
                        BaseScanUI.this.g7();
                        com.tencent.mm.plugin.scanner.model.l2.E(BaseScanUI.this.C);
                    }
                });
            }
        }

        @Override // wn3.b
        public void c(com.tencent.mm.plugin.scanner.model.j1 j1Var) {
            BaseScanUI baseScanUI = BaseScanUI.this;
            if (baseScanUI.C != 12) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "alvnluo onScanResultSuccess not SELECT_SCAN_MODE_GOODS and ignore", null);
                return;
            }
            if (baseScanUI.f149851x || (j1Var.f149632h == 1 && baseScanUI.S)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ScanUI", "onScanResultSuccess source:%d, isScrolling: %b or needPauseScan: %b and ignore", Integer.valueOf(j1Var.f149632h), Boolean.valueOf(baseScanUI.f149851x), Boolean.valueOf(baseScanUI.S));
                return;
            }
            baseScanUI.getClass();
            long j16 = j1Var.f149630f;
            if (j1Var.f149625a) {
                boolean z16 = baseScanUI.f149827g.f150135g;
                baseScanUI.Y6(j16, j1Var.f149632h);
                baseScanUI.b7(true);
                com.tencent.mm.plugin.scanner.model.l2.w(true, j1Var.f149632h);
                com.tencent.mm.plugin.scanner.model.l2.b(j1Var.f149632h, true, System.currentTimeMillis(), false);
                baseScanUI.f149826f.u(j1Var, new com.tencent.mm.plugin.scanner.view.w0() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.13

                    /* renamed from: a */
                    public final /* synthetic */ com.tencent.mm.plugin.scanner.model.j1 f149872a;

                    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$13$1 */
                    class AnonymousClass1 implements Runnable {
                        public AnonymousClass1() {
                        }

                        /* JADX WARN: Removed duplicated region for block: B:66:0x002b  */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct code enable 'Show inconsistent code' option in preferences
                        */
                        public void run() {
                            /*
                                Method dump skipped, instructions count: 275
                                To view this dump change 'Code comments level' option to 'DEBUG'
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.ui.BaseScanUI.AnonymousClass13.AnonymousClass1.run():void");
                        }
                    }

                    public AnonymousClass13(com.tencent.mm.plugin.scanner.model.j1 j1Var2) {
                        j1Var = j1Var2;
                    }

                    @Override // com.tencent.mm.plugin.scanner.view.w0
                    public void b(boolean z17) {
                        BaseScanUI.this.f149826f.post(new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.13.1
                            public AnonymousClass1() {
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                /*
                                    Method dump skipped, instructions count: 275
                                    To view this dump change 'Code comments level' option to 'DEBUG'
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.ui.BaseScanUI.AnonymousClass13.AnonymousClass1.run():void");
                            }
                        });
                    }

                    @Override // com.tencent.mm.plugin.scanner.view.w0
                    public void c() {
                    }
                }, z16, true);
            }
        }
    };
    public final an3.v N1 = new an3.v() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.14
        public AnonymousClass14() {
        }

        @Override // an3.v
        public void a(DialogInterface dialogInterface, int i16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "ScanBoxDialog onDismiss exitType: %d", Integer.valueOf(i16));
            BaseScanUI baseScanUI = BaseScanUI.this;
            baseScanUI.U = true;
            baseScanUI.G = true;
            ScanUITopOpButtonComponent scanUITopOpButtonComponent = baseScanUI.f149837q;
            scanUITopOpButtonComponent.getClass();
            go3.z2.b(scanUITopOpButtonComponent, true, null);
            baseScanUI.g7();
            baseScanUI.S6(true);
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.tencent.mm.plugin.scanner.model.i2 i2VarG = com.tencent.mm.plugin.scanner.model.l2.f149650a.g(12);
            if (i2VarG != null) {
                i2VarG.f149601d = jCurrentTimeMillis;
            }
            com.tencent.mm.plugin.scanner.model.l2.C(baseScanUI.f149843t, 12, i16, baseScanUI.P);
            com.tencent.mm.plugin.scanner.model.l2.E(12);
        }

        @Override // an3.v
        public void onCancel(DialogInterface dialogInterface) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "ScanBoxDialog onCancel", null);
            BaseScanUI baseScanUI = BaseScanUI.this;
            baseScanUI.S = false;
            baseScanUI.U = true;
            baseScanUI.G = true;
        }

        @Override // an3.v
        public void onShow(DialogInterface dialogInterface) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "ScanBoxDialog onShow", null);
            BaseScanUI baseScanUI = BaseScanUI.this;
            ScanUITopOpButtonComponent scanUITopOpButtonComponent = baseScanUI.f149837q;
            scanUITopOpButtonComponent.getClass();
            go3.z2.b(scanUITopOpButtonComponent, false, null);
            baseScanUI.S6(false);
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.tencent.mm.plugin.scanner.model.i2 i2VarG = com.tencent.mm.plugin.scanner.model.l2.f149650a.g(12);
            if (i2VarG == null) {
                return;
            }
            i2VarG.f149600c = jCurrentTimeMillis;
        }
    };
    public final com.tencent.mm.network.s0 O1 = new com.tencent.mm.network.r0() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.31

        /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$31$1 */
        class AnonymousClass1 implements Runnable {

            /* renamed from: d */
            public final /* synthetic */ int f149894d;

            public AnonymousClass1(int i16) {
                i = i16;
            }

            /* JADX WARN: Removed duplicated region for block: B:69:0x0028  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void run() {
                /*
                    r8 = this;
                    com.tencent.mm.plugin.scanner.ui.BaseScanUI$31 r0 = com.tencent.mm.plugin.scanner.ui.BaseScanUI.AnonymousClass31.this
                    com.tencent.mm.plugin.scanner.ui.BaseScanUI r1 = com.tencent.mm.plugin.scanner.ui.BaseScanUI.this
                    int r2 = com.tencent.mm.plugin.scanner.ui.BaseScanUI.R1
                    boolean r2 = r1.X6()
                    r3 = 1
                    r4 = 0
                    if (r2 == 0) goto L13
                    boolean r2 = r1.f149836p1
                    if (r2 == 0) goto L13
                    goto L28
                L13:
                    int r2 = r1.C
                    r5 = 12
                    if (r2 != r5) goto L1b
                    r2 = r3
                    goto L1c
                L1b:
                    r2 = r4
                L1c:
                    if (r2 == 0) goto L2a
                    an3.j0 r1 = r1.f149841s
                    if (r1 == 0) goto L2a
                    boolean r1 = r1.isShowing()
                    if (r1 == 0) goto L2a
                L28:
                    r1 = r4
                    goto L2b
                L2a:
                    r1 = r3
                L2b:
                    com.tencent.mm.modelbase.s1 r2 = rg0.j1.d()
                    int r2 = r2.o()
                    java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                    java.lang.Boolean r5 = java.lang.Boolean.valueOf(r1)
                    java.lang.Object[] r2 = new java.lang.Object[]{r2, r5}
                    java.lang.String r5 = "MicroMsg.ScanUI"
                    java.lang.String r6 = "onNetWorkChange %d, canResume: %b"
                    com.tencent.mm.sdk.platformtools.m2.j(r5, r6, r2)
                    com.tencent.mm.plugin.scanner.ui.BaseScanUI r0 = com.tencent.mm.plugin.scanner.ui.BaseScanUI.this
                    com.tencent.mm.plugin.scanner.ui.ScanUIRectView r2 = r0.f149826f
                    r5 = 4
                    r6 = 6
                    if (r2 == 0) goto L91
                    com.tencent.mm.modelbase.s1 r7 = rg0.j1.d()
                    int r7 = r7.o()
                    if (r7 == r6) goto L6f
                    com.tencent.mm.modelbase.s1 r7 = rg0.j1.d()
                    int r7 = r7.o()
                    if (r7 != r5) goto L63
                    goto L6f
                L63:
                    r2.E = r4
                    boolean r1 = r2.p()
                    if (r1 != 0) goto L7c
                    r2.e()
                    goto L7c
                L6f:
                    r2.E = r3
                    boolean r7 = r2.p()
                    if (r7 != 0) goto L7c
                    if (r1 == 0) goto L7c
                    r2.f()
                L7c:
                    com.tencent.mm.plugin.scanner.view.BaseScanMaskView r1 = r2.f150055r
                    if (r1 == 0) goto L85
                    int r7 = r2
                    r1.k(r7)
                L85:
                    com.tencent.mm.plugin.scanner.ui.widget.ScanSharedMaskView r1 = r2.f150053q
                    if (r1 == 0) goto L91
                    r1.d()
                    int r2 = r1.f150423o
                    r1.i(r2)
                L91:
                    com.tencent.mm.modelbase.s1 r1 = rg0.j1.d()
                    int r1 = r1.o()
                    if (r1 == r6) goto Lb1
                    com.tencent.mm.modelbase.s1 r1 = rg0.j1.d()
                    int r1 = r1.o()
                    if (r1 != r5) goto La6
                    goto Lb1
                La6:
                    boolean r1 = r0.F
                    if (r1 != 0) goto Lab
                    return
                Lab:
                    r0.F = r4
                    r0.q7()
                    goto Lbb
                Lb1:
                    boolean r1 = r0.F
                    if (r1 == 0) goto Lb6
                    return
                Lb6:
                    r0.F = r3
                    r0.q7()
                Lbb:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.ui.BaseScanUI.AnonymousClass31.AnonymousClass1.run():void");
            }
        }

        public AnonymousClass31() {
        }

        @Override // com.tencent.mm.network.s0
        public void onNetworkChange(int i16) {
            com.tencent.mm.sdk.platformtools.x3.h(new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.31.1

                /* renamed from: d */
                public final /* synthetic */ int f149894d;

                public AnonymousClass1(int i162) {
                    i = i162;
                }

                @Override // java.lang.Runnable
                public void run() {
                    /*
                        this = this;
                        com.tencent.mm.plugin.scanner.ui.BaseScanUI$31 r0 = com.tencent.mm.plugin.scanner.ui.BaseScanUI.AnonymousClass31.this
                        com.tencent.mm.plugin.scanner.ui.BaseScanUI r1 = com.tencent.mm.plugin.scanner.ui.BaseScanUI.this
                        int r2 = com.tencent.mm.plugin.scanner.ui.BaseScanUI.R1
                        boolean r2 = r1.X6()
                        r3 = 1
                        r4 = 0
                        if (r2 == 0) goto L13
                        boolean r2 = r1.f149836p1
                        if (r2 == 0) goto L13
                        goto L28
                    L13:
                        int r2 = r1.C
                        r5 = 12
                        if (r2 != r5) goto L1b
                        r2 = r3
                        goto L1c
                    L1b:
                        r2 = r4
                    L1c:
                        if (r2 == 0) goto L2a
                        an3.j0 r1 = r1.f149841s
                        if (r1 == 0) goto L2a
                        boolean r1 = r1.isShowing()
                        if (r1 == 0) goto L2a
                    L28:
                        r1 = r4
                        goto L2b
                    L2a:
                        r1 = r3
                    L2b:
                        com.tencent.mm.modelbase.s1 r2 = rg0.j1.d()
                        int r2 = r2.o()
                        java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                        java.lang.Boolean r5 = java.lang.Boolean.valueOf(r1)
                        java.lang.Object[] r2 = new java.lang.Object[]{r2, r5}
                        java.lang.String r5 = "MicroMsg.ScanUI"
                        java.lang.String r6 = "onNetWorkChange %d, canResume: %b"
                        com.tencent.mm.sdk.platformtools.m2.j(r5, r6, r2)
                        com.tencent.mm.plugin.scanner.ui.BaseScanUI r0 = com.tencent.mm.plugin.scanner.ui.BaseScanUI.this
                        com.tencent.mm.plugin.scanner.ui.ScanUIRectView r2 = r0.f149826f
                        r5 = 4
                        r6 = 6
                        if (r2 == 0) goto L91
                        com.tencent.mm.modelbase.s1 r7 = rg0.j1.d()
                        int r7 = r7.o()
                        if (r7 == r6) goto L6f
                        com.tencent.mm.modelbase.s1 r7 = rg0.j1.d()
                        int r7 = r7.o()
                        if (r7 != r5) goto L63
                        goto L6f
                    L63:
                        r2.E = r4
                        boolean r1 = r2.p()
                        if (r1 != 0) goto L7c
                        r2.e()
                        goto L7c
                    L6f:
                        r2.E = r3
                        boolean r7 = r2.p()
                        if (r7 != 0) goto L7c
                        if (r1 == 0) goto L7c
                        r2.f()
                    L7c:
                        com.tencent.mm.plugin.scanner.view.BaseScanMaskView r1 = r2.f150055r
                        if (r1 == 0) goto L85
                        int r7 = r2
                        r1.k(r7)
                    L85:
                        com.tencent.mm.plugin.scanner.ui.widget.ScanSharedMaskView r1 = r2.f150053q
                        if (r1 == 0) goto L91
                        r1.d()
                        int r2 = r1.f150423o
                        r1.i(r2)
                    L91:
                        com.tencent.mm.modelbase.s1 r1 = rg0.j1.d()
                        int r1 = r1.o()
                        if (r1 == r6) goto Lb1
                        com.tencent.mm.modelbase.s1 r1 = rg0.j1.d()
                        int r1 = r1.o()
                        if (r1 != r5) goto La6
                        goto Lb1
                    La6:
                        boolean r1 = r0.F
                        if (r1 != 0) goto Lab
                        return
                    Lab:
                        r0.F = r4
                        r0.q7()
                        goto Lbb
                    Lb1:
                        boolean r1 = r0.F
                        if (r1 == 0) goto Lb6
                        return
                    Lb6:
                        r0.F = r3
                        r0.q7()
                    Lbb:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.ui.BaseScanUI.AnonymousClass31.AnonymousClass1.run():void");
                }
            });
        }
    };

    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$1 */
    public class AnonymousClass1 implements xn3.q {

        /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$1$1 */
        class RunnableC00621 implements Runnable {

            /* renamed from: d */
            public final /* synthetic */ xn3.d0 f149863d;

            /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$1$1$1 */
            class C00631 implements di5.a {
                public C00631() {
                }

                @Override // di5.a
                public Object invoke() {
                    BaseScanUI.this.f149826f.A(true);
                    return null;
                }
            }

            public RunnableC00621(xn3.d0 d0Var) {
                d0Var = d0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                fo3.k1 k1Var;
                Iterator it;
                xn3.c0 c0Var;
                boolean z16;
                boolean z17;
                ScanProductMaskDecorView scanProductMaskDecorView = BaseScanUI.this.f149828h;
                xn3.d0 d0Var = d0Var;
                C00631 c00631 = new di5.a() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.1.1.1
                    public C00631() {
                    }

                    @Override // di5.a
                    public Object invoke() {
                        BaseScanUI.this.f149826f.A(true);
                        return null;
                    }
                };
                scanProductMaskDecorView.getClass();
                if (d0Var == null) {
                    return;
                }
                ArrayList arrayList = d0Var.f425525d;
                if (arrayList == null || arrayList.isEmpty()) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                int totalProductCount = scanProductMaskDecorView.getTotalProductCount();
                Iterator it5 = arrayList.iterator();
                boolean z18 = false;
                while (it5.hasNext()) {
                    xn3.c0 c0Var2 = (xn3.c0) it5.next();
                    if (c0Var2 != null) {
                        if (c0Var2.f425509a.getId() <= scanProductMaskDecorView.lastId || !c0Var2.f425509a.getShouldShow()) {
                            c0Var = null;
                        } else {
                            scanProductMaskDecorView.lastId = c0Var2.f425509a.getId();
                            c0Var = c0Var2;
                        }
                        Rect rect = new Rect();
                        float width = scanProductMaskDecorView.getWidth();
                        float height = scanProductMaskDecorView.getHeight();
                        rect.set((int) (c0Var2.f425509a.getX1() * width), (int) (c0Var2.f425509a.getY1() * height), (int) (width * c0Var2.f425509a.getX2()), (int) (height * c0Var2.f425509a.getY2()));
                        if (c0Var != null) {
                            if (z18) {
                                it = it5;
                            } else {
                                ScanProductInfo scanProductInfo = new ScanProductInfo();
                                ScanProductInfo scanProductInfo2 = c0Var.f425509a;
                                scanProductInfo.setShouldShow(scanProductInfo2.getShouldShow());
                                scanProductInfo.setProb(scanProductInfo2.getProb());
                                scanProductInfo.setId(scanProductInfo2.getId());
                                scanProductInfo.setAge(scanProductInfo2.getAge());
                                scanProductInfo.setClassId(scanProductInfo2.getClassId());
                                scanProductInfo.setHit(scanProductInfo2.getHit());
                                scanProductInfo.setX1(scanProductInfo2.getX1());
                                scanProductInfo.setY1(scanProductInfo2.getY1());
                                scanProductInfo.setX2(scanProductInfo2.getX2());
                                scanProductInfo.setY2(scanProductInfo2.getY2());
                                xn3.c0 c0Var3 = new xn3.c0(scanProductInfo);
                                c0Var3.f425511c = c0Var.f425511c;
                                c0Var3.f425512d = c0Var.f425512d;
                                c0Var3.f425510b = c0Var.f425510b;
                                String str = c0Var.f425520l;
                                kotlin.jvm.internal.o.g(str, "<set-?>");
                                c0Var3.f425520l = str;
                                if (scanProductMaskDecorView.f150413i == 0) {
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanProductMaskDecorView", "addNewProduct:" + c0Var3.f425509a.getId(), null);
                                    ScanProductDetectRectView scanProductDetectRectView = new ScanProductDetectRectView(scanProductMaskDecorView.getContext());
                                    scanProductDetectRectView.setRect(rect);
                                    scanProductDetectRectView.setPivotX(rect.exactCenterX());
                                    scanProductDetectRectView.setPivotY(rect.exactCenterY());
                                    scanProductMaskDecorView.addView(scanProductDetectRectView);
                                    float fWidth = scanProductMaskDecorView.f150411g / rect.width();
                                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    valueAnimatorOfFloat.setDuration(1000L);
                                    fo3.i1 i1Var = scanProductMaskDecorView.f150410f;
                                    if (i1Var != null) {
                                        int id6 = c0Var3.f425509a.getId();
                                        synchronized (i1Var.f232415m) {
                                            HashMap map = i1Var.f232415m;
                                            Integer numValueOf = Integer.valueOf(id6);
                                            xn3.z zVar = new xn3.z();
                                            it = it5;
                                            zVar.f425606h = c0Var3.f425509a.getId();
                                            zVar.f425603e = c0Var3.f425511c;
                                            zVar.f425604f = c0Var3.f425512d;
                                            zVar.f425605g = 1;
                                            map.put(numValueOf, zVar);
                                        }
                                    } else {
                                        it = it5;
                                    }
                                    valueAnimatorOfFloat.addListener(new fo3.m1(scanProductMaskDecorView, scanProductDetectRectView, c0Var3, c00631));
                                    valueAnimatorOfFloat.addUpdateListener(new fo3.n1(scanProductDetectRectView, fWidth));
                                    valueAnimatorOfFloat.start();
                                    z17 = true;
                                } else {
                                    it = it5;
                                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ScanProductMaskDecorView", "addNewProduct fail, scanProductListState:" + scanProductMaskDecorView.f150413i, null);
                                    z17 = false;
                                }
                                if (!z17) {
                                    z16 = false;
                                }
                                z18 = z16;
                            }
                            z16 = true;
                            z18 = z16;
                        } else {
                            it = it5;
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanProductMaskDecorView", "updateProductInfo  info:" + c0Var2 + "   ", null);
                        arrayList2.add(rect);
                    } else {
                        it = it5;
                    }
                    it5 = it;
                }
                if (!z18 || (k1Var = scanProductMaskDecorView.f150412h) == null) {
                    return;
                }
                k1Var.a(d0Var.f425524c, d0Var.f425523b, totalProductCount + 1);
            }
        }

        public AnonymousClass1() {
        }

        @Override // xn3.q
        public void a(xn3.a0 a0Var, int i16, String str) {
            BaseScanUI baseScanUI = BaseScanUI.this;
            ScanProductMaskDecorView scanProductMaskDecorView = baseScanUI.f149828h;
            if (scanProductMaskDecorView != null) {
                ArrayList arrayList = a0Var.f425491d;
                int iB = scanProductMaskDecorView.b(arrayList, true);
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ScanUI", "AiScanProductHandleCallback onRetrievalImageFailed pos:" + iB, null);
                if (iB <= 0 || iB > arrayList.size()) {
                    return;
                }
                xn3.z zVar = (xn3.z) arrayList.get(iB - 1);
                com.tencent.mm.plugin.scanner.model.l2.t(baseScanUI.C, baseScanUI.R, 3, iB, baseScanUI.f149828h.getTotalProductCount(), baseScanUI.B, a0Var.f425489b, a0Var.f425490c, zVar.f425612n, zVar.f425611m, zVar.f425609k, 1004);
            }
        }

        @Override // xn3.q
        public boolean b(xn3.d0 d0Var) {
            if (!BaseScanUI.L6(BaseScanUI.this, d0Var)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ScanUI", "AiScanProductHandleCallback onAddScanProductResult can not add now", null);
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "AiScanProductHandleCallback onAddScanProductResult", null);
            if (BaseScanUI.this.f149828h == null) {
                return false;
            }
            ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.1.1

                /* renamed from: d */
                public final /* synthetic */ xn3.d0 f149863d;

                /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$1$1$1 */
                class C00631 implements di5.a {
                    public C00631() {
                    }

                    @Override // di5.a
                    public Object invoke() {
                        BaseScanUI.this.f149826f.A(true);
                        return null;
                    }
                }

                public RunnableC00621(xn3.d0 d0Var2) {
                    d0Var = d0Var2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    fo3.k1 k1Var;
                    Iterator it;
                    xn3.c0 c0Var;
                    boolean z16;
                    boolean z17;
                    ScanProductMaskDecorView scanProductMaskDecorView = BaseScanUI.this.f149828h;
                    xn3.d0 d0Var2 = d0Var;
                    C00631 c00631 = new di5.a() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.1.1.1
                        public C00631() {
                        }

                        @Override // di5.a
                        public Object invoke() {
                            BaseScanUI.this.f149826f.A(true);
                            return null;
                        }
                    };
                    scanProductMaskDecorView.getClass();
                    if (d0Var2 == null) {
                        return;
                    }
                    ArrayList arrayList = d0Var2.f425525d;
                    if (arrayList == null || arrayList.isEmpty()) {
                        return;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    int totalProductCount = scanProductMaskDecorView.getTotalProductCount();
                    Iterator it5 = arrayList.iterator();
                    boolean z18 = false;
                    while (it5.hasNext()) {
                        xn3.c0 c0Var2 = (xn3.c0) it5.next();
                        if (c0Var2 != null) {
                            if (c0Var2.f425509a.getId() <= scanProductMaskDecorView.lastId || !c0Var2.f425509a.getShouldShow()) {
                                c0Var = null;
                            } else {
                                scanProductMaskDecorView.lastId = c0Var2.f425509a.getId();
                                c0Var = c0Var2;
                            }
                            Rect rect = new Rect();
                            float width = scanProductMaskDecorView.getWidth();
                            float height = scanProductMaskDecorView.getHeight();
                            rect.set((int) (c0Var2.f425509a.getX1() * width), (int) (c0Var2.f425509a.getY1() * height), (int) (width * c0Var2.f425509a.getX2()), (int) (height * c0Var2.f425509a.getY2()));
                            if (c0Var != null) {
                                if (z18) {
                                    it = it5;
                                } else {
                                    ScanProductInfo scanProductInfo = new ScanProductInfo();
                                    ScanProductInfo scanProductInfo2 = c0Var.f425509a;
                                    scanProductInfo.setShouldShow(scanProductInfo2.getShouldShow());
                                    scanProductInfo.setProb(scanProductInfo2.getProb());
                                    scanProductInfo.setId(scanProductInfo2.getId());
                                    scanProductInfo.setAge(scanProductInfo2.getAge());
                                    scanProductInfo.setClassId(scanProductInfo2.getClassId());
                                    scanProductInfo.setHit(scanProductInfo2.getHit());
                                    scanProductInfo.setX1(scanProductInfo2.getX1());
                                    scanProductInfo.setY1(scanProductInfo2.getY1());
                                    scanProductInfo.setX2(scanProductInfo2.getX2());
                                    scanProductInfo.setY2(scanProductInfo2.getY2());
                                    xn3.c0 c0Var3 = new xn3.c0(scanProductInfo);
                                    c0Var3.f425511c = c0Var.f425511c;
                                    c0Var3.f425512d = c0Var.f425512d;
                                    c0Var3.f425510b = c0Var.f425510b;
                                    String str = c0Var.f425520l;
                                    kotlin.jvm.internal.o.g(str, "<set-?>");
                                    c0Var3.f425520l = str;
                                    if (scanProductMaskDecorView.f150413i == 0) {
                                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanProductMaskDecorView", "addNewProduct:" + c0Var3.f425509a.getId(), null);
                                        ScanProductDetectRectView scanProductDetectRectView = new ScanProductDetectRectView(scanProductMaskDecorView.getContext());
                                        scanProductDetectRectView.setRect(rect);
                                        scanProductDetectRectView.setPivotX(rect.exactCenterX());
                                        scanProductDetectRectView.setPivotY(rect.exactCenterY());
                                        scanProductMaskDecorView.addView(scanProductDetectRectView);
                                        float fWidth = scanProductMaskDecorView.f150411g / rect.width();
                                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                        valueAnimatorOfFloat.setDuration(1000L);
                                        fo3.i1 i1Var = scanProductMaskDecorView.f150410f;
                                        if (i1Var != null) {
                                            int id6 = c0Var3.f425509a.getId();
                                            synchronized (i1Var.f232415m) {
                                                HashMap map = i1Var.f232415m;
                                                Integer numValueOf = Integer.valueOf(id6);
                                                xn3.z zVar = new xn3.z();
                                                it = it5;
                                                zVar.f425606h = c0Var3.f425509a.getId();
                                                zVar.f425603e = c0Var3.f425511c;
                                                zVar.f425604f = c0Var3.f425512d;
                                                zVar.f425605g = 1;
                                                map.put(numValueOf, zVar);
                                            }
                                        } else {
                                            it = it5;
                                        }
                                        valueAnimatorOfFloat.addListener(new fo3.m1(scanProductMaskDecorView, scanProductDetectRectView, c0Var3, c00631));
                                        valueAnimatorOfFloat.addUpdateListener(new fo3.n1(scanProductDetectRectView, fWidth));
                                        valueAnimatorOfFloat.start();
                                        z17 = true;
                                    } else {
                                        it = it5;
                                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ScanProductMaskDecorView", "addNewProduct fail, scanProductListState:" + scanProductMaskDecorView.f150413i, null);
                                        z17 = false;
                                    }
                                    if (!z17) {
                                        z16 = false;
                                    }
                                    z18 = z16;
                                }
                                z16 = true;
                                z18 = z16;
                            } else {
                                it = it5;
                            }
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanProductMaskDecorView", "updateProductInfo  info:" + c0Var2 + "   ", null);
                            arrayList2.add(rect);
                        } else {
                            it = it5;
                        }
                        it5 = it;
                    }
                    if (!z18 || (k1Var = scanProductMaskDecorView.f150412h) == null) {
                        return;
                    }
                    k1Var.a(d0Var2.f425524c, d0Var2.f425523b, totalProductCount + 1);
                }
            });
            return true;
        }

        @Override // xn3.q
        public void c(xn3.a0 a0Var) {
            xn3.z zVar;
            BaseScanUI baseScanUI = BaseScanUI.this;
            ScanProductMaskDecorView scanProductMaskDecorView = baseScanUI.f149828h;
            if (scanProductMaskDecorView != null) {
                ArrayList arrayList = a0Var.f425491d;
                int iB = scanProductMaskDecorView.b(arrayList, true);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "AiScanProductHandleCallback onRetrievalImageSuccess pos:" + iB, null);
                if (iB <= 0 || iB > arrayList.size() || (zVar = (xn3.z) arrayList.get(iB - 1)) == null || zVar.f425605g != 4) {
                    return;
                }
                com.tencent.mm.plugin.scanner.model.l2.t(baseScanUI.C, baseScanUI.R, 4, iB, baseScanUI.f149828h.getTotalProductCount(), baseScanUI.B, a0Var.f425489b, a0Var.f425490c, zVar.f425612n, zVar.f425611m, zVar.f425609k, 0);
            }
        }

        @Override // xn3.q
        public void d(xn3.a0 a0Var, int i16, String str) {
            BaseScanUI baseScanUI = BaseScanUI.this;
            ScanProductMaskDecorView scanProductMaskDecorView = baseScanUI.f149828h;
            if (scanProductMaskDecorView != null) {
                ArrayList arrayList = a0Var.f425491d;
                int iB = scanProductMaskDecorView.b(arrayList, true);
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ScanUI", "AiScanProductHandleCallback onUploadImageFailed pos:" + iB, null);
                if (iB <= 0 || iB > arrayList.size()) {
                    return;
                }
                int i17 = i16 != 1001 ? 1002 : i16;
                xn3.z zVar = (xn3.z) arrayList.get(iB - 1);
                com.tencent.mm.plugin.scanner.model.l2.t(baseScanUI.C, baseScanUI.R, 3, iB, baseScanUI.f149828h.getTotalProductCount(), baseScanUI.B, a0Var.f425489b, a0Var.f425490c, zVar.f425612n, zVar.f425611m, zVar.f425609k, i17);
            }
        }

        @Override // xn3.q
        public void e(xn3.a0 a0Var) {
            ScanProductMaskDecorView scanProductMaskDecorView = BaseScanUI.this.f149828h;
            if (scanProductMaskDecorView != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "AiScanProductHandleCallback onUploadImageSuccess pos:" + scanProductMaskDecorView.b(a0Var.f425491d, a0Var.f425490c != 1), null);
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$10 */
    class AnonymousClass10 implements Runnable {
        public AnonymousClass10() {
        }

        @Override // java.lang.Runnable
        public void run() {
            z5.e(BaseScanUI.this, R.string.hpq);
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$11 */
    public class AnonymousClass11 implements jn3.f {

        /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$11$1 */
        class AnonymousClass1 implements DialogInterface.OnClickListener {
            public AnonymousClass1() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i162) {
                AnonymousClass11 anonymousClass11 = AnonymousClass11.this;
                BaseScanUI.this.g7();
                com.tencent.mm.plugin.scanner.model.l2.E(BaseScanUI.this.C);
            }
        }

        public AnonymousClass11() {
        }

        @Override // com.tencent.mm.plugin.scanner.ui.ScanUIRectView.ScanCallBack
        public void a(long j16, Bundle bundle) {
            BaseScanUI baseScanUI = BaseScanUI.this;
            if (baseScanUI.f149851x) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ScanUI", "onScanSuccess isScrolling and ignore", null);
                return;
            }
            if (baseScanUI.f149845u == null || bundle == null) {
                return;
            }
            baseScanUI.Y++;
            int i16 = bundle.getInt("scan_source", 0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "onScanSuccess cost time %d, scanImageCount: %d, source: %d, session: %d", Long.valueOf(System.currentTimeMillis() - baseScanUI.B), Integer.valueOf(baseScanUI.Y), Integer.valueOf(i16), Long.valueOf(j16));
            if (i16 == 1 && !baseScanUI.S) {
                BaseScanRequest baseScanRequest = baseScanUI.P;
                if (baseScanRequest instanceof ScanGoodsRequest) {
                    bundle.putParcelable("key_scan_request", baseScanRequest);
                    bundle.putInt("key_scan_goods_mode", ((ScanGoodsRequest) baseScanUI.P).f149329m);
                }
                baseScanUI.f149845u.b(j16, bundle);
                return;
            }
            if (i16 == 2) {
                BaseScanRequest baseScanRequest2 = baseScanUI.P;
                if (baseScanRequest2 instanceof ScanGoodsRequest) {
                    bundle.putParcelable("key_scan_request", baseScanRequest2);
                }
                baseScanUI.f149845u.b(j16, bundle);
            }
        }

        @Override // jn3.f
        public void b(long j16, int i16, int i17, String str) throws Resources.NotFoundException {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ScanUI", "onScanFailed session: %d, source: %d, errCode: %d, errMsg: %s", Long.valueOf(j16), Integer.valueOf(i16), Integer.valueOf(i17), str);
            boolean zK0 = x8.K0(str);
            BaseScanUI baseScanUI = BaseScanUI.this;
            if (zK0) {
                str = baseScanUI.getResources().getString(R.string.ib4);
            }
            tw4.e1.x(baseScanUI, str, "", baseScanUI.getResources().getString(R.string.x1), new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.11.1
                public AnonymousClass1() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i162) {
                    AnonymousClass11 anonymousClass11 = AnonymousClass11.this;
                    BaseScanUI.this.g7();
                    com.tencent.mm.plugin.scanner.model.l2.E(BaseScanUI.this.C);
                }
            });
            com.tencent.mm.plugin.scanner.model.l2.b(i16, false, System.currentTimeMillis(), false);
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$12 */
    public class AnonymousClass12 implements wn3.b {

        /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$12$1 */
        class AnonymousClass1 implements DialogInterface.OnClickListener {
            public AnonymousClass1() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i162) {
                AnonymousClass12 anonymousClass12 = AnonymousClass12.this;
                BaseScanUI.this.g7();
                com.tencent.mm.plugin.scanner.model.l2.E(BaseScanUI.this.C);
            }
        }

        /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$12$2 */
        class AnonymousClass2 implements DialogInterface.OnClickListener {
            public AnonymousClass2() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i162) {
                AnonymousClass12 anonymousClass12 = AnonymousClass12.this;
                BaseScanUI.this.g7();
                com.tencent.mm.plugin.scanner.model.l2.E(BaseScanUI.this.C);
            }
        }

        public AnonymousClass12() {
        }

        @Override // wn3.b
        public void a(int i16, long j16, int i17) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "notifyEvent source: %d, session: %d, event: %d", Integer.valueOf(i16), Long.valueOf(j16), Integer.valueOf(i17));
        }

        @Override // wn3.b
        public void b(int i16, long j16, int i17, String str) throws Resources.NotFoundException {
            BaseScanUI baseScanUI = BaseScanUI.this;
            if (i16 == 2) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ScanUI", "onScanResultFailed scan from gallery failed errCode: %d, errMsg: %s", Integer.valueOf(i17), str);
                com.tencent.mm.plugin.scanner.model.l2.b(i16, false, System.currentTimeMillis(), false);
                com.tencent.mm.plugin.scanner.model.l2.w(false, i16);
                baseScanUI.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "pauseScan", null);
                ScanUIRectView scanUIRectView = baseScanUI.f149826f;
                if (scanUIRectView != null) {
                    scanUIRectView.e();
                    scanUIRectView.j();
                }
                baseScanUI.e7();
                BaseScanMaskView baseScanMaskView = baseScanUI.f149826f.f150055r;
                if (baseScanMaskView != null) {
                    baseScanMaskView.s(false, null);
                }
                if (x8.K0(str)) {
                    str = baseScanUI.getResources().getString(R.string.ib4);
                }
                tw4.e1.x(baseScanUI, str, "", baseScanUI.getResources().getString(R.string.x1), new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.12.1
                    public AnonymousClass1() {
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i162) {
                        AnonymousClass12 anonymousClass12 = AnonymousClass12.this;
                        BaseScanUI.this.g7();
                        com.tencent.mm.plugin.scanner.model.l2.E(BaseScanUI.this.C);
                    }
                });
                return;
            }
            if (i16 == 1 && i17 == 1003) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ScanUI", "onScanResultFailed stop upload and show alert", null);
                wn3.j jVar = baseScanUI.f149845u;
                if (jVar != null) {
                    jVar.c(j16, false);
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "pauseScan", null);
                ScanUIRectView scanUIRectView2 = baseScanUI.f149826f;
                if (scanUIRectView2 != null) {
                    scanUIRectView2.e();
                    scanUIRectView2.j();
                }
                baseScanUI.e7();
                if (x8.K0(str)) {
                    str = baseScanUI.getResources().getString(R.string.ib5);
                }
                tw4.e1.x(baseScanUI, str, "", baseScanUI.getResources().getString(R.string.x1), new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.12.2
                    public AnonymousClass2() {
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i162) {
                        AnonymousClass12 anonymousClass12 = AnonymousClass12.this;
                        BaseScanUI.this.g7();
                        com.tencent.mm.plugin.scanner.model.l2.E(BaseScanUI.this.C);
                    }
                });
            }
        }

        @Override // wn3.b
        public void c(com.tencent.mm.plugin.scanner.model.j1 j1Var2) {
            BaseScanUI baseScanUI = BaseScanUI.this;
            if (baseScanUI.C != 12) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "alvnluo onScanResultSuccess not SELECT_SCAN_MODE_GOODS and ignore", null);
                return;
            }
            if (baseScanUI.f149851x || (j1Var2.f149632h == 1 && baseScanUI.S)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ScanUI", "onScanResultSuccess source:%d, isScrolling: %b or needPauseScan: %b and ignore", Integer.valueOf(j1Var2.f149632h), Boolean.valueOf(baseScanUI.f149851x), Boolean.valueOf(baseScanUI.S));
                return;
            }
            baseScanUI.getClass();
            long j16 = j1Var2.f149630f;
            if (j1Var2.f149625a) {
                boolean z16 = baseScanUI.f149827g.f150135g;
                baseScanUI.Y6(j16, j1Var2.f149632h);
                baseScanUI.b7(true);
                com.tencent.mm.plugin.scanner.model.l2.w(true, j1Var2.f149632h);
                com.tencent.mm.plugin.scanner.model.l2.b(j1Var2.f149632h, true, System.currentTimeMillis(), false);
                baseScanUI.f149826f.u(j1Var2, new com.tencent.mm.plugin.scanner.view.w0() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.13

                    /* renamed from: a */
                    public final /* synthetic */ com.tencent.mm.plugin.scanner.model.j1 f149872a;

                    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$13$1 */
                    class AnonymousClass1 implements Runnable {
                        public AnonymousClass1() {
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            /*
                                Method dump skipped, instructions count: 275
                                To view this dump change 'Code comments level' option to 'DEBUG'
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.ui.BaseScanUI.AnonymousClass13.AnonymousClass1.run():void");
                        }
                    }

                    public AnonymousClass13(com.tencent.mm.plugin.scanner.model.j1 j1Var22) {
                        j1Var = j1Var22;
                    }

                    @Override // com.tencent.mm.plugin.scanner.view.w0
                    public void b(boolean z17) {
                        BaseScanUI.this.f149826f.post(new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.13.1
                            public AnonymousClass1() {
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                /*
                                    Method dump skipped, instructions count: 275
                                    To view this dump change 'Code comments level' option to 'DEBUG'
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.ui.BaseScanUI.AnonymousClass13.AnonymousClass1.run():void");
                            }
                        });
                    }

                    @Override // com.tencent.mm.plugin.scanner.view.w0
                    public void c() {
                    }
                }, z16, true);
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$13 */
    class AnonymousClass13 implements com.tencent.mm.plugin.scanner.view.w0 {

        /* renamed from: a */
        public final /* synthetic */ com.tencent.mm.plugin.scanner.model.j1 f149872a;

        /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$13$1 */
        class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                /*
                    Method dump skipped, instructions count: 275
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.ui.BaseScanUI.AnonymousClass13.AnonymousClass1.run():void");
            }
        }

        public AnonymousClass13(com.tencent.mm.plugin.scanner.model.j1 j1Var22) {
            j1Var = j1Var22;
        }

        @Override // com.tencent.mm.plugin.scanner.view.w0
        public void b(boolean z17) {
            BaseScanUI.this.f149826f.post(new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.13.1
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    /*
                        Method dump skipped, instructions count: 275
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.ui.BaseScanUI.AnonymousClass13.AnonymousClass1.run():void");
                }
            });
        }

        @Override // com.tencent.mm.plugin.scanner.view.w0
        public void c() {
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$14 */
    public class AnonymousClass14 implements an3.v {
        public AnonymousClass14() {
        }

        @Override // an3.v
        public void a(DialogInterface dialogInterface, int i16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "ScanBoxDialog onDismiss exitType: %d", Integer.valueOf(i16));
            BaseScanUI baseScanUI = BaseScanUI.this;
            baseScanUI.U = true;
            baseScanUI.G = true;
            ScanUITopOpButtonComponent scanUITopOpButtonComponent = baseScanUI.f149837q;
            scanUITopOpButtonComponent.getClass();
            go3.z2.b(scanUITopOpButtonComponent, true, null);
            baseScanUI.g7();
            baseScanUI.S6(true);
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.tencent.mm.plugin.scanner.model.i2 i2VarG = com.tencent.mm.plugin.scanner.model.l2.f149650a.g(12);
            if (i2VarG != null) {
                i2VarG.f149601d = jCurrentTimeMillis;
            }
            com.tencent.mm.plugin.scanner.model.l2.C(baseScanUI.f149843t, 12, i16, baseScanUI.P);
            com.tencent.mm.plugin.scanner.model.l2.E(12);
        }

        @Override // an3.v
        public void onCancel(DialogInterface dialogInterface) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "ScanBoxDialog onCancel", null);
            BaseScanUI baseScanUI = BaseScanUI.this;
            baseScanUI.S = false;
            baseScanUI.U = true;
            baseScanUI.G = true;
        }

        @Override // an3.v
        public void onShow(DialogInterface dialogInterface) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "ScanBoxDialog onShow", null);
            BaseScanUI baseScanUI = BaseScanUI.this;
            ScanUITopOpButtonComponent scanUITopOpButtonComponent = baseScanUI.f149837q;
            scanUITopOpButtonComponent.getClass();
            go3.z2.b(scanUITopOpButtonComponent, false, null);
            baseScanUI.S6(false);
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.tencent.mm.plugin.scanner.model.i2 i2VarG = com.tencent.mm.plugin.scanner.model.l2.f149650a.g(12);
            if (i2VarG == null) {
                return;
            }
            i2VarG.f149600c = jCurrentTimeMillis;
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$15 */
    /* loaded from: classes8.dex */
    class AnonymousClass15 implements MessageQueue.IdleHandler {
        public AnonymousClass15(BaseScanUI baseScanUI) {
        }

        @Override // android.os.MessageQueue.IdleHandler
        public boolean queueIdle() {
            Looper.myQueue().removeIdleHandler(this);
            ((nc0.d0) ((oc0.u) bv4.n0.c(oc0.u.class))).da();
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$16 */
    class AnonymousClass16 implements DialogInterface.OnClickListener {
        public AnonymousClass16() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "checkCameraUsing user confirm and finish", null);
            BaseScanUI.this.x();
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$17 */
    /* loaded from: classes3.dex */
    class AnonymousClass17 implements View.OnClickListener {
        public AnonymousClass17() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/scanner/ui/BaseScanUI$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            BaseScanUI baseScanUI = BaseScanUI.this;
            if (baseScanUI.f149832n.getInfoLayout().getVisibility() == 0) {
                baseScanUI.f149844t1 = 2;
                baseScanUI.onBackPressed();
                baseScanUI.f149844t1 = 4;
            }
            ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/BaseScanUI$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$18 */
    class AnonymousClass18 implements MenuItem.OnMenuItemClickListener {
        public AnonymousClass18() {
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            int i16 = BaseScanUI.R1;
            BaseScanUI.this.T6();
            return true;
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$19 */
    class AnonymousClass19 implements View.OnClickListener {
        public AnonymousClass19() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/scanner/ui/BaseScanUI$19", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            BaseScanUI baseScanUI = BaseScanUI.this;
            com.tencent.mm.plugin.scanner.model.l2.z(baseScanUI.C, 12, baseScanUI.f149852x0);
            baseScanUI.B1.a(com.tencent.wechat.aff.iam_scan.q.SelectGallery);
            if (baseScanUI.U) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "selectImageFromGallery currentMode: %d", Integer.valueOf(baseScanUI.C));
                if (baseScanUI.X6()) {
                    baseScanUI.S = true;
                    Intent intent = new Intent();
                    intent.putExtra("preview_ui_title", R.string.ias);
                    ((i70.e) ((j70.o) bv4.n0.c(j70.o.class))).getClass();
                    g7.g(baseScanUI, 4660, intent);
                    com.tencent.mm.plugin.scanner.model.l2.F(baseScanUI.C);
                    com.tencent.mm.plugin.scanner.model.l2.n(baseScanUI.C);
                } else {
                    int i16 = baseScanUI.C;
                    if (i16 == 12) {
                        baseScanUI.S = true;
                        Intent intent2 = new Intent();
                        ((i70.e) ((j70.o) bv4.n0.c(j70.o.class))).getClass();
                        g7.g(baseScanUI, 2000, intent2);
                        com.tencent.mm.plugin.scanner.model.l2.F(baseScanUI.C);
                        com.tencent.mm.plugin.scanner.model.l2.n(baseScanUI.C);
                    } else {
                        if (i16 == 3) {
                            ((i70.e) ((j70.o) bv4.n0.c(j70.o.class))).getClass();
                            g7.c(baseScanUI, 561, 1, 0, 1, false, null);
                        }
                    }
                }
            }
            ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/BaseScanUI$19", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$2 */
    public class AnonymousClass2 implements an3.v {
        public AnonymousClass2() {
        }

        @Override // an3.v
        public void a(DialogInterface dialogInterface, int i16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "scanProductDialog onDismiss exitType: %d", Integer.valueOf(i16));
            BaseScanUI baseScanUI = BaseScanUI.this;
            baseScanUI.U = true;
            if (baseScanUI.I1 == 0) {
                ScanUITopOpButtonComponent scanUITopOpButtonComponent = baseScanUI.f149837q;
                scanUITopOpButtonComponent.getClass();
                go3.z2.b(scanUITopOpButtonComponent, true, null);
                baseScanUI.g7();
            }
            baseScanUI.G = true;
            baseScanUI.f149842s1 = true;
            baseScanUI.S6(true);
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.tencent.mm.plugin.scanner.model.i2 i2VarG = com.tencent.mm.plugin.scanner.model.l2.f149650a.g(12);
            if (i2VarG != null) {
                i2VarG.f149601d = jCurrentTimeMillis;
            }
            com.tencent.mm.plugin.scanner.model.l2.C(baseScanUI.f149843t, 12, i16, baseScanUI.P);
        }

        @Override // an3.v
        public void onCancel(DialogInterface dialogInterface) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "scanProductDialog onCancel", null);
            BaseScanUI baseScanUI = BaseScanUI.this;
            baseScanUI.S = false;
            baseScanUI.U = true;
            baseScanUI.G = true;
            baseScanUI.f149842s1 = true;
        }

        @Override // an3.v
        public void onShow(DialogInterface dialogInterface) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "scanProductDialog onShow", null);
            BaseScanUI baseScanUI = BaseScanUI.this;
            ScanUITopOpButtonComponent scanUITopOpButtonComponent = baseScanUI.f149837q;
            scanUITopOpButtonComponent.getClass();
            go3.z2.b(scanUITopOpButtonComponent, false, null);
            baseScanUI.S6(false);
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.tencent.mm.plugin.scanner.model.i2 i2VarG = com.tencent.mm.plugin.scanner.model.l2.f149650a.g(12);
            if (i2VarG == null) {
                return;
            }
            i2VarG.f149600c = jCurrentTimeMillis;
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$20 */
    class AnonymousClass20 implements jn3.o {
        public AnonymousClass20() {
        }

        @Override // jn3.o
        public void a(xn3.d0 d0Var) {
            if (d0Var == null) {
                return;
            }
            BaseScanUI baseScanUI = BaseScanUI.this;
            if (!BaseScanUI.L6(baseScanUI, d0Var)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ScanUI", "onScanResult can not add now and ignore", null);
                return;
            }
            wn3.k kVar = new wn3.k(2, d0Var);
            wn3.j jVar = baseScanUI.f149845u;
            if (jVar instanceof wn3.l) {
                jVar.b(d0Var.f425523b, kVar);
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ScanUI", "onScanResult resultHandler not expected: %s", jVar);
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$21 */
    class AnonymousClass21 implements View.OnClickListener {
        public AnonymousClass21() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/scanner/ui/BaseScanUI$21", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            gc5.d0 d0Var = gc5.d0.F;
            if (d0Var.f237313o != 2) {
                d0Var.f237313o = 2;
            }
            BaseScanUI baseScanUI = BaseScanUI.this;
            if (baseScanUI.f149827g.f150135g) {
                baseScanUI.Z6(2);
            } else {
                baseScanUI.Z6(1);
            }
            com.tencent.mm.plugin.scanner.model.l2.z(baseScanUI.C, 2, baseScanUI.f149852x0);
            baseScanUI.f149858z1 = true;
            ScanCameraLightDetector.f150460l.f150471k = true;
            ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/BaseScanUI$21", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$22 */
    /* loaded from: classes3.dex */
    class AnonymousClass22 implements o4 {
        public AnonymousClass22(BaseScanUI baseScanUI) {
        }

        @Override // tw4.o4
        public void onCreateMMMenu(tw4.g4 g4Var) {
            if (g4Var.z()) {
                g4Var.a(101, R.string.d4);
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$23 */
    /* loaded from: classes8.dex */
    class AnonymousClass23 implements t4 {
        public AnonymousClass23() {
        }

        @Override // tw4.t4
        public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
            if (menuItem.getItemId() == 101) {
                BaseScanUI baseScanUI = BaseScanUI.this;
                com.tencent.mm.plugin.scanner.model.l2.z(baseScanUI.C, 10, baseScanUI.f149852x0);
                Intent intent = new Intent("com.android.launcher.action.INSTALL_SHORTCUT");
                intent.putExtra("android.intent.extra.shortcut.NAME", baseScanUI.getString(R.string.cfs));
                intent.putExtra("duplicate", false);
                Intent intent2 = new Intent("com.tencent.mm.ui.ShortCutDispatchAction");
                intent2.putExtra("LauncherUI.From.Scaner.Shortcut", true);
                intent.putExtra("android.intent.extra.shortcut.INTENT", intent2);
                intent.putExtra("shortcut_is_adaptive_icon", true);
                intent.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(baseScanUI, R.drawable.scan_shortcut_icon));
                intent.putExtra("shortcut_icon_resource_id", R.drawable.scan_shortcut_icon);
                ((l90.e) ((m90.h) bv4.n0.c(m90.h.class))).getClass();
                qi1.c.a(baseScanUI, intent, null, null, true);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11410, new Object[0]);
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$24 */
    /* loaded from: classes8.dex */
    class AnonymousClass24 implements View.OnClickListener {
        public AnonymousClass24() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/scanner/ui/BaseScanUI$24", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            BaseScanUI baseScanUI = BaseScanUI.this;
            com.tencent.mm.plugin.scanner.model.l2.z(baseScanUI.C, 9, baseScanUI.f149852x0);
            baseScanUI.getClass();
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) baseScanUI, 1, false);
            baseScanUI.f149839r = i1Var;
            i1Var.f198461i = new o4(baseScanUI) { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.22
                public AnonymousClass22(BaseScanUI baseScanUI2) {
                }

                @Override // tw4.o4
                public void onCreateMMMenu(tw4.g4 g4Var) {
                    if (g4Var.z()) {
                        g4Var.a(101, R.string.d4);
                    }
                }
            };
            i1Var.f198469q = new t4() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.23
                public AnonymousClass23() {
                }

                @Override // tw4.t4
                public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
                    if (menuItem.getItemId() == 101) {
                        BaseScanUI baseScanUI2 = BaseScanUI.this;
                        com.tencent.mm.plugin.scanner.model.l2.z(baseScanUI2.C, 10, baseScanUI2.f149852x0);
                        Intent intent = new Intent("com.android.launcher.action.INSTALL_SHORTCUT");
                        intent.putExtra("android.intent.extra.shortcut.NAME", baseScanUI2.getString(R.string.cfs));
                        intent.putExtra("duplicate", false);
                        Intent intent2 = new Intent("com.tencent.mm.ui.ShortCutDispatchAction");
                        intent2.putExtra("LauncherUI.From.Scaner.Shortcut", true);
                        intent.putExtra("android.intent.extra.shortcut.INTENT", intent2);
                        intent.putExtra("shortcut_is_adaptive_icon", true);
                        intent.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(baseScanUI2, R.drawable.scan_shortcut_icon));
                        intent.putExtra("shortcut_icon_resource_id", R.drawable.scan_shortcut_icon);
                        ((l90.e) ((m90.h) bv4.n0.c(m90.h.class))).getClass();
                        qi1.c.a(baseScanUI2, intent, null, null, true);
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11410, new Object[0]);
                    }
                }
            };
            i1Var.u();
            ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/BaseScanUI$24", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$25 */
    class AnonymousClass25 implements View.OnClickListener {
        public AnonymousClass25() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/scanner/ui/BaseScanUI$25", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            int i16 = BaseScanUI.R1;
            BaseScanUI baseScanUI = BaseScanUI.this;
            baseScanUI.b7(false);
            baseScanUI.e7();
            baseScanUI.T6();
            com.tencent.mm.plugin.scanner.model.l2.l(3, -1, baseScanUI.f149852x0);
            ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/BaseScanUI$25", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$26 */
    /* loaded from: classes3.dex */
    class AnonymousClass26 implements View.OnClickListener {
        public AnonymousClass26() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/scanner/ui/BaseScanUI$26", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            BaseScanUI baseScanUI = BaseScanUI.this;
            baseScanUI.f149844t1 = 1;
            baseScanUI.onBackPressed();
            baseScanUI.f149844t1 = 4;
            ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/BaseScanUI$26", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$27 */
    class AnonymousClass27 extends AnimatorListenerAdapter {
        public AnonymousClass27() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseScanUI.this.g7();
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$28 */
    class AnonymousClass28 implements fo3.d2 {
        public AnonymousClass28() {
        }

        @Override // fo3.d2
        public void a(int i16, int i17) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "onTabSelected tabId: %d, tabSelectedAction: %d", Integer.valueOf(i16), Integer.valueOf(i17));
            BaseScanUI baseScanUI = BaseScanUI.this;
            baseScanUI.f149848v1 = i16;
            if (i16 == 12 && !i9.DiscoveryScanRecognize.k(baseScanUI.getContext(), null)) {
                baseScanUI.x();
                return;
            }
            if (i16 == 3 && !i9.DiscoveryScanTranslate.k(baseScanUI.getContext(), null)) {
                baseScanUI.x();
                return;
            }
            if (baseScanUI.D) {
                baseScanUI.D = false;
            } else {
                baseScanUI.f7(i16, i17);
            }
            if (baseScanUI.C != i16) {
                if (i16 == 12 && i17 == 4) {
                    com.tencent.mm.plugin.scanner.model.l2.m(7, baseScanUI.f149852x0, i16, 0);
                    baseScanUI.f149843t = 3;
                    baseScanUI.W = true;
                    baseScanUI.i7(false);
                    ScanUIRectView scanUIRectView = baseScanUI.f149826f;
                    if (scanUIRectView != null) {
                        scanUIRectView.setIgnorePreviewFrame(true);
                    }
                    ScanSharedMaskView scanSharedMaskView = baseScanUI.f149831m;
                    if (scanSharedMaskView != null) {
                        scanSharedMaskView.setShowToast(true);
                        baseScanUI.f149831m.setScanToast(baseScanUI.getResources().getString(R.string.i90));
                    }
                } else {
                    baseScanUI.f149843t = com.tencent.mm.plugin.scanner.model.l2.h(baseScanUI.P);
                    baseScanUI.W = false;
                    ScanSharedMaskView scanSharedMaskView2 = baseScanUI.f149831m;
                    if (scanSharedMaskView2 != null) {
                        scanSharedMaskView2.setShowToast(false);
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "onTabSelected scanGoodsScene: %d, needAnimateHideBlurBackground: %b", Integer.valueOf(baseScanUI.f149843t), Boolean.valueOf(baseScanUI.W));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "select scan mode %d", Integer.valueOf(i16));
                baseScanUI.B = System.currentTimeMillis();
                baseScanUI.Y = 0;
                baseScanUI.f149836p1 = false;
                int i18 = baseScanUI.C;
                baseScanUI.C = i16;
                wn3.j jVar = baseScanUI.f149845u;
                if (jVar != null) {
                    jVar.destroy();
                }
                baseScanUI.h7();
                baseScanUI.f149826f.setScanMode(baseScanUI.C);
                if (go3.m3.a(i18)) {
                    baseScanUI.f149826f.F(baseScanUI.C == 12 ? com.tencent.wechat.aff.iam_scan.h0.SWITCH_GOODS_TAB : com.tencent.wechat.aff.iam_scan.h0.SWITCH_TRANSLATE_TAB);
                }
                baseScanUI.f149826f.e();
                baseScanUI.o7(false);
                baseScanUI.q7();
                baseScanUI.V6();
                baseScanUI.f149826f.C();
                baseScanUI.f149828h = baseScanUI.f149826f.getScanProductMaskDecorView();
                baseScanUI.W6();
                baseScanUI.U6();
                baseScanUI.r7();
                if (!baseScanUI.isPaused()) {
                    baseScanUI.f149826f.f();
                }
                baseScanUI.f149826f.y(true);
                baseScanUI.R6();
            }
            if (go3.m3.a(i16)) {
                baseScanUI.T = true;
            }
            baseScanUI.j7();
        }

        @Override // fo3.d2
        public void b(int i16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "onTabUnSelected tabId: %d", Integer.valueOf(i16));
            boolean zA = go3.m3.a(i16);
            BaseScanUI baseScanUI = BaseScanUI.this;
            if (zA) {
                baseScanUI.T = false;
            }
            int i17 = BaseScanUI.R1;
            baseScanUI.getClass();
            com.tencent.mm.plugin.scanner.model.l2.F(i16);
            com.tencent.mm.plugin.scanner.model.l2.A(i16, baseScanUI.R);
            if (i16 == 12) {
                baseScanUI.b7(false);
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$29 */
    class AnonymousClass29 implements fo3.c2 {
        public AnonymousClass29() {
        }

        @Override // fo3.c2
        public void a(int i16) {
            BaseScanUI baseScanUI = BaseScanUI.this;
            if (i16 == 1) {
                baseScanUI.f149851x = false;
            } else if (i16 == 3 || i16 == 2) {
                baseScanUI.f149851x = true;
            }
            boolean z16 = baseScanUI.f149851x;
        }

        @Override // fo3.c2
        public void b(int i16, float f16, float f17) {
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$3 */
    public class AnonymousClass3 implements com.tencent.mm.plugin.scanner.model.y1 {

        /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$3$1 */
        class AnonymousClass1 implements DialogInterface.OnClickListener {
            public AnonymousClass1() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i162) {
                AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                BaseScanUI.this.g7();
                com.tencent.mm.plugin.scanner.model.l2.E(BaseScanUI.this.C);
            }
        }

        public AnonymousClass3() {
        }

        @Override // com.tencent.mm.plugin.scanner.model.y1
        public void a(xn3.a0 a0Var, int i16, long j16, int i17, String str) throws Resources.NotFoundException {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ScanUI", "onScanFailed session: %d, source: %d, errCode: %d, errMsg: %s", Long.valueOf(j16), Integer.valueOf(i16), Integer.valueOf(i17), str);
            boolean zK0 = x8.K0(str);
            BaseScanUI baseScanUI = BaseScanUI.this;
            if (zK0) {
                str = baseScanUI.getResources().getString(R.string.ib4);
            }
            tw4.e1.x(baseScanUI, str, "", baseScanUI.getResources().getString(R.string.x1), new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.3.1
                public AnonymousClass1() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i162) {
                    AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                    BaseScanUI.this.g7();
                    com.tencent.mm.plugin.scanner.model.l2.E(BaseScanUI.this.C);
                }
            });
            com.tencent.mm.plugin.scanner.model.l2.u(baseScanUI.C, baseScanUI.R, 14, baseScanUI.B, a0Var.f425489b);
            int i18 = a0Var.f425488a;
            if (i18 == 4) {
                com.tencent.mm.plugin.scanner.model.l2.w(false, i18);
            }
        }

        @Override // com.tencent.mm.plugin.scanner.model.y1
        public void b(xn3.a0 a0Var) {
            xn3.z zVar;
            if (a0Var.f425491d.isEmpty()) {
                zVar = null;
            } else {
                zVar = (xn3.z) a0Var.f425491d.get(0);
                xn3.c0 c0Var = zVar.f425602d;
                BaseScanUI.M6(BaseScanUI.this, zVar, true, -1, -1, 4, c0Var.f425513e, c0Var.f425515g, c0Var.f425517i, c0Var.f425516h);
            }
            BaseScanUI baseScanUI = BaseScanUI.this;
            com.tencent.mm.plugin.scanner.model.l2.u(baseScanUI.C, baseScanUI.R, 15, baseScanUI.B, a0Var.f425489b);
            com.tencent.mm.plugin.scanner.model.i.a(42, a0Var.f425492e);
            int i16 = a0Var.f425488a;
            if (i16 == 4) {
                com.tencent.mm.plugin.scanner.model.l2.w(true, i16);
            }
            int i17 = zVar.f425612n;
            String str = zVar.f425609k;
            if (str == null || str.isEmpty()) {
                i17 = i17 > 0 ? 99999 : 99998;
            } else if (i17 == 0) {
                i17 = 100000;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "onScanProductExpose:2 id:" + i17, null);
            com.tencent.mm.plugin.scanner.model.l2.y(2, baseScanUI.f149848v1, baseScanUI.R, i17);
            com.tencent.mm.plugin.scanner.model.l2.v(2, baseScanUI.f149848v1, baseScanUI.R, i17, zVar.f425611m - 1);
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$30 */
    class AnonymousClass30 implements View.OnClickListener {
        public AnonymousClass30() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/scanner/ui/BaseScanUI$30", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            BaseScanUI baseScanUI = BaseScanUI.this;
            baseScanUI.Y = 0;
            baseScanUI.o7(false);
            baseScanUI.g7();
            ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/BaseScanUI$30", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$31 */
    public class AnonymousClass31 extends com.tencent.mm.network.r0 {

        /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$31$1 */
        class AnonymousClass1 implements Runnable {

            /* renamed from: d */
            public final /* synthetic */ int f149894d;

            public AnonymousClass1(int i162) {
                i = i162;
            }

            @Override // java.lang.Runnable
            public void run() {
                /*
                    this = this;
                    com.tencent.mm.plugin.scanner.ui.BaseScanUI$31 r0 = com.tencent.mm.plugin.scanner.ui.BaseScanUI.AnonymousClass31.this
                    com.tencent.mm.plugin.scanner.ui.BaseScanUI r1 = com.tencent.mm.plugin.scanner.ui.BaseScanUI.this
                    int r2 = com.tencent.mm.plugin.scanner.ui.BaseScanUI.R1
                    boolean r2 = r1.X6()
                    r3 = 1
                    r4 = 0
                    if (r2 == 0) goto L13
                    boolean r2 = r1.f149836p1
                    if (r2 == 0) goto L13
                    goto L28
                L13:
                    int r2 = r1.C
                    r5 = 12
                    if (r2 != r5) goto L1b
                    r2 = r3
                    goto L1c
                L1b:
                    r2 = r4
                L1c:
                    if (r2 == 0) goto L2a
                    an3.j0 r1 = r1.f149841s
                    if (r1 == 0) goto L2a
                    boolean r1 = r1.isShowing()
                    if (r1 == 0) goto L2a
                L28:
                    r1 = r4
                    goto L2b
                L2a:
                    r1 = r3
                L2b:
                    com.tencent.mm.modelbase.s1 r2 = rg0.j1.d()
                    int r2 = r2.o()
                    java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                    java.lang.Boolean r5 = java.lang.Boolean.valueOf(r1)
                    java.lang.Object[] r2 = new java.lang.Object[]{r2, r5}
                    java.lang.String r5 = "MicroMsg.ScanUI"
                    java.lang.String r6 = "onNetWorkChange %d, canResume: %b"
                    com.tencent.mm.sdk.platformtools.m2.j(r5, r6, r2)
                    com.tencent.mm.plugin.scanner.ui.BaseScanUI r0 = com.tencent.mm.plugin.scanner.ui.BaseScanUI.this
                    com.tencent.mm.plugin.scanner.ui.ScanUIRectView r2 = r0.f149826f
                    r5 = 4
                    r6 = 6
                    if (r2 == 0) goto L91
                    com.tencent.mm.modelbase.s1 r7 = rg0.j1.d()
                    int r7 = r7.o()
                    if (r7 == r6) goto L6f
                    com.tencent.mm.modelbase.s1 r7 = rg0.j1.d()
                    int r7 = r7.o()
                    if (r7 != r5) goto L63
                    goto L6f
                L63:
                    r2.E = r4
                    boolean r1 = r2.p()
                    if (r1 != 0) goto L7c
                    r2.e()
                    goto L7c
                L6f:
                    r2.E = r3
                    boolean r7 = r2.p()
                    if (r7 != 0) goto L7c
                    if (r1 == 0) goto L7c
                    r2.f()
                L7c:
                    com.tencent.mm.plugin.scanner.view.BaseScanMaskView r1 = r2.f150055r
                    if (r1 == 0) goto L85
                    int r7 = r2
                    r1.k(r7)
                L85:
                    com.tencent.mm.plugin.scanner.ui.widget.ScanSharedMaskView r1 = r2.f150053q
                    if (r1 == 0) goto L91
                    r1.d()
                    int r2 = r1.f150423o
                    r1.i(r2)
                L91:
                    com.tencent.mm.modelbase.s1 r1 = rg0.j1.d()
                    int r1 = r1.o()
                    if (r1 == r6) goto Lb1
                    com.tencent.mm.modelbase.s1 r1 = rg0.j1.d()
                    int r1 = r1.o()
                    if (r1 != r5) goto La6
                    goto Lb1
                La6:
                    boolean r1 = r0.F
                    if (r1 != 0) goto Lab
                    return
                Lab:
                    r0.F = r4
                    r0.q7()
                    goto Lbb
                Lb1:
                    boolean r1 = r0.F
                    if (r1 == 0) goto Lb6
                    return
                Lb6:
                    r0.F = r3
                    r0.q7()
                Lbb:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.ui.BaseScanUI.AnonymousClass31.AnonymousClass1.run():void");
            }
        }

        public AnonymousClass31() {
        }

        @Override // com.tencent.mm.network.s0
        public void onNetworkChange(int i162) {
            com.tencent.mm.sdk.platformtools.x3.h(new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.31.1

                /* renamed from: d */
                public final /* synthetic */ int f149894d;

                public AnonymousClass1(int i1622) {
                    i = i1622;
                }

                @Override // java.lang.Runnable
                public void run() {
                    /*
                        this = this;
                        com.tencent.mm.plugin.scanner.ui.BaseScanUI$31 r0 = com.tencent.mm.plugin.scanner.ui.BaseScanUI.AnonymousClass31.this
                        com.tencent.mm.plugin.scanner.ui.BaseScanUI r1 = com.tencent.mm.plugin.scanner.ui.BaseScanUI.this
                        int r2 = com.tencent.mm.plugin.scanner.ui.BaseScanUI.R1
                        boolean r2 = r1.X6()
                        r3 = 1
                        r4 = 0
                        if (r2 == 0) goto L13
                        boolean r2 = r1.f149836p1
                        if (r2 == 0) goto L13
                        goto L28
                    L13:
                        int r2 = r1.C
                        r5 = 12
                        if (r2 != r5) goto L1b
                        r2 = r3
                        goto L1c
                    L1b:
                        r2 = r4
                    L1c:
                        if (r2 == 0) goto L2a
                        an3.j0 r1 = r1.f149841s
                        if (r1 == 0) goto L2a
                        boolean r1 = r1.isShowing()
                        if (r1 == 0) goto L2a
                    L28:
                        r1 = r4
                        goto L2b
                    L2a:
                        r1 = r3
                    L2b:
                        com.tencent.mm.modelbase.s1 r2 = rg0.j1.d()
                        int r2 = r2.o()
                        java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                        java.lang.Boolean r5 = java.lang.Boolean.valueOf(r1)
                        java.lang.Object[] r2 = new java.lang.Object[]{r2, r5}
                        java.lang.String r5 = "MicroMsg.ScanUI"
                        java.lang.String r6 = "onNetWorkChange %d, canResume: %b"
                        com.tencent.mm.sdk.platformtools.m2.j(r5, r6, r2)
                        com.tencent.mm.plugin.scanner.ui.BaseScanUI r0 = com.tencent.mm.plugin.scanner.ui.BaseScanUI.this
                        com.tencent.mm.plugin.scanner.ui.ScanUIRectView r2 = r0.f149826f
                        r5 = 4
                        r6 = 6
                        if (r2 == 0) goto L91
                        com.tencent.mm.modelbase.s1 r7 = rg0.j1.d()
                        int r7 = r7.o()
                        if (r7 == r6) goto L6f
                        com.tencent.mm.modelbase.s1 r7 = rg0.j1.d()
                        int r7 = r7.o()
                        if (r7 != r5) goto L63
                        goto L6f
                    L63:
                        r2.E = r4
                        boolean r1 = r2.p()
                        if (r1 != 0) goto L7c
                        r2.e()
                        goto L7c
                    L6f:
                        r2.E = r3
                        boolean r7 = r2.p()
                        if (r7 != 0) goto L7c
                        if (r1 == 0) goto L7c
                        r2.f()
                    L7c:
                        com.tencent.mm.plugin.scanner.view.BaseScanMaskView r1 = r2.f150055r
                        if (r1 == 0) goto L85
                        int r7 = r2
                        r1.k(r7)
                    L85:
                        com.tencent.mm.plugin.scanner.ui.widget.ScanSharedMaskView r1 = r2.f150053q
                        if (r1 == 0) goto L91
                        r1.d()
                        int r2 = r1.f150423o
                        r1.i(r2)
                    L91:
                        com.tencent.mm.modelbase.s1 r1 = rg0.j1.d()
                        int r1 = r1.o()
                        if (r1 == r6) goto Lb1
                        com.tencent.mm.modelbase.s1 r1 = rg0.j1.d()
                        int r1 = r1.o()
                        if (r1 != r5) goto La6
                        goto Lb1
                    La6:
                        boolean r1 = r0.F
                        if (r1 != 0) goto Lab
                        return
                    Lab:
                        r0.F = r4
                        r0.q7()
                        goto Lbb
                    Lb1:
                        boolean r1 = r0.F
                        if (r1 == 0) goto Lb6
                        return
                    Lb6:
                        r0.F = r3
                        r0.q7()
                    Lbb:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.ui.BaseScanUI.AnonymousClass31.AnonymousClass1.run():void");
                }
            });
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$32 */
    public class AnonymousClass32 extends IListener<ScanDarkDetectEvent> {
        public AnonymousClass32(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -890853388;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            ScanDarkDetectEvent scanDarkDetectEvent = (ScanDarkDetectEvent) iEvent;
            int i16 = BaseScanUI.R1;
            BaseScanUI baseScanUI = BaseScanUI.this;
            if ((!(baseScanUI.C == 3)) && baseScanUI.G) {
                if (scanDarkDetectEvent.f52075g.f214123a) {
                    baseScanUI.l7(true, true);
                } else {
                    baseScanUI.l7(false, true);
                }
            }
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$33 */
    public class AnonymousClass33 extends IListener<VoipEvent> {
        public AnonymousClass33(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -797557590;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            VoipEvent voipEvent = (VoipEvent) iEvent;
            if (voipEvent instanceof VoipEvent) {
                if (!rg0.j1.a()) {
                    return false;
                }
                if (voipEvent.f52286g.f214525b == 3) {
                    BaseScanUI baseScanUI = BaseScanUI.this;
                    ScanUIRectView scanUIRectView = baseScanUI.f149826f;
                    if (scanUIRectView != null) {
                        scanUIRectView.s();
                    }
                    baseScanUI.finish();
                }
            }
            return true;
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$34 */
    class AnonymousClass34 implements DialogInterface.OnClickListener {
        public AnonymousClass34() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
            h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
            BaseScanUI baseScanUI = BaseScanUI.this;
            AppCompatActivity context = baseScanUI.getContext();
            ((g70.f) jVar).getClass();
            pp4.u.g(context);
            baseScanUI.f149857z = true;
            baseScanUI.finish();
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$35 */
    class AnonymousClass35 implements DialogInterface.OnClickListener {
        public AnonymousClass35() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
            BaseScanUI baseScanUI = BaseScanUI.this;
            baseScanUI.f149857z = true;
            baseScanUI.finish();
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$36 */
    class AnonymousClass36 implements DialogInterface.OnClickListener {
        public AnonymousClass36() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
            h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
            BaseScanUI baseScanUI = BaseScanUI.this;
            AppCompatActivity context = baseScanUI.getContext();
            ((g70.f) jVar).getClass();
            pp4.u.g(context);
            baseScanUI.f149857z = true;
            baseScanUI.finish();
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$37 */
    class AnonymousClass37 implements DialogInterface.OnClickListener {
        public AnonymousClass37() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
            BaseScanUI baseScanUI = BaseScanUI.this;
            baseScanUI.f149857z = true;
            baseScanUI.finish();
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$38 */
    class AnonymousClass38 implements w80.q2 {

        /* renamed from: a */
        public final /* synthetic */ long f149902a;

        /* renamed from: b */
        public final /* synthetic */ String f149903b;

        /* renamed from: c */
        public final /* synthetic */ int f149904c;

        /* renamed from: d */
        public final /* synthetic */ Intent f149905d;

        /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$38$1 */
        class AnonymousClass1 implements Runnable {

            /* renamed from: d */
            public final /* synthetic */ List f149907d;

            /* renamed from: e */
            public final /* synthetic */ List f149908e;

            /* renamed from: f */
            public final /* synthetic */ w80.s2 f149909f;

            /* renamed from: g */
            public final /* synthetic */ int f149910g;

            /* renamed from: h */
            public final /* synthetic */ long f149911h;

            public AnonymousClass1(List list, List list2, w80.s2 s2Var, int i16, long j16) {
                list = list;
                list = list2;
                s2Var = s2Var;
                i = i16;
                j = j16;
            }

            /* JADX WARN: Removed duplicated region for block: B:184:0x007c  */
            /* JADX WARN: Removed duplicated region for block: B:188:0x009c  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void run() throws android.content.res.Resources.NotFoundException {
                /*
                    Method dump skipped, instructions count: 1210
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.ui.BaseScanUI.AnonymousClass38.AnonymousClass1.run():void");
            }
        }

        public AnonymousClass38(long j16, String str, int i16, Intent intent) {
            j = j16;
            str = str;
            i = i16;
            intent = intent;
        }

        @Override // w80.q2
        public void a(long j16, w80.s2 s2Var) {
            List list = s2Var != null ? s2Var.f389768a : null;
            ArrayList arrayList = s2Var != null ? s2Var.f389770c : null;
            BaseScanUI baseScanUI = BaseScanUI.this;
            int i16 = baseScanUI.f149852x0 ? 4 : 2;
            if (j16 == j && baseScanUI.X6()) {
                ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.38.1

                    /* renamed from: d */
                    public final /* synthetic */ List f149907d;

                    /* renamed from: e */
                    public final /* synthetic */ List f149908e;

                    /* renamed from: f */
                    public final /* synthetic */ w80.s2 f149909f;

                    /* renamed from: g */
                    public final /* synthetic */ int f149910g;

                    /* renamed from: h */
                    public final /* synthetic */ long f149911h;

                    public AnonymousClass1(List list2, List arrayList2, w80.s2 s2Var2, int i162, long j162) {
                        list = list2;
                        list = arrayList2;
                        s2Var = s2Var2;
                        i = i162;
                        j = j162;
                    }

                    @Override // java.lang.Runnable
                    public void run() throws Resources.NotFoundException {
                        /*
                            Method dump skipped, instructions count: 1210
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.ui.BaseScanUI.AnonymousClass38.AnonymousClass1.run():void");
                    }
                });
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$39 */
    class AnonymousClass39 implements DialogInterface.OnClickListener {
        public AnonymousClass39() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
            BaseScanUI baseScanUI = BaseScanUI.this;
            baseScanUI.g7();
            com.tencent.mm.plugin.scanner.model.l2.E(baseScanUI.C);
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$4 */
    class AnonymousClass4 implements tb0.q0 {
        public AnonymousClass4() {
        }

        @Override // tb0.q0
        public void onDismiss() {
            AnonymousClass6 anonymousClass6 = (AnonymousClass6) BaseScanUI.this.G1;
            anonymousClass6.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "ScanProductDistribute onDismiss", null);
            BaseScanUI baseScanUI = BaseScanUI.this;
            BaseScanMaskView baseScanMaskView = baseScanUI.f149826f.f150055r;
            if (baseScanMaskView != null) {
                baseScanMaskView.s(false, null);
            }
            baseScanUI.U = true;
            if (baseScanUI.I1 == 0) {
                ScanUITopOpButtonComponent scanUITopOpButtonComponent = baseScanUI.f149837q;
                scanUITopOpButtonComponent.getClass();
                go3.z2.b(scanUITopOpButtonComponent, true, null);
                baseScanUI.g7();
            }
            baseScanUI.G = true;
            baseScanUI.f149842s1 = true;
            baseScanUI.S6(true);
        }

        @Override // tb0.q0
        public void onEnter() {
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$40 */
    class AnonymousClass40 implements DialogInterface.OnCancelListener {

        /* renamed from: d */
        public final /* synthetic */ long f149915d;

        /* renamed from: e */
        public final /* synthetic */ int f149916e;

        public AnonymousClass40(long j16, int i16) {
            j = j16;
            i = i16;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "processGoodsImage onCancel and resumeScan", null);
            BaseScanUI baseScanUI = BaseScanUI.this;
            wn3.j jVar = baseScanUI.f149845u;
            if (jVar instanceof wn3.c) {
                wn3.c cVar = (wn3.c) jVar;
                com.tencent.mm.plugin.scanner.model.g gVar = cVar.f394007m;
                long j16 = j;
                if (gVar != null) {
                    gVar.a(j16);
                }
                com.tencent.mm.plugin.scanner.model.g gVar2 = cVar.f394006i;
                if (gVar2 != null) {
                    gVar2.a(j16);
                }
            }
            com.tencent.mm.plugin.scanner.model.l2.b(i, false, System.currentTimeMillis(), true);
            baseScanUI.g7();
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$41 */
    class AnonymousClass41 extends AnimatorListenerAdapter {

        /* renamed from: d */
        public final /* synthetic */ int f149918d;

        public AnonymousClass41(int i16) {
            i = i16;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            BaseScanUI.this.f149849w.d(i, 4);
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$42 */
    class AnonymousClass42 implements Runnable {

        /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$42$1 */
        class AnonymousClass1 extends AnimatorListenerAdapter {
            public AnonymousClass1() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                BaseScanUI baseScanUI = BaseScanUI.this;
                int i16 = BaseScanUI.R1;
                baseScanUI.i7(true);
                ScanUIRectView scanUIRectView = baseScanUI.f149826f;
                if (scanUIRectView != null) {
                    scanUIRectView.setIgnorePreviewFrame(false);
                    baseScanUI.f149826f.k(0L);
                }
            }
        }

        public AnonymousClass42() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ScanSharedMaskView scanSharedMaskView;
            BaseScanUI baseScanUI = BaseScanUI.this;
            if (baseScanUI.W && (scanSharedMaskView = baseScanUI.f149831m) != null) {
                baseScanUI.W = false;
                scanSharedMaskView.a(false, new AnimatorListenerAdapter() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.42.1
                    public AnonymousClass1() {
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        BaseScanUI baseScanUI2 = BaseScanUI.this;
                        int i16 = BaseScanUI.R1;
                        baseScanUI2.i7(true);
                        ScanUIRectView scanUIRectView = baseScanUI2.f149826f;
                        if (scanUIRectView != null) {
                            scanUIRectView.setIgnorePreviewFrame(false);
                            baseScanUI2.f149826f.k(0L);
                        }
                    }
                });
                return;
            }
            baseScanUI.i7(true);
            ScanUIRectView scanUIRectView = baseScanUI.f149826f;
            if (scanUIRectView != null) {
                scanUIRectView.setIgnorePreviewFrame(false);
                baseScanUI.f149826f.k(0L);
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$5 */
    class AnonymousClass5 implements com.tencent.mm.plugin.scanner.model.c2 {

        /* renamed from: a */
        public final /* synthetic */ boolean f149922a;

        public AnonymousClass5(boolean z16) {
            z = z16;
        }

        @Override // com.tencent.mm.plugin.scanner.model.c2
        public void a(an3.j0 j0Var) {
            BaseScanUI baseScanUI = BaseScanUI.this;
            if (baseScanUI.isFinishing()) {
                return;
            }
            an3.j0 j0Var2 = baseScanUI.f149841s;
            if (j0Var2 != null) {
                j0Var2.dismissDialog(0);
            }
            com.tencent.mm.ui.widget.dialog.i1 i1Var = baseScanUI.f149839r;
            if (i1Var != null && i1Var.i()) {
                baseScanUI.f149839r.t();
            }
            baseScanUI.f149841s = j0Var;
            ViewParent scanMaskView = baseScanUI.f149826f.getScanMaskView();
            if (scanMaskView instanceof ScanCodeProductMergeMaskView) {
                an3.j0 j0Var3 = baseScanUI.f149841s;
                ScanCodeProductMergeMaskView listener = (ScanCodeProductMergeMaskView) scanMaskView;
                j0Var3.getClass();
                kotlin.jvm.internal.o.g(listener, "listener");
                BaseBoxDialogView baseBoxDialogView = j0Var3.f4676q;
                if (baseBoxDialogView != null) {
                    baseBoxDialogView.setBackgroundListener(listener);
                }
            }
            if ((scanMaskView instanceof an3.s) && z) {
                an3.j0 j0Var4 = baseScanUI.f149841s;
                an3.s viewModel = (an3.s) scanMaskView;
                j0Var4.getClass();
                kotlin.jvm.internal.o.g(viewModel, "viewModel");
                BaseBoxDialogView baseBoxDialogView2 = j0Var4.f4676q;
                if (baseBoxDialogView2 != null) {
                    baseBoxDialogView2.setBackgroundViewModel(viewModel);
                }
            }
        }

        public void b(xn3.z zVar) {
            long j16 = zVar.f425600b;
            int i16 = zVar.f425599a;
            int i17 = BaseScanUI.R1;
            BaseScanUI.this.Y6(j16, i16);
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$6 */
    public class AnonymousClass6 implements xn3.y {
        public AnonymousClass6() {
        }

        @Override // xn3.y
        public void a(String str, String str2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "ScanProductDistribute onPop", null);
            BaseScanUI.this.x();
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$7 */
    public class AnonymousClass7 implements fo3.l1 {
        public AnonymousClass7() {
        }

        @Override // fo3.l1
        public void a(View view, xn3.z zVar, int i16, int i17) {
            xn3.c0 c0Var = zVar.f425602d;
            if (c0Var != null) {
                com.tencent.mm.plugin.scanner.model.h hVar = c0Var.f425519k;
                if (hVar != null) {
                    hVar.f149551c = zVar.f425611m;
                    hVar.f149552d = zVar.f425612n;
                }
                com.tencent.mm.plugin.scanner.model.i.a(3, hVar);
                com.tencent.mm.plugin.scanner.model.i.a(38, hVar);
                BaseScanUI baseScanUI = BaseScanUI.this;
                com.tencent.mm.plugin.scanner.model.l2.v(1, baseScanUI.f149848v1, baseScanUI.R, zVar.f425612n, zVar.f425611m - 1);
            }
            BaseScanUI.M6(BaseScanUI.this, zVar, false, i16, i17, 1, c0Var.f425514f, c0Var.f425515g, c0Var.f425517i, c0Var.f425516h);
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$8 */
    public class AnonymousClass8 implements fo3.k1 {

        /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$8$1 */
        class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                AnonymousClass8 anonymousClass8 = AnonymousClass8.this;
                BaseScanUI baseScanUI2 = BaseScanUI.this;
                if (baseScanUI2.isFinishing() || baseScanUI2.isDestroyed()) {
                    return;
                }
                BaseScanUI baseScanUI22 = BaseScanUI.this;
                if (baseScanUI22.isDestroyed()) {
                    return;
                }
                baseScanUI22.g7();
                baseScanUI22.k7(true);
                ScanUITopOpButtonComponent scanUITopOpButtonComponent = baseScanUI22.f149837q;
                scanUITopOpButtonComponent.getClass();
                go3.z2.b(scanUITopOpButtonComponent, true, null);
            }
        }

        public AnonymousClass8() {
        }

        @Override // fo3.k1
        public void a(int i16, long j16, int i17) {
            BaseScanUI baseScanUI = BaseScanUI.this;
            BaseScanUI.N6(baseScanUI);
            com.tencent.mm.plugin.scanner.model.l2.r(baseScanUI.C, baseScanUI.R, 1, 1, i17, baseScanUI.B, j16, i16);
            com.tencent.mm.plugin.scanner.model.i.a(35, null);
            if (i17 == 1) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1259, 84);
                com.tencent.mm.plugin.scanner.model.l2.r(baseScanUI.C, baseScanUI.R, 2, 1, i17, baseScanUI.B, j16, i16);
            }
        }

        @Override // fo3.k1
        public void b(int i16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "onProductListStateChange:" + i16, null);
            BaseScanUI baseScanUI = BaseScanUI.this;
            baseScanUI.I1 = i16;
            if (i16 == 0) {
                baseScanUI.f149826f.E();
                return;
            }
            if (i16 == 6) {
                rd5.u0 u0Var = rd5.t0.f344539d;
                AnonymousClass1 anonymousClass1 = new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.8.1
                    public AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass8 anonymousClass8 = AnonymousClass8.this;
                        BaseScanUI baseScanUI2 = BaseScanUI.this;
                        if (baseScanUI2.isFinishing() || baseScanUI2.isDestroyed()) {
                            return;
                        }
                        BaseScanUI baseScanUI22 = BaseScanUI.this;
                        if (baseScanUI22.isDestroyed()) {
                            return;
                        }
                        baseScanUI22.g7();
                        baseScanUI22.k7(true);
                        ScanUITopOpButtonComponent scanUITopOpButtonComponent = baseScanUI22.f149837q;
                        scanUITopOpButtonComponent.getClass();
                        go3.z2.b(scanUITopOpButtonComponent, true, null);
                    }
                };
                rd5.t0 t0Var = (rd5.t0) u0Var;
                t0Var.getClass();
                t0Var.z(anonymousClass1, 250L, false);
                return;
            }
            if (i16 == 2) {
                baseScanUI.f149826f.F(com.tencent.wechat.aff.iam_scan.h0.DEFAULT);
                return;
            }
            if (i16 != 3) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "pauseScan", null);
            ScanUIRectView scanUIRectView = baseScanUI.f149826f;
            if (scanUIRectView != null) {
                scanUIRectView.e();
                scanUIRectView.j();
            }
            BaseScanUI.this.f149826f.getScanMaskView().setScanSource(3);
            BaseScanUI.this.f149826f.getScanMaskView().i(BaseScanUI.this.f149826f.getTextrueView());
            BaseScanUI.this.k7(false);
            ScanUITopOpButtonComponent scanUITopOpButtonComponent = BaseScanUI.this.f149837q;
            scanUITopOpButtonComponent.getClass();
            go3.z2.b(scanUITopOpButtonComponent, false, null);
        }

        @Override // fo3.k1
        public void c(int i16, int i17) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "onScanProductExpose:" + i16 + " id:" + i17, null);
            BaseScanUI baseScanUI = BaseScanUI.this;
            if (i16 != 1) {
                com.tencent.mm.plugin.scanner.model.l2.y(1, baseScanUI.f149848v1, baseScanUI.R, i17);
                return;
            }
            int i18 = baseScanUI.f149848v1;
            int i19 = baseScanUI.R;
            com.tencent.mm.plugin.scanner.model.l2 l2Var = com.tencent.mm.plugin.scanner.model.l2.f149650a;
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_scan_service_new_report_close_android, false)) {
                return;
            }
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("scan_goods_kv_identify", ph5.c1.j(new oh5.l("pic_from", Integer.valueOf(com.tencent.mm.plugin.scanner.model.l2.f149650a.f(1))), new oh5.l("result_id", com.tencent.mm.plugin.scanner.model.l2.d(i18)), new oh5.l("entrance_start_ms", com.tencent.mm.plugin.scanner.model.l2.f149652c), new oh5.l("tab_session_id", com.tencent.mm.plugin.scanner.model.l2.e(i18)), new oh5.l("entrance_id", com.tencent.mm.plugin.scanner.model.l2.f149651b), new oh5.l("scan_entrance", Integer.valueOf(i19)), new oh5.l("goods_type", Integer.valueOf(i17))), 33924);
        }
    }

    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$9 */
    public class AnonymousClass9 implements ScanUIRectView.ScanCallBack {

        /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$9$1 */
        class AnonymousClass1 implements com.tencent.mm.plugin.scanner.model.m2 {

            /* renamed from: a */
            public final /* synthetic */ ArrayList f149929a;

            /* renamed from: b */
            public final /* synthetic */ int f149930b;

            /* renamed from: c */
            public final /* synthetic */ long f149931c;

            /* renamed from: d */
            public final /* synthetic */ Bundle f149932d;

            public AnonymousClass1(ArrayList parcelableArrayList2, int i162, long j162, Bundle bundle2) {
                arrayList = parcelableArrayList2;
                i = i162;
                j = j162;
                bundle = bundle2;
            }

            @Override // com.tencent.mm.plugin.scanner.model.m2
            public void a(int i162, View view) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "onScanSuccess onClick mark index: %d", Integer.valueOf(i162));
                ArrayList arrayList = arrayList;
                if (i162 >= arrayList.size() || i <= 1) {
                    return;
                }
                AnonymousClass9 anonymousClass9 = AnonymousClass9.this;
                BaseScanUI.this.S = false;
                WxQBarResult wxQBarResult2 = (WxQBarResult) arrayList.get(i162);
                if (!BaseScanUI.O6(BaseScanUI.this, wxQBarResult2, true)) {
                    BaseScanUI.P6(BaseScanUI.this, j, bundle, wxQBarResult2);
                }
                com.tencent.mm.plugin.scanner.model.l2.l(2, i162, BaseScanUI.this.f149852x0);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1259, !com.tencent.mm.plugin.scanner.model.l2.f149658i ? 63 : 83);
            }
        }

        /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$9$2 */
        class AnonymousClass2 implements com.tencent.mm.plugin.scanner.view.w0 {

            /* renamed from: a */
            public final /* synthetic */ int f149934a;

            /* renamed from: b */
            public final /* synthetic */ ArrayList f149935b;

            /* renamed from: c */
            public final /* synthetic */ WxQBarResult f149936c;

            /* renamed from: d */
            public final /* synthetic */ long f149937d;

            /* renamed from: e */
            public final /* synthetic */ Bundle f149938e;

            public AnonymousClass2(int i162, ArrayList parcelableArrayList2, WxQBarResult wxQBarResult2, long j162, Bundle bundle2) {
                i = i162;
                arrayList = parcelableArrayList2;
                wxQBarResult = wxQBarResult2;
                j = j162;
                bundle = bundle2;
            }

            @Override // com.tencent.mm.plugin.scanner.view.w0
            public void b(boolean z162) {
                AnonymousClass9 anonymousClass9 = AnonymousClass9.this;
                if (!z162 && i != 1 && arrayList.size() != 1) {
                    BaseScanUI.this.f149849w.b(false);
                    return;
                }
                BaseScanUI baseScanUI2 = BaseScanUI.this;
                baseScanUI2.S = false;
                WxQBarResult wxQBarResult2 = wxQBarResult;
                if (!BaseScanUI.O6(baseScanUI2, wxQBarResult2, true)) {
                    BaseScanUI.P6(BaseScanUI.this, j, bundle, wxQBarResult2);
                }
                com.tencent.mm.plugin.scanner.model.l2.l(1, 0, BaseScanUI.this.f149852x0);
            }

            @Override // com.tencent.mm.plugin.scanner.view.w0
            public void c() {
            }
        }

        public AnonymousClass9() {
        }

        @Override // com.tencent.mm.plugin.scanner.ui.ScanUIRectView.ScanCallBack
        public void a(long j162, Bundle bundle2) {
            BaseScanUI baseScanUI = BaseScanUI.this;
            if (!baseScanUI.T) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ScanUI", "onScanSuccess can not process code result currentMode: %d", Integer.valueOf(baseScanUI.C));
                return;
            }
            if (baseScanUI.f149845u == null || bundle2 == null) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "scan code cost time: %d", Long.valueOf(System.currentTimeMillis() - baseScanUI.B));
            ArrayList parcelableArrayList2 = bundle2.getParcelableArrayList("result_qbar_result_list");
            if (parcelableArrayList2 == null || parcelableArrayList2.size() <= 0) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ScanUI", "onScanSuccess qbarResult invalid", null);
                return;
            }
            int i162 = bundle2.getInt("result_code_point_count", 0);
            long j17 = bundle2.getLong("decode_success_cost_time", 0L);
            com.tencent.mm.plugin.scanner.model.l2.q(baseScanUI.C, true, baseScanUI.f149852x0 ? 3 : 1, i162);
            com.tencent.mm.plugin.scanner.model.i.a(1, null);
            baseScanUI.e7();
            baseScanUI.c7(true, i162 > 1);
            baseScanUI.i7(false);
            int i17 = baseScanUI.C;
            com.tencent.mm.plugin.scanner.model.h2 h2Var = new com.tencent.mm.plugin.scanner.model.h2(parcelableArrayList2, j17);
            com.tencent.mm.plugin.scanner.model.l2.f149659j = h2Var;
            try {
                String strE = com.tencent.mm.plugin.scanner.model.l2.e(i17);
                h2Var.f149587c = strE != null ? Long.parseLong(strE) : System.currentTimeMillis();
                com.tencent.mm.plugin.scanner.model.h2 h2Var2 = com.tencent.mm.plugin.scanner.model.l2.f149659j;
                if (h2Var2 != null) {
                    String strD = com.tencent.mm.plugin.scanner.model.l2.d(i17);
                    h2Var2.f149588d = strD != null ? Long.parseLong(strD) : System.currentTimeMillis();
                }
                com.tencent.mm.plugin.scanner.model.h2 h2Var3 = com.tencent.mm.plugin.scanner.model.l2.f149659j;
                if (h2Var3 != null) {
                    h2Var3.f149589e = Long.parseLong(com.tencent.mm.plugin.scanner.model.l2.f149651b);
                }
                com.tencent.mm.plugin.scanner.model.h2 h2Var4 = com.tencent.mm.plugin.scanner.model.l2.f149659j;
                if (h2Var4 != null) {
                    h2Var4.f149590f = System.currentTimeMillis();
                }
            } catch (Exception unused) {
            }
            boolean z16 = baseScanUI.f149827g.f150135g;
            WxQBarResult wxQBarResult2 = (WxQBarResult) parcelableArrayList2.get(0);
            if (wxQBarResult2 == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "firstQBarResult is null", null);
                return;
            }
            if (BaseScanUI.O6(baseScanUI, wxQBarResult2, parcelableArrayList2.size() <= 1)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ScanUI", "scan code has deal with", null);
                return;
            }
            com.tencent.mm.plugin.scanner.model.l2.p(com.tencent.mm.plugin.scanner.i1.b(com.tencent.mm.plugin.scanner.i1.a(wxQBarResult2.f237464e)) ? 1 : 2, 1, baseScanUI.f149848v1, baseScanUI.R);
            bundle2.putInt("qbar_string_scan_source", 0);
            if (i162 <= 0 || baseScanUI.f149826f == null) {
                baseScanUI.i7(true);
                if (BaseScanUI.O6(baseScanUI, wxQBarResult2, true)) {
                    return;
                }
                BaseScanUI.P6(baseScanUI, j162, bundle2, wxQBarResult2);
                return;
            }
            ScanDecodeFrameData scanDecodeFrameData = (ScanDecodeFrameData) bundle2.getParcelable("decode_success_frame_data");
            if (scanDecodeFrameData != null) {
                baseScanUI.f149826f.setDecodeSuccessFrameData(scanDecodeFrameData);
            }
            baseScanUI.f149836p1 = i162 > 1;
            if (i162 > 1) {
                baseScanUI.f149837q.a(false);
                baseScanUI.f149837q.b(true, null);
                baseScanUI.k7(false);
            }
            baseScanUI.S = true;
            baseScanUI.f149826f.setSuccessMarkClickListener(new com.tencent.mm.plugin.scanner.model.m2() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.9.1

                /* renamed from: a */
                public final /* synthetic */ ArrayList f149929a;

                /* renamed from: b */
                public final /* synthetic */ int f149930b;

                /* renamed from: c */
                public final /* synthetic */ long f149931c;

                /* renamed from: d */
                public final /* synthetic */ Bundle f149932d;

                public AnonymousClass1(ArrayList parcelableArrayList22, int i1622, long j1622, Bundle bundle22) {
                    arrayList = parcelableArrayList22;
                    i = i1622;
                    j = j1622;
                    bundle = bundle22;
                }

                @Override // com.tencent.mm.plugin.scanner.model.m2
                public void a(int i1622, View view) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "onScanSuccess onClick mark index: %d", Integer.valueOf(i1622));
                    ArrayList arrayList = arrayList;
                    if (i1622 >= arrayList.size() || i <= 1) {
                        return;
                    }
                    AnonymousClass9 anonymousClass9 = AnonymousClass9.this;
                    BaseScanUI.this.S = false;
                    WxQBarResult wxQBarResult22 = (WxQBarResult) arrayList.get(i1622);
                    if (!BaseScanUI.O6(BaseScanUI.this, wxQBarResult22, true)) {
                        BaseScanUI.P6(BaseScanUI.this, j, bundle, wxQBarResult22);
                    }
                    com.tencent.mm.plugin.scanner.model.l2.l(2, i1622, BaseScanUI.this.f149852x0);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1259, !com.tencent.mm.plugin.scanner.model.l2.f149658i ? 63 : 83);
                }
            });
            baseScanUI.Q6(2);
            baseScanUI.l7(false, false);
            BaseScanUI.N6(baseScanUI);
            baseScanUI.f149826f.getClass();
            go3.a2 a2Var = go3.a2.f254818a;
            baseScanUI.f149826f.u(parcelableArrayList22, new com.tencent.mm.plugin.scanner.view.w0() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.9.2

                /* renamed from: a */
                public final /* synthetic */ int f149934a;

                /* renamed from: b */
                public final /* synthetic */ ArrayList f149935b;

                /* renamed from: c */
                public final /* synthetic */ WxQBarResult f149936c;

                /* renamed from: d */
                public final /* synthetic */ long f149937d;

                /* renamed from: e */
                public final /* synthetic */ Bundle f149938e;

                public AnonymousClass2(int i1622, ArrayList parcelableArrayList22, WxQBarResult wxQBarResult22, long j1622, Bundle bundle22) {
                    i = i1622;
                    arrayList = parcelableArrayList22;
                    wxQBarResult = wxQBarResult22;
                    j = j1622;
                    bundle = bundle22;
                }

                @Override // com.tencent.mm.plugin.scanner.view.w0
                public void b(boolean z162) {
                    AnonymousClass9 anonymousClass9 = AnonymousClass9.this;
                    if (!z162 && i != 1 && arrayList.size() != 1) {
                        BaseScanUI.this.f149849w.b(false);
                        return;
                    }
                    BaseScanUI baseScanUI2 = BaseScanUI.this;
                    baseScanUI2.S = false;
                    WxQBarResult wxQBarResult22 = wxQBarResult;
                    if (!BaseScanUI.O6(baseScanUI2, wxQBarResult22, true)) {
                        BaseScanUI.P6(BaseScanUI.this, j, bundle, wxQBarResult22);
                    }
                    com.tencent.mm.plugin.scanner.model.l2.l(1, 0, BaseScanUI.this.f149852x0);
                }

                @Override // com.tencent.mm.plugin.scanner.view.w0
                public void c() {
                }
            }, z16, true);
        }
    }

    public BaseScanUI() {
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.P1 = new IListener<ScanDarkDetectEvent>(b0Var) { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.32
            public AnonymousClass32(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -890853388;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ScanDarkDetectEvent scanDarkDetectEvent = (ScanDarkDetectEvent) iEvent;
                int i16 = BaseScanUI.R1;
                BaseScanUI baseScanUI = BaseScanUI.this;
                if ((!(baseScanUI.C == 3)) && baseScanUI.G) {
                    if (scanDarkDetectEvent.f52075g.f214123a) {
                        baseScanUI.l7(true, true);
                    } else {
                        baseScanUI.l7(false, true);
                    }
                }
                return false;
            }
        };
        this.Q1 = new IListener<VoipEvent>(b0Var2) { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.33
            public AnonymousClass33(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -797557590;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                VoipEvent voipEvent = (VoipEvent) iEvent;
                if (voipEvent instanceof VoipEvent) {
                    if (!rg0.j1.a()) {
                        return false;
                    }
                    if (voipEvent.f52286g.f214525b == 3) {
                        BaseScanUI baseScanUI = BaseScanUI.this;
                        ScanUIRectView scanUIRectView = baseScanUI.f149826f;
                        if (scanUIRectView != null) {
                            scanUIRectView.s();
                        }
                        baseScanUI.finish();
                    }
                }
                return true;
            }
        };
    }

    public static boolean L6(BaseScanUI baseScanUI, xn3.d0 d0Var) {
        if (!baseScanUI.f149842s1 || baseScanUI.f149851x || (d0Var != null && d0Var.f425522a == 3 && baseScanUI.S)) {
            Object[] objArr = new Object[4];
            objArr[0] = Integer.valueOf(d0Var != null ? d0Var.f425522a : -1);
            objArr[1] = Boolean.valueOf(baseScanUI.f149851x);
            objArr[2] = Boolean.valueOf(baseScanUI.S);
            objArr[3] = Boolean.valueOf(baseScanUI.f149842s1);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ScanUI", "checkCanAddScanNewProduct source:%d, isScrolling: %b or needPauseScan: %b or canAddScanProduct: %s, and ignore", objArr);
        } else {
            if (baseScanUI.X6()) {
                return true;
            }
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ScanUI", "onScanResult not scan code mode and ignore", null);
        }
        return false;
    }

    public static void M6(BaseScanUI baseScanUI, xn3.z zVar, boolean z16, int i16, int i17, int i18, byte[] oriImage, int i19, int i26, int i27) {
        if (zVar == null) {
            baseScanUI.getClass();
            return;
        }
        if (i16 > 0) {
            com.tencent.mm.plugin.scanner.model.l2.t(baseScanUI.C, baseScanUI.R, 5, i17, i16, baseScanUI.B, zVar.f425600b, zVar.f425601c, zVar.f425612n, zVar.f425611m, zVar.f425609k, 0);
        }
        baseScanUI.f149842s1 = false;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "ScanProductDistributeResult, action: " + zVar.f425613o, null);
        String str = zVar.f425613o;
        com.tencent.mm.plugin.scanner.model.g2 g2Var = baseScanUI.D1;
        if (str == null || !str.equals("retrieval_by_req_key_circle_search")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "ScanProductDistributeResult, " + zVar.f425607i + " to default ", null);
            AnonymousClass5 anonymousClass5 = new com.tencent.mm.plugin.scanner.model.c2() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.5

                /* renamed from: a */
                public final /* synthetic */ boolean f149922a;

                public AnonymousClass5(boolean z162) {
                    z = z162;
                }

                @Override // com.tencent.mm.plugin.scanner.model.c2
                public void a(an3.j0 j0Var) {
                    BaseScanUI baseScanUI2 = BaseScanUI.this;
                    if (baseScanUI2.isFinishing()) {
                        return;
                    }
                    an3.j0 j0Var2 = baseScanUI2.f149841s;
                    if (j0Var2 != null) {
                        j0Var2.dismissDialog(0);
                    }
                    com.tencent.mm.ui.widget.dialog.i1 i1Var = baseScanUI2.f149839r;
                    if (i1Var != null && i1Var.i()) {
                        baseScanUI2.f149839r.t();
                    }
                    baseScanUI2.f149841s = j0Var;
                    ViewParent scanMaskView = baseScanUI2.f149826f.getScanMaskView();
                    if (scanMaskView instanceof ScanCodeProductMergeMaskView) {
                        an3.j0 j0Var3 = baseScanUI2.f149841s;
                        ScanCodeProductMergeMaskView listener = (ScanCodeProductMergeMaskView) scanMaskView;
                        j0Var3.getClass();
                        kotlin.jvm.internal.o.g(listener, "listener");
                        BaseBoxDialogView baseBoxDialogView = j0Var3.f4676q;
                        if (baseBoxDialogView != null) {
                            baseBoxDialogView.setBackgroundListener(listener);
                        }
                    }
                    if ((scanMaskView instanceof an3.s) && z) {
                        an3.j0 j0Var4 = baseScanUI2.f149841s;
                        an3.s viewModel = (an3.s) scanMaskView;
                        j0Var4.getClass();
                        kotlin.jvm.internal.o.g(viewModel, "viewModel");
                        BaseBoxDialogView baseBoxDialogView2 = j0Var4.f4676q;
                        if (baseBoxDialogView2 != null) {
                            baseBoxDialogView2.setBackgroundViewModel(viewModel);
                        }
                    }
                }

                public void b(xn3.z zVar2) {
                    long j16 = zVar2.f425600b;
                    int i162 = zVar2.f425599a;
                    int i172 = BaseScanUI.R1;
                    BaseScanUI.this.Y6(j16, i162);
                }
            };
            g2Var.getClass();
            anonymousClass5.b(zVar);
            ScanUIRectView scanUIRectView = baseScanUI.f149826f;
            ScannerFlashSwitcher scannerFlashSwitcher = baseScanUI.f149827g;
            boolean z17 = scannerFlashSwitcher != null && scannerFlashSwitcher.f150135g;
            fo3.y yVar = new fo3.y(zVar, z162);
            ScanUIRectView scanUIRectView2 = scanUIRectView instanceof ScanUIRectView ? scanUIRectView : null;
            if (scanUIRectView2 != null) {
                scanUIRectView2.u(yVar, new com.tencent.mm.plugin.scanner.model.f2(baseScanUI, zVar, g2Var, anonymousClass5), z17, baseScanUI.I1 != 1);
                return;
            }
            return;
        }
        kotlin.jvm.internal.o.g(oriImage, "oriImage");
        com.tencent.mm.protobuf.g gVar = zVar.f425614p;
        String str2 = zVar.f425607i;
        boolean z18 = i18 == 4 ? 2 : true;
        RectF rectF = zVar.f425608j;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "ScanProductDistributeResult, " + str2 + " to action " + zVar.f425613o, null);
        g2Var.getClass();
        if (zVar.f425599a == 3) {
            rg0.j1.d().g(new com.tencent.mm.plugin.scanner.model.e0(ph5.c0.d(zVar.f425607i), true, null, 4, null));
        }
        tb0.p0 p0Var = (tb0.p0) bv4.n0.c(tb0.p0.class);
        int i28 = z18 ? 6 : 7;
        Point point = new Point(i26, i27);
        AnonymousClass4 anonymousClass4 = new tb0.q0() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.4
            public AnonymousClass4() {
            }

            @Override // tb0.q0
            public void onDismiss() {
                AnonymousClass6 anonymousClass6 = (AnonymousClass6) BaseScanUI.this.G1;
                anonymousClass6.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "ScanProductDistribute onDismiss", null);
                BaseScanUI baseScanUI2 = BaseScanUI.this;
                BaseScanMaskView baseScanMaskView = baseScanUI2.f149826f.f150055r;
                if (baseScanMaskView != null) {
                    baseScanMaskView.s(false, null);
                }
                baseScanUI2.U = true;
                if (baseScanUI2.I1 == 0) {
                    ScanUITopOpButtonComponent scanUITopOpButtonComponent = baseScanUI2.f149837q;
                    scanUITopOpButtonComponent.getClass();
                    go3.z2.b(scanUITopOpButtonComponent, true, null);
                    baseScanUI2.g7();
                }
                baseScanUI2.G = true;
                baseScanUI2.f149842s1 = true;
                baseScanUI2.S6(true);
            }

            @Override // tb0.q0
            public void onEnter() {
            }
        };
        sb0.e eVar = (sb0.e) p0Var;
        eVar.getClass();
        eVar.sa(12, i28, tb0.o0.f362982e);
        Intent intent = new Intent(baseScanUI, (Class<?>) MMFTSImageRecognitionUI.class);
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 12);
        intent.putExtra("entrance", i28);
        String strG = i19 != 0 ? i19 != 1 ? i19 != 2 ? "" : si4.b.f356657a.g(oriImage, point, true) : si4.b.f356657a.h(oriImage, point, true) : si4.b.f356657a.f(oriImage, true);
        if (qy1.d.g().c(new RepairerConfigCircleSearchEmptyImageMock()) == 1) {
            intent.putExtra("image_url", "");
        } else {
            intent.putExtra("image_url", strG != null ? strG : "");
        }
        intent.putExtra("image_rect", rectF);
        intent.putExtra("pre_request_key", str2);
        m45.d.b(intent, "ui_status", new sb0.b(anonymousClass4), new m45.h());
        if (gVar != null) {
            intent.putExtra("ext_info", gVar.i());
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(baseScanUI, arrayList.toArray(), "com/tencent/mm/feature/websearch/CircleToSearchFeatureService", "enterCircleToSearchUIFromScanGoods", "(Landroid/content/Context;I[BLandroid/graphics/Point;ILandroid/graphics/RectF;Ljava/lang/String;Lcom/tencent/mm/protobuf/ByteString;Lcom/tencent/mm/feature/websearch/api/ICircleToSearchUIStatusListener;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        baseScanUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(baseScanUI, "com/tencent/mm/feature/websearch/CircleToSearchFeatureService", "enterCircleToSearchUIFromScanGoods", "(Landroid/content/Context;I[BLandroid/graphics/Point;ILandroid/graphics/RectF;Ljava/lang/String;Lcom/tencent/mm/protobuf/ByteString;Lcom/tencent/mm/feature/websearch/api/ICircleToSearchUIStatusListener;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        BaseScanMaskView baseScanMaskView = baseScanUI.f149826f.f150055r;
        if (baseScanMaskView != null) {
            baseScanMaskView.s(false, null);
        }
    }

    public static void N6(BaseScanUI baseScanUI) {
        baseScanUI.getClass();
        ((rd5.t0) rd5.t0.f344539d).g(new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.10
            public AnonymousClass10() {
            }

            @Override // java.lang.Runnable
            public void run() {
                z5.e(BaseScanUI.this, R.string.hpq);
            }
        });
        baseScanUI.f149847v.vibrate(10L);
    }

    public static boolean O6(BaseScanUI baseScanUI, WxQBarResult wxQBarResult, boolean z16) {
        if (!baseScanUI.K) {
            return false;
        }
        if (wxQBarResult == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ScanUI", "dealWithReturnCode qBarResult is null", null);
        } else {
            if (baseScanUI.f149830l1 && !z16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ScanUI", "dealWithReturnCode do not direct deal with multicode", null);
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "dealWithReturnCode deal with qBarResult", null);
            String str = wxQBarResult.f237464e;
            PublishScanCodeResultEvent publishScanCodeResultEvent = new PublishScanCodeResultEvent();
            String str2 = wxQBarResult.f237465f;
            zo zoVar = publishScanCodeResultEvent.f51978g;
            zoVar.f214774c = str2;
            zoVar.f214773b = str;
            zoVar.f214772a = 0;
            publishScanCodeResultEvent.e();
            Intent intent = new Intent();
            intent.putExtra("key_scan_result", str2);
            intent.putExtra("key_scan_result_raw", wxQBarResult.f237466g);
            intent.putExtra("key_scan_result_code_name", str);
            intent.putExtra("key_scan_result_code_version", wxQBarResult.f201866m);
            baseScanUI.setResult(-1, intent);
            baseScanUI.x();
        }
        return true;
    }

    public static void P6(BaseScanUI baseScanUI, long j16, Bundle bundle, WxQBarResult wxQBarResult) {
        if (baseScanUI.f149845u == null || wxQBarResult == null || bundle == null) {
            return;
        }
        bundle.putInt("result_code_format", wxQBarResult.f237463d);
        bundle.putString("result_content", wxQBarResult.f237465f);
        bundle.putString("result_code_name", wxQBarResult.f237464e);
        bundle.putByteArray("result_raw_data", wxQBarResult.f237466g);
        ScanIdentifyReportInfo scanIdentifyReportInfo = (ScanIdentifyReportInfo) bundle.getParcelable("ScanIdentifyReportInfo.DecodeKey");
        WxQBarPoint wxQBarPoint = wxQBarResult.f201868o;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScannerUtil", "rotateImage", null);
        if (scanIdentifyReportInfo != null) {
            int i16 = scanIdentifyReportInfo.f201861f;
            try {
                Point point = scanIdentifyReportInfo.f201860e;
                byte[] bArr = scanIdentifyReportInfo.f201859d;
                if (bArr != null && point != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScannerUtil", "rotateImage with " + i16, null);
                    if (i16 % 180 != 0) {
                        int i17 = ((point.x * point.y) * 3) / 2;
                        boolean z16 = lc5.h.f297479a;
                        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i17);
                        lc5.h.a(byteBufferAllocateDirect, lc5.h.c(bArr), point.x, point.y);
                        bundle.putByteArray("result_image_data", lc5.h.f(byteBufferAllocateDirect));
                        bundle.putInt("result_image_format", 1);
                        go3.m3.d(bundle, wxQBarPoint, new float[]{0.0f, 0.0f, point.y, point.x});
                    } else {
                        bundle.putByteArray("result_image_data", bArr);
                        bundle.putInt("result_image_format", 1);
                        go3.m3.d(bundle, wxQBarPoint, new float[]{0.0f, 0.0f, point.x, point.y});
                    }
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScannerUtil", e16, "rotateImage exception", new Object[0]);
            }
        }
        bundle.putInt("result_image_source", 1);
        bundle.putInt("result_code_version", wxQBarResult.f201866m);
        bundle.putBoolean("key_disable_bar_code_jump_scan_goods", baseScanUI.f149852x0);
        bundle.putIntegerArrayList("key_scan_tab_bar_type_list", baseScanUI.f149846u1);
        wn3.k kVar = new wn3.k(1, bundle);
        baseScanUI.A1 = bundle;
        baseScanUI.f149845u.b(j16, kVar);
    }

    public final void Q6(int i16) {
        if (i16 == 1 && !this.f149827g.f150135g) {
            Z6(i16);
        } else if (i16 == 2 && this.f149827g.f150135g) {
            Z6(i16);
        }
    }

    public final void R6() {
        if (this.Z) {
            return;
        }
        if ((this.C == 12) || (X6() && this.f149852x0)) {
            this.Z = true;
            com.tencent.mm.plugin.scanner.model.h1 h1Var = com.tencent.mm.plugin.scanner.model.h1.f149559a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanFastFocusEngineManager", "checkAndUpdateScanEngineConfig", null);
            com.tencent.mm.plugin.scanner.model.h1 h1Var2 = com.tencent.mm.plugin.scanner.model.h1.f149559a;
            h1Var2.c();
            if (h1Var2.k(2)) {
                h1Var2.o(2);
            }
            if (h1Var2.k(3)) {
                h1Var2.o(3);
            }
            if (h1Var2.k(4)) {
                h1Var2.o(4);
            }
            h1Var2.o(6);
        }
    }

    public final void S6(boolean z16) {
        if (z16) {
            getController().F0(getResources().getColor(R.color.a3p));
        } else if (oj.C()) {
            getController().F0(getResources().getColor(R.color.a3p));
        } else {
            getController().F0(getContext().getResources().getColor(R.color.b));
        }
    }

    public final void T6() {
        ie0.a.a("com/tencent/mm/plugin/scanner/ui/BaseScanUI", "com/tencent/mm/plugin/scanner/ui/BaseScanUI", "goBack", "()V", this);
        setResult(0);
        finish();
        overridePendingTransition(0, 0);
        ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/BaseScanUI", "com/tencent/mm/plugin/scanner/ui/BaseScanUI", "goBack", "()V");
    }

    public final void U6() {
        ScanSharedMaskView sharedMaskView = this.f149826f.getSharedMaskView();
        if (sharedMaskView != null) {
            this.f149827g = sharedMaskView.getFlashSwitcherView();
        }
        ScannerFlashSwitcher scannerFlashSwitcher = this.f149827g;
        if (scannerFlashSwitcher != null) {
            scannerFlashSwitcher.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.21
                public AnonymousClass21() {
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(view);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/plugin/scanner/ui/BaseScanUI$21", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                    gc5.d0 d0Var = gc5.d0.F;
                    if (d0Var.f237313o != 2) {
                        d0Var.f237313o = 2;
                    }
                    BaseScanUI baseScanUI = BaseScanUI.this;
                    if (baseScanUI.f149827g.f150135g) {
                        baseScanUI.Z6(2);
                    } else {
                        baseScanUI.Z6(1);
                    }
                    com.tencent.mm.plugin.scanner.model.l2.z(baseScanUI.C, 2, baseScanUI.f149852x0);
                    baseScanUI.f149858z1 = true;
                    ScanCameraLightDetector.f150460l.f150471k = true;
                    ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/BaseScanUI$21", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
            this.f149826f.setFlashStatus(this.f149827g.f150136h);
            if (this.C == 3) {
                Q6(2);
                this.f149827g.b();
            }
        }
    }

    public final void V6() {
        ScanSharedMaskView sharedMaskView = this.f149826f.getSharedMaskView();
        if (sharedMaskView == null) {
            return;
        }
        if (this.M) {
            View galleryButton = sharedMaskView.getGalleryButton();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(galleryButton, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ui/BaseScanUI", "initGalleryButton", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            galleryButton.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(galleryButton, "com/tencent/mm/plugin/scanner/ui/BaseScanUI", "initGalleryButton", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View galleryButton2 = sharedMaskView.getGalleryButton();
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(galleryButton2, arrayList2.toArray(), "com/tencent/mm/plugin/scanner/ui/BaseScanUI", "initGalleryButton", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        galleryButton2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(galleryButton2, "com/tencent/mm/plugin/scanner/ui/BaseScanUI", "initGalleryButton", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        sharedMaskView.setOnGalleryClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.19
            public AnonymousClass19() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(view);
                Object[] array = arrayList3.toArray();
                arrayList3.clear();
                ie0.a.b("com/tencent/mm/plugin/scanner/ui/BaseScanUI$19", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                BaseScanUI baseScanUI = BaseScanUI.this;
                com.tencent.mm.plugin.scanner.model.l2.z(baseScanUI.C, 12, baseScanUI.f149852x0);
                baseScanUI.B1.a(com.tencent.wechat.aff.iam_scan.q.SelectGallery);
                if (baseScanUI.U) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "selectImageFromGallery currentMode: %d", Integer.valueOf(baseScanUI.C));
                    if (baseScanUI.X6()) {
                        baseScanUI.S = true;
                        Intent intent = new Intent();
                        intent.putExtra("preview_ui_title", R.string.ias);
                        ((i70.e) ((j70.o) bv4.n0.c(j70.o.class))).getClass();
                        g7.g(baseScanUI, 4660, intent);
                        com.tencent.mm.plugin.scanner.model.l2.F(baseScanUI.C);
                        com.tencent.mm.plugin.scanner.model.l2.n(baseScanUI.C);
                    } else {
                        int i16 = baseScanUI.C;
                        if (i16 == 12) {
                            baseScanUI.S = true;
                            Intent intent2 = new Intent();
                            ((i70.e) ((j70.o) bv4.n0.c(j70.o.class))).getClass();
                            g7.g(baseScanUI, 2000, intent2);
                            com.tencent.mm.plugin.scanner.model.l2.F(baseScanUI.C);
                            com.tencent.mm.plugin.scanner.model.l2.n(baseScanUI.C);
                        } else {
                            if (i16 == 3) {
                                ((i70.e) ((j70.o) bv4.n0.c(j70.o.class))).getClass();
                                g7.c(baseScanUI, 561, 1, 0, 1, false, null);
                            }
                        }
                    }
                }
                ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/BaseScanUI$19", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
    }

    public final void W6() {
        com.tencent.mm.plugin.scanner.model.w1 w1Var = this.V;
        if (w1Var != null) {
            w1Var.getClass();
            w1Var.f149743a = this;
            ScanUIRectView scanUIRectView = this.f149826f;
            if (scanUIRectView != null) {
                BaseScanMaskView scanMaskView = scanUIRectView.getScanMaskView();
                ScanSharedMaskView sharedMaskView = this.f149826f.getSharedMaskView();
                ScanInfoMaskView scanInfoMaskView = this.f149832n;
                w1Var.f149744b = scanMaskView;
                w1Var.f149745c = sharedMaskView;
                w1Var.f149746d = scanInfoMaskView;
            }
        }
    }

    public final boolean X6() {
        return go3.m3.a(this.C);
    }

    public final void Y6(long j16, int i16) {
        Q6(2);
        l7(false, false);
        this.G = false;
        this.U = false;
        this.S = true;
        this.f149842s1 = true;
        i7(false);
        wn3.j jVar = this.f149845u;
        if (jVar != null) {
            jVar.c(j16, true);
        }
        BaseScanMaskView baseScanMaskView = this.f149826f.f150055r;
        if (baseScanMaskView != null) {
            baseScanMaskView.s(false, null);
        }
        this.f149826f.setScanSource(i16);
        e7();
    }

    public final void Z6(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "operateFlash operation: %d", Integer.valueOf(i16));
        ScanFlashSwitchEvent scanFlashSwitchEvent = new ScanFlashSwitchEvent();
        scanFlashSwitchEvent.f52076g.f214181a = i16;
        scanFlashSwitchEvent.e();
        ScannerFlashSwitcher scannerFlashSwitcher = this.f149827g;
        if (scannerFlashSwitcher != null) {
            if (i16 != 1) {
                scannerFlashSwitcher.a();
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScannerFlashSwitcher", "openFlashStatus", null);
            scannerFlashSwitcher.f150135g = true;
            scannerFlashSwitcher.f150132d.setImageResource(R.raw.scanner_flash_open_on);
            scannerFlashSwitcher.f150133e.setText(R.string.i9j);
        }
    }

    public final boolean a7() {
        boolean z16;
        int i16;
        Boolean boolValueOf = Boolean.valueOf(this.f149836p1);
        com.tencent.mm.plugin.scanner.model.w1 w1Var = this.V;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "processCancel isShowingMultiCodeResult: %b, infoViewType: %d", boolValueOf, Integer.valueOf(w1Var.f149749g));
        ScanUITopOpButtonComponent scanUITopOpButtonComponent = this.f149837q;
        AnonymousClass27 anonymousClass27 = new AnimatorListenerAdapter() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.27
            public AnonymousClass27() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                BaseScanUI.this.g7();
            }
        };
        TextView textView = scanUITopOpButtonComponent.f150192f;
        if (textView == null) {
            kotlin.jvm.internal.o.o("cancelButton");
            throw null;
        }
        if (textView.getVisibility() == 0) {
            scanUITopOpButtonComponent.a(true);
            scanUITopOpButtonComponent.b(false, anonymousClass27);
            z16 = true;
        } else {
            z16 = false;
        }
        k7(true);
        if (X6() && this.f149836p1) {
            this.f149836p1 = false;
            com.tencent.mm.plugin.scanner.model.l2.l(3, -1, this.f149852x0);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1259, !com.tencent.mm.plugin.scanner.model.l2.f149658i ? 62 : 82);
        }
        if (X6() && w1Var != null && ((i16 = w1Var.f149749g) == 3 || i16 == 4)) {
            com.tencent.mm.plugin.scanner.model.l2.m(5, this.f149852x0, this.C, this.f149844t1);
        }
        return z16;
    }

    public final void b7(boolean z16) {
        com.tencent.mm.plugin.scanner.model.l2 l2Var = com.tencent.mm.plugin.scanner.model.l2.f149650a;
        com.tencent.mm.plugin.scanner.model.h1.m(new com.tencent.mm.plugin.scanner.model.k2(12, z16));
    }

    public final void c7(boolean z16, boolean z17) {
        long j16 = z16 ? 1L : 0L;
        android_scanner_performanceStruct android_scanner_performancestruct = this.X;
        android_scanner_performancestruct.f60190d = j16;
        android_scanner_performancestruct.f60191e = System.currentTimeMillis() - this.B;
        xc5.e0 e0Var = this.f149826f.f201916e;
        android_scanner_performancestruct.f60192f = e0Var != null ? "auto".equals(((xc5.c) e0Var).d(false)) : false ? 0L : 1L;
        android_scanner_performancestruct.f60194h = this.C;
        android_scanner_performancestruct.f60193g = gc5.d0.F.f237301c;
        android_scanner_performancestruct.k();
        if (X6()) {
            int i16 = go3.a2.e() == 1 ? 1722 : 1229;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "reportScanPerformance idKey:" + i16, null);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            long j17 = (long) i16;
            g0Var.B(j17, 0L, 1L);
            g0Var.B(j17, 1L, z16 ? 1L : 0L);
            if (z16) {
                xc5.e0 e0Var2 = this.f149826f.f201916e;
                if (e0Var2 != null ? "auto".equals(((xc5.c) e0Var2).d(false)) : false) {
                    g0Var.B(j17, 5L, 1L);
                } else {
                    g0Var.B(j17, 3L, 1L);
                }
                g0Var.B(j17, 7L, android_scanner_performancestruct.f60191e);
                g0Var.B(j17, 9L, android_scanner_performancestruct.f60193g);
                if (z16 && z17) {
                    g0Var.B(j17, 11L, 1L);
                    g0Var.B(j17, 12L, android_scanner_performancestruct.f60191e);
                    g0Var.B(j17, 14L, android_scanner_performancestruct.f60193g);
                }
            }
        }
    }

    public final void d7(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "reportScanUIEvent eventType = %d, enterScene = %d", Integer.valueOf(i16), Integer.valueOf(this.R));
        String str = this.f149853x1;
        oh5.l lVar = (str == null || str.length() <= 0) ? null : new oh5.l("key_scan_shortcut_caller_string", this.f149853x1);
        int iH = com.tencent.mm.plugin.scanner.model.l2.h(this.P);
        int i17 = this.C;
        BaseScanRequest baseScanRequest = this.P;
        int i18 = this.R;
        boolean z16 = this.f149852x0;
        com.tencent.mm.plugin.scanner.model.l2 l2Var = com.tencent.mm.plugin.scanner.model.l2.f149650a;
        int i19 = l2Var.i(i17, z16);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j16 = 0;
        if (i16 == 1) {
            com.tencent.mm.plugin.scanner.model.l2.f149660k = jCurrentTimeMillis;
        } else if (i16 == 2) {
            long j17 = com.tencent.mm.plugin.scanner.model.l2.f149660k;
            if (j17 > 0) {
                com.tencent.mm.plugin.scanner.model.l2.f149660k = 0L;
                j16 = jCurrentTimeMillis - j17;
            }
        }
        oh5.l lVarC = l2Var.c(baseScanRequest);
        if (((String) lVarC.f319907d).length() != 0 || lVar == null || ((String) lVar.f319907d).length() <= 0) {
            lVar = lVarC;
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(20275, lVar.f319907d, lVar.f319908e, com.tencent.mm.plugin.scanner.model.l2.f149651b, Integer.valueOf(iH), Integer.valueOf(i19), Integer.valueOf(i16), Long.valueOf(jCurrentTimeMillis), Long.valueOf(j16), Integer.valueOf(i18));
        if (i16 == 1 && (baseScanRequest instanceof ScanGoodsRequest) && ((ScanGoodsRequest) baseScanRequest).f149329m == 5) {
            g0Var.y(1259, 108);
        }
    }

    public final void e7() {
        com.tencent.mm.plugin.scanner.model.l2.F(this.C);
    }

    public final void f7(int i16, int i17) {
        int i18;
        int i19;
        boolean z16 = this.f149852x0;
        if (!(com.tencent.mm.plugin.scanner.model.l2.f149651b.length() == 0)) {
            int i26 = com.tencent.mm.plugin.scanner.model.l2.f149650a.i(i16, z16);
            if (i17 != 0) {
                i18 = 3;
                if (i17 != 1) {
                    if (i17 == 2) {
                        i18 = 2;
                    } else if (i17 != 3) {
                        i18 = 4;
                        if (i17 != 4) {
                            i19 = -1;
                        }
                        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                        Integer numValueOf = Integer.valueOf(i26);
                        Integer numValueOf2 = Integer.valueOf(i19);
                        String str = com.tencent.mm.plugin.scanner.model.l2.f149651b;
                        g0Var.c(18557, 0, numValueOf, numValueOf2, str, str);
                    } else {
                        i18 = 1;
                    }
                }
            } else {
                i18 = 0;
            }
            i19 = i18;
            com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Integer numValueOf3 = Integer.valueOf(i26);
            Integer numValueOf22 = Integer.valueOf(i19);
            String str2 = com.tencent.mm.plugin.scanner.model.l2.f149651b;
            g0Var2.c(18557, 0, numValueOf3, numValueOf22, str2, str2);
        }
        Integer numValueOf4 = Integer.valueOf(i16);
        HashMap map = com.tencent.mm.plugin.scanner.model.l2.f149654e;
        map.put(numValueOf4, String.valueOf(System.currentTimeMillis()));
        map.get(Integer.valueOf(i16));
        com.tencent.mm.plugin.scanner.model.l2.a(i16);
        com.tencent.mm.plugin.scanner.model.l2.E(i16);
        if (X6() && this.f149852x0) {
            com.tencent.mm.plugin.scanner.model.i.a(0, null);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "ScanUI.finish", null);
        if (this.f149856y1) {
            com.tencent.mm.plugin.scanner.model.l2.z(this.C, 15, this.f149852x0);
        }
        if (this.f149858z1) {
            com.tencent.mm.plugin.scanner.model.l2.z(this.C, 16, this.f149852x0);
        }
    }

    public void g7() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "resumeScan", null);
        this.f149850w1 = 1;
        this.B = System.currentTimeMillis();
        this.S = false;
        ScanUIRectView scanUIRectView = this.f149826f;
        if (scanUIRectView != null) {
            scanUIRectView.f();
        }
        i7(true);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ci2;
    }

    public final void h7() {
        int i16 = this.C;
        if (i16 != 1 && i16 != 8) {
            if (i16 == 12) {
                this.f149826f.setScanCallback(this.L1);
                this.f149845u = new wn3.c(this.C, this.f149826f, this, this.M1);
                return;
            } else if (i16 == 3) {
                this.f149845u = new com.tencent.mm.plugin.scanner.model.p2(this);
                return;
            } else if (i16 != 4) {
                this.f149826f.setScanCallback(null);
                return;
            }
        }
        this.f149826f.setScanCallback(this.K1);
        this.f149845u = new wn3.l(com.tencent.mm.plugin.scanner.model.l2.f149651b, this.C, this.R, true, this.f149826f, this, this, this.C1);
    }

    public final void i7(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "setEnableSwitchTab enable: %b, %b", Boolean.valueOf(z16), Boolean.valueOf(this.f149854y));
        fo3.s1 s1Var = this.f149849w;
        if (s1Var != null) {
            if (!z16) {
                s1Var.c(false);
            } else if (this.f149854y) {
                s1Var.c(true);
            }
        }
        ScanUIRectView scanUIRectView = this.f149826f;
        if (scanUIRectView != null) {
            if (!z16) {
                scanUIRectView.setEnableScrollSwitchTab(false);
            } else if (this.f149854y) {
                scanUIRectView.setEnableScrollSwitchTab(true);
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        fo3.p1 p1Var;
        this.f149825e = (FrameLayout) findViewById(R.id.m_d);
        this.f149849w = new fo3.s1(this, this.f149852x0);
        getWindow().getDecorView().setSystemUiVisibility(1280);
        if (eo.h.c(19)) {
            getWindow().addFlags(67109888);
        } else {
            getWindow().setFlags(1024, 1024);
        }
        if (getSupportActionBar() != null) {
            getSupportActionBar().o();
        }
        this.f149829i = findViewById(R.id.m_l);
        ScanInfoMaskView scanInfoMaskView = (ScanInfoMaskView) findViewById(R.id.m_g);
        this.f149832n = scanInfoMaskView;
        scanInfoMaskView.getInfoLayout().setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.17
            public AnonymousClass17() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/scanner/ui/BaseScanUI$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                BaseScanUI baseScanUI = BaseScanUI.this;
                if (baseScanUI.f149832n.getInfoLayout().getVisibility() == 0) {
                    baseScanUI.f149844t1 = 2;
                    baseScanUI.onBackPressed();
                    baseScanUI.f149844t1 = 4;
                }
                ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/BaseScanUI$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        setBackBtn(new MenuItem.OnMenuItemClickListener() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.18
            public AnonymousClass18() {
            }

            @Override // android.view.MenuItem.OnMenuItemClickListener
            public boolean onMenuItemClick(MenuItem menuItem) {
                int i16 = BaseScanUI.R1;
                BaseScanUI.this.T6();
                return true;
            }
        });
        this.f149837q = (ScanUITopOpButtonComponent) findViewById(R.id.ofe);
        this.f149833o = (ScanOpenCameraFailView) findViewById(R.id.qoz);
        ScanUIRectView scanUIRectView = new ScanUIRectView(this);
        this.f149826f = scanUIRectView;
        scanUIRectView.G = this;
        scanUIRectView.setScanRequest(this.P);
        this.f149826f.setEnableScanGoodsDynamicWording(this.f149838q1);
        this.f149826f.setEnableOpenCamera(this.f149840r1);
        this.f149826f.setEnableScanCodeProductMerge(this.f149852x0);
        this.f149826f.setDisableScanProductInMergeMode(this.f149855y0);
        this.f149826f.V = this.R;
        ScanScrollTabView scrollTabView = (ScanScrollTabView) findViewById(R.id.ma1);
        fo3.s1 s1Var = this.f149849w;
        s1Var.getClass();
        kotlin.jvm.internal.o.g(scrollTabView, "scrollTabView");
        s1Var.f232470b = scrollTabView;
        scrollTabView.i();
        ScanScrollTabView scanScrollTabView = s1Var.f232470b;
        if (scanScrollTabView != null) {
            scanScrollTabView.setOnTabScrollListener(new fo3.q1());
        }
        s1Var.f232471c.clear();
        Iterator it = s1Var.f232473e.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            if (s1Var.a(i16, (fo3.p1) it.next())) {
                i16++;
            }
        }
        fo3.s1 s1Var2 = this.f149849w;
        AnonymousClass28 anonymousClass28 = new fo3.d2() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.28
            public AnonymousClass28() {
            }

            @Override // fo3.d2
            public void a(int i162, int i17) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "onTabSelected tabId: %d, tabSelectedAction: %d", Integer.valueOf(i162), Integer.valueOf(i17));
                BaseScanUI baseScanUI = BaseScanUI.this;
                baseScanUI.f149848v1 = i162;
                if (i162 == 12 && !i9.DiscoveryScanRecognize.k(baseScanUI.getContext(), null)) {
                    baseScanUI.x();
                    return;
                }
                if (i162 == 3 && !i9.DiscoveryScanTranslate.k(baseScanUI.getContext(), null)) {
                    baseScanUI.x();
                    return;
                }
                if (baseScanUI.D) {
                    baseScanUI.D = false;
                } else {
                    baseScanUI.f7(i162, i17);
                }
                if (baseScanUI.C != i162) {
                    if (i162 == 12 && i17 == 4) {
                        com.tencent.mm.plugin.scanner.model.l2.m(7, baseScanUI.f149852x0, i162, 0);
                        baseScanUI.f149843t = 3;
                        baseScanUI.W = true;
                        baseScanUI.i7(false);
                        ScanUIRectView scanUIRectView2 = baseScanUI.f149826f;
                        if (scanUIRectView2 != null) {
                            scanUIRectView2.setIgnorePreviewFrame(true);
                        }
                        ScanSharedMaskView scanSharedMaskView = baseScanUI.f149831m;
                        if (scanSharedMaskView != null) {
                            scanSharedMaskView.setShowToast(true);
                            baseScanUI.f149831m.setScanToast(baseScanUI.getResources().getString(R.string.i90));
                        }
                    } else {
                        baseScanUI.f149843t = com.tencent.mm.plugin.scanner.model.l2.h(baseScanUI.P);
                        baseScanUI.W = false;
                        ScanSharedMaskView scanSharedMaskView2 = baseScanUI.f149831m;
                        if (scanSharedMaskView2 != null) {
                            scanSharedMaskView2.setShowToast(false);
                        }
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "onTabSelected scanGoodsScene: %d, needAnimateHideBlurBackground: %b", Integer.valueOf(baseScanUI.f149843t), Boolean.valueOf(baseScanUI.W));
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "select scan mode %d", Integer.valueOf(i162));
                    baseScanUI.B = System.currentTimeMillis();
                    baseScanUI.Y = 0;
                    baseScanUI.f149836p1 = false;
                    int i18 = baseScanUI.C;
                    baseScanUI.C = i162;
                    wn3.j jVar = baseScanUI.f149845u;
                    if (jVar != null) {
                        jVar.destroy();
                    }
                    baseScanUI.h7();
                    baseScanUI.f149826f.setScanMode(baseScanUI.C);
                    if (go3.m3.a(i18)) {
                        baseScanUI.f149826f.F(baseScanUI.C == 12 ? com.tencent.wechat.aff.iam_scan.h0.SWITCH_GOODS_TAB : com.tencent.wechat.aff.iam_scan.h0.SWITCH_TRANSLATE_TAB);
                    }
                    baseScanUI.f149826f.e();
                    baseScanUI.o7(false);
                    baseScanUI.q7();
                    baseScanUI.V6();
                    baseScanUI.f149826f.C();
                    baseScanUI.f149828h = baseScanUI.f149826f.getScanProductMaskDecorView();
                    baseScanUI.W6();
                    baseScanUI.U6();
                    baseScanUI.r7();
                    if (!baseScanUI.isPaused()) {
                        baseScanUI.f149826f.f();
                    }
                    baseScanUI.f149826f.y(true);
                    baseScanUI.R6();
                }
                if (go3.m3.a(i162)) {
                    baseScanUI.T = true;
                }
                baseScanUI.j7();
            }

            @Override // fo3.d2
            public void b(int i162) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "onTabUnSelected tabId: %d", Integer.valueOf(i162));
                boolean zA = go3.m3.a(i162);
                BaseScanUI baseScanUI = BaseScanUI.this;
                if (zA) {
                    baseScanUI.T = false;
                }
                int i17 = BaseScanUI.R1;
                baseScanUI.getClass();
                com.tencent.mm.plugin.scanner.model.l2.F(i162);
                com.tencent.mm.plugin.scanner.model.l2.A(i162, baseScanUI.R);
                if (i162 == 12) {
                    baseScanUI.b7(false);
                }
            }
        };
        s1Var2.getClass();
        fo3.r1 r1Var = new fo3.r1(s1Var2, anonymousClass28);
        ScanScrollTabView scanScrollTabView2 = s1Var2.f232470b;
        if (scanScrollTabView2 != null) {
            scanScrollTabView2.setOnTabChangedListener(r1Var);
        }
        fo3.s1 s1Var3 = this.f149849w;
        AnonymousClass29 anonymousClass29 = new fo3.c2() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.29
            public AnonymousClass29() {
            }

            @Override // fo3.c2
            public void a(int i162) {
                BaseScanUI baseScanUI = BaseScanUI.this;
                if (i162 == 1) {
                    baseScanUI.f149851x = false;
                } else if (i162 == 3 || i162 == 2) {
                    baseScanUI.f149851x = true;
                }
                boolean z16 = baseScanUI.f149851x;
            }

            @Override // fo3.c2
            public void b(int i162, float f16, float f17) {
            }
        };
        s1Var3.getClass();
        ScanScrollTabView scanScrollTabView3 = s1Var3.f232470b;
        if (scanScrollTabView3 != null) {
            scanScrollTabView3.setOnTabScrollListener(anonymousClass29);
        }
        ScanUIRectView scanUIRectView2 = this.f149826f;
        if (scanUIRectView2 != null) {
            scanUIRectView2.setScrollTabController(this.f149849w);
        }
        ArrayList arrayList = this.f149846u1;
        arrayList.clear();
        if (this.f149824J || this.C == 8) {
            this.N = true;
        } else {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(1);
            if (this.f149852x0) {
                arrayList.add(4);
            } else {
                arrayList.add(1);
            }
            if (!cv0.c.h() || go3.m3.b()) {
                arrayList2.add(3);
                arrayList.add(3);
            }
            if (arrayList2.size() == 1) {
                this.N = true;
            }
            fo3.s1 s1Var4 = this.f149849w;
            s1Var4.getClass();
            arrayList2.size();
            ScanScrollTabView scanScrollTabView4 = s1Var4.f232470b;
            if (scanScrollTabView4 != null) {
                scanScrollTabView4.i();
            }
            s1Var4.f232471c.clear();
            Iterator it5 = arrayList2.iterator();
            int i17 = 0;
            while (it5.hasNext()) {
                int iIntValue = ((Number) it5.next()).intValue();
                Iterator it6 = s1Var4.f232473e.iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        p1Var = null;
                        break;
                    } else {
                        p1Var = (fo3.p1) it6.next();
                        if (p1Var.f232455a == iIntValue) {
                            break;
                        }
                    }
                }
                if (p1Var == null) {
                    break;
                } else if (s1Var4.a(i17, p1Var)) {
                    i17++;
                }
            }
        }
        BaseScanRequest baseScanRequest = this.P;
        if (baseScanRequest != null) {
            if (baseScanRequest.f149323d) {
                this.N = true;
            }
            if (baseScanRequest.f149326g) {
                this.M = true;
            }
            if (baseScanRequest.f149327h) {
                this.L = true;
            }
        }
        if (this.N) {
            ScanScrollTabView scanScrollTabView5 = this.f149849w.f232470b;
            if (scanScrollTabView5 != null) {
                scanScrollTabView5.setVisibility(8);
            }
            this.f149854y = false;
            this.f149826f.setBottomExtraHeight(0);
            arrayList.clear();
        } else {
            ScanScrollTabView scanScrollTabView6 = this.f149849w.f232470b;
            if (scanScrollTabView6 != null) {
                scanScrollTabView6.setVisibility(0);
            }
            this.f149826f.setBottomExtraHeight(getResources().getDimensionPixelSize(R.dimen.a9e));
            this.f149854y = true;
        }
        i7(this.f149854y);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "initView currentMode: %d, showOnlyScanCode: %b, hideScrollTab: %b, scanRequest: %s", Integer.valueOf(this.C), Boolean.valueOf(this.f149824J), Boolean.valueOf(this.N), this.P);
        this.f149826f.setActivity(this);
        this.f149825e.addView(this.f149826f, 0, new FrameLayout.LayoutParams(-1, -1));
        this.f149826f.r();
        gc5.k0 k0Var = gc5.k0.f237390a;
        k0Var.c(this.B1);
        if (X6()) {
            gc5.b0 b0Var = new gc5.b0();
            b0Var.f237284a = this.f149830l1;
            if (this.H) {
                b0Var.f237285b = gc5.c0.f237295a;
            }
            int[] iArr = this.I;
            if (iArr != null && iArr.length > 0) {
                b0Var.f237286c = iArr;
            }
            k0Var.e(getContext(), b0Var);
        }
        ScanSharedMaskView sharedMaskView = this.f149826f.getSharedMaskView();
        this.f149831m = sharedMaskView;
        sharedMaskView.getClass();
        sharedMaskView.f150422n = this;
        this.f149826f.setShowScanTips(this.E);
        this.f149826f.setNetworkAvailable(this.F);
        this.f149826f.setScanMode(this.C);
        this.f149826f.setScanProductOnItemClickListener(this.H1);
        this.f149826f.setScanProductCallback(this.J1);
        this.f149826f.C();
        this.f149828h = this.f149826f.getScanProductMaskDecorView();
        f7(this.C, 0);
        W6();
        com.tencent.mm.plugin.scanner.model.l2.E(this.C);
        j7();
        if (this.H) {
            this.f149826f.setBlackInterval(gc5.c0.f237295a);
        }
        V6();
        h7();
        int[] iArr2 = this.I;
        if (iArr2 != null && iArr2.length > 0) {
            this.f149826f.setScanCodeReaders(iArr2);
        }
        if (this.Q) {
            this.f149826f.setMyQrCodeVisible(false);
        }
        this.f149849w.d(this.C, 0);
        U6();
        this.f149837q.setOnCloseClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.25
            public AnonymousClass25() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(view);
                Object[] array = arrayList3.toArray();
                arrayList3.clear();
                ie0.a.b("com/tencent/mm/plugin/scanner/ui/BaseScanUI$25", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                int i162 = BaseScanUI.R1;
                BaseScanUI baseScanUI = BaseScanUI.this;
                baseScanUI.b7(false);
                baseScanUI.e7();
                baseScanUI.T6();
                com.tencent.mm.plugin.scanner.model.l2.l(3, -1, baseScanUI.f149852x0);
                ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/BaseScanUI$25", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        this.f149837q.setOnCancelClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.26
            public AnonymousClass26() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(view);
                Object[] array = arrayList3.toArray();
                arrayList3.clear();
                ie0.a.b("com/tencent/mm/plugin/scanner/ui/BaseScanUI$26", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                BaseScanUI baseScanUI = BaseScanUI.this;
                baseScanUI.f149844t1 = 1;
                baseScanUI.onBackPressed();
                baseScanUI.f149844t1 = 4;
                ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/BaseScanUI$26", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        r7();
        jn3.q.f281506u.f281511c = new jn3.o() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.20
            public AnonymousClass20() {
            }

            @Override // jn3.o
            public void a(xn3.d0 d0Var) {
                if (d0Var == null) {
                    return;
                }
                BaseScanUI baseScanUI = BaseScanUI.this;
                if (!BaseScanUI.L6(baseScanUI, d0Var)) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ScanUI", "onScanResult can not add now and ignore", null);
                    return;
                }
                wn3.k kVar = new wn3.k(2, d0Var);
                wn3.j jVar = baseScanUI.f149845u;
                if (jVar instanceof wn3.l) {
                    jVar.b(d0Var.f425523b, kVar);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ScanUI", "onScanResult resultHandler not expected: %s", jVar);
                }
            }
        };
    }

    public final void j7() {
        int i16;
        if (!go3.m3.a(this.C)) {
            int i17 = this.C;
            if (i17 == 12) {
                gc5.d0 d0Var = gc5.d0.F;
                i16 = 2;
            } else if (i17 == 3) {
                gc5.d0 d0Var2 = gc5.d0.F;
                i16 = 3;
            } else {
                i16 = 0;
            }
        } else if (this.f149852x0) {
            gc5.d0 d0Var3 = gc5.d0.F;
            i16 = 4;
        } else {
            gc5.d0 d0Var4 = gc5.d0.F;
            i16 = 1;
        }
        gc5.d0 d0Var5 = gc5.d0.F;
        d0Var5.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QBarEngineReporter", "setReportTabType tabType: %d", Integer.valueOf(i16));
        d0Var5.f237314p = i16;
    }

    public final void k7(boolean z16) {
        fo3.s1 s1Var = this.f149849w;
        if (s1Var != null) {
            s1Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanScrollTabController", "setEnable %b", Boolean.valueOf(z16));
            s1Var.c(z16);
            ScanScrollTabView scanScrollTabView = s1Var.f232470b;
            if (scanScrollTabView == null) {
                return;
            }
            scanScrollTabView.setEnabled(z16);
        }
    }

    public final void l7(boolean z16, boolean z17) {
        if (!z16) {
            ScannerFlashSwitcher scannerFlashSwitcher = this.f149827g;
            if (scannerFlashSwitcher == null || scannerFlashSwitcher.f150135g) {
                return;
            }
            ScanUIRectView scanUIRectView = this.f149826f;
            ScanSharedMaskView scanSharedMaskView = scanUIRectView.f150053q;
            if (scanSharedMaskView != null && scanUIRectView.f150057s.f150136h) {
                scanSharedMaskView.e(false);
            }
            BaseScanMaskView baseScanMaskView = scanUIRectView.f150055r;
            if (baseScanMaskView != null && scanUIRectView.f150057s.f150136h) {
                baseScanMaskView.isFlashShow = false;
            }
            if (z17) {
                this.f149827g.b();
                return;
            } else {
                this.f149827g.setVisibility(8);
                return;
            }
        }
        ScannerFlashSwitcher scannerFlashSwitcher2 = this.f149827g;
        if (scannerFlashSwitcher2 == null || scannerFlashSwitcher2.isShown()) {
            return;
        }
        ScanUIRectView scanUIRectView2 = this.f149826f;
        ScanSharedMaskView scanSharedMaskView2 = scanUIRectView2.f150053q;
        if (scanSharedMaskView2 != null && !scanUIRectView2.f150057s.f150136h) {
            scanSharedMaskView2.e(true);
        }
        BaseScanMaskView baseScanMaskView2 = scanUIRectView2.f150055r;
        if (baseScanMaskView2 != null && !scanUIRectView2.f150057s.f150136h) {
            baseScanMaskView2.isFlashShow = true;
        }
        if (z17) {
            this.f149827g.d();
        } else {
            this.f149827g.setVisibility(0);
        }
        gc5.d0 d0Var = gc5.d0.F;
        if (d0Var.f237313o != 2) {
            d0Var.f237313o = 1;
        }
        com.tencent.mm.plugin.scanner.model.l2.z(this.C, 1, this.f149852x0);
        this.f149856y1 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:250:0x00bd A[Catch: Exception -> 0x012c, TryCatch #1 {Exception -> 0x012c, blocks: (B:248:0x00b7, B:252:0x00c1, B:257:0x00cd, B:259:0x00db, B:261:0x00e3, B:264:0x00e9, B:266:0x00f1, B:269:0x00f7, B:275:0x0103, B:276:0x010b, B:278:0x0110, B:284:0x011c, B:285:0x0124, B:250:0x00bd), top: B:384:0x00b7 }] */
    /* JADX WARN: Removed duplicated region for block: B:293:0x015c A[Catch: Exception -> 0x01bc, TryCatch #0 {Exception -> 0x01bc, blocks: (B:291:0x0156, B:294:0x015e, B:296:0x016a, B:298:0x0172, B:301:0x0178, B:303:0x0180, B:305:0x0184, B:307:0x018b, B:313:0x0197, B:314:0x019f, B:316:0x01a4, B:322:0x01b0, B:323:0x01b8, B:293:0x015c), top: B:382:0x0156 }] */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0225  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m7(int r26, android.os.Bundle r27) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 863
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.ui.BaseScanUI.m7(int, android.os.Bundle):void");
    }

    public void n7(boolean z16, boolean z17, com.tencent.mm.plugin.scanner.view.r rVar) {
        Object[] objArr = new Object[3];
        objArr[0] = Boolean.valueOf(z16);
        com.tencent.mm.plugin.scanner.model.w1 w1Var = this.V;
        objArr[1] = Boolean.valueOf(w1Var != null && w1Var.f149747e);
        objArr[2] = Boolean.valueOf(z17);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "showLoadingView show: %b, isLoadingShow: %b, withAnimation: %b", objArr);
        this.S = z16;
        if (w1Var != null) {
            w1Var.f149748f = rVar;
            if (w1Var.f149747e != z16) {
                w1Var.a(z16, z17);
                if (z16) {
                    this.f149837q.a(false);
                    this.f149837q.b(false, null);
                }
            }
        }
    }

    public final void o7(boolean z16) {
        if (!z16) {
            View view = this.f149829i;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ui/BaseScanUI", "showNoScanContent", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/scanner/ui/BaseScanUI", "showNoScanContent", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ScanUIRectView scanUIRectView = this.f149826f;
            if (scanUIRectView != null) {
                scanUIRectView.w(false);
            }
            this.f149837q.a(true);
            return;
        }
        View view2 = this.f149829i;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/scanner/ui/BaseScanUI", "showNoScanContent", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/scanner/ui/BaseScanUI", "showNoScanContent", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        BaseScanMaskView baseScanMaskView = this.f149826f.f150055r;
        if (baseScanMaskView != null && (baseScanMaskView instanceof ScanCodeMaskView)) {
            ((ScanCodeMaskView) baseScanMaskView).I.cancel();
        }
        this.f149829i.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.30
            public AnonymousClass30() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view3) {
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(view3);
                Object[] array = arrayList3.toArray();
                arrayList3.clear();
                ie0.a.b("com/tencent/mm/plugin/scanner/ui/BaseScanUI$30", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                BaseScanUI baseScanUI = BaseScanUI.this;
                baseScanUI.Y = 0;
                baseScanUI.o7(false);
                baseScanUI.g7();
                ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/BaseScanUI$30", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        ScanUIRectView scanUIRectView2 = this.f149826f;
        if (scanUIRectView2 != null) {
            scanUIRectView2.w(true);
        }
        this.f149837q.a(false);
        l7(false, true);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        BaseScanMaskView baseScanMaskView;
        super.onActivityResult(i16, i17, intent);
        if (i16 == 561) {
            com.tencent.mm.plugin.scanner.model.l2.z(this.C, 13, this.f149852x0);
            if (i17 == -1) {
                String strB = com.tencent.mm.ui.tools.p0.b(this, intent, py2.a.a());
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "scanTranslate select image: [%s]", strB);
                wn3.j jVar = this.f149845u;
                if (jVar == null || !(jVar instanceof com.tencent.mm.plugin.scanner.model.p2)) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ScanUI", "scanTranslate resultHandler invalid", null);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("key_translate_file_path", strB);
                this.f149845u.b(System.currentTimeMillis(), bundle);
                return;
            }
            return;
        }
        boolean z16 = false;
        if (i16 != 2000) {
            if (i16 == 4660) {
                lc5.e eVar = this.B1;
                if (i17 != -1 || intent == null) {
                    g7();
                    if (i17 == 0 && go3.m3.a(this.C)) {
                        com.tencent.mm.plugin.scanner.model.l2.k(this.C);
                        eVar.a(com.tencent.wechat.aff.iam_scan.q.SelectGalleryCancel);
                        return;
                    }
                    return;
                }
                com.tencent.mm.plugin.scanner.model.l2.B(this.C);
                this.f149850w1 = 2;
                com.tencent.mm.plugin.scanner.model.l2.z(this.C, 13, this.f149852x0);
                eVar.a(com.tencent.wechat.aff.iam_scan.q.SelectGalleryOk);
                String strB2 = com.tencent.mm.ui.tools.p0.b(this, intent, py2.a.a());
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "select: [%s]", strB2);
                if (x8.K0(strB2)) {
                    tw4.e1.x(this, getResources().getString(R.string.o67), "", getResources().getString(R.string.x1), new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.39
                        public AnonymousClass39() {
                        }

                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i162) {
                            BaseScanUI baseScanUI = BaseScanUI.this;
                            baseScanUI.g7();
                            com.tencent.mm.plugin.scanner.model.l2.E(baseScanUI.C);
                        }
                    });
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                gc5.d0.G.f237303e = 1;
                com.tencent.mm.plugin.scanner.model.l2.u(this.C, this.R, 11, this.B, jCurrentTimeMillis);
                if (X6() && this.f149852x0) {
                    z16 = true;
                }
                if (z16) {
                    com.tencent.mm.plugin.scanner.model.i.a(40, null);
                }
                w80.r2 r2Var = new w80.r2();
                r2Var.f389758b = 4;
                gc5.r0.f237424h.a(this, jCurrentTimeMillis, strB2, null, new w80.q2() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.38

                    /* renamed from: a */
                    public final /* synthetic */ long f149902a;

                    /* renamed from: b */
                    public final /* synthetic */ String f149903b;

                    /* renamed from: c */
                    public final /* synthetic */ int f149904c;

                    /* renamed from: d */
                    public final /* synthetic */ Intent f149905d;

                    /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$38$1 */
                    class AnonymousClass1 implements Runnable {

                        /* renamed from: d */
                        public final /* synthetic */ List f149907d;

                        /* renamed from: e */
                        public final /* synthetic */ List f149908e;

                        /* renamed from: f */
                        public final /* synthetic */ w80.s2 f149909f;

                        /* renamed from: g */
                        public final /* synthetic */ int f149910g;

                        /* renamed from: h */
                        public final /* synthetic */ long f149911h;

                        public AnonymousClass1(List list2, List arrayList2, w80.s2 s2Var2, int i162, long j162) {
                            list = list2;
                            list = arrayList2;
                            s2Var = s2Var2;
                            i = i162;
                            j = j162;
                        }

                        @Override // java.lang.Runnable
                        public void run() throws Resources.NotFoundException {
                            /*
                                Method dump skipped, instructions count: 1210
                                To view this dump change 'Code comments level' option to 'DEBUG'
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.ui.BaseScanUI.AnonymousClass38.AnonymousClass1.run():void");
                        }
                    }

                    public AnonymousClass38(long jCurrentTimeMillis2, String strB22, int i172, Intent intent2) {
                        j = jCurrentTimeMillis2;
                        str = strB22;
                        i = i172;
                        intent = intent2;
                    }

                    @Override // w80.q2
                    public void a(long j162, w80.s2 s2Var2) {
                        List list2 = s2Var2 != null ? s2Var2.f389768a : null;
                        List arrayList2 = s2Var2 != null ? s2Var2.f389770c : null;
                        BaseScanUI baseScanUI = BaseScanUI.this;
                        int i162 = baseScanUI.f149852x0 ? 4 : 2;
                        if (j162 == j && baseScanUI.X6()) {
                            ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.38.1

                                /* renamed from: d */
                                public final /* synthetic */ List f149907d;

                                /* renamed from: e */
                                public final /* synthetic */ List f149908e;

                                /* renamed from: f */
                                public final /* synthetic */ w80.s2 f149909f;

                                /* renamed from: g */
                                public final /* synthetic */ int f149910g;

                                /* renamed from: h */
                                public final /* synthetic */ long f149911h;

                                public AnonymousClass1(List list22, List arrayList22, w80.s2 s2Var22, int i1622, long j1622) {
                                    list = list22;
                                    list = arrayList22;
                                    s2Var = s2Var22;
                                    i = i1622;
                                    j = j1622;
                                }

                                @Override // java.lang.Runnable
                                public void run() throws Resources.NotFoundException {
                                    /*
                                        Method dump skipped, instructions count: 1210
                                        To view this dump change 'Code comments level' option to 'DEBUG'
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.ui.BaseScanUI.AnonymousClass38.AnonymousClass1.run():void");
                                }
                            });
                        }
                    }
                }, this.I, r2Var);
                return;
            }
            if (i16 != 1001) {
                if (i16 != 1002) {
                    return;
                }
                finish();
                return;
            }
            finish();
        }
        com.tencent.mm.plugin.scanner.model.l2.z(this.C, 13, this.f149852x0);
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(i172);
        objArr[1] = Boolean.valueOf(intent2 == null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "processGoodsImage resultCode: %d, data == null: %b", objArr);
        if (i172 != -1) {
            g7();
            if (i172 == 0) {
                com.tencent.mm.plugin.scanner.model.l2.k(12);
                return;
            }
            return;
        }
        com.tencent.mm.plugin.scanner.model.l2.B(this.C);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        com.tencent.mm.plugin.scanner.model.i2 i2VarG = com.tencent.mm.plugin.scanner.model.l2.f149650a.g(12);
        if (i2VarG != null) {
            i2VarG.f149604g = jCurrentTimeMillis2;
        }
        String strB3 = com.tencent.mm.ui.tools.p0.b(this, intent2, py2.a.a());
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        ScanUIRectView scanUIRectView = this.f149826f;
        if (scanUIRectView != null) {
            scanUIRectView.setScanSource(2);
        }
        int iA = com.tencent.mm.sdk.platformtools.l.a(strB3);
        long jCurrentTimeMillis4 = System.currentTimeMillis();
        Bitmap bitmapG = com.tencent.mm.sdk.platformtools.x.G(strB3);
        long jCurrentTimeMillis5 = System.currentTimeMillis();
        if (iA == 90 || iA == 270) {
            bitmapG = com.tencent.mm.sdk.platformtools.x.s0(bitmapG, iA);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "processGoodsImage decode image cost: %d, rotation: %s", Long.valueOf(jCurrentTimeMillis5 - jCurrentTimeMillis4), Integer.valueOf(iA));
        if (bitmapG != null && !bitmapG.isRecycled()) {
            BaseScanMaskView scanMaskView = this.f149826f.getScanMaskView();
            if (scanMaskView instanceof ScanGoodsMaskView) {
                ScanGoodsMaskView scanGoodsMaskView = (ScanGoodsMaskView) scanMaskView;
                scanGoodsMaskView.T = true;
                scanGoodsMaskView.U = false;
                scanGoodsMaskView.x(bitmapG);
            } else if (scanMaskView instanceof ScanCodeProductMergeMaskView) {
                ScanCodeProductMergeMaskView scanCodeProductMergeMaskView = (ScanCodeProductMergeMaskView) scanMaskView;
                scanCodeProductMergeMaskView.f150366z1 = true;
                scanCodeProductMergeMaskView.A1 = false;
                scanCodeProductMergeMaskView.C(bitmapG);
            }
        }
        AnonymousClass40 anonymousClass40 = new DialogInterface.OnCancelListener() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.40

            /* renamed from: d */
            public final /* synthetic */ long f149915d;

            /* renamed from: e */
            public final /* synthetic */ int f149916e;

            public AnonymousClass40(long jCurrentTimeMillis32, int i162) {
                j = jCurrentTimeMillis32;
                i = i162;
            }

            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "processGoodsImage onCancel and resumeScan", null);
                BaseScanUI baseScanUI = BaseScanUI.this;
                wn3.j jVar2 = baseScanUI.f149845u;
                if (jVar2 instanceof wn3.c) {
                    wn3.c cVar = (wn3.c) jVar2;
                    com.tencent.mm.plugin.scanner.model.g gVar = cVar.f394007m;
                    long j16 = j;
                    if (gVar != null) {
                        gVar.a(j16);
                    }
                    com.tencent.mm.plugin.scanner.model.g gVar2 = cVar.f394006i;
                    if (gVar2 != null) {
                        gVar2.a(j16);
                    }
                }
                com.tencent.mm.plugin.scanner.model.l2.b(i, false, System.currentTimeMillis(), true);
                baseScanUI.g7();
            }
        };
        ScanUIRectView scanUIRectView2 = this.f149826f;
        if (scanUIRectView2 != null && (baseScanMaskView = scanUIRectView2.f150055r) != null) {
            baseScanMaskView.s(true, anonymousClass40);
        }
        jn3.g gVar = jn3.g.f281459j;
        jn3.f fVar = this.L1;
        gVar.getClass();
        com.tencent.mm.plugin.scanner.model.h1.m(new jn3.b(gVar, strB3, iA, 2, fVar, jCurrentTimeMillis32));
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        boolean z16;
        an3.j0 j0Var = this.f149841s;
        if (j0Var != null && j0Var.w()) {
            this.f149841s.dismiss();
            return;
        }
        com.tencent.mm.plugin.scanner.model.w1 w1Var = this.V;
        if (w1Var == null || !w1Var.f149747e) {
            z16 = false;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "cancelLoading", null);
            com.tencent.mm.plugin.scanner.view.r rVar = w1Var.f149748f;
            if (rVar != null) {
                rVar.a(null);
            }
            w1Var.f149748f = null;
            w1Var.a(false, false);
            z16 = true;
        }
        if (z16) {
            if (a7()) {
                return;
            }
            g7();
        } else {
            if (a7()) {
                return;
            }
            ScanProductMaskDecorView scanProductMaskDecorView = this.f149828h;
            if (scanProductMaskDecorView == null || !scanProductMaskDecorView.c()) {
                if (this.C == 12) {
                    b7(false);
                }
                e7();
                T6();
            }
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "screen orientation %d", Integer.valueOf(configuration.orientation));
    }

    /* JADX WARN: Removed duplicated region for block: B:327:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0596  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0638  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x06c5  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x074b  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x074e  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x0755  */
    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r24) throws java.lang.IllegalAccessException, java.lang.InstantiationException {
        /*
            Method dump skipped, instructions count: 1934
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.ui.BaseScanUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "ScanUI.onDestroy", null);
        super.onDestroy();
        this.B1.a(com.tencent.wechat.aff.iam_scan.q.ScanPageDestroy);
        in3.b bVar = in3.b.f271230a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanCrashManager", "exitScanUI", null);
        r4 r4Var = in3.b.f271232c;
        if (r4Var != null) {
            ((r4) r4Var.putBoolean("key_last_enter_will_crash", false)).remove("key_last_enter");
        }
        this.Q1.dead();
        wn3.j jVar = this.f149845u;
        if (jVar != null) {
            jVar.destroy();
        }
        ScanUIRectView scanUIRectView = this.f149826f;
        if (scanUIRectView != null) {
            scanUIRectView.s();
        }
        an3.j0 j0Var = this.f149841s;
        if (j0Var != null && j0Var.w()) {
            this.f149841s.dismiss();
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f149839r;
        if (i1Var != null && i1Var.i()) {
            this.f149839r.t();
        }
        d7(2);
        com.tencent.mm.plugin.scanner.model.o0.f149674b = false;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        BaseBoxDialogView baseBoxDialogView;
        super.onPause();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "ScanUI.onPause needPauseScan: %b", Boolean.valueOf(this.S));
        ji1.h0.b();
        ScanUIRectView scanUIRectView = this.f149826f;
        if (scanUIRectView != null) {
            scanUIRectView.e();
            if (this.S) {
                this.f149826f.j();
            }
        }
        if (this.X.f60190d == 0) {
            c7(false, false);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!(((gc5.x) ((oh5.n) gc5.k0.f237391b).getValue()) == gc5.x.f237459d)) {
            gc5.d0.F.a();
            gc5.g0.P.b(jCurrentTimeMillis);
        }
        ji1.h0.b();
        an3.j0 j0Var = this.f149841s;
        if (j0Var != null && (baseBoxDialogView = j0Var.f4676q) != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseBoxDialogView", "onPause set canMeasured false", null);
            baseBoxDialogView.f149343J = false;
        }
        com.tencent.mm.plugin.scanner.model.l2.A(this.f149848v1, this.R);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "summerper onRequestPermissionsResult requestCode[%d],grantResults len[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr.length), Long.valueOf(Thread.currentThread().getId()));
        if (i16 != 16) {
            if (i16 != 26) {
                return;
            }
            if (iArr.length <= 0 || iArr[0] != -1) {
                ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Qd(this, new di5.a() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI$$c
                    @Override // di5.a
                    public final Object invoke() {
                        int i17 = BaseScanUI.R1;
                        this.f149861d.finish();
                        return null;
                    }
                }, true);
                return;
            } else if (s3.h.e(this, "android.permission.RECORD_AUDIO")) {
                finish();
                return;
            } else {
                tw4.e1.t(this, getString(R.string.yo), getString(R.string.wq), new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI$$a
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i17) {
                        int i18 = BaseScanUI.R1;
                        BaseScanUI baseScanUI = this.f149859d;
                        baseScanUI.getClass();
                        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
                        pp4.u.g(baseScanUI);
                        baseScanUI.finish();
                    }
                }, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI$$b
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i17) {
                        int i18 = BaseScanUI.R1;
                        this.f149860d.finish();
                    }
                });
                return;
            }
        }
        int length = iArr.length;
        lc5.e eVar = this.B1;
        if (length > 0 && iArr[0] == -1) {
            this.f149857z = false;
            eVar.a(com.tencent.wechat.aff.iam_scan.q.CameraPermissionDeny);
            tw4.e1.B(this, getString(R.string.hh8), getString(R.string.hht), getString(R.string.g6z), getString(R.string.sg), false, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.36
                public AnonymousClass36() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i162) {
                    h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
                    BaseScanUI baseScanUI = BaseScanUI.this;
                    AppCompatActivity context = baseScanUI.getContext();
                    ((g70.f) jVar).getClass();
                    pp4.u.g(context);
                    baseScanUI.f149857z = true;
                    baseScanUI.finish();
                }
            }, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.37
                public AnonymousClass37() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i162) {
                    BaseScanUI baseScanUI = BaseScanUI.this;
                    baseScanUI.f149857z = true;
                    baseScanUI.finish();
                }
            });
        } else {
            if (iArr.length <= 0 || iArr[0] != 0) {
                return;
            }
            eVar.a(com.tencent.wechat.aff.iam_scan.q.CameraPermissionAllow);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x005c  */
    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onResume() {
        /*
            r10 = this;
            super.onResume()
            boolean r0 = r10.S
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "ScanUI.onResume needPauseScan: %b"
            java.lang.String r2 = "MicroMsg.ScanUI"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r0)
            r0 = 1
            ji1.h0.a(r0, r0, r0)
            boolean r1 = r10.f149857z
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r3 = "should check camera %s"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r1)
            boolean r1 = r10.f149857z
            if (r1 == 0) goto L5c
            java.lang.Class<h70.j> r1 = h70.j.class
            bv4.m r1 = bv4.n0.c(r1)
            h70.j r1 = (h70.j) r1
            g70.f r1 = (g70.f) r1
            r1.getClass()
            r1 = 0
            java.lang.String r3 = "android.permission.CAMERA"
            r4 = 16
            boolean r1 = pp4.u.a(r10, r3, r4, r1, r1)
            com.tencent.mm.plugin.scanner.ui.ScanUIRectView r3 = r10.f149826f
            if (r3 == 0) goto L48
            r3.R = r1
        L48:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r1)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r4 = "summerper checkPermission checkCamera[%b]"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r4, r3)
            if (r1 != 0) goto L5c
            r1 = 0
            r10.A = r1
            goto L5d
        L5c:
            r1 = r0
        L5d:
            if (r1 == 0) goto Ld8
            boolean r1 = r10.A
            com.tencent.mm.plugin.scanner.model.l2 r3 = com.tencent.mm.plugin.scanner.model.l2.f149650a
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r1)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r4 = "MicroMsg.ScanReporter"
            java.lang.String r5 = "setCameraPermission: %b"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r5, r3)
            com.tencent.mm.plugin.scanner.model.l2.f149657h = r1
            boolean r1 = yn.e.d()
            if (r1 != 0) goto La7
            r1 = 2131773054(0x7f10467e, float:1.9177485E38)
            java.lang.String r3 = r10.getString(r1)
            r1 = 2131773094(0x7f1046a6, float:1.9177566E38)
            java.lang.String r4 = r10.getString(r1)
            r1 = 2131770147(0x7f103b23, float:1.9171589E38)
            java.lang.String r5 = r10.getString(r1)
            r1 = 2131756005(0x7f1003e5, float:1.9142905E38)
            java.lang.String r6 = r10.getString(r1)
            r7 = 0
            com.tencent.mm.plugin.scanner.ui.BaseScanUI$34 r8 = new com.tencent.mm.plugin.scanner.ui.BaseScanUI$34
            r8.<init>()
            com.tencent.mm.plugin.scanner.ui.BaseScanUI$35 r9 = new com.tencent.mm.plugin.scanner.ui.BaseScanUI$35
            r9.<init>()
            r2 = r10
            tw4.e1.B(r2, r3, r4, r5, r6, r7, r8, r9)
            goto Ld8
        La7:
            boolean r1 = r10.S
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r3 = "onResumeAfterChkPermission needPauseScan: %b"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r1)
            boolean r1 = r10.S
            if (r1 != 0) goto Lc7
            com.tencent.mm.plugin.scanner.ui.ScanUIRectView r1 = r10.f149826f
            r1.f()
            com.tencent.mm.plugin.scanner.ui.component.ScanUITopOpButtonComponent r1 = r10.f149837q
            r1.a(r0)
            r10.k7(r0)
        Lc7:
            rg0.y r1 = rg0.j1.n()
            com.tencent.mm.network.s0 r2 = r10.O1
            r1.a(r2)
            r10.q7()
            com.tencent.mm.sdk.event.IListener r1 = r10.P1
            r1.alive()
        Ld8:
            android.view.Window r1 = r10.getWindow()
            r2 = 128(0x80, float:1.8E-43)
            r1.addFlags(r2)
            an3.j0 r1 = r10.f149841s
            if (r1 == 0) goto Leb
            com.tencent.mm.plugin.scanner.box.BaseBoxDialogView r1 = r1.f4676q
            if (r1 == 0) goto Leb
            r1.f149343J = r0
        Leb:
            com.tencent.mm.autogen.events.FinderLivePauseActionEvent r1 = new com.tencent.mm.autogen.events.FinderLivePauseActionEvent
            r1.<init>()
            dl.sb r2 = r1.f51634g
            r2.f214082a = r0
            r1.e()
            com.tencent.mm.sdk.platformtools.r4 r0 = hn3.a.f263431a
            go3.a2 r0 = go3.a2.f254818a
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.z.f182616a
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.ui.BaseScanUI.onResume():void");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "onStart()", null);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "onStop()", null);
        ScanUIRectView scanUIRectView = this.f149826f;
        if (scanUIRectView != null) {
            scanUIRectView.x();
        }
        this.f149827g.a();
        rg0.j1.n().d(this.O1);
        this.P1.dead();
        getWindow().clearFlags(128);
        FinderLivePauseActionEvent finderLivePauseActionEvent = new FinderLivePauseActionEvent();
        finderLivePauseActionEvent.f51634g.f214082a = false;
        finderLivePauseActionEvent.e();
        if (finderLivePauseActionEvent.f51635h.f214150a) {
            finish();
        }
    }

    public void p7(int i16) {
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator listener;
        k7(true);
        this.S = false;
        if (i16 != 12 || this.V == null) {
            return;
        }
        this.f149837q.b(false, null);
        ScanSharedMaskView scanSharedMaskView = this.f149831m;
        if (scanSharedMaskView != null) {
            scanSharedMaskView.a(true, null);
        }
        com.tencent.mm.plugin.scanner.model.w1 w1Var = this.V;
        AnonymousClass41 anonymousClass41 = new AnimatorListenerAdapter() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.41

            /* renamed from: d */
            public final /* synthetic */ int f149918d;

            public AnonymousClass41(int i162) {
                i = i162;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                BaseScanUI.this.f149849w.d(i, 4);
            }
        };
        ScanInfoMaskView scanInfoMaskView = w1Var.f149746d;
        if (scanInfoMaskView != null) {
            View view = scanInfoMaskView.f150372h;
            if (view == null) {
                kotlin.jvm.internal.o.o("infoLayout");
                throw null;
            }
            if (view.getVisibility() == 0) {
                View view2 = scanInfoMaskView.f150370f;
                if (view2 == null) {
                    kotlin.jvm.internal.o.o("loadingLayout");
                    throw null;
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ui/widget/ScanInfoMaskView", "animateSwitch", "(Landroid/animation/AnimatorListenerAdapter;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/scanner/ui/widget/ScanInfoMaskView", "animateSwitch", "(Landroid/animation/AnimatorListenerAdapter;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view3 = scanInfoMaskView.f150372h;
                if (view3 == null) {
                    kotlin.jvm.internal.o.o("infoLayout");
                    throw null;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Float.valueOf(1.0f));
                Collections.reverse(arrayList2);
                ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/scanner/ui/widget/ScanInfoMaskView", "animateViewAlpha", "(Landroid/view/View;ZJLandroid/animation/AnimatorListenerAdapter;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view3.setAlpha(((Float) arrayList2.get(0)).floatValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/scanner/ui/widget/ScanInfoMaskView", "animateViewAlpha", "(Landroid/view/View;ZJLandroid/animation/AnimatorListenerAdapter;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanInfoMaskView", "animateViewAlpha view: %s, show: %b", view3, Boolean.FALSE);
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view3.animate();
                if (viewPropertyAnimatorAnimate != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(150L)) != null && (listener = duration.setListener(new fo3.p0(view3, false, anonymousClass41))) != null) {
                    listener.start();
                }
            }
        }
        rd5.u0 u0Var = rd5.t0.f344539d;
        AnonymousClass42 anonymousClass42 = new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.42

            /* renamed from: com.tencent.mm.plugin.scanner.ui.BaseScanUI$42$1 */
            class AnonymousClass1 extends AnimatorListenerAdapter {
                public AnonymousClass1() {
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    BaseScanUI baseScanUI2 = BaseScanUI.this;
                    int i16 = BaseScanUI.R1;
                    baseScanUI2.i7(true);
                    ScanUIRectView scanUIRectView = baseScanUI2.f149826f;
                    if (scanUIRectView != null) {
                        scanUIRectView.setIgnorePreviewFrame(false);
                        baseScanUI2.f149826f.k(0L);
                    }
                }
            }

            public AnonymousClass42() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ScanSharedMaskView scanSharedMaskView2;
                BaseScanUI baseScanUI = BaseScanUI.this;
                if (baseScanUI.W && (scanSharedMaskView2 = baseScanUI.f149831m) != null) {
                    baseScanUI.W = false;
                    scanSharedMaskView2.a(false, new AnimatorListenerAdapter() { // from class: com.tencent.mm.plugin.scanner.ui.BaseScanUI.42.1
                        public AnonymousClass1() {
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator) {
                            super.onAnimationEnd(animator);
                            BaseScanUI baseScanUI2 = BaseScanUI.this;
                            int i162 = BaseScanUI.R1;
                            baseScanUI2.i7(true);
                            ScanUIRectView scanUIRectView = baseScanUI2.f149826f;
                            if (scanUIRectView != null) {
                                scanUIRectView.setIgnorePreviewFrame(false);
                                baseScanUI2.f149826f.k(0L);
                            }
                        }
                    });
                    return;
                }
                baseScanUI.i7(true);
                ScanUIRectView scanUIRectView = baseScanUI.f149826f;
                if (scanUIRectView != null) {
                    scanUIRectView.setIgnorePreviewFrame(false);
                    baseScanUI.f149826f.k(0L);
                }
            }
        };
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(anonymousClass42, 1000L, false);
    }

    public final void q7() {
        if (this.f149852x0) {
            r4 r4Var = com.tencent.mm.plugin.scanner.model.h1.f149567i;
            boolean z16 = r4Var != null ? r4Var.getBoolean("scan_config_disable_scan_product", false) : false;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanFastFocusEngineManager", "disableScanProductInMergeMode: " + z16, null);
            if (this.F) {
                this.f149855y0 = z16 || this.f149835p0;
            } else {
                this.f149855y0 = true;
            }
            ScanUIRectView scanUIRectView = this.f149826f;
            if (scanUIRectView != null) {
                scanUIRectView.setDisableScanProductInMergeMode(this.f149855y0);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "updateDisableScanProductInMergeMode config: %s, current: %s, currentNetwork: %s, willCrash: %s", Boolean.valueOf(z16), Boolean.valueOf(this.f149855y0), Boolean.valueOf(this.F), Boolean.valueOf(this.f149835p0));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void r7() {
        /*
            r5 = this;
            com.tencent.mm.plugin.scanner.ui.component.ScanUITopOpButtonComponent r0 = r5.f149837q
            boolean r1 = r5.X6()
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L1d
            int r1 = r5.C
            r4 = 12
            if (r1 != r4) goto L12
            r4 = r2
            goto L13
        L12:
            r4 = r3
        L13:
            if (r4 != 0) goto L1d
            r4 = 3
            if (r1 != r4) goto L1a
            r1 = r2
            goto L1b
        L1a:
            r1 = r3
        L1b:
            if (r1 == 0) goto L26
        L1d:
            boolean r1 = r5.L
            if (r1 != 0) goto L26
            boolean r1 = r5.Q
            if (r1 != 0) goto L26
            goto L27
        L26:
            r2 = r3
        L27:
            r0.setShowMoreButton(r2)
            com.tencent.mm.plugin.scanner.ui.component.ScanUITopOpButtonComponent r0 = r5.f149837q
            com.tencent.mm.plugin.scanner.ui.BaseScanUI$24 r1 = new com.tencent.mm.plugin.scanner.ui.BaseScanUI$24
            r1.<init>()
            r0.setOnMoreClickListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.scanner.ui.BaseScanUI.r7():void");
    }

    @Override // wn3.i
    public void x() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanUI", "finishUI", null);
        finish();
        overridePendingTransition(0, 0);
    }
}
