package wd1;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Point;
import android.media.AudioManager;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.i6;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.widget.dialog.AppBrandGameEvaluateOptionView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import java.util.LinkedList;
import org.json.JSONException;
import wq4.bg6;
import wq4.cg6;
import wq4.k46;
import wq4.l46;
import wq4.m17;
import wq4.qq4;
import wq4.r37;
import wq4.s37;
import wq4.t37;

/* loaded from: classes8.dex */
public class c1 {

    /* renamed from: a, reason: collision with root package name */
    public String f390610a;

    /* renamed from: e, reason: collision with root package name */
    public int f390614e;

    /* renamed from: f, reason: collision with root package name */
    public String f390615f;

    /* renamed from: g, reason: collision with root package name */
    public String f390616g;

    /* renamed from: h, reason: collision with root package name */
    public String f390617h;

    /* renamed from: i, reason: collision with root package name */
    public Dialog f390618i;

    /* renamed from: j, reason: collision with root package name */
    public TextView f390619j;

    /* renamed from: k, reason: collision with root package name */
    public RatingBar f390620k;

    /* renamed from: l, reason: collision with root package name */
    public TextView f390621l;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f390622m;

    /* renamed from: n, reason: collision with root package name */
    public LinearLayout f390623n;

    /* renamed from: o, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.report.i f390624o;

    /* renamed from: b, reason: collision with root package name */
    public boolean f390611b = false;

    /* renamed from: c, reason: collision with root package name */
    public int f390612c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f390613d = -1;

    /* renamed from: p, reason: collision with root package name */
    public boolean f390625p = false;

    public c1(com.tencent.mm.plugin.appbrand.service.c0 c0Var) {
        b31.o oVar = (b31.o) c0Var.H0(b31.o.class);
        if (oVar != null) {
            this.f390624o = ((b31.a) oVar).f11501J;
        }
    }

    public void a() {
        Dialog dialog = this.f390618i;
        if (dialog != null) {
            dialog.dismiss();
            this.f390618i = null;
        }
    }

    public final Dialog b(Context context, boolean z16) {
        qo.b bVar = new qo.b(context, R.style.f49454q);
        bVar.setCancelable(true);
        bVar.setCanceledOnTouchOutside(z16);
        Window window = bVar.getWindow();
        if (window != null) {
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 81;
            attributes.height = -2;
            attributes.width = -1;
            window.setAttributes(attributes);
            window.setWindowAnimations(R.style.f49453p);
        }
        return bVar;
    }

