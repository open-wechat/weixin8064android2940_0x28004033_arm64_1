package com.tencent.mm.plugin.scanner.ui;

import android.animation.ValueAnimator;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.graphics.YuvImage;
import android.hardware.Camera;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.PlayScanTranslateAnimEvent;
import com.tencent.mm.autogen.mmdata.rpt.OCRTranslateReportStruct;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.MMTextureView;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.tools.MMGestureGallery;
import com.tencent.mm.vfs.w6;
import gl.s9;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

@tw4.a(3)
/* loaded from: classes11.dex */
public class ScanTranslationCaptureUI extends MMActivity implements TextureView.SurfaceTextureListener, Camera.PreviewCallback, com.tencent.mm.modelbase.u0, go3.o2 {
    public static final /* synthetic */ int T = 0;
    public x2 A;
    public MMGestureGallery B;
    public ValueAnimator D;
    public ValueAnimator E;
    public View F;
    public int G;
    public int H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public String f150003J;
    public boolean K;

    /* renamed from: e, reason: collision with root package name */
    public MMTextureView f150004e;

    /* renamed from: f, reason: collision with root package name */
    public SurfaceTexture f150005f;

    /* renamed from: g, reason: collision with root package name */
    public dn3.a f150006g;

    /* renamed from: h, reason: collision with root package name */
    public View f150007h;

    /* renamed from: i, reason: collision with root package name */
    public View f150008i;

    /* renamed from: m, reason: collision with root package name */
    public View f150009m;

    /* renamed from: n, reason: collision with root package name */
    public View f150010n;

    /* renamed from: o, reason: collision with root package name */
    public View f150011o;

    /* renamed from: p, reason: collision with root package name */
    public ImageView f150012p;

    /* renamed from: q, reason: collision with root package name */
    public View f150013q;

    /* renamed from: r, reason: collision with root package name */
    public View f150014r;

    /* renamed from: s, reason: collision with root package name */
    public View f150015s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f150016t;

    /* renamed from: u, reason: collision with root package name */
    public ImageView f150017u;

    /* renamed from: v, reason: collision with root package name */
    public Bitmap f150018v;

    /* renamed from: w, reason: collision with root package name */
    public Bitmap f150019w;

    /* renamed from: x, reason: collision with root package name */
    public String f150020x;

    /* renamed from: y, reason: collision with root package name */
    public String f150021y;

