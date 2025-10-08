package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.HandlerThread;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.SnsTextProgressBar;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class u4 extends o2 implements Serializable {
    public int A;
    public int B;
    public int C;
    public volatile boolean D;
    public boolean E;
    public SnsTextProgressBar F;
    public final s4 G;
    public final HandlerThread H;
    public t4 I;

    /* renamed from: J */
    public final boolean f155795J;
    public boolean K;
    public final String L;
    public final String M;
    public final String N;
    public final String P;
    public volatile boolean Q;
    public final String R;
    public final String S;
    public final int T;
    public final String U;
    public final String V;
    public int W;
    public boolean X;
    public final boolean Y;
    public final View.OnClickListener Z;

    /* renamed from: p0 */
    public final View.OnClickListener f155796p0;

    /* renamed from: u */
    public View f155797u;

    /* renamed from: v */
    public Button f155798v;

    /* renamed from: w */
    public View f155799w;

    /* renamed from: x */
    public Button f155800x;

    /* renamed from: x0 */
    public final com.tencent.mm.plugin.sns.model.t f155801x0;

    /* renamed from: y */
    public com.tencent.mm.ui.widget.dialog.r3 f155802y;

    /* renamed from: z */
    public com.tencent.mm.plugin.sns.model.n f155803z;

    public u4(Context context, nx3.c cVar, ViewGroup viewGroup) {
        super(context, cVar, viewGroup);
        this.E = true;
        this.K = true;
        String str = "";
        this.L = "";
        this.M = "";
        this.N = "";
        this.P = "";
        this.Q = false;
        this.R = "";
        this.S = "";
        this.U = "";
        this.V = "";
        this.W = 2;
        this.X = false;
        this.Y = false;
        this.Z = new c3(this);
        this.f155796p0 = new d3(this);
        this.f155801x0 = new f3(this);
        int i16 = wd5.i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a("apkStateMachine", 5);
        this.H = handlerThreadA;
        handlerThreadA.start();
        this.G = new s4(this, "apkStateMachine", handlerThreadA.getLooper());
        if (context instanceof Activity) {
            boolean booleanExtra = ((Activity) context).getIntent().getBooleanExtra("sns_landing_pages_auto_download_for_action_btn", false);
            this.f155795J = booleanExtra;
            this.K = true;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdLandingPageDownloadApkBtnComp", "autoDownloadFromActionBtn=" + booleanExtra + ", activity=" + context + ", idx=" + o0().O1 + ", appId=" + o0().f315118u1 + ", wxAppid=" + o0().f315119v1 + ", useGameDownloader=" + o0().f315122y1 + ", pkg=" + o0().A1, null);
        }
        this.f155650t.a("platform", cVar.C1);
        this.f155650t.b("appid", cVar.f315118u1);
        this.f155650t.b(AssistantStore.DownloadInfos.DownloadInfoColumns.CHANNELID, cVar.f315120w1);
        this.f155650t.b("pkg", cVar.A1);
        this.f155650t.b("appPageUrlAndroid", cVar.N1);
        try {
            String str2 = o0().f315118u1;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            this.L = str2 == null ? "" : str2;
            String strO = s().o();
            this.M = strO == null ? "" : strO;
            String strA = s().a();
            this.N = strA == null ? "" : strA;
            this.P = s().k();
            String strC = s().c();
            this.R = strC == null ? "" : strC;
            String strQ = s().q();
            this.S = strQ == null ? "" : strQ;
            this.T = s().l();
            String strM = s().m();
            this.U = strM == null ? "" : strM;
            String strE = s().e();
            if (strE != null) {
                str = strE;
            }
            this.V = str;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdLandingPageDownloadApkBtnComp.DownloadToastReport", th6.toString(), null);
        }
        if (o0().f315130m > 0.0f && o0().f315130m != 2.1474836E9f && o0().f315131n > 0.0f && o0().f315131n != 2.1474836E9f) {
            SnsMethodCalculate.markStartTimeMs("setAutoSize", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
            this.X = true;
            SnsMethodCalculate.markEndTimeMs("setAutoSize", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        }
        this.Y = mx3.k.l();
    }

    public static /* synthetic */ s4 S(u4 u4Var) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        s4 s4Var = u4Var.G;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        return s4Var;
    }

    public static /* synthetic */ nx3.c T(u4 u4Var) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        nx3.c cVarO0 = u4Var.o0();
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        return cVarO0;
    }

    public static /* synthetic */ SnsTextProgressBar U(u4 u4Var) {
        SnsMethodCalculate.markStartTimeMs("access$1200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        SnsTextProgressBar snsTextProgressBar = u4Var.F;
        SnsMethodCalculate.markEndTimeMs("access$1200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        return snsTextProgressBar;
    }

    public static /* synthetic */ Button V(u4 u4Var) {
        SnsMethodCalculate.markStartTimeMs("access$1300", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        Button button = u4Var.f155798v;
        SnsMethodCalculate.markEndTimeMs("access$1300", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        return button;
    }

    public static /* synthetic */ boolean W(u4 u4Var) {
        SnsMethodCalculate.markStartTimeMs("access$1400", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        boolean z16 = u4Var.Q;
        SnsMethodCalculate.markEndTimeMs("access$1400", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        return z16;
    }

    public static /* synthetic */ int X(u4 u4Var) {
        SnsMethodCalculate.markStartTimeMs("access$2200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        int i16 = u4Var.W;
        SnsMethodCalculate.markEndTimeMs("access$2200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        return i16;
    }

    public static /* synthetic */ int Y(u4 u4Var, int i16) {
        SnsMethodCalculate.markStartTimeMs("access$2202", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        u4Var.W = i16;
        SnsMethodCalculate.markEndTimeMs("access$2202", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        return i16;
    }

    public static /* synthetic */ String Z(u4 u4Var) {
        SnsMethodCalculate.markStartTimeMs("access$2600", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        String str = u4Var.P;
        SnsMethodCalculate.markEndTimeMs("access$2600", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        return str;
    }

    public static /* synthetic */ String a0(u4 u4Var) {
        SnsMethodCalculate.markStartTimeMs("access$2700", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        String str = u4Var.L;
        SnsMethodCalculate.markEndTimeMs("access$2700", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        return str;
    }

    public static /* synthetic */ String b0(u4 u4Var) {
        SnsMethodCalculate.markStartTimeMs("access$2800", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        String str = u4Var.M;
        SnsMethodCalculate.markEndTimeMs("access$2800", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        return str;
    }

    public static /* synthetic */ String c0(u4 u4Var) {
        SnsMethodCalculate.markStartTimeMs("access$2900", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        String str = u4Var.N;
        SnsMethodCalculate.markEndTimeMs("access$2900", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        return str;
    }

    public static /* synthetic */ String d0(u4 u4Var) {
        SnsMethodCalculate.markStartTimeMs("access$3000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        String str = u4Var.V;
        SnsMethodCalculate.markEndTimeMs("access$3000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        return str;
    }

    public static /* synthetic */ int e0(u4 u4Var) {
        SnsMethodCalculate.markStartTimeMs("access$3100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        int i16 = u4Var.T;
        SnsMethodCalculate.markEndTimeMs("access$3100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        return i16;
    }

    public static /* synthetic */ String f0(u4 u4Var) {
        SnsMethodCalculate.markStartTimeMs("access$3200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        String str = u4Var.R;
        SnsMethodCalculate.markEndTimeMs("access$3200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        return str;
    }

    public static /* synthetic */ String g0(u4 u4Var) {
        SnsMethodCalculate.markStartTimeMs("access$3300", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        String str = u4Var.U;
        SnsMethodCalculate.markEndTimeMs("access$3300", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        return str;
    }

    public static /* synthetic */ String h0(u4 u4Var) {
        SnsMethodCalculate.markStartTimeMs("access$3400", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        String str = u4Var.S;
        SnsMethodCalculate.markEndTimeMs("access$3400", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        return str;
    }

    public static boolean i0(u4 u4Var) {
        SnsMethodCalculate.markStartTimeMs("access$3600", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        u4Var.getClass();
        SnsMethodCalculate.markStartTimeMs("isNeedShowNetworkTip", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        boolean z16 = false;
        try {
            boolean zY = com.tencent.mm.sdk.platformtools.w4.y(u4Var.f155306d);
            SnsMethodCalculate.markStartTimeMs("isFreeSimCard", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
            boolean zIsFreeSimCard = AdLandingPagesProxy.getInstance().isFreeSimCard();
            SnsMethodCalculate.markEndTimeMs("isFreeSimCard", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdLandingPageDownloadApkBtnComp", "isNeedShowNetworkTip, isWifi=" + zY + ", isFreeSimCard=" + zIsFreeSimCard, null);
            if (zY) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1612, 2);
            } else if (zIsFreeSimCard) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1612, 3);
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1612, 4);
            }
            if (!zY && !zIsFreeSimCard) {
                z16 = true;
            }
            SnsMethodCalculate.markEndTimeMs("isNeedShowNetworkTip", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdLandingPageDownloadApkBtnComp", "isNeedShowNetworkTip exp=" + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("isNeedShowNetworkTip", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        }
        SnsMethodCalculate.markEndTimeMs("access$3600", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        return z16;
    }

    public static /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 j0(u4 u4Var) {
        SnsMethodCalculate.markStartTimeMs("access$4700", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        com.tencent.mm.ui.widget.dialog.r3 r3Var = u4Var.f155802y;
        SnsMethodCalculate.markEndTimeMs("access$4700", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        return r3Var;
    }

    public static /* synthetic */ com.tencent.mm.plugin.sns.model.n k0(u4 u4Var) {
        SnsMethodCalculate.markStartTimeMs("access$4800", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        com.tencent.mm.plugin.sns.model.n nVar = u4Var.f155803z;
        SnsMethodCalculate.markEndTimeMs("access$4800", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        return nVar;
    }

    public static /* synthetic */ com.tencent.mm.plugin.sns.model.n l0(u4 u4Var, com.tencent.mm.plugin.sns.model.n nVar) {
        SnsMethodCalculate.markStartTimeMs("access$4802", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        u4Var.f155803z = nVar;
        SnsMethodCalculate.markEndTimeMs("access$4802", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        return nVar;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void H() {
        SnsMethodCalculate.markStartTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        super.H();
        this.G.k(2);
        AdLandingPagesProxy.getInstance().addReportInfo(o0().f315118u1, new j3(this.R, this.U, this.M, this.V, this.T, this.N, this.S, this.W, 4, 2));
        SnsMethodCalculate.markEndTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void I() {
        SnsMethodCalculate.markStartTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        super.I();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdLandingPageDownloadApkBtnComp", "view destroy", null);
        this.H.quit();
        try {
            t4 t4Var = this.I;
            if (t4Var != null) {
                this.f155306d.unregisterReceiver(t4Var);
                this.I = null;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdLandingPageDownloadApkBtnComp", "viewWillDestroy, unregisterReceiver", null);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdLandingPageDownloadApkBtnComp", "unregister package receiver failed, exp is " + th6, null);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1958L, 33L, p());
        SnsMethodCalculate.markEndTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void g() {
        SnsMethodCalculate.markStartTimeMs("createView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        P(0);
        View view = this.f155313n;
        this.f155797u = view.findViewById(R.id.d48);
        this.f155798v = (Button) view.findViewById(R.id.d31);
        this.f155799w = view.findViewById(R.id.d0v);
        this.f155800x = (Button) view.findViewById(R.id.b5i);
        Button button = this.f155798v;
        View.OnClickListener onClickListener = this.Z;
        button.setOnClickListener(onClickListener);
        SnsTextProgressBar snsTextProgressBar = (SnsTextProgressBar) view.findViewById(R.id.d3u);
        this.F = snsTextProgressBar;
        snsTextProgressBar.setProgress(0);
        this.F.setVisibility(8);
        this.F.setOnClickListener(onClickListener);
        this.f155800x.setOnClickListener(this.f155796p0);
        this.G.n();
        SnsMethodCalculate.markStartTimeMs("report19790", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        try {
            nx3.c cVarO0 = o0();
            if (cVarO0.R1 > 0) {
                if (qw3.a.f(cVarO0.S1)) {
                    t1.k0(s(), 4, "0", "");
                } else {
                    t1.k0(s(), 4, "1", "");
                }
                t1.k0(s(), 1, "1", "");
            }
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AdLandingPageDownloadApkBtnComp", "report19790 has something wrong", null);
        }
        SnsMethodCalculate.markEndTimeMs("report19790", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        SnsMethodCalculate.markEndTimeMs("createView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void j() throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        m0();
        if (o0().f315137t > 0.0f) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f155797u.getLayoutParams();
            layoutParams.height = (int) o0().f315137t;
            this.f155797u.setLayoutParams(layoutParams);
        }
        this.f155798v.setText(o0().F);
        Button button = this.f155800x;
        Context context = this.f155306d;
        button.setText(context.getString(R.string.j6i));
        this.f155798v.setPadding(0, 0, 0, 0);
        this.f155800x.setPadding(0, 0, 0, 0);
        nr3.d4.e(context, o0(), this.f155798v);
        this.G.k(11);
        this.f155313n.getViewTreeObserver().addOnPreDrawListener(new e3(this));
        if (this.X) {
            Button button2 = this.f155798v;
            if (button2 != null) {
                button2.setMaxLines(1);
                androidx.core.widget.a0.b(this.f155798v, 1, (int) o0().f315226J, 1, 0);
            }
            Button button3 = this.f155800x;
            if (button3 != null) {
                button3.setMaxLines(1);
                androidx.core.widget.a0.b(this.f155800x, 1, (int) o0().f315226J, 1, 0);
            }
        }
        SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
    }

    public final void m0() throws Resources.NotFoundException {
        int i16;
        SnsMethodCalculate.markStartTimeMs("configDownloadBtnStyles", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        HashMap map = (HashMap) p0();
        int color = Color.parseColor((String) map.get("fontNormalColor"));
        int color2 = Color.parseColor((String) map.get("fontDisableColor"));
        int color3 = Color.parseColor((String) map.get("fontPressedColor"));
        int color4 = Color.parseColor((String) map.get("NormalColor"));
        int color5 = Color.parseColor((String) map.get("PressedColor"));
        int color6 = Color.parseColor((String) map.get("DisableColor"));
        int i17 = (int) o0().K;
        int color7 = Color.parseColor((String) map.get("borderNormalColor"));
        int color8 = Color.parseColor((String) map.get("borderPressedColor"));
        int color9 = Color.parseColor((String) map.get("borderDisableColor"));
        int dimensionPixelSize = this.f155306d.getResources().getDimensionPixelSize(R.dimen.y);
        if (o0().Y > 0.0f) {
            dimensionPixelSize = (int) o0().Y;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        float f16 = dimensionPixelSize;
        gradientDrawable.setCornerRadius(f16);
        gradientDrawable.setColor(color6);
        gradientDrawable.setStroke(i17, color9);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setCornerRadius(f16);
        gradientDrawable2.setColor(color5);
        gradientDrawable2.setStroke(i17, color8);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setShape(0);
        gradientDrawable3.setCornerRadius(f16);
        gradientDrawable3.setColor(color4);
        gradientDrawable3.setStroke(i17, color7);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{-16842910}, gradientDrawable);
        stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, gradientDrawable2);
        stateListDrawable.addState(new int[]{android.R.attr.state_enabled}, gradientDrawable3);
        this.f155798v.setBackground(stateListDrawable);
        this.f155798v.setTextColor(new ColorStateList(new int[][]{new int[]{-16842910}, new int[]{android.R.attr.state_pressed}, new int[]{android.R.attr.state_enabled}}, new int[]{color2, color3, color}));
        if (o0().f315226J > 0.0f) {
            i16 = 0;
            this.f155798v.setTextSize(0, o0().f315226J);
        } else {
            i16 = 0;
        }
        GradientDrawable gradientDrawable4 = new GradientDrawable();
        gradientDrawable4.setShape(i16);
        gradientDrawable4.setCornerRadius(f16);
        gradientDrawable4.setColor(color5);
        gradientDrawable4.setStroke(i17, color8);
        GradientDrawable gradientDrawable5 = new GradientDrawable();
        gradientDrawable5.setShape(i16);
        gradientDrawable5.setCornerRadius(f16);
        gradientDrawable5.setColor(color4);
        ClipDrawable clipDrawable = new ClipDrawable(gradientDrawable5, 3, 1);
        GradientDrawable gradientDrawable6 = new GradientDrawable();
        gradientDrawable6.setShape(i16);
        gradientDrawable6.setCornerRadius(f16);
        gradientDrawable6.setColor(color4);
        ClipDrawable clipDrawable2 = new ClipDrawable(gradientDrawable6, 3, 1);
        Drawable[] drawableArr = new Drawable[3];
        drawableArr[i16] = gradientDrawable4;
        drawableArr[1] = clipDrawable;
        drawableArr[2] = clipDrawable2;
        LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
        layerDrawable.setId(i16, android.R.id.background);
        layerDrawable.setId(1, android.R.id.secondaryProgress);
        layerDrawable.setId(2, android.R.id.progress);
        this.F.setProgressDrawable(layerDrawable);
        this.F.setPaintColor(o0().M1);
        SnsMethodCalculate.markEndTimeMs("configDownloadBtnStyles", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
    }

    public Button n0() {
        SnsMethodCalculate.markStartTimeMs("getBtn", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        Button button = this.f155798v;
        SnsMethodCalculate.markEndTimeMs("getBtn", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        return button;
    }

    public final nx3.c o0() {
        SnsMethodCalculate.markStartTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        nx3.c cVar = (nx3.c) this.f155307e;
        SnsMethodCalculate.markEndTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        return cVar;
    }

    public final Map p0() {
        SnsMethodCalculate.markStartTimeMs("presetDownloadBtnStyles", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        HashMap map = new HashMap();
        map.put("fontNormalColor", s0(o0().K1, "#FFFFFF"));
        map.put("fontDisableColor", s0(o0().L1, "#4CFFFFFF"));
        map.put("fontPressedColor", s0(o0().M1, "#99FFFFFF"));
        map.put("NormalColor", s0(o0().E1, "#1AAD19"));
        map.put("PressedColor", s0(o0().G1, "#179B16"));
        map.put("DisableColor", s0(o0().F1, "#661AAD19"));
        map.put("borderNormalColor", s0(o0().H1, "#179E16"));
        map.put("borderPressedColor", s0(o0().J1, "#158E14"));
        map.put("borderDisableColor", s0(o0().I1, "#00179E16"));
        SnsMethodCalculate.markEndTimeMs("presetDownloadBtnStyles", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        return map;
    }

    public void q0(boolean z16) throws Resources.NotFoundException {
        String str;
        String str2;
        RelativeLayout.LayoutParams layoutParams;
        int i16;
        SnsMethodCalculate.markStartTimeMs("resizeDownloadContainerSize", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        this.D = z16;
        if (this.A <= 0 || this.B <= 0) {
            SnsMethodCalculate.markEndTimeMs("resizeDownloadContainerSize", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdLandingPageDownloadApkBtnComp", "resizeDownloadContainerSize, width is " + this.A + ", height is " + this.B + ", needShowCancelBtn is " + this.D, null);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f155797u.getLayoutParams();
        if (this.D) {
            layoutParams2.width = this.A / 2;
            layoutParams2.height = this.B;
            this.f155797u.setLayoutParams(layoutParams2);
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.f155800x.getLayoutParams();
            layoutParams3.width = this.A / 2;
            layoutParams3.height = this.B;
            this.f155800x.setLayoutParams(layoutParams3);
            this.f155800x.setVisibility(0);
            this.F.setTextSize(is4.a.c(this.f155306d, this.C));
        } else {
            this.f155800x.setVisibility(8);
            layoutParams2.width = this.A;
            layoutParams2.height = this.B;
            this.f155797u.setLayoutParams(layoutParams2);
            this.F.setTextSize(is4.a.c(this.f155306d, 18));
        }
        if (this.E) {
            boolean z17 = this.D;
            SnsMethodCalculate.markStartTimeMs("configDownloadBtnStyles", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
            HashMap map = (HashMap) p0();
            int color = Color.parseColor((String) map.get("fontNormalColor"));
            int color2 = Color.parseColor((String) map.get("fontDisableColor"));
            int color3 = Color.parseColor((String) map.get("fontPressedColor"));
            int color4 = Color.parseColor((String) map.get("NormalColor"));
            int color5 = Color.parseColor((String) map.get("PressedColor"));
            int color6 = Color.parseColor((String) map.get("DisableColor"));
            int i17 = (int) o0().K;
            int color7 = Color.parseColor((String) map.get("borderNormalColor"));
            int color8 = Color.parseColor((String) map.get("borderPressedColor"));
            str = "resizeDownloadContainerSize";
            int color9 = Color.parseColor((String) map.get("borderDisableColor"));
            layoutParams = layoutParams2;
            int dimensionPixelSize = this.f155306d.getResources().getDimensionPixelSize(R.dimen.y);
            if (o0().Y > 0.0f) {
                dimensionPixelSize = (int) o0().Y;
            }
            float f16 = dimensionPixelSize;
            float[] fArr = {f16, f16, 0.0f, 0.0f, 0.0f, 0.0f, f16, f16};
            if (z17) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setColor(color6);
                gradientDrawable.setCornerRadii(fArr);
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setShape(0);
                gradientDrawable2.setColor(color5);
                gradientDrawable2.setCornerRadii(fArr);
                GradientDrawable gradientDrawable3 = new GradientDrawable();
                gradientDrawable3.setShape(0);
                gradientDrawable3.setColor(color4);
                gradientDrawable3.setCornerRadii(fArr);
                StateListDrawable stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(new int[]{-16842910}, gradientDrawable);
                stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, gradientDrawable2);
                stateListDrawable.addState(new int[]{android.R.attr.state_enabled}, gradientDrawable3);
                this.f155798v.setBackground(stateListDrawable);
                GradientDrawable gradientDrawable4 = new GradientDrawable();
                gradientDrawable4.setShape(0);
                gradientDrawable4.setColor(color6);
                gradientDrawable4.setCornerRadius(f16);
                gradientDrawable4.setStroke(i17, color9);
                GradientDrawable gradientDrawable5 = new GradientDrawable();
                gradientDrawable5.setShape(0);
                gradientDrawable5.setColor(color5);
                gradientDrawable5.setCornerRadius(f16);
                gradientDrawable5.setStroke(i17, color8);
                GradientDrawable gradientDrawable6 = new GradientDrawable();
                gradientDrawable6.setShape(0);
                gradientDrawable6.setColor(color4);
                gradientDrawable6.setCornerRadius(f16);
                gradientDrawable6.setStroke(i17, color7);
                StateListDrawable stateListDrawable2 = new StateListDrawable();
                stateListDrawable2.addState(new int[]{-16842910}, gradientDrawable4);
                stateListDrawable2.addState(new int[]{android.R.attr.state_pressed}, gradientDrawable5);
                stateListDrawable2.addState(new int[]{android.R.attr.state_enabled}, gradientDrawable6);
                this.f155313n.setBackground(stateListDrawable2);
                int[] iArr = {color2, color3, color};
                int[][] iArr2 = {new int[]{-16842910}, new int[]{android.R.attr.state_pressed}, new int[]{android.R.attr.state_enabled}};
                this.f155798v.setTextColor(new ColorStateList(iArr2, iArr));
                ColorStateList colorStateList = new ColorStateList(iArr2, iArr);
                str2 = "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp";
                SnsMethodCalculate.markStartTimeMs("setCancelBtnStyles", str2);
                float[] fArr2 = {0.0f, 0.0f, f16, f16, f16, f16, 0.0f, 0.0f};
                GradientDrawable gradientDrawable7 = new GradientDrawable();
                gradientDrawable7.setShape(0);
                gradientDrawable7.setColor(color6);
                gradientDrawable7.setCornerRadii(fArr2);
                GradientDrawable gradientDrawable8 = new GradientDrawable();
                gradientDrawable8.setShape(0);
                gradientDrawable8.setColor(color5);
                gradientDrawable8.setCornerRadii(fArr2);
                GradientDrawable gradientDrawable9 = new GradientDrawable();
                gradientDrawable9.setShape(0);
                gradientDrawable9.setColor(color4);
                gradientDrawable9.setCornerRadii(fArr2);
                StateListDrawable stateListDrawable3 = new StateListDrawable();
                stateListDrawable3.addState(new int[]{-16842910}, gradientDrawable7);
                stateListDrawable3.addState(new int[]{android.R.attr.state_pressed}, gradientDrawable8);
                stateListDrawable3.addState(new int[]{android.R.attr.state_enabled}, gradientDrawable9);
                this.f155800x.setBackground(stateListDrawable3);
                this.f155800x.setTextColor(colorStateList);
                if (o0().f315226J > 0.0f) {
                    this.f155800x.setTextSize(0, o0().f315226J);
                }
                SnsMethodCalculate.markEndTimeMs("setCancelBtnStyles", str2);
                GradientDrawable gradientDrawable10 = new GradientDrawable();
                gradientDrawable10.setColor(color);
                this.f155799w.setBackground(gradientDrawable10);
                View view = this.f155799w;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageDownloadApkBtnComp", "configDownloadBtnStyles", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageDownloadApkBtnComp", "configDownloadBtnStyles", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                if (o0().f315226J > 0.0f) {
                    i16 = 0;
                    this.f155798v.setTextSize(0, o0().f315226J);
                } else {
                    i16 = 0;
                }
                GradientDrawable gradientDrawable11 = new GradientDrawable();
                gradientDrawable11.setShape(i16);
                gradientDrawable11.setCornerRadii(fArr);
                gradientDrawable11.setColor(color5);
                GradientDrawable gradientDrawable12 = new GradientDrawable();
                gradientDrawable12.setShape(i16);
                gradientDrawable12.setCornerRadii(fArr);
                gradientDrawable12.setColor(color4);
                ClipDrawable clipDrawable = new ClipDrawable(gradientDrawable12, 3, 1);
                GradientDrawable gradientDrawable13 = new GradientDrawable();
                gradientDrawable13.setShape(i16);
                gradientDrawable13.setCornerRadii(fArr);
                gradientDrawable13.setColor(color4);
                ClipDrawable clipDrawable2 = new ClipDrawable(gradientDrawable13, 3, 1);
                Drawable[] drawableArr = new Drawable[3];
                drawableArr[i16] = gradientDrawable11;
                drawableArr[1] = clipDrawable;
                drawableArr[2] = clipDrawable2;
                LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
                layerDrawable.setId(i16, android.R.id.background);
                layerDrawable.setId(1, android.R.id.secondaryProgress);
                layerDrawable.setId(2, android.R.id.progress);
                this.F.setProgressDrawable(layerDrawable);
                this.F.setPaintColor(o0().M1);
            } else {
                str2 = "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp";
                this.f155313n.setBackgroundColor(0);
                View view2 = this.f155799w;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageDownloadApkBtnComp", "configDownloadBtnStyles", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageDownloadApkBtnComp", "configDownloadBtnStyles", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                m0();
            }
            SnsMethodCalculate.markEndTimeMs("configDownloadBtnStyles", str2);
        } else {
            str = "resizeDownloadContainerSize";
            str2 = "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp";
            layoutParams = layoutParams2;
        }
        Context context = this.f155306d;
        nx3.c cVarO0 = o0();
        Button button = this.f155798v;
        int i18 = layoutParams.width;
        SnsMethodCalculate.markStartTimeMs("updateBtnIcon", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper");
        if (nr3.d4.b(context, cVarO0, button) && i18 > 0) {
            SnsMethodCalculate.markStartTimeMs("updateBtnIconLogic", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper");
            String strL = mx3.t0.l("adId", cVarO0.Z);
            if (com.tencent.mm.sdk.platformtools.x8.K0(strL) || !com.tencent.mm.vfs.w6.k(strL)) {
                SnsMethodCalculate.markStartTimeMs("loadImage", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper");
                String str3 = cVarO0.Z;
                if (com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                    SnsMethodCalculate.markEndTimeMs("loadImage", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper");
                } else {
                    button.hashCode();
                    button.setTag(R.id.n1z, str3);
                    mx3.t0.b("adId", str3, false, 41, 0, new nr3.a4(button, str3, context, cVarO0, i18));
                    SnsMethodCalculate.markEndTimeMs("loadImage", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper");
                }
                SnsMethodCalculate.markEndTimeMs("updateBtnIconLogic", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper");
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("BtnIconUpdateHelper", "icon exists, url = " + cVarO0.Z, null);
                nr3.d4.d(context, cVarO0, button, strL, i18);
                SnsMethodCalculate.markEndTimeMs("updateBtnIconLogic", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper");
            }
        }
        SnsMethodCalculate.markEndTimeMs("updateBtnIcon", "com.tencent.mm.plugin.sns.ad.helper.BtnIconUpdateHelper");
        SnsMethodCalculate.markEndTimeMs(str, str2);
    }

    public void r0() {
        SnsMethodCalculate.markStartTimeMs("showApkDownloadBottomSheet", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1958, 90);
        pw3.b0.f(this.P, this.L, 0, 11, this.M, this.N, 1, 1);
        ((rd5.t0) rd5.t0.f344539d).B(new i3(this));
        SnsMethodCalculate.markEndTimeMs("showApkDownloadBottomSheet", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
    }

    public final String s0(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("validColorDefaultAs", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("validColorDefaultAs", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
            return str2;
        }
        if (!str.matches("#[0-9A-Fa-f]{6}([0-9A-Fa-f]{2})?")) {
            str = str2;
        }
        SnsMethodCalculate.markEndTimeMs("validColorDefaultAs", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        return str;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public int t() {
        SnsMethodCalculate.markStartTimeMs("getLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        if (this.X) {
            SnsMethodCalculate.markEndTimeMs("getLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
            return R.layout.cor;
        }
        SnsMethodCalculate.markEndTimeMs("getLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        return R.layout.coq;
    }
}
