package com.tencent.mm.plugin.scanner.ui;

import android.animation.ValueAnimator;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SpinnerAdapter;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ChangeTranslateLanguageEvent;
import com.tencent.mm.autogen.mmdata.rpt.OCRTranslateReportStruct;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.feature.setting.api.SettingsTranslateLanguageRequest;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.tools.MMGestureGallery;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.vfs.w6;
import gl.s9;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;

@tw4.a(3)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0006B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/scanner/ui/ScanTranslationResultUI;", "Lcom/tencent/mm/ui/MMActivity;", "Lcom/tencent/mm/modelbase/u0;", "Lgo3/o2;", "<init>", "()V", "com/tencent/mm/plugin/scanner/ui/y2", "scan-translation_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class ScanTranslationResultUI extends MMActivity implements com.tencent.mm.modelbase.u0, go3.o2 {
    public static final /* synthetic */ int H = 0;
    public String A;
    public int B;
    public int C;
    public SettingsTranslateLanguageRequest F;
    public final IListener G;

    /* renamed from: e, reason: collision with root package name */
    public View f150027e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f150028f;

    /* renamed from: g, reason: collision with root package name */
    public View f150029g;

    /* renamed from: h, reason: collision with root package name */
    public View f150030h;

    /* renamed from: i, reason: collision with root package name */
    public View f150031i;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f150032m;

    /* renamed from: n, reason: collision with root package name */
    public View f150033n;

    /* renamed from: o, reason: collision with root package name */
    public MMGestureGallery f150034o;

    /* renamed from: p, reason: collision with root package name */
    public y2 f150035p;

    /* renamed from: r, reason: collision with root package name */
    public Bitmap f150037r;

    /* renamed from: s, reason: collision with root package name */
    public Bitmap f150038s;

    /* renamed from: t, reason: collision with root package name */
    public String f150039t;

    /* renamed from: u, reason: collision with root package name */
    public String f150040u;

    /* renamed from: v, reason: collision with root package name */
    public String f150041v;

    /* renamed from: w, reason: collision with root package name */
    public com.tencent.mm.plugin.scanner.model.s2 f150042w;

    /* renamed from: x, reason: collision with root package name */
    public int f150043x;

    /* renamed from: y, reason: collision with root package name */
    public int f150044y;

    /* renamed from: q, reason: collision with root package name */
    public final ValueAnimator f150036q = new ValueAnimator();

    /* renamed from: z, reason: collision with root package name */
    public int f150045z = -1;
    public final OCRTranslateReportStruct D = new OCRTranslateReportStruct();
    public final long[] E = new long[2];

    public ScanTranslationResultUI() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.G = new IListener<ChangeTranslateLanguageEvent>(b0Var) { // from class: com.tencent.mm.plugin.scanner.ui.ScanTranslationResultUI$changeTransLangListener$1
            {
                this.__eventId = -348375692;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws Throwable {
                ChangeTranslateLanguageEvent event = (ChangeTranslateLanguageEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                ScanTranslationResultUI scanTranslationResultUI = this.f150046d;
                SettingsTranslateLanguageRequest settingsTranslateLanguageRequest = scanTranslationResultUI.F;
                String str = settingsTranslateLanguageRequest != null ? settingsTranslateLanguageRequest.f63859e : null;
                String str2 = scanTranslationResultUI.f150039t;
                String str3 = "ScanTranslationResultUI.SettingsRequestSessionId_" + str2;
                StringBuilder sb6 = new StringBuilder("changeTransLangListener, eventSessionId: ");
                dl.a2 a2Var = event.f51382g;
                sb6.append(a2Var.f212272a);
                sb6.append(", requestSessionId: ");
                sb6.append(str);
                sb6.append(", currentImgPath: ");
                sb6.append(str2);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationResultUI", sb6.toString(), null);
                if (str == null || !TextUtils.equals(str, a2Var.f212272a) || !TextUtils.equals(str, str3)) {
                    return false;
                }
                scanTranslationResultUI.F = null;
                scanTranslationResultUI.L0();
                return false;
            }
        };
    }

    public static final void K6(ScanTranslationResultUI scanTranslationResultUI) {
        int i16 = scanTranslationResultUI.f150045z;
        if (i16 == 3) {
            Bitmap bitmap = scanTranslationResultUI.f150037r;
            if (bitmap != null) {
                scanTranslationResultUI.Q6(bitmap);
            }
            String str = scanTranslationResultUI.A;
            if (str != null && wk5.i0.n(str, "zh_CN", false)) {
                ImageView imageView = scanTranslationResultUI.f150028f;
                if (imageView == null) {
                    kotlin.jvm.internal.o.o("viewSourceBtn");
                    throw null;
                }
                imageView.setImageResource(R.raw.translation_result_chinese_highlighted);
            } else {
                ImageView imageView2 = scanTranslationResultUI.f150028f;
                if (imageView2 == null) {
                    kotlin.jvm.internal.o.o("viewSourceBtn");
                    throw null;
                }
                imageView2.setImageResource(R.raw.translation_result_english_highlighted);
            }
            scanTranslationResultUI.f150045z = 2;
            scanTranslationResultUI.D.f56832j++;
            return;
        }
        if (i16 == 2) {
            Bitmap bitmap2 = scanTranslationResultUI.f150038s;
            if (bitmap2 != null) {
                scanTranslationResultUI.Q6(bitmap2);
            }
            String str2 = scanTranslationResultUI.A;
            if (str2 != null && wk5.i0.n(str2, "zh_CN", true)) {
                ImageView imageView3 = scanTranslationResultUI.f150028f;
                if (imageView3 == null) {
                    kotlin.jvm.internal.o.o("viewSourceBtn");
                    throw null;
                }
                imageView3.setImageResource(R.drawable.f38933b81);
            } else {
                ImageView imageView4 = scanTranslationResultUI.f150028f;
                if (imageView4 == null) {
                    kotlin.jvm.internal.o.o("viewSourceBtn");
                    throw null;
                }
                imageView4.setImageResource(R.drawable.f38935b83);
            }
            scanTranslationResultUI.f150045z = 3;
        }
    }

    public static final void L6(ScanTranslationResultUI scanTranslationResultUI) {
        scanTranslationResultUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationResultUI", "enterTranslateFinishStatus", null);
        scanTranslationResultUI.f150045z = 3;
        View view = scanTranslationResultUI.f150027e;
        if (view == null) {
            kotlin.jvm.internal.o.o("saveContainer");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ui/ScanTranslationResultUI", "enterTranslateFinishStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/scanner/ui/ScanTranslationResultUI", "enterTranslateFinishStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (wk5.i0.n(scanTranslationResultUI.A, "zh_CN", true)) {
            ImageView imageView = scanTranslationResultUI.f150028f;
            if (imageView == null) {
                kotlin.jvm.internal.o.o("viewSourceBtn");
                throw null;
            }
            imageView.setImageResource(R.drawable.f38933b81);
        } else {
            ImageView imageView2 = scanTranslationResultUI.f150028f;
            if (imageView2 == null) {
                kotlin.jvm.internal.o.o("viewSourceBtn");
                throw null;
            }
            imageView2.setImageResource(R.drawable.f38935b83);
        }
        ImageView imageView3 = scanTranslationResultUI.f150032m;
        if (imageView3 == null) {
            kotlin.jvm.internal.o.o("scanLine");
            throw null;
        }
        imageView3.setVisibility(8);
        scanTranslationResultUI.R6();
        if (scanTranslationResultUI.B == 1 && x8.K0(scanTranslationResultUI.f150040u)) {
            String strCa = ((com.tencent.mm.plugin.scanner.p0) bv4.n0.c(com.tencent.mm.plugin.scanner.p0.class)).Ca("jpg");
            scanTranslationResultUI.f150040u = strCa;
            try {
                com.tencent.mm.sdk.platformtools.x.z0(scanTranslationResultUI.f150038s, 80, Bitmap.CompressFormat.JPEG, strCa, false);
                com.tencent.mm.plugin.scanner.model.s2 s2Var = new com.tencent.mm.plugin.scanner.model.s2();
                s2Var.field_originMD5 = com.tencent.mm.sdk.platformtools.z2.a(scanTranslationResultUI.f150039t + w6.m(scanTranslationResultUI.f150039t));
                String str = scanTranslationResultUI.f150040u;
                s2Var.field_resultFile = str;
                com.tencent.mm.plugin.scanner.model.s2 s2Var2 = scanTranslationResultUI.f150042w;
                s2Var.field_originalImageFileId = s2Var2 != null ? s2Var2.field_originalImageFileId : null;
                s2Var.field_originalImageAesKey = s2Var2 != null ? s2Var2.field_originalImageAesKey : null;
                s2Var.field_resultImageFileId = s2Var2 != null ? s2Var2.field_resultImageFileId : null;
                s2Var.field_resultImageAesKey = s2Var2 != null ? s2Var2.field_resultImageAesKey : null;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationResultUI", "insert translate result %s", str);
                ((com.tencent.mm.plugin.scanner.p0) bv4.n0.c(com.tencent.mm.plugin.scanner.p0.class)).Ka().G0(s2Var);
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanTranslationResultUI", e16, "save translate result file error", new Object[0]);
            }
        }
    }

    public static final void M6(ScanTranslationResultUI scanTranslationResultUI) {
        int i16 = scanTranslationResultUI.f150045z;
        OCRTranslateReportStruct oCRTranslateReportStruct = scanTranslationResultUI.D;
        if (i16 == 2) {
            try {
                oCRTranslateReportStruct.f56834l = 1L;
                String str = scanTranslationResultUI.f150039t;
                if (str != null) {
                    ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).aa(scanTranslationResultUI.getContext(), str, new p3(scanTranslationResultUI));
                    return;
                }
                return;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanTranslationResultUI", e16, "copy to gallery error", new Object[0]);
                return;
            }
        }
        if (i16 == 3) {
            try {
                oCRTranslateReportStruct.f56833k = 1L;
                if (scanTranslationResultUI.B == 0) {
                    try {
                        String strCa = ((com.tencent.mm.plugin.scanner.p0) bv4.n0.c(com.tencent.mm.plugin.scanner.p0.class)).Ca("jpg");
                        scanTranslationResultUI.f150040u = strCa;
                        com.tencent.mm.sdk.platformtools.x.z0(scanTranslationResultUI.f150038s, 80, Bitmap.CompressFormat.JPEG, strCa, false);
                    } catch (IOException e17) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanTranslationResultUI", e17, "save translate result file error", new Object[0]);
                    }
                }
                String str2 = scanTranslationResultUI.f150040u;
                if (str2 != null) {
                    ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).aa(scanTranslationResultUI.getContext(), str2, new q3(scanTranslationResultUI));
                }
            } catch (Exception e18) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanTranslationResultUI", e18, "save to gallery error", new Object[0]);
            }
        }
    }

    public final void L0() throws Throwable {
        this.D.f56828f = 2L;
        this.f150044y = (int) ((nt0.w1.s().hashCode() + System.currentTimeMillis()) & (-1));
        this.f150045z = 1;
        P6();
        if (wk5.i0.n(this.A, "zh_CN", true)) {
            ImageView imageView = this.f150028f;
            if (imageView == null) {
                kotlin.jvm.internal.o.o("viewSourceBtn");
                throw null;
            }
            imageView.setImageResource(R.raw.translation_result_chinese);
        } else {
            ImageView imageView2 = this.f150028f;
            if (imageView2 == null) {
                kotlin.jvm.internal.o.o("viewSourceBtn");
                throw null;
            }
            imageView2.setImageResource(R.raw.translation_result_english);
        }
        View view = this.f150030h;
        if (view == null) {
            kotlin.jvm.internal.o.o("topBgLayer");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ui/ScanTranslationResultUI", "enterTranslateStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/scanner/ui/ScanTranslationResultUI", "enterTranslateStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f150031i;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("bottomBgLayer");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/scanner/ui/ScanTranslationResultUI", "enterTranslateStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/scanner/ui/ScanTranslationResultUI", "enterTranslateStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f150027e;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("saveContainer");
            throw null;
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/scanner/ui/ScanTranslationResultUI", "enterTranslateStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/scanner/ui/ScanTranslationResultUI", "enterTranslateStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ImageView imageView3 = this.f150032m;
        if (imageView3 == null) {
            kotlin.jvm.internal.o.o("scanLine");
            throw null;
        }
        imageView3.setVisibility(0);
        MMGestureGallery mMGestureGallery = this.f150034o;
        if (mMGestureGallery == null) {
            kotlin.jvm.internal.o.o("gestureGallery");
            throw null;
        }
        mMGestureGallery.setVisibility(0);
        ValueAnimator valueAnimator = this.f150036q;
        valueAnimator.setRepeatMode(1);
        valueAnimator.setRepeatCount(-1);
        valueAnimator.start();
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationResultUI", "doTranslation", null);
            if (x8.K0(this.f150039t) || this.f150037r == null) {
                return;
            }
            this.f150041v = go3.m2.c(this.f150039t);
            String str = this.f150039t;
            int i16 = this.B;
            if (i16 == 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                com.tencent.mm.sdk.platformtools.x.z0(this.f150037r, 80, Bitmap.CompressFormat.JPEG, this.f150039t, false);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationResultUI", "doTranslation save img cost %d", Integer.valueOf((int) (System.currentTimeMillis() - jCurrentTimeMillis)));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationResultUI", "doTranslation fileSize %d", Long.valueOf(w6.l(this.f150039t)));
            } else if (i16 == 1) {
                s9 s9VarX0 = ((com.tencent.mm.plugin.scanner.p0) bv4.n0.c(com.tencent.mm.plugin.scanner.p0.class)).Ka().x0(com.tencent.mm.sdk.platformtools.z2.a(this.f150039t + w6.m(this.f150039t)));
                String strC = com.tencent.mm.sdk.platformtools.k2.c(this);
                kotlin.jvm.internal.o.f(strC, "getActualTranslateLanguageIso(...)");
                if (s9VarX0 != null && TextUtils.equals(s9VarX0.field_toLang, strC)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationResultUI", "doTranslation already has translation result", null);
                    String str2 = s9VarX0.field_resultFile;
                    this.f150040u = str2;
                    Bitmap bitmapF = com.tencent.mm.sdk.platformtools.x.F(str2, new BitmapFactory.Options());
                    this.f150038s = bitmapF;
                    if (bitmapF != null) {
                        com.tencent.mm.sdk.platformtools.x3.i(new z2(this), 500L);
                        return;
                    }
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ScanTranslationResultUI", "can not find old translation result!", null);
                }
                if (this.C != 0) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    String strDa = ((com.tencent.mm.plugin.scanner.t0) ((com.tencent.mm.plugin.scanner.z) bv4.n0.c(com.tencent.mm.plugin.scanner.z.class))).da("jpg");
                    com.tencent.mm.sdk.platformtools.x.z0(this.f150037r, 80, Bitmap.CompressFormat.JPEG, strDa, false);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationResultUI", "doTranslation save img cost %d", Integer.valueOf((int) (System.currentTimeMillis() - jCurrentTimeMillis2)));
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationResultUI", "doTranslation fileSize %d", Long.valueOf(w6.l(strDa)));
                    str = strDa;
                }
            }
            this.E[1] = System.currentTimeMillis();
            String str3 = this.f150041v;
            if (str3 == null) {
                str3 = "";
            }
            go3.m2.a(str3, str == null ? "" : str, 2, new g3(this, str));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanTranslationResultUI", e16, "", new Object[0]);
        }
    }

    public final void N6() {
        finish();
        overridePendingTransition(R.anim.f34573p, R.anim.f34573p);
    }

    public final void O6(String str) {
        R6();
        OCRTranslateReportStruct oCRTranslateReportStruct = this.D;
        oCRTranslateReportStruct.f56828f = 5L;
        oCRTranslateReportStruct.f56831i = (int) (System.currentTimeMillis() - this.E[1]);
        String string = getResources().getString(R.string.iaw);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        if (!x8.K0(str)) {
            string = String.valueOf(str);
        }
        tw4.e1.F(getContext(), string, "", false, new o3(this));
    }

    public final void P6() {
        if (wk5.i0.n(com.tencent.mm.sdk.platformtools.k2.d(), "zh_CN", true)) {
            this.A = com.tencent.mm.sdk.platformtools.k2.f(getContext());
        } else {
            this.A = com.tencent.mm.sdk.platformtools.k2.f(getContext());
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationResultUI", "targetLang %s", this.A);
    }

    public final void Q6(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationResultUI", "setImageBitmap size: %s, %s", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()));
        y2 y2Var = this.f150035p;
        if (y2Var != null) {
            y2Var.f150450d = bitmap;
        }
        y2 y2Var2 = this.f150035p;
        if (y2Var2 != null) {
            y2Var2.notifyDataSetChanged();
        }
    }

    public final void R6() {
        ValueAnimator valueAnimator = this.f150036q;
        valueAnimator.setRepeatMode(1);
        valueAnimator.setRepeatCount(0);
        valueAnimator.end();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45254bp0;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws Throwable {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 561 && i17 == -1) {
            String strB = com.tencent.mm.ui.tools.p0.b(getContext(), intent, py2.a.a());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationResultUI", "select: [%s]", strB);
            if (x8.K0(strB)) {
                return;
            }
            this.f150039t = strB;
            this.B = 1;
            this.D.f56826d = 2L;
            int orientationInDegree = Exif.fromFile(strB).getOrientationInDegree();
            this.C = orientationInDegree;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationResultUI", "degree %s", Integer.valueOf(orientationInDegree));
            Bitmap bitmapG = com.tencent.mm.sdk.platformtools.x.G(strB);
            if (bitmapG != null) {
                this.f150037r = com.tencent.mm.sdk.platformtools.x.s0(bitmapG, this.C);
                L0();
                Q6(this.f150037r);
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getController().F0(getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
        View viewFindViewById = findViewById(R.id.m7j);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f150033n = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.ojc);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f150034o = (MMGestureGallery) viewFindViewById2;
        y2 y2Var = new y2(this);
        this.f150035p = y2Var;
        MMGestureGallery mMGestureGallery = this.f150034o;
        if (mMGestureGallery == null) {
            kotlin.jvm.internal.o.o("gestureGallery");
            throw null;
        }
        mMGestureGallery.setAdapter((SpinnerAdapter) y2Var);
        MMGestureGallery mMGestureGallery2 = this.f150034o;
        if (mMGestureGallery2 == null) {
            kotlin.jvm.internal.o.o("gestureGallery");
            throw null;
        }
        mMGestureGallery2.setLongClickOverListener(new i3(this));
        View viewFindViewById3 = findViewById(R.id.m9v);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f150027e = viewFindViewById3;
        View viewFindViewById4 = viewFindViewById3.findViewById(R.id.ojh);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById4;
        this.f150028f = imageView;
        imageView.setOnClickListener(new j3(this));
        View viewFindViewById5 = findViewById(R.id.ojg);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f150030h = viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.oj_);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f150031i = viewFindViewById6;
        hideTitleView();
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.o();
        }
        View viewFindViewById7 = findViewById(R.id.m_h);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f150032m = (ImageView) viewFindViewById7;
        View view = this.f150027e;
        if (view == null) {
            kotlin.jvm.internal.o.o("saveContainer");
            throw null;
        }
        View viewFindViewById8 = view.findViewById(R.id.ojb);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f150029g = viewFindViewById8;
        viewFindViewById8.setOnClickListener(new k3(this));
        View viewFindViewById9 = findViewById(R.id.bz6);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        ((WeImageView) viewFindViewById9).setOnClickListener(new l3(this));
        this.f150043x = is4.a.k(getContext());
        ValueAnimator valueAnimator = this.f150036q;
        valueAnimator.setFloatValues(0.0f, 1.0f);
        valueAnimator.addListener(new m3(this));
        valueAnimator.addUpdateListener(new n3(this));
        View view2 = this.f150027e;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("saveContainer");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.bottomMargin += oj.j(getContext());
        View view3 = this.f150027e;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("saveContainer");
            throw null;
        }
        view3.setLayoutParams(layoutParams2);
        valueAnimator.setDuration(5000L);
        tw4.f.c(this, null);
        P6();
        this.G.alive();
        String stringExtra = getIntent().getStringExtra("key_translation_origin_image_path");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f150039t = stringExtra;
        int intExtra = getIntent().getIntExtra("key_translation_source", 0);
        this.B = intExtra;
        OCRTranslateReportStruct oCRTranslateReportStruct = this.D;
        if (intExtra == 0) {
            oCRTranslateReportStruct.f56827e = getIntent().getLongExtra("key_translation_capture_time", 0L);
            oCRTranslateReportStruct.f56826d = 1L;
        } else if (intExtra == 1) {
            oCRTranslateReportStruct.f56827e = 0L;
            oCRTranslateReportStruct.f56826d = 2L;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationResultUI", "initData originPath: %s, source: %d", this.f150039t, Integer.valueOf(this.B));
        String str = this.f150039t;
        kotlin.jvm.internal.o.d(str);
        Bitmap bitmap = (Bitmap) com.tencent.mm.plugin.scanner.model.r2.f149692a.get(str);
        this.f150037r = bitmap;
        if (bitmap != null && !bitmap.isRecycled()) {
            Bitmap bitmap2 = this.f150037r;
            kotlin.jvm.internal.o.d(bitmap2);
            Integer numValueOf = Integer.valueOf(bitmap2.getWidth());
            Bitmap bitmap3 = this.f150037r;
            kotlin.jvm.internal.o.d(bitmap3);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationResultUI", "initData bitmap width: %d, height: %d", numValueOf, Integer.valueOf(bitmap3.getHeight()));
        }
        Q6(this.f150037r);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f150036q.removeAllListeners();
        this.f150036q.removeAllUpdateListeners();
        this.f150036q.cancel();
        ConcurrentHashMap concurrentHashMap = com.tencent.mm.plugin.scanner.model.r2.f149692a;
        ((rd5.t0) rd5.t0.f344539d).g(com.tencent.mm.plugin.scanner.model.q2.f149686d);
        this.G.dead();
        bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.scanner.p0.class);
        kotlin.jvm.internal.o.e(mVarC, "null cannot be cast to non-null type com.tencent.mm.plugin.scanner.PluginScanTranslation");
        go3.p2 p2VarFa = ((com.tencent.mm.plugin.scanner.p0) mVarC).Fa();
        p2VarFa.f255019a = 0;
        p2VarFa.f255020b = null;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        if (i16 != 4) {
            return super.onKeyDown(i16, event);
        }
        bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.scanner.p0.class);
        kotlin.jvm.internal.o.e(mVarC, "null cannot be cast to non-null type com.tencent.mm.plugin.scanner.PluginScanTranslation");
        go3.p2 p2VarFa = ((com.tencent.mm.plugin.scanner.p0) mVarC).Fa();
        p2VarFa.f255019a = 0;
        p2VarFa.f255020b = null;
        int i17 = this.f150045z;
        if (i17 == 0) {
            N6();
        } else if (i17 == 1 || i17 == 2 || i17 == 3) {
            OCRTranslateReportStruct oCRTranslateReportStruct = this.D;
            if (i17 == 1) {
                oCRTranslateReportStruct.f56831i = (int) (System.currentTimeMillis() - this.E[1]);
            }
            if (oCRTranslateReportStruct.f56828f != 0) {
                oCRTranslateReportStruct.k();
            }
            N6();
        }
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        rg0.j1.d().s(com.tencent.mm.plugin.appbrand.jsapi.audio.k1.CTRL_INDEX, this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() throws Throwable {
        super.onResume();
        this.F = null;
        Window window = getWindow();
        if (window != null) {
            window.addFlags(2097280);
        }
        if (eo.h.c(19)) {
            getWindow().addFlags(67109888);
        } else {
            getWindow().setFlags(1024, 1024);
        }
        getWindow().getDecorView().setSystemUiVisibility(1280);
        ji1.h0.b();
        rg0.j1.d().a(com.tencent.mm.plugin.appbrand.jsapi.audio.k1.CTRL_INDEX, this);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationResultUI", "onResume curState: %d", Integer.valueOf(this.f150045z));
        if (this.f150045z == -1) {
            L0();
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws Resources.NotFoundException, IOException {
        com.tencent.mm.plugin.scanner.model.j0 j0Var = n1Var instanceof com.tencent.mm.plugin.scanner.model.j0 ? (com.tencent.mm.plugin.scanner.model.j0) n1Var : null;
        if (j0Var == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationResultUI", "scanTranslate onSceneEnd errType %s, errCode %s, errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationResultUI", "TranslationSpr useNewCgi: %d newOcrmt: %s", 1, String.valueOf(j0Var.f149617p));
        if (i16 != 0 || i17 != 0) {
            O6(str);
            return;
        }
        boolean z16 = ((com.tencent.mm.plugin.scanner.model.j0) n1Var).f149617p;
        String str2 = j0Var.f149616o;
        String str3 = j0Var.f149615n;
        if (z16) {
            int i18 = this.f150044y;
            com.tencent.mm.plugin.scanner.model.s2 s2Var = new com.tencent.mm.plugin.scanner.model.s2();
            s2Var.field_originMD5 = com.tencent.mm.sdk.platformtools.z2.a(this.f150039t + w6.m(this.f150039t));
            s2Var.field_resultFile = this.f150040u;
            s2Var.field_originalImageFileId = str3;
            s2Var.field_originalImageAesKey = str2;
            s2Var.field_resultImageFileId = j0Var.f149618q;
            s2Var.field_resultImageAesKey = j0Var.f149619r;
            this.f150042w = s2Var;
            ((com.tencent.mm.plugin.scanner.p0) bv4.n0.c(com.tencent.mm.plugin.scanner.p0.class)).Na(i18, j0Var, this);
            return;
        }
        int i19 = this.f150044y;
        com.tencent.mm.plugin.scanner.model.s2 s2Var2 = new com.tencent.mm.plugin.scanner.model.s2();
        s2Var2.field_originMD5 = com.tencent.mm.sdk.platformtools.z2.a(this.f150039t + w6.m(this.f150039t));
        s2Var2.field_resultFile = this.f150040u;
        s2Var2.field_originalImageFileId = str3;
        s2Var2.field_originalImageAesKey = str2;
        s2Var2.field_resultImageFileId = j0Var.f149618q;
        s2Var2.field_resultImageAesKey = j0Var.f149619r;
        this.f150042w = s2Var2;
        List list = j0Var.f149611g;
        if (list == null || j0Var.f149612h != i19) {
            return;
        }
        long jCurrentTimeMillis = (int) (System.currentTimeMillis() - j0Var.f149613i);
        OCRTranslateReportStruct oCRTranslateReportStruct = this.D;
        oCRTranslateReportStruct.f56830h = jCurrentTimeMillis;
        LinkedList linkedList = (LinkedList) list;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationResultUI", "scanTranslate onSceneEnd angle %f, translationInfos length %d", Float.valueOf(j0Var.K()), Integer.valueOf(linkedList.size()));
        if (linkedList.size() <= 0) {
            oCRTranslateReportStruct.f56831i = (int) (System.currentTimeMillis() - this.E[1]);
            String string = getResources().getString(R.string.iaw);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            tw4.e1.F(getContext(), string, "", false, new t3(this));
            return;
        }
        oCRTranslateReportStruct.f56828f = 1L;
        ((com.tencent.mm.plugin.scanner.p0) bv4.n0.c(com.tencent.mm.plugin.scanner.p0.class)).Fa().e(i19, list, j0Var.K(), this.f150037r, this);
        if (x8.K0(j0Var.L())) {
            return;
        }
        this.A = j0Var.L();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        rg0.j1.d().s(com.tencent.mm.plugin.appbrand.jsapi.audio.k1.CTRL_INDEX, this);
    }

    @Override // go3.o2
    public void q5(int i16, Bitmap bitmap) {
        ((rd5.t0) rd5.t0.f344539d).B(new h3(i16, bitmap, this));
    }
}