    /* renamed from: z, reason: collision with root package name */
    public String f150022z;
    public boolean C = true;
    public int L = 0;
    public int M = 0;
    public int N = 0;
    public final OCRTranslateReportStruct P = new OCRTranslateReportStruct();
    public final long[] Q = new long[2];
    public final IListener R = new IListener<PlayScanTranslateAnimEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.scanner.ui.ScanTranslationCaptureUI.1
        {
            this.__eventId = 352096572;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            Bitmap bitmapF;
            if (((PlayScanTranslateAnimEvent) iEvent).f51965g.f213599a != 2) {
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationCaptureUI", "receive play open translate anim event", null);
            ScanTranslationCaptureUI scanTranslationCaptureUI = ScanTranslationCaptureUI.this;
            String stringExtra = scanTranslationCaptureUI.getIntent().getStringExtra("key_first_background");
            if (!x8.K0(stringExtra) && (bitmapF = com.tencent.mm.sdk.platformtools.x.F(stringExtra, new BitmapFactory.Options())) != null) {
                scanTranslationCaptureUI.B.setVisibility(0);
                scanTranslationCaptureUI.T6(bitmapF);
                w6.h(stringExtra);
            }
            View view = scanTranslationCaptureUI.F;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ui/ScanTranslationCaptureUI$1", "callback", "(Lcom/tencent/mm/autogen/events/PlayScanTranslateAnimEvent;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/scanner/ui/ScanTranslationCaptureUI$1", "callback", "(Lcom/tencent/mm/autogen/events/PlayScanTranslateAnimEvent;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
            scanTranslationCaptureUI.E.start();
            scanTranslationCaptureUI.f150004e.setVisibility(0);
            scanTranslationCaptureUI.K = true;
            return true;
        }
    };
    public final com.tencent.mm.network.s0 S = new n2(this);

    public final void K6() {
        dn3.a aVar;
        Camera camera;
        try {
            try {
                if (this.f150006g.f422473c && (camera = (aVar = this.f150006g).f422471a) != null) {
                    camera.stopPreview();
                    aVar.f422473c = false;
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ScanTranslationCaptureUI", e16.getMessage(), null);
            }
            this.f150006g.a();
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ScanTranslationCaptureUI", e17.getMessage(), null);
        }
    }

    public final void L0() throws Throwable {
        dn3.a aVar;
        Camera camera;
        try {
            if (this.f150006g.f422473c && (camera = (aVar = this.f150006g).f422471a) != null) {
                camera.stopPreview();
                aVar.f422473c = false;
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ScanTranslationCaptureUI", e16.getMessage(), null);
        }
        if (rg0.j1.d().o() != 6 && rg0.j1.d().o() != 4) {
            tw4.e1.r(this, getString(R.string.i_o), "");
            L6();
            return;
        }
        this.P.f56828f = 2L;
        this.H = (int) ((nt0.w1.s().hashCode() + System.currentTimeMillis()) & (-1));
        this.I = 1;
        showTitleView();
        U6();
        S6();
        if (this.f150003J.equalsIgnoreCase("zh_CN")) {
            this.f150012p.setImageResource(R.raw.translation_result_chinese);
        } else {
            this.f150012p.setImageResource(R.raw.translation_result_english);
        }
        View view = this.f150014r;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ui/ScanTranslationCaptureUI", "enterTranslateStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/scanner/ui/ScanTranslationCaptureUI", "enterTranslateStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f150015s;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/scanner/ui/ScanTranslationCaptureUI", "enterTranslateStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/scanner/ui/ScanTranslationCaptureUI", "enterTranslateStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f150011o;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/scanner/ui/ScanTranslationCaptureUI", "enterTranslateStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/scanner/ui/ScanTranslationCaptureUI", "enterTranslateStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f150017u.setVisibility(0);
        View view4 = this.f150010n;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/scanner/ui/ScanTranslationCaptureUI", "enterTranslateStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/scanner/ui/ScanTranslationCaptureUI", "enterTranslateStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.B.setVisibility(0);
        this.f150016t.setVisibility(8);
        this.D.setRepeatMode(1);
        this.D.setRepeatCount(-1);
        this.D.start();
        try {
            if (!x8.K0(this.f150020x) && this.f150018v != null) {
                this.f150022z = go3.m2.c(this.f150020x);
                String str = this.f150020x;
                int i16 = this.M;
                if (i16 == 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    com.tencent.mm.sdk.platformtools.x.z0(this.f150018v, 80, Bitmap.CompressFormat.JPEG, this.f150020x, false);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationCaptureUI", "save img cost %d", Integer.valueOf((int) (System.currentTimeMillis() - jCurrentTimeMillis)));
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationCaptureUI", "fileSize %d", Long.valueOf(w6.l(this.f150020x)));
                } else if (i16 == 1) {
                    s9 s9VarX0 = ((com.tencent.mm.plugin.scanner.p0) bv4.n0.c(com.tencent.mm.plugin.scanner.p0.class)).Ka().x0(com.tencent.mm.sdk.platformtools.z2.a(this.f150020x + w6.m(this.f150020x)));
                    if (s9VarX0 != null) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationCaptureUI", "already has translation result", null);
                        String str2 = s9VarX0.field_resultFile;
                        this.f150021y = str2;
                        Bitmap bitmapF = com.tencent.mm.sdk.platformtools.x.F(str2, new BitmapFactory.Options());
                        this.f150019w = bitmapF;
                        if (bitmapF != null) {
                            com.tencent.mm.sdk.platformtools.x3.i(new w1(this), 500L);
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ScanTranslationCaptureUI", "can not find old translation result!", null);
                        }
                    }
                    if (this.N != 0) {
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        String strDa = ((com.tencent.mm.plugin.scanner.t0) ((com.tencent.mm.plugin.scanner.z) bv4.n0.c(com.tencent.mm.plugin.scanner.z.class))).da("jpg");
                        com.tencent.mm.sdk.platformtools.x.z0(this.f150018v, 80, Bitmap.CompressFormat.JPEG, strDa, false);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationCaptureUI", "save img cost %d", Integer.valueOf((int) (System.currentTimeMillis() - jCurrentTimeMillis2)));
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationCaptureUI", "fileSize %d", Long.valueOf(w6.l(strDa)));
                        str = strDa;
                    }
                }
                this.Q[1] = System.currentTimeMillis();
                go3.m2.a(this.f150022z, str, 2, new c2(this, str));
            }
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanTranslationCaptureUI", e17, "", new Object[0]);
        }
        rg0.j1.d().a(294, this);
    }

    public final void L6() {
        getWindow().addFlags(2097280);
        getWindow().getDecorView().setSystemUiVisibility(5894);
        try {
            if (this.f150005f == null || !this.f150006g.f422472b || this.f150006g.f422473c) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationCaptureUI", "can not start preview", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationCaptureUI", "start preview", null);
                this.f150006g.m(this.f150005f);
                this.f150008i.setEnabled(true);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ScanTranslationCaptureUI", e16.getMessage(), null);
            tw4.e1.F(this, getString(R.string.i_y), getString(R.string.f46545yv), false, new i2(this));
        }
        hideTitleView();
        this.Q[0] = System.currentTimeMillis();
        if (this.M == 0 && !x8.K0(this.f150020x)) {
            w6.h(this.f150020x);
        }
        this.I = 0;
        this.M = 0;
        this.f150020x = null;
        this.f150021y = null;
        this.f150018v = null;
        this.f150019w = null;
        this.N = 0;
        View view = this.f150014r;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ui/ScanTranslationCaptureUI", "enterPreviewStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/scanner/ui/ScanTranslationCaptureUI", "enterPreviewStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f150015s;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/scanner/ui/ScanTranslationCaptureUI", "enterPreviewStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/scanner/ui/ScanTranslationCaptureUI", "enterPreviewStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f150010n;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/scanner/ui/ScanTranslationCaptureUI", "enterPreviewStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/scanner/ui/ScanTranslationCaptureUI", "enterPreviewStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view4 = this.f150011o;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/scanner/ui/ScanTranslationCaptureUI", "enterPreviewStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/scanner/ui/ScanTranslationCaptureUI", "enterPreviewStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.B.setVisibility(8);
        this.f150004e.setVisibility(0);
        this.f150016t.setVisibility(0);
        this.f150017u.setVisibility(8);
        this.D.setRepeatMode(1);
        this.D.setRepeatCount(0);
        this.D.end();
        rg0.j1.d().s(294, this);
    }

    public final void M6() throws Resources.NotFoundException, IOException {
        U6();
        this.I = 3;
        View view = this.f150011o;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ui/ScanTranslationCaptureUI", "enterTranslateFinishStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/scanner/ui/ScanTranslationCaptureUI", "enterTranslateFinishStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (this.f150003J.equalsIgnoreCase("zh_CN")) {
            this.f150012p.setImageResource(R.drawable.f38933b81);
        } else {
            this.f150012p.setImageResource(R.drawable.f38935b83);
        }
        this.f150017u.setVisibility(8);
        this.D.setRepeatMode(1);
        this.D.setRepeatCount(0);
        this.D.end();
        if (this.M == 1 && x8.K0(this.f150021y)) {
            String strCa = ((com.tencent.mm.plugin.scanner.p0) bv4.n0.c(com.tencent.mm.plugin.scanner.p0.class)).Ca("jpg");
            this.f150021y = strCa;
            try {
                com.tencent.mm.sdk.platformtools.x.z0(this.f150019w, 80, Bitmap.CompressFormat.JPEG, strCa, false);
                com.tencent.mm.plugin.scanner.model.s2 s2Var = new com.tencent.mm.plugin.scanner.model.s2();
                s2Var.field_originMD5 = com.tencent.mm.sdk.platformtools.z2.a(this.f150020x + w6.m(this.f150020x));
                String str = this.f150021y;
                s2Var.field_resultFile = str;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationCaptureUI", "insert translate result %s", str);
                ((com.tencent.mm.plugin.scanner.p0) bv4.n0.c(com.tencent.mm.plugin.scanner.p0.class)).Ka().G0(s2Var);
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanTranslationCaptureUI", e16, "save translate result file error", new Object[0]);
            }
        }
    }

    public final void N6() {
        go3.p2 p2VarFa = ((com.tencent.mm.plugin.scanner.p0) bv4.n0.c(com.tencent.mm.plugin.scanner.p0.class)).Fa();
        p2VarFa.f255019a = 0;
        p2VarFa.f255020b = null;
        int i16 = this.I;
        if (i16 == 0) {
            if (this.K) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationCaptureUI", "is playing animation", null);
                return;
            }
            this.E.addListener(new d2(this));
            this.E.reverse();
            this.K = true;
            return;
        }
        if (i16 == 1 || i16 == 2 || i16 == 3) {
            OCRTranslateReportStruct oCRTranslateReportStruct = this.P;
            if (i16 == 1) {
                oCRTranslateReportStruct.f56831i = (int) (System.currentTimeMillis() - this.Q[1]);
            }
            if (oCRTranslateReportStruct.f56828f != 0) {
                oCRTranslateReportStruct.k();
            }
            L6();
        }
    }

    public final void O6() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationCaptureUI", "curState %d", Integer.valueOf(this.I));
        if (!this.f150006g.f422472b) {
            R6();
        }
        if (this.I == 0 && this.f150006g.f422472b) {
            L6();
        }
    }