    public final void c(int i16, int i17) {
        if (x8.K0(this.f390615f)) {
            m2.e("MicroMsg.AppBrand.Evaluate.AppBrandEvaluateDialogHelper", "operateReport, no app id", null);
        } else {
            m2.j("MicroMsg.AppBrand.Evaluate.AppBrandEvaluateDialogHelper", "operateReport, appId:%s, eventId:%s, session:%s, score:%s, scene:%s, result:%s, path:%s", this.f390615f, Integer.valueOf(i16), this.f390616g, Integer.valueOf(this.f390612c), Integer.valueOf(this.f390614e), Integer.valueOf(i17), this.f390617h);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16176, this.f390615f, Integer.valueOf(i16), Long.valueOf(x8.i1()), Integer.valueOf(this.f390612c), this.f390616g, this.f390617h, Integer.valueOf(this.f390614e), Integer.valueOf(i17));
        }
    }

    public final boolean d(k6 k6Var) {
        LinkedList linkedList;
        com.tencent.mm.plugin.appbrand.report.i iVar = this.f390624o;
        if (iVar == null) {
            return false;
        }
        r37 r37Var = iVar.f82789f;
        if (r37Var == null || (linkedList = r37Var.f408709f) == null || linkedList.size() < 3) {
            m2.j("MicroMsg.AppBrand.Evaluate.AppBrandEvaluateDialogHelper", "no need show game evaluate dialog: no config", null);
            return false;
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.idkeyStat(1237L, 0L, 1L, false);
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() - i6.b(k6Var.f70470m).f73918n);
        this.f390613d = iCurrentTimeMillis;
        if (iCurrentTimeMillis >= r37Var.f408711h * 1000) {
            return true;
        }
        m2.j("MicroMsg.AppBrand.Evaluate.AppBrandEvaluateDialogHelper", "no need show game evaluate dialog: time limit", null);
        g0Var.idkeyStat(1237L, 1L, 1L, false);
        return false;
    }

    public final boolean e(k6 k6Var) throws JSONException {
        com.tencent.mm.plugin.appbrand.report.i iVar = this.f390624o;
        if (iVar == null) {
            return false;
        }
        t37 t37Var = iVar.f82790g;
        if (t37Var == null) {
            m2.j("MicroMsg.AppBrand.Evaluate.AppBrandEvaluateDialogHelper", "no need show game review dialog: no config", null);
            return false;
        }
        q91.b.f333871a.a(k6Var.a0().f72848d, k6Var.a0().L, k6Var.a0().M, 0L, 3L, t37Var.f410449n);
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() - i6.b(k6Var.f70470m).f73918n);
        this.f390613d = iCurrentTimeMillis;
        if (iCurrentTimeMillis >= t37Var.f410448m * 1000) {
            return true;
        }
        m2.j("MicroMsg.AppBrand.Evaluate.AppBrandEvaluateDialogHelper", "no need show game review dialog: time limit", null);
        return false;
    }

    public final void f(k6 k6Var, Runnable runnable) {
        LinkedList linkedList;
        com.tencent.mm.plugin.appbrand.report.i iVar = this.f390624o;
        r37 r37Var = iVar.f82789f;
        Dialog dialog = null;
        if (r37Var == null || (linkedList = r37Var.f408709f) == null || linkedList.size() < 3) {
            m2.j("MicroMsg.AppBrand.Evaluate.AppBrandEvaluateDialogHelper", "no need show game evaluate dialog: no config", null);
        } else {
            iVar.f82789f = null;
            Dialog dialogB = b(k6Var.U(), false);
            this.f390618i = dialogB;
            LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(dialogB.getContext()).inflate(R.layout.f44127ev, (ViewGroup) null, false);
            this.f390618i.setContentView(linearLayout);
            Point pointH = oj.h(this.f390618i.getContext());
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(Math.min(pointH.x, pointH.y), linearLayout.getLayoutParams().height);
            layoutParams.gravity = 1;
            linearLayout.setLayoutParams(layoutParams);
            TextView textView = (TextView) linearLayout.findViewById(R.id.obc);
            textView.setText(r37Var.f408712i);
            TextView textView2 = (TextView) linearLayout.findViewById(R.id.di6);
            textView2.setText(r37Var.f408708e);
            ImageView imageView = (ImageView) linearLayout.findViewById(R.id.f40830di3);
            b1 b1Var = new b1(this, textView, textView2, imageView, linearLayout, k6Var, runnable, r37Var);
            ((AppBrandGameEvaluateOptionView) linearLayout.findViewById(R.id.kjw)).a(0, r37Var, b1Var);
            ((AppBrandGameEvaluateOptionView) linearLayout.findViewById(R.id.kjx)).a(1, r37Var, b1Var);
            ((AppBrandGameEvaluateOptionView) linearLayout.findViewById(R.id.kjy)).a(2, r37Var, b1Var);
            this.f390618i.setOnCancelListener(new e0(this, k6Var, r37Var, runnable));
            imageView.setOnClickListener(new f0(this, k6Var, r37Var, runnable));
            dialog = this.f390618i;
        }
        this.f390618i = dialog;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1237L, 4L, 1L, false);
        Dialog dialog2 = this.f390618i;
        if (dialog2 != null) {
            dialog2.show();
        }
    }

    public final void g(k6 k6Var, Runnable runnable) throws JSONException {
        com.tencent.mm.plugin.appbrand.report.i iVar = this.f390624o;
        t37 t37Var = iVar.f82790g;
        Dialog dialog = null;
        if (t37Var == null) {
            m2.j("MicroMsg.AppBrand.Evaluate.AppBrandEvaluateDialogHelper", "no need show game review dialog: no config", null);
        } else {
            q91.a aVar = q91.b.f333871a;
            aVar.a(k6Var.a0().f72848d, k6Var.a0().L, k6Var.a0().M, 1L, 1L, t37Var.f410449n);
            iVar.f82790g = null;
            Dialog dialogB = b(k6Var.U(), false);
            this.f390618i = dialogB;
            LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(dialogB.getContext()).inflate(R.layout.b_b, (ViewGroup) null, false);
            this.f390618i.setContentView(linearLayout);
            int iB = is4.a.b(this.f390618i.getContext(), 414);
            Point pointH = oj.h(this.f390618i.getContext());
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(Math.min(pointH.x, pointH.y), iB);
            layoutParams.gravity = 1;
            linearLayout.setLayoutParams(layoutParams);
            wu0.f fVar = new wu0.f();
            fVar.f417281b = true;
            fVar.f417280a = true;
            vu0.a.b().h(t37Var.f410442d, (ImageView) this.f390618i.findViewById(R.id.rrm), fVar.a());
            ((TextView) linearLayout.findViewById(R.id.s_0)).setText(t37Var.f410443e);
            ((TextView) linearLayout.findViewById(R.id.s9z)).setText(t37Var.f410444f);
            ((TextView) linearLayout.findViewById(R.id.s9y)).setText(t37Var.f410445g);
            aVar.a(k6Var.a0().f72848d, k6Var.a0().L, k6Var.a0().M, 3L, 1L, t37Var.f410449n);
            ((Button) linearLayout.findViewById(R.id.f40179re1)).setOnClickListener(new g0(this, k6Var, t37Var, runnable));
            if (!x8.K0(t37Var.f410446h)) {
                aVar.a(k6Var.a0().f72848d, k6Var.a0().L, k6Var.a0().M, 2L, 1L, t37Var.f410449n);
                Button button = (Button) linearLayout.findViewById(R.id.f40180re2);
                button.setText(t37Var.f410446h);
                button.setVisibility(0);
                button.setOnClickListener(new i0(this, k6Var, t37Var, runnable));
            }
            dialog = this.f390618i;
        }
        this.f390618i = dialog;
        if (dialog != null) {
            dialog.show();
        }
    }

    public final boolean h(k6 k6Var, Runnable runnable) {
        AppBrandStatObject appBrandStatObject;
        if (k6Var == null || k6Var.i0() == null || k6Var.U() == null) {
            m2.s("MicroMsg.AppBrand.Evaluate.AppBrandEvaluateDialogHelper", "invalid close state", null);
            return false;
        }
        AppBrandSysConfigWC appBrandSysConfigWCI0 = k6Var.i0();
        if (!appBrandSysConfigWCI0.f72910l1) {
            m2.j("MicroMsg.AppBrand.Evaluate.AppBrandEvaluateDialogHelper", "can not show evaluate dialog", null);
            return false;
        }
        long j16 = i6.b(k6Var.f70470m).f73918n;
        long jCurrentTimeMillis = System.currentTimeMillis();
        m2.j("MicroMsg.AppBrand.Evaluate.AppBrandEvaluateDialogHelper", "app time lastResumeTime:%s, closeTime:%s, leastTime:%s", Long.valueOf(j16), Long.valueOf(jCurrentTimeMillis), Integer.valueOf(appBrandSysConfigWCI0.f72912q1));
        if ((jCurrentTimeMillis - j16) / 1000 < appBrandSysConfigWCI0.f72912q1) {
            m2.j("MicroMsg.AppBrand.Evaluate.AppBrandEvaluateDialogHelper", "time not enough to show evaluate dialog", null);
            return false;
        }
        AppBrandInitConfigWC appBrandInitConfigWCA0 = k6Var.a0();
        String str = appBrandInitConfigWCA0.f28810x;
        this.f390610a = str;
        if (x8.K0(str)) {
            m2.j("MicroMsg.AppBrand.Evaluate.AppBrandEvaluateDialogHelper", "username is null, can not show evaluate dialog", null);
            return false;
        }
        Activity activityU = k6Var.U();
        String str2 = appBrandInitConfigWCA0.f72848d;
        String str3 = appBrandInitConfigWCA0.f72849e;
        boolean z16 = appBrandSysConfigWCI0.f72911p1;
        Dialog dialogB = b(activityU, true);
        this.f390618i = dialogB;
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(dialogB.getContext()).inflate(R.layout.f44122eq, (ViewGroup) null, false);
        this.f390618i.setContentView(linearLayout);
        Point pointH = oj.h(this.f390618i.getContext());
        int iMin = Math.min(pointH.x, pointH.y);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iMin, -2);
        layoutParams.gravity = 1;
        linearLayout.setLayoutParams(layoutParams);
        m2.j("MicroMsg.AppBrand.Evaluate.AppBrandEvaluateDialogHelper", "createEvaluateDialog, dialog width:%d", Integer.valueOf(iMin));
        this.f390621l = (TextView) this.f390618i.findViewById(R.id.di7);
        this.f390622m = (LinearLayout) this.f390618i.findViewById(R.id.di8);
        this.f390623n = (LinearLayout) this.f390618i.findViewById(R.id.f40832di5);
        TextView textView = (TextView) this.f390618i.findViewById(R.id.f40831di4);
        if (z16) {
            textView.setVisibility(0);
            textView.setOnClickListener(new v0(this, activityU, str2, str3));
        } else {
            textView.setVisibility(8);
            textView.setOnClickListener(null);
        }
        ((TextView) this.f390618i.findViewById(R.id.dia)).setOnClickListener(new w0(this, activityU));
        RatingBar ratingBar = (RatingBar) this.f390618i.findViewById(R.id.di9);
        this.f390620k = ratingBar;
        ratingBar.setOnRatingBarChangeListener(new x0(this));
        this.f390619j = (TextView) this.f390618i.findViewById(R.id.di6);
        if (x8.K0(str3)) {
            this.f390619j.setVisibility(8);
        } else {
            this.f390619j.setVisibility(0);
            this.f390619j.setText(activityU.getString(R.string.f46092lf, str3));
        }
        ((ImageView) this.f390618i.findViewById(R.id.f40830di3)).setOnClickListener(new y0(this));
        ViewGroup viewGroup = (ViewGroup) linearLayout.getParent();
        if (viewGroup != null) {
            viewGroup.setOnClickListener(new z0(this));
            linearLayout.setOnClickListener(new a1(this));
        }
        Dialog dialog = this.f390618i;
        this.f390618i = dialog;
        dialog.setOnCancelListener(new p0(this));
        this.f390618i.setOnDismissListener(new u0(this, runnable));
        this.f390611b = false;
        appBrandSysConfigWCI0.f72910l1 = false;
        String str4 = k6Var.f70470m;
        this.f390615f = str4;
        if (x8.K0(str4)) {
            m2.e("MicroMsg.AppBrand.Evaluate.AppBrandEvaluateDialogHelper", "saveEvaluateReport, no app id", null);
        } else {
            AppBrandInitConfigWC appBrandInitConfigWCA02 = k6Var.a0();
            this.f390616g = "";
            if (appBrandInitConfigWCA02 != null) {
                this.f390616g = appBrandInitConfigWCA02.f28806v;
            }
            this.f390614e = 1000;
            if (appBrandInitConfigWCA02 != null && (appBrandStatObject = appBrandInitConfigWCA02.R1) != null) {
                this.f390614e = appBrandStatObject.f82713f;
            }
            this.f390617h = "";
            if (((com.tencent.mm.plugin.appbrand.service.c0) k6Var.f70473p) != null && ((com.tencent.mm.plugin.appbrand.service.c0) k6Var.f70473p).l0() != null) {
                this.f390617h = ((com.tencent.mm.plugin.appbrand.service.c0) k6Var.f70473p).l0().e1();
            }
        }
        c(1, 1);
        Dialog dialog2 = this.f390618i;
        if (dialog2 != null) {
            dialog2.show();
        }
        return true;
    }

    public final void i(k6 k6Var, boolean z16, qq4 qq4Var, r37 r37Var) {
        int streamVolume;
        if (this.f390625p) {
            return;
        }
        this.f390625p = true;
        int i16 = qq4Var == null ? 0 : qq4Var.f408440d;
        AudioManager audioManager = (AudioManager) k6Var.f70463d.getSystemService("audio");
        if (audioManager != null) {
            try {
                streamVolume = audioManager.getStreamVolume(3);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrand.Evaluate.AppBrandEvaluateDialogHelper", "currentVolume get error: %s", e16.toString());
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1237L, 6L, 1L, false);
            }
        } else {
            streamVolume = 0;
        }
        m17 m17Var = new m17();
        m17Var.f404595d = streamVolume == 0;
        m17Var.f404596e = v93.i.s().f380394f.contains(k6Var.f70470m);
        m17Var.f404597f = this.f390613d / 1000;
        Object[] objArr = new Object[6];
        objArr[0] = z16 ? "true" : "false";
        objArr[1] = r37Var.f408707d;
        objArr[2] = Integer.valueOf(i16);
        objArr[3] = streamVolume == 0 ? "true" : "false";
        objArr[4] = m17Var.f404596e ? "true" : "false";
        objArr[5] = Integer.valueOf(m17Var.f404597f);
        m2.j("MicroMsg.AppBrand.Evaluate.AppBrandEvaluateDialogHelper", "submitGameEvaluateResult reject[%s] questionId[%s] optionId[%d] isMute[%s] isPlayMusic[%s] playSeconds[%d]", objArr);
        s37 s37Var = new s37();
        s37Var.f409575e = z16;
        s37Var.f409576f = i16;
        s37Var.f409574d = r37Var.f408707d;
        k46 k46Var = new k46();
        k46Var.f402883d = k6Var.f70470m;
        com.tencent.mm.plugin.appbrand.report.i iVar = this.f390624o;
        k46Var.f402885f = iVar.f82784a;
        k46Var.f402884e = iVar.f82785b;
        k46Var.f402886g = m17Var;
        k46Var.f402887h = s37Var;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 2772;
        lVar.f66576c = "/cgi-bin/mmgame-bin/submitoriginalreview";
        lVar.f66574a = k46Var;
        lVar.f66575b = new l46();
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(lVar.a(), new t0(this));
    }

    public final void j(bg6 bg6Var) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 2521;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxabusiness/updateevaluate";
        lVar.f66574a = bg6Var;
        lVar.f66575b = new cg6();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(oVarA, new k0(this));
    }

    public final void k(int i16) {
        int i17 = R.string.f46098ll;
        if (i16 != 1) {
            if (i16 == 2) {
                i17 = R.string.f46100ln;
            } else if (i16 == 3) {
                i17 = R.string.f46099lm;
            } else if (i16 == 4) {
                i17 = R.string.f46097lk;
            } else if (i16 == 5) {
                i17 = R.string.f46096lj;
            }
        }
        this.f390621l.setText(i17);
    }
}