    public final void P6() {
        if (yn.e.d()) {
            O6();
        } else {
            tw4.e1.D(this, getString(R.string.f46537yn), getString(R.string.f46468wr), getString(R.string.f46469ws), true, new e2(this));
        }
    }

    public final void Q6(String str) {
        OCRTranslateReportStruct oCRTranslateReportStruct = this.P;
        oCRTranslateReportStruct.f56828f = 5L;
        oCRTranslateReportStruct.f56831i = (int) (System.currentTimeMillis() - this.Q[1]);
        String string = getString(R.string.iaw);
        if (x8.K0(str)) {
            str = string;
        }
        tw4.e1.F(this, str, "", false, new m2(this));
    }

    public final void R6() {
        try {
            if (this.f150006g.f422472b) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f150006g.i(getWindowManager().getDefaultDisplay().getRotation());
            this.f150006g.n(new f2(this));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationCaptureUI", "open camera cost %s, failed count %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Integer.valueOf(this.L));
            this.f150006g.u();
            Rect rect = new Rect();
            getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
            this.f150006g.l(new Point(rect.width(), rect.height()));
            if (this.I == 0) {
                L6();
            }
            this.L = 0;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ScanTranslationCaptureUI", e16.getMessage(), null);
            int i16 = this.L + 1;
            this.L = i16;
            if (i16 >= 5) {
                tw4.e1.F(this, getString(R.string.i_y), getString(R.string.f46545yv), false, new i2(this));
            } else {
                com.tencent.mm.sdk.platformtools.x3.i(new g2(this), 30L);
            }
        }
    }

    public final void S6() {
        if (com.tencent.mm.sdk.platformtools.k2.d().equalsIgnoreCase("zh_CN")) {
            this.f150003J = com.tencent.mm.sdk.platformtools.k2.f(this);
        } else {
            this.f150003J = com.tencent.mm.sdk.platformtools.k2.f(this);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationCaptureUI", "targetLang %s", this.f150003J);
    }

    public final void T6(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        x2 x2Var = this.A;
        x2Var.f150444d = bitmap;
        x2Var.notifyDataSetChanged();
    }

    public final void U6() throws Resources.NotFoundException {
        getController().F0(getResources().getColor(R.color.a9e));
        getWindow().getDecorView().setSystemUiVisibility(1796);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45436ci1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        View viewFindViewById = findViewById(R.id.m7j);
        this.F = viewFindViewById;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ui/ScanTranslationCaptureUI", "initView", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewFindViewById.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/scanner/ui/ScanTranslationCaptureUI", "initView", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        MMTextureView mMTextureView = (MMTextureView) findViewById(R.id.oja);
        this.f150004e = mMTextureView;
        mMTextureView.setOpaque(false);
        this.f150004e.setSurfaceTextureListener(this);
        this.B = (MMGestureGallery) findViewById(R.id.ojc);
        x2 x2Var = new x2(this, null);
        this.A = x2Var;
        this.B.setAdapter((SpinnerAdapter) x2Var);
        this.f150010n = findViewById(R.id.b6k);
        View viewFindViewById2 = findViewById(R.id.ma7);
        this.f150007h = viewFindViewById2;
        viewFindViewById2.setOnClickListener(new o2(this));
        View viewFindViewById3 = findViewById(R.id.m_b);
        this.f150008i = viewFindViewById3;
        viewFindViewById3.setOnClickListener(new p2(this));
        this.f150008i.setEnabled(false);
        this.f150016t = (TextView) findViewById(R.id.m_c);
        View viewFindViewById4 = findViewById(R.id.ma8);
        this.f150009m = viewFindViewById4;
        viewFindViewById4.setOnClickListener(new q2(this));
        View viewFindViewById5 = findViewById(R.id.m9v);
        this.f150011o = viewFindViewById5;
        ImageView imageView = (ImageView) viewFindViewById5.findViewById(R.id.ojh);
        this.f150012p = imageView;
        imageView.setOnClickListener(new r2(this));
        this.f150014r = findViewById(R.id.ojg);
        this.f150015s = findViewById(R.id.oj_);
        hideTitleView();
        setMMTitle(R.string.i9e);
        setActionbarColor(getResources().getColor(R.color.a9e));
        this.f150017u = (ImageView) findViewById(R.id.m_h);
        View viewFindViewById6 = this.f150011o.findViewById(R.id.ojb);
        this.f150013q = viewFindViewById6;
        viewFindViewById6.setOnClickListener(new u2(this));
        setBackBtn(new v2(this));
        this.G = getWindowManager().getDefaultDisplay().getHeight();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.D = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addListener(new w2(this));
        this.D.addUpdateListener(new r1(this));
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f150011o.getLayoutParams();
        layoutParams.bottomMargin += oj.j(this);
        this.f150011o.setLayoutParams(layoutParams);
        this.D.setDuration(5000L);
        tw4.f.c(this, null);
        this.F.setOnTouchListener(new t1(this));
        S6();
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.E = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.addUpdateListener(new u1(this));
        this.E.addListener(new v1(this));
        this.E.setDuration(300L);
        PlayScanTranslateAnimEvent playScanTranslateAnimEvent = new PlayScanTranslateAnimEvent();
        playScanTranslateAnimEvent.f51965g.f213599a = 1;
        playScanTranslateAnimEvent.e();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws Throwable {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 561 && i17 == -1) {
            String strB = com.tencent.mm.ui.tools.p0.b(this, intent, py2.a.a());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationCaptureUI", "select: [%s]", strB);
            if (x8.K0(strB)) {
                return;
            }
            this.f150020x = strB;
            this.M = 1;
            this.P.f56826d = 2L;
            int orientationInDegree = Exif.fromFile(strB).getOrientationInDegree();
            this.N = orientationInDegree;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationCaptureUI", "degree %s", Integer.valueOf(orientationInDegree));
            Bitmap bitmapG = com.tencent.mm.sdk.platformtools.x.G(strB);
            if (bitmapG != null) {
                this.f150018v = com.tencent.mm.sdk.platformtools.x.s0(bitmapG, this.N);
                L0();
                T6(this.f150018v);
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        customfixStatusbar(true);
        super.onCreate(bundle);
        this.f150006g = new dn3.a();
        initView();
        this.R.alive();
        this.P.f56826d = 3L;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.E.removeAllUpdateListeners();
        this.D.removeAllUpdateListeners();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        N6();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ji1.h0.b();
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) throws Throwable {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationCaptureUI", "get preview frame success, length %d", Integer.valueOf(bArr.length));
        try {
            if (bArr.length > 0) {
                this.f150018v = null;
                long jCurrentTimeMillis = System.currentTimeMillis();
                Point point = this.f150006g.f422474d;
                YuvImage yuvImage = new YuvImage(bArr, 17, point.x, point.y, null);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                yuvImage.compressToJpeg(new Rect(0, 0, point.x, point.y), 100, byteArrayOutputStream);
                Bitmap bitmapC = com.tencent.mm.sdk.platformtools.x.C(byteArrayOutputStream.toByteArray());
                int iCurrentTimeMillis = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
                if (bitmapC != null) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    this.f150018v = com.tencent.mm.sdk.platformtools.x.s0(bitmapC, this.f150006g.f422479i);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationCaptureUI", "decode cost %d, rotate cost %d", Integer.valueOf(iCurrentTimeMillis), Integer.valueOf((int) (System.currentTimeMillis() - jCurrentTimeMillis2)));
                    if (this.f150018v != null) {
                        this.f150020x = ((com.tencent.mm.plugin.scanner.t0) ((com.tencent.mm.plugin.scanner.z) bv4.n0.c(com.tencent.mm.plugin.scanner.z.class))).aa("jpg");
                        L0();
                        T6(this.f150018v);
                    }
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanTranslationCaptureUI", e16, "", new Object[0]);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationCaptureUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationCaptureUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 != 16) {
            return;
        }
        if (iArr.length > 0 && iArr[0] == 0) {
            P6();
        } else {
            this.C = false;
            tw4.e1.B(this, getString(R.string.hh8), getString(R.string.hht), getString(R.string.g6z), getString(R.string.f46319sg), false, new j2(this), new k2(this));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ji1.h0.a(true, true, true);
        getWindow().addFlags(2097280);
        getWindow().getDecorView().setSystemUiVisibility(5894);
        rg0.j1.d().a(294, this);
        rg0.j1.n().a(this.S);
        if (!this.C) {
            O6();
            return;
        }
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        boolean zA = pp4.u.a(this, "android.permission.CAMERA", 16, null, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationCaptureUI", "summerper checkPermission checkCamera[%b]", Boolean.valueOf(zA));
        if (zA) {
            P6();
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationCaptureUI", "errType %s, errCode %s, errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (i16 != 0 || i17 != 0) {
            Q6(str);
            return;
        }
        com.tencent.mm.plugin.scanner.model.j0 j0Var = (com.tencent.mm.plugin.scanner.model.j0) n1Var;
        List list = j0Var.f149611g;
        if (list == null || j0Var.f149612h != this.H) {
            return;
        }
        long jCurrentTimeMillis = (int) (System.currentTimeMillis() - j0Var.f149613i);
        OCRTranslateReportStruct oCRTranslateReportStruct = this.P;
        oCRTranslateReportStruct.f56830h = jCurrentTimeMillis;
        LinkedList linkedList = (LinkedList) list;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationCaptureUI", "angle %f, translationInfos length %d", Float.valueOf(j0Var.K()), Integer.valueOf(linkedList.size()));
        if (linkedList.size() <= 0) {
            oCRTranslateReportStruct.f56831i = (int) (System.currentTimeMillis() - this.Q[1]);
            tw4.e1.F(this, getString(R.string.iaw), "", false, new l2(this));
            return;
        }
        oCRTranslateReportStruct.f56828f = 1L;
        ((com.tencent.mm.plugin.scanner.p0) bv4.n0.c(com.tencent.mm.plugin.scanner.p0.class)).Fa().e(this.H, list, j0Var.K(), this.f150018v, this);
        if (x8.K0(j0Var.L())) {
            return;
        }
        this.f150003J = j0Var.L();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        K6();
        rg0.j1.d().s(294, this);
        this.R.dead();
        rg0.j1.n().d(this.S);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationCaptureUI", "surface texture available", null);
        this.f150004e.C();
        this.f150005f = surfaceTexture;
        if (!this.C) {
            if (this.f150006g.f422472b) {
                L6();
                return;
            } else {
                R6();
                return;
            }
        }
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        boolean zA = pp4.u.a(this, "android.permission.CAMERA", 16, null, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationCaptureUI", "summerper checkPermission checkCamera[%b]", Boolean.valueOf(zA));
        if (zA) {
            P6();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // go3.o2
    public void q5(final int i16, final Bitmap bitmap) {
        ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.scanner.ui.ScanTranslationCaptureUI$$a
            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException, IOException {
                int i17 = ScanTranslationCaptureUI.T;
                ScanTranslationCaptureUI scanTranslationCaptureUI = this.f150023d;
                scanTranslationCaptureUI.getClass();
                StringBuilder sb6 = new StringBuilder("drawTranslationResult() called with: session = [");
                int i18 = i16;
                sb6.append(i18);
                sb6.append("], newBitmap = [");
                Bitmap bitmap2 = bitmap;
                sb6.append(bitmap2);
                sb6.append("]");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationCaptureUI", sb6.toString(), null);
                if (i18 == scanTranslationCaptureUI.H) {
                    scanTranslationCaptureUI.P.f56831i = (int) (System.currentTimeMillis() - scanTranslationCaptureUI.Q[1]);
                    if (bitmap2 == null) {
                        scanTranslationCaptureUI.Q6(null);
                        return;
                    }
                    scanTranslationCaptureUI.f150019w = bitmap2;
                    scanTranslationCaptureUI.M6();
                    scanTranslationCaptureUI.T6(scanTranslationCaptureUI.f150019w);
                }
            }
        });
    }
}
