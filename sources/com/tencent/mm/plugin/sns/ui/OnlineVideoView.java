package com.tencent.mm.plugin.sns.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.autogen.events.OnlineVideoEvent;
import com.tencent.mm.autogen.events.SnsFavFeedForDataReportEvent;
import com.tencent.mm.autogen.events.SnsFlipUIEvent;
import com.tencent.mm.autogen.events.SnsVideoMenuEvent;
import com.tencent.mm.autogen.mmdata.rpt.TPVideoPlayReportStruct;
import com.tencent.mm.platformtools.ExportFileUtil;
import com.tencent.mm.plugin.sns.config.RCSnsVideoImproveQualityConfig;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.OnlineVideoView;
import com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerVideoView;
import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView;
import com.tencent.mm.pluginsdk.ui.tools.VideoTextureView;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sendtowework.VideoData;
import com.tencent.mm.ui.widget.MMPinProgressBtn;
import com.tencent.thumbplayer.api.TPVideoInfo;
import com.tencent.thumbplayer.api.proxy.TPDownloadParamData;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Result;
import wq4.q84;
import wq4.r50;
import wq4.yv5;

/* loaded from: classes4.dex */
public class OnlineVideoView extends RelativeLayout implements com.tencent.mm.pluginsdk.ui.tools.r3, OnlineVideoViewHelper.IVideoUICallback, nt0.g {

    /* renamed from: a2 */
    public static final /* synthetic */ int f156694a2 = 0;
    public ImageView A;
    public pq3.a3 A1;
    public com.tencent.mm.pluginsdk.ui.tools.w3 B;
    public int B1;
    public ProgressBar C;
    public IVideoViewFirstFrameRenderCallback C1;
    public MMPinProgressBtn D;
    public long D1;
    public TextView E;
    public volatile boolean E1;
    public ImageView F;
    public volatile boolean F1;
    public volatile OnlineVideoViewHelper G;
    public CdnLogic.VideoInfo G1;
    public boolean H;
    public c74.w H1;
    public boolean I;
    public c74.c I1;

    /* renamed from: J */
    public boolean f156695J;
    public Activity J1;
    public int K;
    public boolean K1;
    public int L;
    public final Runnable L1;
    public int M;
    public final com.tencent.mm.sdk.platformtools.e4 M1;
    public long N;
    public final com.tencent.mm.sdk.platformtools.e4 N1;
    public final com.tencent.mm.plugin.sns.model.h0 O1;
    public long P;
    public final IListener P1;
    public int Q;
    public final IListener Q1;
    public ho4.j0 R;
    public final IListener R1;
    public boolean S;
    public final com.tencent.mm.pluginsdk.ui.tools.v3 S1;
    public boolean T;
    public long T1;
    public final com.tencent.mm.sdk.platformtools.q3 U;
    public int U1;
    public int V;
    public long V1;
    public long W;
    public int W1;
    public final boolean X1;
    public boolean Y1;
    public List Z1;

    /* renamed from: d */
    public final String f156696d;

    /* renamed from: e */
    public int f156697e;

    /* renamed from: f */
    public boolean f156698f;

    /* renamed from: g */
    public boolean f156699g;

    /* renamed from: h */
    public String f156700h;

    /* renamed from: i */
    public boolean f156701i;

    /* renamed from: l1 */
    public int f156702l1;

    /* renamed from: m */
    public Context f156703m;

    /* renamed from: n */
    public aw0.t2 f156704n;

    /* renamed from: o */
    public q84 f156705o;

    /* renamed from: p */
    public String f156706p;

    /* renamed from: p0 */
    public String f156707p0;

    /* renamed from: p1 */
    public int f156708p1;

    /* renamed from: q */
    public String f156709q;

    /* renamed from: q1 */
    public boolean f156710q1;

    /* renamed from: r */
    public com.tencent.mm.storage.w6 f156711r;

    /* renamed from: r1 */
    public t64.u f156712r1;

    /* renamed from: s */
    public int f156713s;

    /* renamed from: s1 */
    public n04.a0 f156714s1;

    /* renamed from: t */
    public int f156715t;

    /* renamed from: t1 */
    public n04.j0 f156716t1;

    /* renamed from: u */
    public int f156717u;

    /* renamed from: u1 */
    public boolean f156718u1;

    /* renamed from: v */
    public boolean f156719v;

    /* renamed from: v1 */
    public String f156720v1;

    /* renamed from: w */
    public boolean f156721w;

    /* renamed from: w1 */
    public long f156722w1;

    /* renamed from: x */
    public IVideoViewCallback f156723x;

    /* renamed from: x0 */
    public String f156724x0;

    /* renamed from: x1 */
    public long f156725x1;

    /* renamed from: y */
    public RelativeLayout f156726y;

    /* renamed from: y0 */
    public String f156727y0;

    /* renamed from: y1 */
    public int f156728y1;

    /* renamed from: z */
    public RelativeLayout f156729z;

    /* renamed from: z1 */
    public final boolean f156730z1;

    /* renamed from: com.tencent.mm.plugin.sns.ui.OnlineVideoView$1 */
    class AnonymousClass1 implements d74.u0 {
        public AnonymousClass1() {
        }

        @Override // d74.u0
        public void a() {
            SnsMethodCalculate.markStartTimeMs("onLoopStart", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$1");
            OnlineVideoView onlineVideoView = OnlineVideoView.this;
            com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(onlineVideoView), "onLoopStart", null);
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            pq3.a3 a3Var = onlineVideoView.A1;
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            if (a3Var != null) {
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                pq3.a3 a3Var2 = onlineVideoView.A1;
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                a3Var2.reset();
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                pq3.a3 a3Var3 = onlineVideoView.A1;
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                a3Var3.a(true);
            }
            SnsMethodCalculate.markEndTimeMs("onLoopStart", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$1");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.OnlineVideoView$10 */
    class AnonymousClass10 implements Runnable {
        public AnonymousClass10() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SnsInfo snsInfoJ1;
            OnlineVideoView onlineVideoView = OnlineVideoView.this;
            SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$10");
            try {
                com.tencent.mm.plugin.sns.storage.a2 a2VarIc = com.tencent.mm.plugin.sns.model.l4.ic();
                int i16 = OnlineVideoView.f156694a2;
                SnsMethodCalculate.markStartTimeMs("access$2600", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                String str = onlineVideoView.f156709q;
                SnsMethodCalculate.markEndTimeMs("access$2600", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                snsInfoJ1 = a2VarIc.J1(str);
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.n(OnlineVideoView.b(onlineVideoView), th6, "[-] Exception was thrown when report.", new Object[0]);
            }
            if (snsInfoJ1 == null) {
                com.tencent.mm.sdk.platformtools.m2.e(OnlineVideoView.b(onlineVideoView), "[-] Fail to get sns info, skip reporting. snsId:%s, url:%s", onlineVideoView.getSnsId(), OnlineVideoView.o(onlineVideoView).f408102g);
                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$10");
                return;
            }
            com.tencent.mm.app.u0 u0Var = new com.tencent.mm.app.u0(3, com.tencent.mm.app.t0.VIDEO, null);
            u0Var.f51194b = snsInfoJ1.getUserName();
            u0Var.f51196d = snsInfoJ1.field_snsId;
            u0Var.f51198f = OnlineVideoView.o(onlineVideoView).f408102g;
            SnsMethodCalculate.markStartTimeMs("access$3600", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            int i17 = onlineVideoView.f156702l1;
            SnsMethodCalculate.markEndTimeMs("access$3600", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            u0Var.f51199g = i17;
            SnsMethodCalculate.markStartTimeMs("access$3500", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            int i18 = onlineVideoView.f156708p1;
            SnsMethodCalculate.markEndTimeMs("access$3500", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            u0Var.f51200h = i18;
            u0Var.f51201i = OnlineVideoView.o(onlineVideoView).f408104i;
            u0Var.f51202j = onlineVideoView.B.getDuration();
            u0Var.f51205m = OnlineVideoView.o(onlineVideoView).M;
            com.tencent.mm.app.v0.a(u0Var);
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$10");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.OnlineVideoView$11 */
    class AnonymousClass11 implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ boolean f156738d;

        /* renamed from: e */
        public final /* synthetic */ float f156739e;

        public AnonymousClass11(boolean z16, float f16) {
            z = z16;
            f = f16;
        }

        @Override // java.lang.Runnable
        public void run() {
            SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$11");
            OnlineVideoView onlineVideoView = OnlineVideoView.this;
            String strB = OnlineVideoView.b(onlineVideoView);
            Integer numValueOf = Integer.valueOf(onlineVideoView.hashCode());
            boolean z16 = z;
            Boolean boolValueOf = Boolean.valueOf(z16);
            float f16 = f;
            com.tencent.mm.sdk.platformtools.m2.j(strB, "%d switch video model isVideoPlay %b %f", numValueOf, boolValueOf, Float.valueOf(f16));
            View view = (View) onlineVideoView.B;
            if (z16) {
                SnsMethodCalculate.markStartTimeMs("access$3700", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                RelativeLayout relativeLayout = onlineVideoView.f156726y;
                SnsMethodCalculate.markEndTimeMs("access$3700", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                relativeLayout.setAlpha(f16);
                SnsMethodCalculate.markStartTimeMs("access$3700", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                RelativeLayout relativeLayout2 = onlineVideoView.f156726y;
                SnsMethodCalculate.markEndTimeMs("access$3700", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                relativeLayout2.setVisibility(0);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Float.valueOf(f16));
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/OnlineVideoView$11", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view.setAlpha(((Float) arrayList.get(0)).floatValue());
                ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/OnlineVideoView$11", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/OnlineVideoView$11", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/OnlineVideoView$11", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                if (f16 >= 1.0d) {
                    SnsMethodCalculate.markStartTimeMs("access$3800", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    boolean z17 = onlineVideoView.Y1;
                    SnsMethodCalculate.markEndTimeMs("access$3800", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    if (!z17) {
                        SnsMethodCalculate.markStartTimeMs("access$3900", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        ImageView imageView = onlineVideoView.A;
                        SnsMethodCalculate.markEndTimeMs("access$3900", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        imageView.setVisibility(8);
                    }
                }
            } else {
                SnsMethodCalculate.markStartTimeMs("access$3700", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                RelativeLayout relativeLayout3 = onlineVideoView.f156726y;
                SnsMethodCalculate.markEndTimeMs("access$3700", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                relativeLayout3.setVisibility(8);
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ui/OnlineVideoView$11", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/OnlineVideoView$11", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                SnsMethodCalculate.markStartTimeMs("access$4000", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                SnsMethodCalculate.markEndTimeMs("access$4000", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                if (onlineVideoView.X1) {
                    SnsMethodCalculate.markStartTimeMs("access$3900", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    ImageView imageView2 = onlineVideoView.A;
                    SnsMethodCalculate.markEndTimeMs("access$3900", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    imageView2.setVisibility(0);
                }
            }
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$11");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.OnlineVideoView$12 */
    class AnonymousClass12 implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ int f156741d;

        /* renamed from: e */
        public final /* synthetic */ int f156742e;

        public AnonymousClass12(int i16, int i17) {
            i = i16;
            i = i17;
        }

        @Override // java.lang.Runnable
        public void run() {
            SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$12");
            OnlineVideoView onlineVideoView = OnlineVideoView.this;
            if (OnlineVideoView.h(onlineVideoView) != null && OnlineVideoView.h(onlineVideoView).getVisibility() != 8) {
                OnlineVideoView.h(onlineVideoView).setVisibility(8);
            }
            if (OnlineVideoView.i(onlineVideoView) != null) {
                if (OnlineVideoView.i(onlineVideoView).getVisibility() != 0) {
                    OnlineVideoView.i(onlineVideoView).setVisibility(0);
                }
                String strB = OnlineVideoView.b(onlineVideoView);
                Integer numValueOf = Integer.valueOf(onlineVideoView.hashCode());
                int i16 = i;
                Integer numValueOf2 = Integer.valueOf(i16);
                int i17 = i;
                com.tencent.mm.sdk.platformtools.m2.j(strB, "%d update progress %d %d", numValueOf, numValueOf2, Integer.valueOf(i17));
                if (OnlineVideoView.i(onlineVideoView).getMax() != i17 && i17 > 0) {
                    OnlineVideoView.i(onlineVideoView).setMax(i17);
                }
                OnlineVideoView.i(onlineVideoView).setProgress(i16);
            }
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$12");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.OnlineVideoView$13 */
    public class AnonymousClass13 implements Runnable {
        public AnonymousClass13() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$13");
            OnlineVideoView onlineVideoView = OnlineVideoView.this;
            com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(onlineVideoView), "%d show loading. downloadMode %d", Integer.valueOf(onlineVideoView.hashCode()), Integer.valueOf(OnlineVideoView.m(onlineVideoView)));
            if (OnlineVideoView.m(onlineVideoView) == 1) {
                if (OnlineVideoView.h(onlineVideoView) != null && OnlineVideoView.h(onlineVideoView).getVisibility() != 0) {
                    OnlineVideoView.h(onlineVideoView).setVisibility(0);
                }
                if (OnlineVideoView.i(onlineVideoView) != null && OnlineVideoView.i(onlineVideoView).getVisibility() != 8) {
                    OnlineVideoView.i(onlineVideoView).setVisibility(8);
                }
            }
            if (OnlineVideoView.m(onlineVideoView) == 2) {
                if (OnlineVideoView.i(onlineVideoView) != null && OnlineVideoView.i(onlineVideoView).getVisibility() != 0) {
                    OnlineVideoView.i(onlineVideoView).setVisibility(0);
                }
                if (OnlineVideoView.h(onlineVideoView) != null && OnlineVideoView.h(onlineVideoView).getVisibility() != 8) {
                    OnlineVideoView.h(onlineVideoView).setVisibility(8);
                }
            }
            if (OnlineVideoView.m(onlineVideoView) == 3) {
                if (OnlineVideoView.i(onlineVideoView) != null && OnlineVideoView.i(onlineVideoView).getVisibility() != 0) {
                    OnlineVideoView.i(onlineVideoView).setVisibility(0);
                    OnlineVideoView.i(onlineVideoView).a();
                }
                if (OnlineVideoView.h(onlineVideoView) != null && OnlineVideoView.h(onlineVideoView).getVisibility() != 8) {
                    OnlineVideoView.h(onlineVideoView).setVisibility(8);
                }
            }
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$13");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.OnlineVideoView$14 */
    class AnonymousClass14 implements Runnable {
        public AnonymousClass14() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$14");
            OnlineVideoView onlineVideoView = OnlineVideoView.this;
            if (OnlineVideoView.h(onlineVideoView) != null && OnlineVideoView.h(onlineVideoView).getVisibility() != 8) {
                com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(onlineVideoView), "%d hide loading.", Integer.valueOf(onlineVideoView.hashCode()));
                OnlineVideoView.h(onlineVideoView).setVisibility(8);
            }
            if (OnlineVideoView.i(onlineVideoView) != null && OnlineVideoView.i(onlineVideoView).getVisibility() != 8) {
                com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(onlineVideoView), "%d hide progress.", Integer.valueOf(onlineVideoView.hashCode()));
                OnlineVideoView.i(onlineVideoView).setVisibility(8);
            }
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$14");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.OnlineVideoView$15 */
    class AnonymousClass15 implements Runnable {
        public AnonymousClass15() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$15");
            OnlineVideoView onlineVideoView = OnlineVideoView.this;
            if (onlineVideoView.B != null && onlineVideoView.G != null) {
                OnlineVideoView.this.G.c(OnlineVideoView.this.B.getCurrentPosition() / 1000);
            }
            OnlineVideoView onlineVideoView2 = OnlineVideoView.this;
            SnsMethodCalculate.markStartTimeMs("access$4200", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            com.tencent.mm.sdk.platformtools.e4 e4Var = onlineVideoView2.M1;
            SnsMethodCalculate.markEndTimeMs("access$4200", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            e4Var.c(500L, 500L);
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$15");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.OnlineVideoView$16 */
    public class AnonymousClass16 implements com.tencent.mm.sdk.platformtools.d4 {
        public AnonymousClass16() {
        }

        @Override // com.tencent.mm.sdk.platformtools.d4
        public boolean onTimerExpired() {
            Object obj;
            SnsMethodCalculate.markStartTimeMs("onTimerExpired", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$16");
            if (OnlineVideoView.this.G == null || (obj = OnlineVideoView.this.B) == null) {
                SnsMethodCalculate.markEndTimeMs("onTimerExpired", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$16");
                return false;
            }
            if (((View) obj).getAlpha() < 1.0f) {
                com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(OnlineVideoView.this), "onlineVideoTimer switchVideoModel", null);
                OnlineVideoView onlineVideoView = OnlineVideoView.this;
                SnsMethodCalculate.markStartTimeMs("access$4300", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                onlineVideoView.T(true, 1.0f);
                SnsMethodCalculate.markEndTimeMs("access$4300", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            }
            if (OnlineVideoView.this.B.isPlaying()) {
                OnlineVideoView.k(OnlineVideoView.this);
            }
            try {
                OnlineVideoViewHelper onlineVideoViewHelper = OnlineVideoView.this.G;
                onlineVideoViewHelper.getClass();
                SnsMethodCalculate.markStartTimeMs("isStreaming", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                boolean z16 = !com.tencent.mm.sdk.platformtools.x8.K0(onlineVideoViewHelper.f156798k);
                SnsMethodCalculate.markEndTimeMs("isStreaming", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                if (!z16) {
                    SnsMethodCalculate.markEndTimeMs("onTimerExpired", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$16");
                    return false;
                }
                int currentPosition = OnlineVideoView.this.B.getCurrentPosition();
                OnlineVideoView.this.X(currentPosition);
                boolean zC = OnlineVideoView.this.G.c(currentPosition / 1000);
                SnsMethodCalculate.markEndTimeMs("onTimerExpired", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$16");
                return zC;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e(OnlineVideoView.b(OnlineVideoView.this), "online video timer check error : " + e16.toString(), null);
                SnsMethodCalculate.markEndTimeMs("onTimerExpired", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$16");
                return false;
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.OnlineVideoView$17 */
    public class AnonymousClass17 implements com.tencent.mm.sdk.platformtools.d4 {
        public AnonymousClass17() {
        }

        @Override // com.tencent.mm.sdk.platformtools.d4
        public boolean onTimerExpired() {
            SnsMethodCalculate.markStartTimeMs("onTimerExpired", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$17");
            OnlineVideoView onlineVideoView = OnlineVideoView.this;
            Object obj = onlineVideoView.B;
            if (obj == null) {
                SnsMethodCalculate.markEndTimeMs("onTimerExpired", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$17");
                return false;
            }
            if (((View) obj).getAlpha() < 1.0f) {
                com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(onlineVideoView), "offlineVideoTimer switchVideoModel", null);
                SnsMethodCalculate.markStartTimeMs("access$4300", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                onlineVideoView.T(true, 1.0f);
                SnsMethodCalculate.markEndTimeMs("access$4300", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            }
            if (onlineVideoView.B.isPlaying()) {
                OnlineVideoView.k(onlineVideoView);
                onlineVideoView.X(onlineVideoView.B.getCurrentPosition());
            }
            SnsMethodCalculate.markEndTimeMs("onTimerExpired", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$17");
            return true;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.OnlineVideoView$18 */
    public class AnonymousClass18 implements com.tencent.mm.plugin.sns.model.h0 {

        /* renamed from: com.tencent.mm.plugin.sns.ui.OnlineVideoView$18$1 */
        class AnonymousClass1 implements Runnable {

            /* renamed from: d */
            public final /* synthetic */ boolean f156750d;

            /* renamed from: e */
            public final /* synthetic */ String f156751e;

            public AnonymousClass1(boolean z16, String str) {
                z = z16;
                str = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$18$1");
                AnonymousClass18 anonymousClass18 = AnonymousClass18.this;
                String strB = OnlineVideoView.b(OnlineVideoView.this);
                OnlineVideoView onlineVideoView = OnlineVideoView.this;
                Integer numValueOf = Integer.valueOf(onlineVideoView.hashCode());
                boolean z16 = z;
                com.tencent.mm.sdk.platformtools.m2.j(strB, "%d weixin download finish[%b], go to prepare video", numValueOf, Boolean.valueOf(z16));
                if (OnlineVideoView.o(onlineVideoView) != null && z16 && com.tencent.mm.sdk.platformtools.x8.D0(OnlineVideoView.o(onlineVideoView).f408099d, str)) {
                    String strJ = OnlineVideoView.j(onlineVideoView);
                    com.tencent.mm.sdk.platformtools.u2 u2Var = com.tencent.mm.plugin.sns.model.d7.f154375a;
                    SnsMethodCalculate.markStartTimeMs("postSnsVideo", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
                    com.tencent.mm.plugin.sns.model.d7.x(strJ, "", 0);
                    SnsMethodCalculate.markEndTimeMs("postSnsVideo", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
                    String strI = com.tencent.mm.plugin.sns.model.d7.i(OnlineVideoView.j(onlineVideoView), OnlineVideoView.o(onlineVideoView));
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(strI)) {
                        onlineVideoView.D(strI, false);
                    }
                }
                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$18$1");
            }
        }

        public AnonymousClass18() {
        }

        @Override // com.tencent.mm.plugin.sns.model.h0
        public void onImageFinish(String str, int i16, boolean z16) {
            SnsMethodCalculate.markStartTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$18");
            SnsMethodCalculate.markEndTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$18");
        }

        @Override // com.tencent.mm.plugin.sns.model.h0
        public void onSetbg() {
            SnsMethodCalculate.markStartTimeMs("onSetbg", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$18");
            SnsMethodCalculate.markEndTimeMs("onSetbg", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$18");
        }

        @Override // com.tencent.mm.plugin.sns.model.h0
        public void onSightFinish(String str, boolean z16) {
            SnsMethodCalculate.markStartTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$18");
            OnlineVideoView.c(OnlineVideoView.this).postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoView.18.1

                /* renamed from: d */
                public final /* synthetic */ boolean f156750d;

                /* renamed from: e */
                public final /* synthetic */ String f156751e;

                public AnonymousClass1(boolean z162, String str2) {
                    z = z162;
                    str = str2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$18$1");
                    AnonymousClass18 anonymousClass18 = AnonymousClass18.this;
                    String strB = OnlineVideoView.b(OnlineVideoView.this);
                    OnlineVideoView onlineVideoView = OnlineVideoView.this;
                    Integer numValueOf = Integer.valueOf(onlineVideoView.hashCode());
                    boolean z162 = z;
                    com.tencent.mm.sdk.platformtools.m2.j(strB, "%d weixin download finish[%b], go to prepare video", numValueOf, Boolean.valueOf(z162));
                    if (OnlineVideoView.o(onlineVideoView) != null && z162 && com.tencent.mm.sdk.platformtools.x8.D0(OnlineVideoView.o(onlineVideoView).f408099d, str)) {
                        String strJ = OnlineVideoView.j(onlineVideoView);
                        com.tencent.mm.sdk.platformtools.u2 u2Var = com.tencent.mm.plugin.sns.model.d7.f154375a;
                        SnsMethodCalculate.markStartTimeMs("postSnsVideo", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
                        com.tencent.mm.plugin.sns.model.d7.x(strJ, "", 0);
                        SnsMethodCalculate.markEndTimeMs("postSnsVideo", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
                        String strI = com.tencent.mm.plugin.sns.model.d7.i(OnlineVideoView.j(onlineVideoView), OnlineVideoView.o(onlineVideoView));
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(strI)) {
                            onlineVideoView.D(strI, false);
                        }
                    }
                    SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$18$1");
                }
            }, 100L);
            SnsMethodCalculate.markEndTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$18");
        }

        @Override // com.tencent.mm.plugin.sns.model.h0
        public void onThumbFinish(String str) {
            SnsMethodCalculate.markStartTimeMs("onThumbFinish", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$18");
            SnsMethodCalculate.markEndTimeMs("onThumbFinish", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$18");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.OnlineVideoView$19 */
    public class AnonymousClass19 extends IListener<SnsVideoMenuEvent> {
        public AnonymousClass19(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 413312424;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$19");
            SnsVideoMenuEvent snsVideoMenuEvent = (SnsVideoMenuEvent) iEvent;
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$19");
            OnlineVideoView onlineVideoView = OnlineVideoView.this;
            com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(onlineVideoView), "%d sns video menu event local id[%s, %s], enable:%s", Integer.valueOf(onlineVideoView.hashCode()), snsVideoMenuEvent.f52191g.f212873d, OnlineVideoView.j(onlineVideoView), Boolean.valueOf(onlineVideoView.K1));
            dl.fx fxVar = snsVideoMenuEvent.f52191g;
            if (com.tencent.mm.sdk.platformtools.x8.D0(fxVar.f212873d, OnlineVideoView.j(onlineVideoView)) && onlineVideoView.K1) {
                int i16 = fxVar.f212870a;
                if (i16 == 1) {
                    OnlineVideoView.n(onlineVideoView, fxVar.f212874e);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$19");
                } else {
                    String str = onlineVideoView.f156696d;
                    if (i16 == 2) {
                        int i17 = fxVar.f212871b;
                        boolean z16 = fxVar.f212872c;
                        SnsMethodCalculate.markStartTimeMs("access$4500", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        SnsMethodCalculate.markStartTimeMs("handleFavVideoEvent", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        if (onlineVideoView.f156717u > 0) {
                            com.tencent.mm.sdk.platformtools.m2.s(str, "fav video now, do nothing.", null);
                            SnsMethodCalculate.markEndTimeMs("handleFavVideoEvent", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        } else {
                            String strO = com.tencent.mm.plugin.sns.model.d7.o(onlineVideoView.f156706p, onlineVideoView.f156705o);
                            com.tencent.mm.sdk.platformtools.m2.j(str, "%d fav video req code %d fromMain %b, download finish path %s", Integer.valueOf(onlineVideoView.hashCode()), Integer.valueOf(i17), Boolean.valueOf(z16), strO);
                            if (com.tencent.mm.sdk.platformtools.x8.K0(strO)) {
                                onlineVideoView.f156717u = i17;
                                onlineVideoView.f156719v = z16;
                                onlineVideoView.P(true, 35, true);
                                onlineVideoView.O();
                                SnsMethodCalculate.markStartTimeMs("rptDownloadByFavVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 224L, 1L, false);
                                SnsMethodCalculate.markEndTimeMs("rptDownloadByFavVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            } else {
                                SnsMethodCalculate.markStartTimeMs("favDownloadedVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                onlineVideoView.U.post(onlineVideoView.new AnonymousClass8(i17, z16));
                                SnsMethodCalculate.markEndTimeMs("favDownloadedVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            }
                            SnsMethodCalculate.markEndTimeMs("handleFavVideoEvent", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        }
                        SnsMethodCalculate.markEndTimeMs("access$4500", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$19");
                    } else {
                        if (i16 == 3) {
                            SnsMethodCalculate.markStartTimeMs("access$4600", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            SnsMethodCalculate.markStartTimeMs("handleSaveVideoEvent", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            String strO2 = com.tencent.mm.plugin.sns.model.d7.o(onlineVideoView.f156706p, onlineVideoView.f156705o);
                            com.tencent.mm.sdk.platformtools.m2.j(str, "%d save video, download finish path %s", Integer.valueOf(onlineVideoView.hashCode()), strO2);
                            if (com.tencent.mm.sdk.platformtools.x8.K0(strO2)) {
                                onlineVideoView.f156721w = true;
                                onlineVideoView.P(true, 34, true);
                                onlineVideoView.O();
                                SnsMethodCalculate.markStartTimeMs("rptDownloadBySaveVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 220L, 1L, false);
                                SnsMethodCalculate.markEndTimeMs("rptDownloadBySaveVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            } else {
                                onlineVideoView.I();
                            }
                            SnsMethodCalculate.markEndTimeMs("handleSaveVideoEvent", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            SnsMethodCalculate.markEndTimeMs("access$4600", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        }
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$19");
                    }
                }
            } else {
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$19");
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$19");
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.OnlineVideoView$2 */
    class AnonymousClass2 implements com.tencent.mm.pluginsdk.ui.tools.s3 {

        /* renamed from: d */
        public final /* synthetic */ Context f156754d;

        public AnonymousClass2(Context context) {
            context = context;
        }

        @Override // com.tencent.mm.pluginsdk.ui.tools.s3
        public void k(int i16, int i17) {
            SnsMethodCalculate.markStartTimeMs("onInfo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$2");
            OnlineVideoView onlineVideoView = OnlineVideoView.this;
            if (i16 == 701) {
                onlineVideoView.f156718u1 = true;
                SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                onlineVideoView.O();
                SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            } else if (i16 == 702) {
                onlineVideoView.f156718u1 = false;
                OnlineVideoView.k(onlineVideoView);
            } else if (i16 == 3) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                int i18 = OnlineVideoView.f156694a2;
                SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                long j16 = onlineVideoView.f156722w1;
                SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                long j17 = jCurrentTimeMillis - j16;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                SnsMethodCalculate.markStartTimeMs("access$502", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                onlineVideoView.f156725x1 = jCurrentTimeMillis2;
                SnsMethodCalculate.markEndTimeMs("access$502", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(onlineVideoView), "finish switch define ,cost:%d", Long.valueOf(j17));
                SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                c74.w wVar = onlineVideoView.H1;
                SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                StringBuilder sb6 = new StringBuilder("onSwitchDefineFinish media id:");
                TPVideoPlayReportStruct tPVideoPlayReportStruct = wVar.f20291a;
                sb6.append(tPVideoPlayReportStruct.f58130g);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TPPlayerReporter", sb6.toString(), null);
                tPVideoPlayReportStruct.W = System.currentTimeMillis();
                if (OnlineVideoView.o(onlineVideoView) != null) {
                    c74.u uVar = c74.u.f20288a;
                    String mediaId = OnlineVideoView.o(onlineVideoView).f408099d;
                    kotlin.jvm.internal.o.g(mediaId, "mediaId");
                    uVar.e(new c74.q(mediaId, (int) j17));
                }
                n04.a0 a0Var = onlineVideoView.f156714s1;
                if (a0Var != null) {
                    a0Var.m();
                }
                SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                if (onlineVideoView.f156730z1) {
                    tw4.u7.makeText(context, String.format("\u7801\u7387\u5207\u6362\u5b8c\u6210\uff0c\u8017\u65f6:%d", Long.valueOf(j17)), 1).show();
                }
            }
            SnsMethodCalculate.markEndTimeMs("onInfo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$2");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.OnlineVideoView$20 */
    public class AnonymousClass20 extends IListener<SnsFlipUIEvent> {

        /* renamed from: com.tencent.mm.plugin.sns.ui.OnlineVideoView$20$1 */
        class AnonymousClass1 implements Runnable {

            /* renamed from: d */
            public final /* synthetic */ SnsFlipUIEvent f156757d;

            public AnonymousClass1(SnsFlipUIEvent snsFlipUIEvent) {
                snsFlipUIEvent = snsFlipUIEvent;
            }

            @Override // java.lang.Runnable
            public void run() {
                SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$20$1");
                String str = snsFlipUIEvent.f52150g.f213956c;
                AnonymousClass20 anonymousClass20 = AnonymousClass20.this;
                boolean zD0 = com.tencent.mm.sdk.platformtools.x8.D0(str, OnlineVideoView.j(OnlineVideoView.this));
                OnlineVideoView onlineVideoView = OnlineVideoView.this;
                if (zD0) {
                    SnsMethodCalculate.markStartTimeMs("access$4700", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    boolean z16 = onlineVideoView.f156695J;
                    SnsMethodCalculate.markEndTimeMs("access$4700", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    if (z16) {
                        onlineVideoView.requestLayout();
                    } else {
                        SnsMethodCalculate.markStartTimeMs("access$4702", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        onlineVideoView.f156695J = true;
                        SnsMethodCalculate.markEndTimeMs("access$4702", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        onlineVideoView.z();
                    }
                } else {
                    SnsMethodCalculate.markStartTimeMs("access$4702", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    onlineVideoView.f156695J = false;
                    SnsMethodCalculate.markEndTimeMs("access$4702", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    onlineVideoView.getClass();
                    SnsMethodCalculate.markStartTimeMs("unRegSnsFlipUiEvent", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    onlineVideoView.hashCode();
                    onlineVideoView.Q1.dead();
                    SnsMethodCalculate.markEndTimeMs("unRegSnsFlipUiEvent", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    onlineVideoView.y();
                }
                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$20$1");
            }
        }

        public AnonymousClass20(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1879000847;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$20");
            SnsFlipUIEvent snsFlipUIEvent = (SnsFlipUIEvent) iEvent;
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$20");
            OnlineVideoView onlineVideoView = OnlineVideoView.this;
            String strB = OnlineVideoView.b(onlineVideoView);
            Integer numValueOf = Integer.valueOf(onlineVideoView.hashCode());
            String str = snsFlipUIEvent.f52150g.f213956c;
            String strJ = OnlineVideoView.j(onlineVideoView);
            dl.qv qvVar = snsFlipUIEvent.f52150g;
            Integer numValueOf2 = Integer.valueOf(qvVar.f213955b);
            SnsMethodCalculate.markStartTimeMs("access$4700", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            boolean z16 = onlineVideoView.f156695J;
            SnsMethodCalculate.markEndTimeMs("access$4700", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            com.tencent.mm.sdk.platformtools.m2.j(strB, "%d sns flip ui event. local id[%s, %s] opcode %d hadUiEvent %b", numValueOf, str, strJ, numValueOf2, Boolean.valueOf(z16));
            int i16 = qvVar.f213955b;
            if (i16 == 2) {
                Context context = qvVar.f213954a;
                if (context != null) {
                    SnsMethodCalculate.markStartTimeMs("access$3100", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    Context context2 = onlineVideoView.f156703m;
                    SnsMethodCalculate.markEndTimeMs("access$3100", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    if (context == context2) {
                        SnsMethodCalculate.markStartTimeMs("access$4702", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        onlineVideoView.f156695J = false;
                        SnsMethodCalculate.markEndTimeMs("access$4702", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        SnsMethodCalculate.markStartTimeMs("unRegSnsFlipUiEvent", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        onlineVideoView.hashCode();
                        onlineVideoView.Q1.dead();
                        SnsMethodCalculate.markEndTimeMs("unRegSnsFlipUiEvent", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        onlineVideoView.y();
                    }
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$20");
            } else {
                if (i16 == 1) {
                    OnlineVideoView.c(onlineVideoView).post(new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoView.20.1

                        /* renamed from: d */
                        public final /* synthetic */ SnsFlipUIEvent f156757d;

                        public AnonymousClass1(SnsFlipUIEvent snsFlipUIEvent2) {
                            snsFlipUIEvent = snsFlipUIEvent2;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$20$1");
                            String str2 = snsFlipUIEvent.f52150g.f213956c;
                            AnonymousClass20 anonymousClass20 = AnonymousClass20.this;
                            boolean zD0 = com.tencent.mm.sdk.platformtools.x8.D0(str2, OnlineVideoView.j(OnlineVideoView.this));
                            OnlineVideoView onlineVideoView2 = OnlineVideoView.this;
                            if (zD0) {
                                SnsMethodCalculate.markStartTimeMs("access$4700", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                boolean z162 = onlineVideoView2.f156695J;
                                SnsMethodCalculate.markEndTimeMs("access$4700", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                if (z162) {
                                    onlineVideoView2.requestLayout();
                                } else {
                                    SnsMethodCalculate.markStartTimeMs("access$4702", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    onlineVideoView2.f156695J = true;
                                    SnsMethodCalculate.markEndTimeMs("access$4702", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    onlineVideoView2.z();
                                }
                            } else {
                                SnsMethodCalculate.markStartTimeMs("access$4702", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                onlineVideoView2.f156695J = false;
                                SnsMethodCalculate.markEndTimeMs("access$4702", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                onlineVideoView2.getClass();
                                SnsMethodCalculate.markStartTimeMs("unRegSnsFlipUiEvent", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                onlineVideoView2.hashCode();
                                onlineVideoView2.Q1.dead();
                                SnsMethodCalculate.markEndTimeMs("unRegSnsFlipUiEvent", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                onlineVideoView2.y();
                            }
                            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$20$1");
                        }
                    });
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$20");
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$20");
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.OnlineVideoView$21 */
    public class AnonymousClass21 extends IListener<OnlineVideoEvent> {
        public AnonymousClass21(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -2133747774;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$21");
            OnlineVideoEvent onlineVideoEvent = (OnlineVideoEvent) iEvent;
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$21");
            if (OnlineVideoView.this.G == null) {
                com.tencent.mm.sdk.platformtools.m2.s(OnlineVideoView.b(OnlineVideoView.this), "%d online video helper is null.", Integer.valueOf(OnlineVideoView.this.hashCode()));
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$21");
            } else {
                com.tencent.mm.sdk.platformtools.m2.s(OnlineVideoView.b(OnlineVideoView.this), "OnlineVideoEvent is received, the OnlineVideoEvent opcode is " + onlineVideoEvent.f51936g.f213290a, null);
                com.tencent.mm.sdk.platformtools.m2.s(OnlineVideoView.b(OnlineVideoView.this), "OnlineVideoEvent is received, the OnlineVideoEvent length is " + onlineVideoEvent.f51936g.f213294e, null);
                com.tencent.mm.sdk.platformtools.m2.s(OnlineVideoView.b(OnlineVideoView.this), "OnlineVideoEvent is received, the OnlineVideoEvent offset is " + onlineVideoEvent.f51936g.f213293d, null);
                com.tencent.mm.sdk.platformtools.m2.s(OnlineVideoView.b(OnlineVideoView.this), "OnlineVideoEvent is received, the OnlineVideoEvent mediaId is " + onlineVideoEvent.f51936g.f213292c, null);
                com.tencent.mm.sdk.platformtools.m2.s(OnlineVideoView.b(OnlineVideoView.this), "OnlineVideoEvent is received, the OnlineVideoEvent retCode is " + onlineVideoEvent.f51936g.f213291b, null);
                com.tencent.mm.sdk.platformtools.m2.s(OnlineVideoView.b(OnlineVideoView.this), "OnlineVideoEvent is received, the OnlineVideoEvent startDownload is " + onlineVideoEvent.f51936g.f213295f, null);
                try {
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e(OnlineVideoView.b(OnlineVideoView.this), "online video callback error: " + e16.toString(), null);
                }
                if (OnlineVideoView.this.G.b(onlineVideoEvent.f51936g.f213292c)) {
                    dl.jn jnVar = onlineVideoEvent.f51936g;
                    int i16 = jnVar.f213291b;
                    if (i16 == -21112) {
                        OnlineVideoView onlineVideoView = OnlineVideoView.this;
                        onlineVideoView.getClass();
                        SnsMethodCalculate.markStartTimeMs("dealSnsVideoChange", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        SnsMethodCalculate.markStartTimeMs("rptSnsVideoChange", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 218L, 1L, false);
                        SnsMethodCalculate.markEndTimeMs("rptSnsVideoChange", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        onlineVideoView.U.post(new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoView.26
                            public AnonymousClass26() {
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$26");
                                String strB = OnlineVideoView.b(OnlineVideoView.this);
                                Integer numValueOf = Integer.valueOf(OnlineVideoView.this.hashCode());
                                OnlineVideoView onlineVideoView2 = OnlineVideoView.this;
                                SnsMethodCalculate.markStartTimeMs("access$4800", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                boolean z16 = onlineVideoView2.H;
                                SnsMethodCalculate.markEndTimeMs("access$4800", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                com.tencent.mm.sdk.platformtools.m2.s(strB, "%d deal sns video change isOnlinePlay[%b]", numValueOf, Boolean.valueOf(z16));
                                OnlineVideoView onlineVideoView3 = OnlineVideoView.this;
                                SnsMethodCalculate.markStartTimeMs("access$4800", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                boolean z17 = onlineVideoView3.H;
                                SnsMethodCalculate.markEndTimeMs("access$4800", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                if (z17) {
                                    OnlineVideoView onlineVideoView4 = OnlineVideoView.this;
                                    SnsMethodCalculate.markStartTimeMs("access$5200", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    onlineVideoView4.v();
                                    SnsMethodCalculate.markEndTimeMs("access$5200", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    OnlineVideoView.this.B.stop();
                                    OnlineVideoView.this.q();
                                    String strP = com.tencent.mm.plugin.sns.model.d7.p(OnlineVideoView.o(OnlineVideoView.this));
                                    boolean zH = com.tencent.mm.vfs.w6.h(strP);
                                    if (OnlineVideoView.this.G != null) {
                                        OnlineVideoView.this.G.p();
                                        OnlineVideoView.this.G.d();
                                        OnlineVideoView onlineVideoView5 = OnlineVideoView.this;
                                        onlineVideoView5.G = new OnlineVideoViewHelper(onlineVideoView5);
                                    }
                                    t64.u uVar = OnlineVideoView.this.f156712r1;
                                    if (uVar != null) {
                                        ((t64.k) uVar).p();
                                        OnlineVideoView.this.f156712r1 = null;
                                    }
                                    com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(OnlineVideoView.this), "%d delete video file[%b] [%s]", Integer.valueOf(OnlineVideoView.this.hashCode()), Boolean.valueOf(zH), strP);
                                    OnlineVideoView onlineVideoView6 = OnlineVideoView.this;
                                    SnsMethodCalculate.markStartTimeMs("access$5302", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    onlineVideoView6.M = 0;
                                    SnsMethodCalculate.markEndTimeMs("access$5302", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    OnlineVideoView onlineVideoView7 = OnlineVideoView.this;
                                    SnsMethodCalculate.markStartTimeMs("access$5400", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    onlineVideoView7.V();
                                    SnsMethodCalculate.markEndTimeMs("access$5400", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                }
                                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$26");
                            }
                        });
                        SnsMethodCalculate.markEndTimeMs("dealSnsVideoChange", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$21");
                    } else if (i16 == 0 || i16 == -21006) {
                        switch (jnVar.f213290a) {
                            case 1:
                                OnlineVideoViewHelper onlineVideoViewHelper = OnlineVideoView.this.G;
                                dl.jn jnVar2 = onlineVideoEvent.f51936g;
                                onlineVideoViewHelper.g(jnVar2.f213293d, jnVar2.f213295f, jnVar2.f213296g);
                                OnlineVideoView onlineVideoView2 = OnlineVideoView.this;
                                SnsMethodCalculate.markStartTimeMs("access$4802", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                onlineVideoView2.H = true;
                                SnsMethodCalculate.markEndTimeMs("access$4802", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                break;
                            case 2:
                                OnlineVideoViewHelper onlineVideoViewHelper2 = OnlineVideoView.this.G;
                                dl.jn jnVar3 = onlineVideoEvent.f51936g;
                                onlineVideoViewHelper2.f(jnVar3.f213292c, jnVar3.f213293d, jnVar3.f213294e);
                                if (onlineVideoEvent.f51936g.f213294e > 0) {
                                    OnlineVideoView.this.R(true);
                                    break;
                                }
                                break;
                            case 3:
                                OnlineVideoView.this.R(true);
                                break;
                            case 4:
                                com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(OnlineVideoView.this), "%d download finish. cdnMediaId %s sendReqCode %d favFromScene %d", Integer.valueOf(OnlineVideoView.this.hashCode()), onlineVideoEvent.f51936g.f213292c, Integer.valueOf(OnlineVideoView.e(OnlineVideoView.this)), Integer.valueOf(OnlineVideoView.f(OnlineVideoView.this)));
                                OnlineVideoView.this.G.i();
                                if (OnlineVideoView.e(OnlineVideoView.this) <= 0) {
                                    if (OnlineVideoView.f(OnlineVideoView.this) <= 0) {
                                        OnlineVideoView onlineVideoView3 = OnlineVideoView.this;
                                        SnsMethodCalculate.markStartTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                        boolean z16 = onlineVideoView3.f156721w;
                                        SnsMethodCalculate.markEndTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                        if (!z16) {
                                            OnlineVideoView.this.R(true);
                                            break;
                                        } else {
                                            OnlineVideoView.k(OnlineVideoView.this);
                                            OnlineVideoView onlineVideoView4 = OnlineVideoView.this;
                                            SnsMethodCalculate.markStartTimeMs("access$2000", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                            onlineVideoView4.I();
                                            SnsMethodCalculate.markEndTimeMs("access$2000", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                            break;
                                        }
                                    } else {
                                        OnlineVideoView.k(OnlineVideoView.this);
                                        OnlineVideoView onlineVideoView5 = OnlineVideoView.this;
                                        int iF = OnlineVideoView.f(onlineVideoView5);
                                        OnlineVideoView onlineVideoView6 = OnlineVideoView.this;
                                        SnsMethodCalculate.markStartTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                        boolean z17 = onlineVideoView6.f156719v;
                                        SnsMethodCalculate.markEndTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                        SnsMethodCalculate.markStartTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                        SnsMethodCalculate.markStartTimeMs("favDownloadedVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                        onlineVideoView5.U.post(onlineVideoView5.new AnonymousClass8(iF, z17));
                                        SnsMethodCalculate.markEndTimeMs("favDownloadedVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                        SnsMethodCalculate.markEndTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                        break;
                                    }
                                } else {
                                    OnlineVideoView.k(OnlineVideoView.this);
                                    OnlineVideoView onlineVideoView7 = OnlineVideoView.this;
                                    int iE = OnlineVideoView.e(onlineVideoView7);
                                    SnsMethodCalculate.markStartTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    onlineVideoView7.L(iE);
                                    SnsMethodCalculate.markEndTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    break;
                                }
                            case 5:
                                if (OnlineVideoView.m(OnlineVideoView.this) != 1) {
                                    if (OnlineVideoView.m(OnlineVideoView.this) == 2) {
                                        OnlineVideoView onlineVideoView8 = OnlineVideoView.this;
                                        dl.jn jnVar4 = onlineVideoEvent.f51936g;
                                        int i17 = jnVar4.f213293d;
                                        int i18 = jnVar4.f213294e;
                                        SnsMethodCalculate.markStartTimeMs("access$4900", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                        onlineVideoView8.getClass();
                                        SnsMethodCalculate.markStartTimeMs("updateProgress", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                        onlineVideoView8.U.post(new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoView.12

                                            /* renamed from: d */
                                            public final /* synthetic */ int f156741d;

                                            /* renamed from: e */
                                            public final /* synthetic */ int f156742e;

                                            public AnonymousClass12(int i172, int i182) {
                                                i = i172;
                                                i = i182;
                                            }

                                            @Override // java.lang.Runnable
                                            public void run() {
                                                SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$12");
                                                OnlineVideoView onlineVideoView9 = OnlineVideoView.this;
                                                if (OnlineVideoView.h(onlineVideoView9) != null && OnlineVideoView.h(onlineVideoView9).getVisibility() != 8) {
                                                    OnlineVideoView.h(onlineVideoView9).setVisibility(8);
                                                }
                                                if (OnlineVideoView.i(onlineVideoView9) != null) {
                                                    if (OnlineVideoView.i(onlineVideoView9).getVisibility() != 0) {
                                                        OnlineVideoView.i(onlineVideoView9).setVisibility(0);
                                                    }
                                                    String strB = OnlineVideoView.b(onlineVideoView9);
                                                    Integer numValueOf = Integer.valueOf(onlineVideoView9.hashCode());
                                                    int i162 = i;
                                                    Integer numValueOf2 = Integer.valueOf(i162);
                                                    int i172 = i;
                                                    com.tencent.mm.sdk.platformtools.m2.j(strB, "%d update progress %d %d", numValueOf, numValueOf2, Integer.valueOf(i172));
                                                    if (OnlineVideoView.i(onlineVideoView9).getMax() != i172 && i172 > 0) {
                                                        OnlineVideoView.i(onlineVideoView9).setMax(i172);
                                                    }
                                                    OnlineVideoView.i(onlineVideoView9).setProgress(i162);
                                                }
                                                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$12");
                                            }
                                        });
                                        SnsMethodCalculate.markEndTimeMs("updateProgress", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                        SnsMethodCalculate.markEndTimeMs("access$4900", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                        break;
                                    }
                                } else {
                                    OnlineVideoViewHelper onlineVideoViewHelper3 = OnlineVideoView.this.G;
                                    dl.jn jnVar5 = onlineVideoEvent.f51936g;
                                    onlineVideoViewHelper3.h(jnVar5.f213292c, jnVar5.f213293d, jnVar5.f213294e);
                                    break;
                                }
                                break;
                            case 6:
                                OnlineVideoViewHelper onlineVideoViewHelper4 = OnlineVideoView.this.G;
                                onlineVideoViewHelper4.getClass();
                                SnsMethodCalculate.markStartTimeMs("dealHadDupVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                                com.tencent.mm.sdk.platformtools.m2.j(onlineVideoViewHelper4.f156788a, "deal had dup video. cdnMediaId %s", onlineVideoViewHelper4.f156798k);
                                onlineVideoViewHelper4.l();
                                SnsMethodCalculate.markEndTimeMs("dealHadDupVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                                break;
                            default:
                                com.tencent.mm.sdk.platformtools.m2.s(OnlineVideoView.b(OnlineVideoView.this), "%d unknown event opcode %d", Integer.valueOf(OnlineVideoView.this.hashCode()), Integer.valueOf(onlineVideoEvent.f51936g.f213290a));
                                break;
                        }
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$21");
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.s(OnlineVideoView.b(OnlineVideoView.this), "%d stream download online video error. retCode %d ", Integer.valueOf(OnlineVideoView.this.hashCode()), Integer.valueOf(onlineVideoEvent.f51936g.f213291b));
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$21");
                    }
                } else {
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$21");
                }
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$21");
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.OnlineVideoView$22 */
    public class AnonymousClass22 implements com.tencent.mm.pluginsdk.ui.tools.v3 {
        public AnonymousClass22() {
        }

        @Override // com.tencent.mm.pluginsdk.ui.tools.v3
        public void q() {
            SnsMethodCalculate.markStartTimeMs("onTextureUpdate", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$22");
            OnlineVideoView onlineVideoView = OnlineVideoView.this;
            com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(onlineVideoView), "%d on texture update.", Integer.valueOf(onlineVideoView.hashCode()));
            try {
                SnsMethodCalculate.markStartTimeMs("access$5000", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                IVideoViewFirstFrameRenderCallback iVideoViewFirstFrameRenderCallback = onlineVideoView.C1;
                SnsMethodCalculate.markEndTimeMs("access$5000", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                if (iVideoViewFirstFrameRenderCallback != null) {
                    SnsMethodCalculate.markStartTimeMs("access$5000", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    IVideoViewFirstFrameRenderCallback iVideoViewFirstFrameRenderCallback2 = onlineVideoView.C1;
                    SnsMethodCalculate.markEndTimeMs("access$5000", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    jz3.h4 h4Var = (jz3.h4) iVideoViewFirstFrameRenderCallback2;
                    h4Var.getClass();
                    SnsMethodCalculate.markStartTimeMs("readerFirstFrame", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem$play$1");
                    jz3.i4 i4Var = h4Var.f285000a;
                    int i16 = jz3.i4.f285006w1;
                    SnsMethodCalculate.markStartTimeMs("access$getThumbImg$p", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
                    MaskImageView maskImageView = i4Var.f285009s1;
                    SnsMethodCalculate.markEndTimeMs("access$getThumbImg$p", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
                    if (maskImageView != null) {
                        maskImageView.setVisibility(4);
                    }
                    SnsMethodCalculate.markEndTimeMs("readerFirstFrame", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem$play$1");
                    SnsMethodCalculate.markStartTimeMs("access$5002", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    onlineVideoView.C1 = null;
                    SnsMethodCalculate.markEndTimeMs("access$5002", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                }
                if (onlineVideoView.B instanceof ThumbPlayerVideoView) {
                    SnsMethodCalculate.markStartTimeMs("access$5100", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    onlineVideoView.U(true, 1.0f);
                    SnsMethodCalculate.markEndTimeMs("access$5100", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                } else {
                    SnsMethodCalculate.markStartTimeMs("access$4300", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    onlineVideoView.T(true, 1.0f);
                    SnsMethodCalculate.markEndTimeMs("access$4300", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e(OnlineVideoView.b(onlineVideoView), "texture view update. error " + e16.toString(), null);
            }
            SnsMethodCalculate.markEndTimeMs("onTextureUpdate", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$22");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.OnlineVideoView$23 */
    public class AnonymousClass23 implements h63.b {
        public AnonymousClass23() {
        }

        @Override // h63.b
        public long a() {
            SnsMethodCalculate.markStartTimeMs("getOnlineCacheSec", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$23");
            com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(OnlineVideoView.this), "%d sns video get online cache", Integer.valueOf(OnlineVideoView.this.hashCode()));
            rg0.j1.i();
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_VIDEO_NEED_RESET_EXTRACTOR_BOOLEAN, Boolean.TRUE);
            try {
                OnlineVideoView onlineVideoView = OnlineVideoView.this;
                SnsMethodCalculate.markStartTimeMs("access$4800", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                boolean z16 = onlineVideoView.H;
                SnsMethodCalculate.markEndTimeMs("access$4800", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                if (z16 && OnlineVideoView.this.G != null) {
                    OnlineVideoViewHelper onlineVideoViewHelper = OnlineVideoView.this.G;
                    onlineVideoViewHelper.getClass();
                    SnsMethodCalculate.markStartTimeMs("getCacheSec", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                    long j16 = onlineVideoViewHelper.f156804q;
                    SnsMethodCalculate.markEndTimeMs("getCacheSec", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                    SnsMethodCalculate.markEndTimeMs("getOnlineCacheSec", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$23");
                    return j16;
                }
            } catch (Exception unused) {
            }
            SnsMethodCalculate.markEndTimeMs("getOnlineCacheSec", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$23");
            return 0L;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.OnlineVideoView$24 */
    class AnonymousClass24 implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ String f156762d;

        /* renamed from: com.tencent.mm.plugin.sns.ui.OnlineVideoView$24$1 */
        class AnonymousClass1 implements com.tencent.mm.ui.widget.dialog.t1 {
            public AnonymousClass1(AnonymousClass24 anonymousClass24) {
            }

            @Override // com.tencent.mm.ui.widget.dialog.t1
            public void a(boolean z16, String str) {
                SnsMethodCalculate.markStartTimeMs("onDialogClick", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$24$1");
                SnsMethodCalculate.markEndTimeMs("onDialogClick", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$24$1");
            }
        }

        public AnonymousClass24(String str) {
            str = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$24");
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            OnlineVideoView onlineVideoView = OnlineVideoView.this;
            com.tencent.mm.sdk.platformtools.i1.e(onlineVideoView.getContext(), intent, new com.tencent.mm.vfs.r6(str), "video/*", false);
            try {
                Context context = onlineVideoView.getContext();
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/OnlineVideoView$24", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context, "com/tencent/mm/plugin/sns/ui/OnlineVideoView$24", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } catch (Exception unused) {
                com.tencent.mm.sdk.platformtools.m2.e(OnlineVideoView.b(onlineVideoView), "startActivity fail, activity not found", null);
                try {
                    com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(onlineVideoView.getContext());
                    r1Var.g(onlineVideoView.getContext().getString(R.string.cbm));
                    r1Var.t(onlineVideoView.getContext().getString(R.string.cbn));
                    r1Var.b(new com.tencent.mm.ui.widget.dialog.t1(this) { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoView.24.1
                        public AnonymousClass1(AnonymousClass24 this) {
                        }

                        @Override // com.tencent.mm.ui.widget.dialog.t1
                        public void a(boolean z16, String str) {
                            SnsMethodCalculate.markStartTimeMs("onDialogClick", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$24$1");
                            SnsMethodCalculate.markEndTimeMs("onDialogClick", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$24$1");
                        }
                    });
                    r1Var.o();
                } catch (Throwable unused2) {
                    com.tencent.mm.sdk.platformtools.m2.e(OnlineVideoView.b(onlineVideoView), "showAlert fail", null);
                }
            }
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$24");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.OnlineVideoView$25 */
    class AnonymousClass25 implements n04.y {
        public AnonymousClass25() {
        }

        @Override // n04.y
        public OnlineVideoViewHelper.VideoRptStruct a() {
            SnsMethodCalculate.markStartTimeMs("provideUiReport", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$25");
            OnlineVideoViewHelper.VideoRptStruct rptStruct = OnlineVideoView.this.getRptStruct();
            SnsMethodCalculate.markEndTimeMs("provideUiReport", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$25");
            return rptStruct;
        }

        @Override // n04.y
        public long c() {
            SnsMethodCalculate.markStartTimeMs("providePlayVideoDurationByResume", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$25");
            long playVideoDurationByResume = OnlineVideoView.this.getPlayVideoDurationByResume();
            SnsMethodCalculate.markEndTimeMs("providePlayVideoDurationByResume", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$25");
            return playVideoDurationByResume;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.OnlineVideoView$26 */
    class AnonymousClass26 implements Runnable {
        public AnonymousClass26() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$26");
            String strB = OnlineVideoView.b(OnlineVideoView.this);
            Integer numValueOf = Integer.valueOf(OnlineVideoView.this.hashCode());
            OnlineVideoView onlineVideoView2 = OnlineVideoView.this;
            SnsMethodCalculate.markStartTimeMs("access$4800", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            boolean z16 = onlineVideoView2.H;
            SnsMethodCalculate.markEndTimeMs("access$4800", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            com.tencent.mm.sdk.platformtools.m2.s(strB, "%d deal sns video change isOnlinePlay[%b]", numValueOf, Boolean.valueOf(z16));
            OnlineVideoView onlineVideoView3 = OnlineVideoView.this;
            SnsMethodCalculate.markStartTimeMs("access$4800", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            boolean z17 = onlineVideoView3.H;
            SnsMethodCalculate.markEndTimeMs("access$4800", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            if (z17) {
                OnlineVideoView onlineVideoView4 = OnlineVideoView.this;
                SnsMethodCalculate.markStartTimeMs("access$5200", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                onlineVideoView4.v();
                SnsMethodCalculate.markEndTimeMs("access$5200", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                OnlineVideoView.this.B.stop();
                OnlineVideoView.this.q();
                String strP = com.tencent.mm.plugin.sns.model.d7.p(OnlineVideoView.o(OnlineVideoView.this));
                boolean zH = com.tencent.mm.vfs.w6.h(strP);
                if (OnlineVideoView.this.G != null) {
                    OnlineVideoView.this.G.p();
                    OnlineVideoView.this.G.d();
                    OnlineVideoView onlineVideoView5 = OnlineVideoView.this;
                    onlineVideoView5.G = new OnlineVideoViewHelper(onlineVideoView5);
                }
                t64.u uVar = OnlineVideoView.this.f156712r1;
                if (uVar != null) {
                    ((t64.k) uVar).p();
                    OnlineVideoView.this.f156712r1 = null;
                }
                com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(OnlineVideoView.this), "%d delete video file[%b] [%s]", Integer.valueOf(OnlineVideoView.this.hashCode()), Boolean.valueOf(zH), strP);
                OnlineVideoView onlineVideoView6 = OnlineVideoView.this;
                SnsMethodCalculate.markStartTimeMs("access$5302", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                onlineVideoView6.M = 0;
                SnsMethodCalculate.markEndTimeMs("access$5302", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                OnlineVideoView onlineVideoView7 = OnlineVideoView.this;
                SnsMethodCalculate.markStartTimeMs("access$5400", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                onlineVideoView7.V();
                SnsMethodCalculate.markEndTimeMs("access$5400", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            }
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$26");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.OnlineVideoView$27 */
    class AnonymousClass27 implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ String f156766d;

        /* renamed from: e */
        public final /* synthetic */ String f156767e;

        /* renamed from: f */
        public final /* synthetic */ q84 f156768f;

        /* renamed from: g */
        public final /* synthetic */ String f156769g;

        public AnonymousClass27(String str, String str2, q84 q84Var, String str3) {
            str = str;
            str = str2;
            q84Var = q84Var;
            str = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str = str;
            q84 q84Var = q84Var;
            String str2 = str;
            SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$27");
            try {
                SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(str);
                if (snsInfoJ1 == null || !snsInfoJ1.isAd()) {
                    StringBuilder sb6 = new StringBuilder("toggleVideo, error ad videoPath, snsInfo==null?");
                    sb6.append(snsInfoJ1 == null);
                    com.tencent.mm.sdk.platformtools.m2.e(str2, sb6.toString(), null);
                } else {
                    String strT0 = pw3.x0.t0(snsInfoJ1.field_snsId);
                    String aid = snsInfoJ1.getAid();
                    com.tencent.mm.sdk.platformtools.m2.e(str2, "toggleVideo, error ad videoPath,  snsId = " + strT0 + ", aid = " + aid + ", mediaId = " + q84Var.f408099d + ", media localId = " + q84Var.f408116s + ", localId = " + str + ", realLocalId = " + str, null);
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append(q84Var.f408099d);
                    sb7.append("|");
                    sb7.append(aid);
                    pw3.d0.a("online_video_path_err", strT0, 0, 0, sb7.toString());
                }
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e(str2, "checkReportAdPathErr, exp=" + th6.toString(), null);
            }
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$27");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.OnlineVideoView$3 */
    class AnonymousClass3 implements d74.v0 {
        public AnonymousClass3() {
        }

        @Override // d74.v0
        public void a(long j16) {
            SnsMethodCalculate.markStartTimeMs("onPlayProgress", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$3");
            OnlineVideoView.this.X((int) j16);
            SnsMethodCalculate.markEndTimeMs("onPlayProgress", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$3");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.OnlineVideoView$4 */
    class AnonymousClass4 implements n04.y {
        public AnonymousClass4() {
        }

        @Override // n04.y
        public OnlineVideoViewHelper.VideoRptStruct a() {
            SnsMethodCalculate.markStartTimeMs("provideUiReport", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$4");
            OnlineVideoViewHelper.VideoRptStruct rptStruct = OnlineVideoView.this.getRptStruct();
            SnsMethodCalculate.markEndTimeMs("provideUiReport", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$4");
            return rptStruct;
        }

        @Override // n04.y
        public long c() {
            SnsMethodCalculate.markStartTimeMs("providePlayVideoDurationByResume", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$4");
            long playVideoDurationByResume = OnlineVideoView.this.getPlayVideoDurationByResume();
            SnsMethodCalculate.markEndTimeMs("providePlayVideoDurationByResume", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$4");
            return playVideoDurationByResume;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.OnlineVideoView$5 */
    class AnonymousClass5 implements n04.f0 {

        /* renamed from: a */
        public final /* synthetic */ String f156772a;

        /* renamed from: b */
        public final /* synthetic */ ThumbPlayerVideoView f156773b;

        /* renamed from: c */
        public final /* synthetic */ String f156774c;

        public AnonymousClass5(String str, ThumbPlayerVideoView thumbPlayerVideoView, String str2) {
            str = str;
            thumbPlayerVideoView = thumbPlayerVideoView;
            str = str2;
        }

        @Override // n04.f0
        public void a(Exception exc) {
            SnsMethodCalculate.markStartTimeMs("onError", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$5");
            OnlineVideoView onlineVideoView = OnlineVideoView.this;
            com.tencent.mm.sdk.platformtools.m2.n(OnlineVideoView.b(onlineVideoView), exc, "onError", new Object[0]);
            OnlineVideoView.g(onlineVideoView, str, false);
            SnsMethodCalculate.markEndTimeMs("onError", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$5");
        }

        @Override // n04.f0
        public void b(CdnLogic.VideoInfo videoInfo) {
            SnsMethodCalculate.markStartTimeMs("onMoovReady", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$5");
            OnlineVideoView onlineVideoView = OnlineVideoView.this;
            com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(onlineVideoView), "onMoovReady: downloader=%s", onlineVideoView.f156712r1);
            if (videoInfo != null) {
                com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(onlineVideoView), "svrflag:%s vf:%d ovf:%d reqFlag:%s path:%s", videoInfo.svrFlag, Integer.valueOf(videoInfo.videoFormat), Integer.valueOf(videoInfo.oriVideoFormat), videoInfo.requestFlag, videoInfo.videoPath);
            }
            if (OnlineVideoView.o(onlineVideoView) == null) {
                com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(onlineVideoView), "when moovReady view is destroy", null);
                SnsMethodCalculate.markEndTimeMs("onMoovReady", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$5");
                return;
            }
            String mediaId = str;
            if (videoInfo != null) {
                if (!TextUtils.isEmpty(videoInfo.requestFlag) && !videoInfo.requestFlag.equals(OnlineVideoView.o(onlineVideoView).U)) {
                    com.tencent.mm.sdk.platformtools.m2.e(OnlineVideoView.b(onlineVideoView), "video flag not equal,do nothing", null);
                    SnsMethodCalculate.markEndTimeMs("onMoovReady", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$5");
                    return;
                }
                SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                c74.w wVar = onlineVideoView.H1;
                SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                wVar.a(videoInfo.requestFlag);
                SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                c74.w wVar2 = onlineVideoView.H1;
                SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                String str = videoInfo.svrFlag;
                StringBuilder sb6 = new StringBuilder("markRspVideoFlag media id:");
                TPVideoPlayReportStruct tPVideoPlayReportStruct = wVar2.f20291a;
                sb6.append(tPVideoPlayReportStruct.f58130g);
                sb6.append(" flag:");
                sb6.append(str);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TPPlayerReporter", sb6.toString(), null);
                if (str != null && wk5.i0.w(str, "x", true)) {
                    String strSubstring = str.substring(1);
                    kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                    tPVideoPlayReportStruct.R = tPVideoPlayReportStruct.b("ToVideoFlag", strSubstring, true);
                }
                c74.u uVar = c74.u.f20288a;
                int i16 = videoInfo.oriVideoFormat;
                int iD = OnlineVideoView.d(onlineVideoView);
                kotlin.jvm.internal.o.g(mediaId, "mediaId");
                uVar.e(new c74.o(iD, mediaId, i16));
                String reqFlag = videoInfo.requestFlag;
                String repFlag = videoInfo.svrFlag;
                int iD2 = OnlineVideoView.d(onlineVideoView);
                kotlin.jvm.internal.o.g(reqFlag, "reqFlag");
                kotlin.jvm.internal.o.g(repFlag, "repFlag");
                uVar.e(new c74.n(iD2, mediaId, reqFlag, repFlag));
                String videoPath = videoInfo.videoPath;
                int iD3 = OnlineVideoView.d(onlineVideoView);
                kotlin.jvm.internal.o.g(videoPath, "videoPath");
                uVar.e(new c74.s(videoPath, mediaId, iD3));
            }
            c74.u uVar2 = c74.u.f20288a;
            int iD4 = OnlineVideoView.d(onlineVideoView);
            kotlin.jvm.internal.o.g(mediaId, "mediaId");
            uVar2.e(new c74.l(iD4, mediaId));
            SnsMethodCalculate.markStartTimeMs("access$1202", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            onlineVideoView.G1 = videoInfo;
            SnsMethodCalculate.markEndTimeMs("access$1202", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            if (videoInfo != null) {
                SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                if (onlineVideoView.f156730z1) {
                    SnsMethodCalculate.markStartTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    TextView textView = onlineVideoView.E;
                    SnsMethodCalculate.markEndTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    textView.setText(String.format("svrflag:%s vf:%d ovf:%d \n", videoInfo.svrFlag, Integer.valueOf(videoInfo.videoFormat), Integer.valueOf(videoInfo.oriVideoFormat)));
                }
            }
            t64.u uVar3 = onlineVideoView.f156712r1;
            if (uVar3 != null) {
                ThumbPlayerVideoView thumbPlayerVideoView = thumbPlayerVideoView;
                thumbPlayerVideoView.setResourceDownloader(uVar3);
                thumbPlayerVideoView.prepare();
                onlineVideoView.D(thumbPlayerVideoView.getF164603m(), true);
            }
            SnsMethodCalculate.markEndTimeMs("onMoovReady", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$5");
        }

        @Override // n04.f0
        public void d() {
            SnsMethodCalculate.markStartTimeMs("onCompleted", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$5");
            OnlineVideoView onlineVideoView = OnlineVideoView.this;
            com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(onlineVideoView), "onCompleted", null);
            if (OnlineVideoView.e(onlineVideoView) > 0) {
                OnlineVideoView.k(onlineVideoView);
                int iE = OnlineVideoView.e(onlineVideoView);
                SnsMethodCalculate.markStartTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                onlineVideoView.L(iE);
                SnsMethodCalculate.markEndTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            } else if (OnlineVideoView.f(onlineVideoView) > 0) {
                OnlineVideoView.k(onlineVideoView);
                int iF = OnlineVideoView.f(onlineVideoView);
                SnsMethodCalculate.markStartTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                boolean z16 = onlineVideoView.f156719v;
                SnsMethodCalculate.markEndTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                SnsMethodCalculate.markStartTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                SnsMethodCalculate.markStartTimeMs("favDownloadedVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                onlineVideoView.U.post(onlineVideoView.new AnonymousClass8(iF, z16));
                SnsMethodCalculate.markEndTimeMs("favDownloadedVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                SnsMethodCalculate.markEndTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            } else {
                SnsMethodCalculate.markStartTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                boolean z17 = onlineVideoView.f156721w;
                SnsMethodCalculate.markEndTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                if (z17) {
                    OnlineVideoView.k(onlineVideoView);
                    SnsMethodCalculate.markStartTimeMs("access$2000", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    onlineVideoView.I();
                    SnsMethodCalculate.markEndTimeMs("access$2000", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                } else {
                    t64.u uVar = onlineVideoView.f156712r1;
                    if (uVar != null) {
                        onlineVideoView.D(((t64.k) uVar).n(), false);
                    }
                }
            }
            SnsMethodCalculate.markStartTimeMs("access$2100", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            n04.j0 j0Var = onlineVideoView.f156716t1;
            SnsMethodCalculate.markEndTimeMs("access$2100", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            j0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("stopProgressMonitor", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoResourceDownloaderDelegate", "stopProgressMonitor", null);
            kotlinx.coroutines.q2 q2Var = j0Var.f308021d;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            j0Var.f308021d = null;
            SnsMethodCalculate.markEndTimeMs("stopProgressMonitor", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate");
            OnlineVideoView.k(onlineVideoView);
            OnlineVideoView.g(onlineVideoView, str, true);
            SnsMethodCalculate.markEndTimeMs("onCompleted", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$5");
        }

        @Override // n04.f0
        public void onProgress(float f16) {
            SnsMethodCalculate.markStartTimeMs("onProgress", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$5");
            OnlineVideoView onlineVideoView = OnlineVideoView.this;
            com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(onlineVideoView), "onProgress: %f", Float.valueOf(f16));
            if (OnlineVideoView.h(onlineVideoView) != null && OnlineVideoView.h(onlineVideoView).getVisibility() != 8) {
                OnlineVideoView.h(onlineVideoView).setVisibility(8);
            }
            if (OnlineVideoView.i(onlineVideoView) != null) {
                if (OnlineVideoView.i(onlineVideoView).getVisibility() != 0) {
                    OnlineVideoView.i(onlineVideoView).setVisibility(0);
                }
                if (OnlineVideoView.i(onlineVideoView).getMax() != 100 && f16 > 0.0f) {
                    OnlineVideoView.i(onlineVideoView).setMax(100);
                }
                OnlineVideoView.i(onlineVideoView).setProgress((int) f16);
            }
            SnsMethodCalculate.markEndTimeMs("onProgress", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$5");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.OnlineVideoView$6 */
    class AnonymousClass6 implements ho4.f {
        public AnonymousClass6() {
        }

        @Override // ho4.f
        public void k(boolean z16) {
            SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$6");
            OnlineVideoView onlineVideoView = OnlineVideoView.this;
            com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(onlineVideoView), "onPause: audio focus", null);
            onlineVideoView.setMute(true);
            SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$6");
        }

        @Override // ho4.f
        public void onResume() {
            SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$6");
            OnlineVideoView onlineVideoView = OnlineVideoView.this;
            com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(onlineVideoView), "onResume: audio focus", null);
            if (js4.d.g()) {
                SnsMethodCalculate.markStartTimeMs("access$2502", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                onlineVideoView.f156701i = false;
                SnsMethodCalculate.markEndTimeMs("access$2502", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                onlineVideoView.B.setMute(false);
            } else {
                onlineVideoView.setMute(false);
            }
            SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$6");
        }

        @Override // ho4.f
        public void onStop() {
            SnsMethodCalculate.markStartTimeMs("onStop", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$6");
            com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(OnlineVideoView.this), "onStop: ", null);
            SnsMethodCalculate.markEndTimeMs("onStop", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$6");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.OnlineVideoView$7 */
    class AnonymousClass7 implements n04.y {
        public AnonymousClass7() {
        }

        @Override // n04.y
        public OnlineVideoViewHelper.VideoRptStruct a() {
            SnsMethodCalculate.markStartTimeMs("provideUiReport", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$7");
            OnlineVideoViewHelper.VideoRptStruct rptStruct = OnlineVideoView.this.getRptStruct();
            SnsMethodCalculate.markEndTimeMs("provideUiReport", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$7");
            return rptStruct;
        }

        @Override // n04.y
        public long c() {
            SnsMethodCalculate.markStartTimeMs("providePlayVideoDurationByResume", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$7");
            long playVideoDurationByResume = OnlineVideoView.this.getPlayVideoDurationByResume();
            SnsMethodCalculate.markEndTimeMs("providePlayVideoDurationByResume", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$7");
            return playVideoDurationByResume;
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.OnlineVideoView$8 */
    class AnonymousClass8 implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ int f156778d;

        /* renamed from: e */
        public final /* synthetic */ boolean f156779e;

        public AnonymousClass8(int i16, boolean z16) {
            this.f156778d = i16;
            this.f156779e = z16;
        }

        @Override // java.lang.Runnable
        public void run() {
            SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$8");
            com.tencent.mm.plugin.sns.storage.a2 a2VarIc = com.tencent.mm.plugin.sns.model.l4.ic();
            int i16 = OnlineVideoView.f156694a2;
            SnsMethodCalculate.markStartTimeMs("access$2600", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            OnlineVideoView onlineVideoView = OnlineVideoView.this;
            String str = onlineVideoView.f156709q;
            SnsMethodCalculate.markEndTimeMs("access$2600", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            SnsInfo snsInfoJ1 = a2VarIc.J1(str);
            if (snsInfoJ1 == null) {
                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$8");
                return;
            }
            String strB = OnlineVideoView.b(onlineVideoView);
            String strJ = OnlineVideoView.j(onlineVideoView);
            int i17 = this.f156778d;
            Integer numValueOf = Integer.valueOf(i17);
            boolean z16 = this.f156779e;
            com.tencent.mm.sdk.platformtools.m2.j(strB, "fav download video[%s] farFromScene %d isFromMain %b", strJ, numValueOf, Boolean.valueOf(z16));
            DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
            dl.d4 d4Var = doFavoriteEvent.f51437g;
            d4Var.f212569m = i17;
            d4Var.f212565i = (Activity) onlineVideoView.getActivityContext();
            dy3.a.e(doFavoriteEvent, snsInfoJ1);
            doFavoriteEvent.e();
            if (doFavoriteEvent.f51438h.f212683a == 0) {
                SnsMethodCalculate.markStartTimeMs("access$2800", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                SnsMethodCalculate.markStartTimeMs("rptFavVideoSuc", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 225L, 1L, false);
                SnsMethodCalculate.markEndTimeMs("rptFavVideoSuc", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                SnsMethodCalculate.markEndTimeMs("access$2800", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            } else {
                SnsMethodCalculate.markStartTimeMs("access$2900", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                SnsMethodCalculate.markStartTimeMs("rptFavVideoFail", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 226L, 1L, false);
                SnsMethodCalculate.markEndTimeMs("rptFavVideoFail", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                SnsMethodCalculate.markEndTimeMs("access$2900", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            }
            if (z16) {
                SnsFavFeedForDataReportEvent snsFavFeedForDataReportEvent = new SnsFavFeedForDataReportEvent();
                String localid = snsInfoJ1.getLocalid();
                dl.mv mvVar = snsFavFeedForDataReportEvent.f52146g;
                mvVar.f213617b = localid;
                mvVar.f213616a = pw3.x0.V(snsInfoJ1);
                snsFavFeedForDataReportEvent.e();
            }
            SnsMethodCalculate.markStartTimeMs("access$1602", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            onlineVideoView.f156717u = 0;
            SnsMethodCalculate.markEndTimeMs("access$1602", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = onlineVideoView.B;
            if (w3Var != null) {
                if (com.tencent.mm.sdk.platformtools.x8.K0(w3Var.getF164603m())) {
                    com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(onlineVideoView), "%d had not set video path to play", Integer.valueOf(onlineVideoView.hashCode()));
                    String strO = com.tencent.mm.plugin.sns.model.d7.o(OnlineVideoView.j(onlineVideoView), OnlineVideoView.o(onlineVideoView));
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(strO)) {
                        onlineVideoView.D(strO, false);
                    }
                    SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$8");
                    return;
                }
                if (!onlineVideoView.B.isPlaying()) {
                    onlineVideoView.B.start();
                    SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$8");
                    return;
                }
            }
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$8");
        }
    }

    /* renamed from: com.tencent.mm.plugin.sns.ui.OnlineVideoView$9 */
    class AnonymousClass9 implements f4.a {

        /* renamed from: com.tencent.mm.plugin.sns.ui.OnlineVideoView$9$1 */
        class AnonymousClass1 implements Runnable {

            /* renamed from: d */
            public final /* synthetic */ String f156782d;

            public AnonymousClass1(String str) {
                str = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$9$1");
                AnonymousClass9 anonymousClass9 = AnonymousClass9.this;
                com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = OnlineVideoView.this.B;
                if (w3Var != null) {
                    if (com.tencent.mm.sdk.platformtools.x8.K0(w3Var.getF164603m())) {
                        com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(OnlineVideoView.this), "%d had not set video path to play", Integer.valueOf(OnlineVideoView.this.hashCode()));
                        String str = str;
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                            OnlineVideoView.this.D(str, false);
                        }
                        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$9$1");
                        return;
                    }
                    if (!OnlineVideoView.this.B.isPlaying()) {
                        OnlineVideoView.this.B.start();
                    }
                }
                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$9$1");
            }
        }

        /* renamed from: com.tencent.mm.plugin.sns.ui.OnlineVideoView$9$2 */
        class AnonymousClass2 implements n70.a0 {

            /* renamed from: a */
            public final /* synthetic */ long f156784a;

            /* renamed from: b */
            public final /* synthetic */ String f156785b;

            /* renamed from: c */
            public final /* synthetic */ Runnable f156786c;

            public AnonymousClass2(long j16, String str, Runnable runnable) {
                j = j16;
                str = str;
                runnable = runnable;
            }

            @Override // n70.a0
            public void a(String str, String str2) {
                SnsMethodCalculate.markStartTimeMs("onExportSuccess", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$9$2");
                co.a.makeText(OnlineVideoView.this.getContext(), OnlineVideoView.this.getContext().getString(R.string.k7b, mt4.c.c(str2)), 1).show();
                mt4.c.f(str2, OnlineVideoView.this.getContext());
                OnlineVideoView onlineVideoView = OnlineVideoView.this;
                int i16 = OnlineVideoView.f156694a2;
                SnsMethodCalculate.markStartTimeMs("access$3300", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                onlineVideoView.getClass();
                SnsMethodCalculate.markStartTimeMs("rptSaveVideoSuc", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 221L, 1L, false);
                SnsMethodCalculate.markEndTimeMs("rptSaveVideoSuc", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                SnsMethodCalculate.markEndTimeMs("access$3300", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                OnlineVideoView onlineVideoView2 = OnlineVideoView.this;
                SnsMethodCalculate.markStartTimeMs("access$3400", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                onlineVideoView2.getClass();
                SnsMethodCalculate.markStartTimeMs("reportExportAsync", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                ((rd5.t0) rd5.t0.f344539d).h(new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoView.10
                    public AnonymousClass10() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        SnsInfo snsInfoJ1;
                        OnlineVideoView onlineVideoView3 = OnlineVideoView.this;
                        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$10");
                        try {
                            com.tencent.mm.plugin.sns.storage.a2 a2VarIc = com.tencent.mm.plugin.sns.model.l4.ic();
                            int i162 = OnlineVideoView.f156694a2;
                            SnsMethodCalculate.markStartTimeMs("access$2600", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            String str3 = onlineVideoView3.f156709q;
                            SnsMethodCalculate.markEndTimeMs("access$2600", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            snsInfoJ1 = a2VarIc.J1(str3);
                        } catch (Throwable th6) {
                            com.tencent.mm.sdk.platformtools.m2.n(OnlineVideoView.b(onlineVideoView3), th6, "[-] Exception was thrown when report.", new Object[0]);
                        }
                        if (snsInfoJ1 == null) {
                            com.tencent.mm.sdk.platformtools.m2.e(OnlineVideoView.b(onlineVideoView3), "[-] Fail to get sns info, skip reporting. snsId:%s, url:%s", onlineVideoView3.getSnsId(), OnlineVideoView.o(onlineVideoView3).f408102g);
                            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$10");
                            return;
                        }
                        com.tencent.mm.app.u0 u0Var = new com.tencent.mm.app.u0(3, com.tencent.mm.app.t0.VIDEO, null);
                        u0Var.f51194b = snsInfoJ1.getUserName();
                        u0Var.f51196d = snsInfoJ1.field_snsId;
                        u0Var.f51198f = OnlineVideoView.o(onlineVideoView3).f408102g;
                        SnsMethodCalculate.markStartTimeMs("access$3600", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        int i17 = onlineVideoView3.f156702l1;
                        SnsMethodCalculate.markEndTimeMs("access$3600", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        u0Var.f51199g = i17;
                        SnsMethodCalculate.markStartTimeMs("access$3500", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        int i18 = onlineVideoView3.f156708p1;
                        SnsMethodCalculate.markEndTimeMs("access$3500", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        u0Var.f51200h = i18;
                        u0Var.f51201i = OnlineVideoView.o(onlineVideoView3).f408104i;
                        u0Var.f51202j = onlineVideoView3.B.getDuration();
                        u0Var.f51205m = OnlineVideoView.o(onlineVideoView3).M;
                        com.tencent.mm.app.v0.a(u0Var);
                        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$10");
                    }
                }, "SnsVideoExportReport");
                SnsMethodCalculate.markEndTimeMs("reportExportAsync", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                SnsMethodCalculate.markEndTimeMs("access$3400", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                OnlineVideoView onlineVideoView3 = OnlineVideoView.this;
                SnsMethodCalculate.markStartTimeMs("access$1902", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                onlineVideoView3.f156721w = false;
                SnsMethodCalculate.markEndTimeMs("access$1902", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(OnlineVideoView.this), "%d save downloaded video finish %d %s", Integer.valueOf(hashCode()), Long.valueOf(SystemClock.elapsedRealtime() - j), str);
                OnlineVideoView.c(OnlineVideoView.this).post(runnable);
                SnsMethodCalculate.markEndTimeMs("onExportSuccess", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$9$2");
            }

            @Override // n70.a0
            public void b(String str, String str2) {
                SnsMethodCalculate.markStartTimeMs("onExportFail", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$9$2");
                AnonymousClass9 anonymousClass9 = AnonymousClass9.this;
                Context context = OnlineVideoView.this.getContext();
                OnlineVideoView onlineVideoView = OnlineVideoView.this;
                co.a.makeText(context, onlineVideoView.getContext().getString(R.string.k7a), 1).show();
                OnlineVideoView.l(onlineVideoView);
                SnsMethodCalculate.markStartTimeMs("access$1902", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                onlineVideoView.f156721w = false;
                SnsMethodCalculate.markEndTimeMs("access$1902", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                String strB = OnlineVideoView.b(onlineVideoView);
                Integer numValueOf = Integer.valueOf(hashCode());
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                com.tencent.mm.sdk.platformtools.m2.s(strB, "%d save downloaded video finish %d %s", numValueOf, Long.valueOf(SystemClock.elapsedRealtime() - j), str);
                OnlineVideoView.c(onlineVideoView).post(runnable);
                SnsMethodCalculate.markEndTimeMs("onExportFail", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$9$2");
            }
        }

        public AnonymousClass9() {
        }

        @Override // f4.a
        public void accept(Object obj) {
            String strO;
            SnsMethodCalculate.markStartTimeMs("accept", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$9");
            Boolean bool = (Boolean) obj;
            SnsMethodCalculate.markStartTimeMs("accept", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$9");
            int i16 = OnlineVideoView.f156694a2;
            SnsMethodCalculate.markStartTimeMs("access$3000", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            OnlineVideoView onlineVideoView = OnlineVideoView.this;
            aw0.t2 t2Var = onlineVideoView.f156704n;
            SnsMethodCalculate.markEndTimeMs("access$3000", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            if (t2Var != null) {
                SnsMethodCalculate.markStartTimeMs("access$3000", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                aw0.t2 t2Var2 = onlineVideoView.f156704n;
                SnsMethodCalculate.markEndTimeMs("access$3000", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                strO = t2Var2.C;
            } else {
                strO = com.tencent.mm.plugin.sns.model.d7.o(OnlineVideoView.j(onlineVideoView), OnlineVideoView.o(onlineVideoView));
            }
            if (!bool.booleanValue() || TextUtils.isEmpty(strO)) {
                SnsMethodCalculate.markStartTimeMs("access$3100", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                Context context = onlineVideoView.f156703m;
                SnsMethodCalculate.markEndTimeMs("access$3100", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                SnsMethodCalculate.markStartTimeMs("access$3100", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                Context context2 = onlineVideoView.f156703m;
                SnsMethodCalculate.markEndTimeMs("access$3100", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                co.a.makeText(context, context2.getString(R.string.k7a), 1).show();
                OnlineVideoView.l(onlineVideoView);
                com.tencent.mm.sdk.platformtools.m2.s(OnlineVideoView.b(onlineVideoView), hashCode() + " save downloaded video fail, granted = " + bool + ", fullPath = " + strO, null);
                SnsMethodCalculate.markStartTimeMs("access$1902", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                onlineVideoView.f156721w = false;
                SnsMethodCalculate.markEndTimeMs("access$1902", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                SnsMethodCalculate.markEndTimeMs("accept", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$9");
            } else {
                AnonymousClass1 anonymousClass1 = new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoView.9.1

                    /* renamed from: d */
                    public final /* synthetic */ String f156782d;

                    public AnonymousClass1(String strO2) {
                        str = strO2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$9$1");
                        AnonymousClass9 anonymousClass9 = AnonymousClass9.this;
                        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = OnlineVideoView.this.B;
                        if (w3Var != null) {
                            if (com.tencent.mm.sdk.platformtools.x8.K0(w3Var.getF164603m())) {
                                com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(OnlineVideoView.this), "%d had not set video path to play", Integer.valueOf(OnlineVideoView.this.hashCode()));
                                String str = str;
                                if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                                    OnlineVideoView.this.D(str, false);
                                }
                                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$9$1");
                                return;
                            }
                            if (!OnlineVideoView.this.B.isPlaying()) {
                                OnlineVideoView.this.B.start();
                            }
                        }
                        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$9$1");
                    }
                };
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).ga(onlineVideoView.getContext(), strO2, new n70.a0() { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoView.9.2

                    /* renamed from: a */
                    public final /* synthetic */ long f156784a;

                    /* renamed from: b */
                    public final /* synthetic */ String f156785b;

                    /* renamed from: c */
                    public final /* synthetic */ Runnable f156786c;

                    public AnonymousClass2(long j16, String strO2, Runnable anonymousClass12) {
                        j = j16;
                        str = strO2;
                        runnable = anonymousClass12;
                    }

                    @Override // n70.a0
                    public void a(String str, String str2) {
                        SnsMethodCalculate.markStartTimeMs("onExportSuccess", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$9$2");
                        co.a.makeText(OnlineVideoView.this.getContext(), OnlineVideoView.this.getContext().getString(R.string.k7b, mt4.c.c(str2)), 1).show();
                        mt4.c.f(str2, OnlineVideoView.this.getContext());
                        OnlineVideoView onlineVideoView2 = OnlineVideoView.this;
                        int i162 = OnlineVideoView.f156694a2;
                        SnsMethodCalculate.markStartTimeMs("access$3300", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        onlineVideoView2.getClass();
                        SnsMethodCalculate.markStartTimeMs("rptSaveVideoSuc", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 221L, 1L, false);
                        SnsMethodCalculate.markEndTimeMs("rptSaveVideoSuc", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        SnsMethodCalculate.markEndTimeMs("access$3300", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        OnlineVideoView onlineVideoView22 = OnlineVideoView.this;
                        SnsMethodCalculate.markStartTimeMs("access$3400", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        onlineVideoView22.getClass();
                        SnsMethodCalculate.markStartTimeMs("reportExportAsync", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        ((rd5.t0) rd5.t0.f344539d).h(new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoView.10
                            public AnonymousClass10() {
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                SnsInfo snsInfoJ1;
                                OnlineVideoView onlineVideoView3 = OnlineVideoView.this;
                                SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$10");
                                try {
                                    com.tencent.mm.plugin.sns.storage.a2 a2VarIc = com.tencent.mm.plugin.sns.model.l4.ic();
                                    int i1622 = OnlineVideoView.f156694a2;
                                    SnsMethodCalculate.markStartTimeMs("access$2600", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    String str3 = onlineVideoView3.f156709q;
                                    SnsMethodCalculate.markEndTimeMs("access$2600", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    snsInfoJ1 = a2VarIc.J1(str3);
                                } catch (Throwable th6) {
                                    com.tencent.mm.sdk.platformtools.m2.n(OnlineVideoView.b(onlineVideoView3), th6, "[-] Exception was thrown when report.", new Object[0]);
                                }
                                if (snsInfoJ1 == null) {
                                    com.tencent.mm.sdk.platformtools.m2.e(OnlineVideoView.b(onlineVideoView3), "[-] Fail to get sns info, skip reporting. snsId:%s, url:%s", onlineVideoView3.getSnsId(), OnlineVideoView.o(onlineVideoView3).f408102g);
                                    SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$10");
                                    return;
                                }
                                com.tencent.mm.app.u0 u0Var = new com.tencent.mm.app.u0(3, com.tencent.mm.app.t0.VIDEO, null);
                                u0Var.f51194b = snsInfoJ1.getUserName();
                                u0Var.f51196d = snsInfoJ1.field_snsId;
                                u0Var.f51198f = OnlineVideoView.o(onlineVideoView3).f408102g;
                                SnsMethodCalculate.markStartTimeMs("access$3600", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                int i17 = onlineVideoView3.f156702l1;
                                SnsMethodCalculate.markEndTimeMs("access$3600", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                u0Var.f51199g = i17;
                                SnsMethodCalculate.markStartTimeMs("access$3500", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                int i18 = onlineVideoView3.f156708p1;
                                SnsMethodCalculate.markEndTimeMs("access$3500", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                u0Var.f51200h = i18;
                                u0Var.f51201i = OnlineVideoView.o(onlineVideoView3).f408104i;
                                u0Var.f51202j = onlineVideoView3.B.getDuration();
                                u0Var.f51205m = OnlineVideoView.o(onlineVideoView3).M;
                                com.tencent.mm.app.v0.a(u0Var);
                                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$10");
                            }
                        }, "SnsVideoExportReport");
                        SnsMethodCalculate.markEndTimeMs("reportExportAsync", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        SnsMethodCalculate.markEndTimeMs("access$3400", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        OnlineVideoView onlineVideoView3 = OnlineVideoView.this;
                        SnsMethodCalculate.markStartTimeMs("access$1902", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        onlineVideoView3.f156721w = false;
                        SnsMethodCalculate.markEndTimeMs("access$1902", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(OnlineVideoView.this), "%d save downloaded video finish %d %s", Integer.valueOf(hashCode()), Long.valueOf(SystemClock.elapsedRealtime() - j), str);
                        OnlineVideoView.c(OnlineVideoView.this).post(runnable);
                        SnsMethodCalculate.markEndTimeMs("onExportSuccess", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$9$2");
                    }

                    @Override // n70.a0
                    public void b(String str, String str2) {
                        SnsMethodCalculate.markStartTimeMs("onExportFail", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$9$2");
                        AnonymousClass9 anonymousClass9 = AnonymousClass9.this;
                        Context context3 = OnlineVideoView.this.getContext();
                        OnlineVideoView onlineVideoView2 = OnlineVideoView.this;
                        co.a.makeText(context3, onlineVideoView2.getContext().getString(R.string.k7a), 1).show();
                        OnlineVideoView.l(onlineVideoView2);
                        SnsMethodCalculate.markStartTimeMs("access$1902", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        onlineVideoView2.f156721w = false;
                        SnsMethodCalculate.markEndTimeMs("access$1902", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        String strB = OnlineVideoView.b(onlineVideoView2);
                        Integer numValueOf = Integer.valueOf(hashCode());
                        boolean z162 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                        com.tencent.mm.sdk.platformtools.m2.s(strB, "%d save downloaded video finish %d %s", numValueOf, Long.valueOf(SystemClock.elapsedRealtime() - j), str);
                        OnlineVideoView.c(onlineVideoView2).post(runnable);
                        SnsMethodCalculate.markEndTimeMs("onExportFail", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$9$2");
                    }
                });
                SnsMethodCalculate.markEndTimeMs("accept", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$9");
            }
            SnsMethodCalculate.markEndTimeMs("accept", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$9");
        }
    }

    public interface IDownloadListener {
    }

    public interface IVideoViewCallback {
        void c(int i16);

        void d(int i16);

        void onCompletion();
    }

    public interface IVideoViewCallbackEx extends IVideoViewCallback {
        void onPause();
    }

    public interface IVideoViewFirstFrameRenderCallback {
    }

    public OnlineVideoView(Context context, boolean z16) {
        this(context, (AttributeSet) null);
    }

    public static /* synthetic */ String b(OnlineVideoView onlineVideoView) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        String str = onlineVideoView.f156696d;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        return str;
    }

    public static /* synthetic */ com.tencent.mm.sdk.platformtools.q3 c(OnlineVideoView onlineVideoView) {
        SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        com.tencent.mm.sdk.platformtools.q3 q3Var = onlineVideoView.U;
        SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        return q3Var;
    }

    public static /* synthetic */ int d(OnlineVideoView onlineVideoView) {
        SnsMethodCalculate.markStartTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        int i16 = onlineVideoView.f156728y1;
        SnsMethodCalculate.markEndTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        return i16;
    }

    public static /* synthetic */ int e(OnlineVideoView onlineVideoView) {
        SnsMethodCalculate.markStartTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        int i16 = onlineVideoView.f156715t;
        SnsMethodCalculate.markEndTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        return i16;
    }

    public static /* synthetic */ int f(OnlineVideoView onlineVideoView) {
        SnsMethodCalculate.markStartTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        int i16 = onlineVideoView.f156717u;
        SnsMethodCalculate.markEndTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        return i16;
    }

    public static void g(final OnlineVideoView onlineVideoView, final String str, final boolean z16) {
        SnsMethodCalculate.markStartTimeMs("access$2200", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        onlineVideoView.getClass();
        SnsMethodCalculate.markStartTimeMs("dispatchDownloadFinish", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        Runnable runnable = new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoView$$a
            @Override // java.lang.Runnable
            public final void run() {
                int i16 = OnlineVideoView.f156694a2;
                OnlineVideoView onlineVideoView2 = this.f156731d;
                onlineVideoView2.getClass();
                SnsMethodCalculate.markStartTimeMs("lambda$dispatchDownloadFinish$2", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                if (onlineVideoView2.Z1 == null) {
                    SnsMethodCalculate.markEndTimeMs("lambda$dispatchDownloadFinish$2", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    return;
                }
                Iterator it = new ArrayList(onlineVideoView2.Z1).iterator();
                while (it.hasNext()) {
                    m04.y2 y2Var = (m04.y2) ((OnlineVideoView.IDownloadListener) it.next());
                    y2Var.getClass();
                    SnsMethodCalculate.markStartTimeMs("onDownloadFinish", "com.tencent.mm.plugin.sns.ui.sheet.SnsOnlineVideoActivityOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$3$isGranted$2$1");
                    StringBuilder sb6 = new StringBuilder("onDownloadFinish, mediaPath: ");
                    String str2 = str;
                    sb6.append(str2);
                    sb6.append(", success: ");
                    boolean z17 = z16;
                    sb6.append(z17);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandOpenMaterials_SnsOnlineVideoActivity", sb6.toString(), null);
                    if (kotlin.jvm.internal.o.b(str2, y2Var.f301880a)) {
                        y2Var.f301881b.resumeWith(Result.m311constructorimpl(Boolean.valueOf(z17)));
                        SnsOnlineVideoActivity snsOnlineVideoActivity = y2Var.f301882c;
                        snsOnlineVideoActivity.getClass();
                        SnsMethodCalculate.markStartTimeMs("removeDownloadListener", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
                        OnlineVideoView onlineVideoView3 = snsOnlineVideoActivity.f157554s;
                        if (onlineVideoView3 == null) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsOnlineVideoActivity", "removeDownloadListener, videoView is null", null);
                            SnsMethodCalculate.markEndTimeMs("removeDownloadListener", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
                        } else {
                            SnsMethodCalculate.markStartTimeMs("removeDownloadListener", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            List list = onlineVideoView3.Z1;
                            if (list == null) {
                                SnsMethodCalculate.markEndTimeMs("removeDownloadListener", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            } else {
                                ((ArrayList) list).remove(y2Var);
                                if (((ArrayList) onlineVideoView3.Z1).isEmpty()) {
                                    onlineVideoView3.Z1 = null;
                                }
                                SnsMethodCalculate.markEndTimeMs("removeDownloadListener", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            }
                            SnsMethodCalculate.markEndTimeMs("removeDownloadListener", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
                        }
                        SnsMethodCalculate.markEndTimeMs("onDownloadFinish", "com.tencent.mm.plugin.sns.ui.sheet.SnsOnlineVideoActivityOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$3$isGranted$2$1");
                    } else {
                        SnsMethodCalculate.markEndTimeMs("onDownloadFinish", "com.tencent.mm.plugin.sns.ui.sheet.SnsOnlineVideoActivityOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$3$isGranted$2$1");
                    }
                }
                SnsMethodCalculate.markEndTimeMs("lambda$dispatchDownloadFinish$2", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            }
        };
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
            SnsMethodCalculate.markEndTimeMs("dispatchDownloadFinish", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        } else {
            ((rd5.t0) rd5.t0.f344539d).B(runnable);
            SnsMethodCalculate.markEndTimeMs("dispatchDownloadFinish", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        }
        SnsMethodCalculate.markEndTimeMs("access$2200", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    private String getRelocatedVideoPath() {
        r50 r50Var;
        LinkedList linkedList;
        SnsMethodCalculate.markStartTimeMs("getRelocatedVideoPath", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(this.f156709q);
        if (snsInfoJ1 == null) {
            SnsMethodCalculate.markEndTimeMs("getRelocatedVideoPath", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            return null;
        }
        TimeLineObject timeLine = snsInfoJ1.getTimeLine();
        if (timeLine == null || (r50Var = timeLine.ContentObj) == null || (linkedList = r50Var.f408750h) == null || linkedList.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f156696d, "getRelocatedVideoPath but no valid media found", null);
            SnsMethodCalculate.markEndTimeMs("getRelocatedVideoPath", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            return null;
        }
        String strI = com.tencent.mm.plugin.sns.model.d7.i(this.f156706p, (q84) timeLine.ContentObj.f408750h.get(0));
        SnsMethodCalculate.markEndTimeMs("getRelocatedVideoPath", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        return strI;
    }

    public static /* synthetic */ ProgressBar h(OnlineVideoView onlineVideoView) {
        SnsMethodCalculate.markStartTimeMs("access$2300", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        ProgressBar progressBar = onlineVideoView.C;
        SnsMethodCalculate.markEndTimeMs("access$2300", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        return progressBar;
    }

    public static /* synthetic */ MMPinProgressBtn i(OnlineVideoView onlineVideoView) {
        SnsMethodCalculate.markStartTimeMs("access$2400", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        MMPinProgressBtn mMPinProgressBtn = onlineVideoView.D;
        SnsMethodCalculate.markEndTimeMs("access$2400", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        return mMPinProgressBtn;
    }

    public static /* synthetic */ String j(OnlineVideoView onlineVideoView) {
        SnsMethodCalculate.markStartTimeMs("access$2700", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        String str = onlineVideoView.f156706p;
        SnsMethodCalculate.markEndTimeMs("access$2700", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        return str;
    }

    public static /* synthetic */ void k(OnlineVideoView onlineVideoView) {
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        onlineVideoView.s();
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public static void l(OnlineVideoView onlineVideoView) {
        SnsMethodCalculate.markStartTimeMs("access$3200", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        onlineVideoView.getClass();
        SnsMethodCalculate.markStartTimeMs("rptSaveVideoFail", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 222L, 1L, false);
        SnsMethodCalculate.markEndTimeMs("rptSaveVideoFail", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        SnsMethodCalculate.markEndTimeMs("access$3200", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public static /* synthetic */ int m(OnlineVideoView onlineVideoView) {
        SnsMethodCalculate.markStartTimeMs("access$4100", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        int i16 = onlineVideoView.f156697e;
        SnsMethodCalculate.markEndTimeMs("access$4100", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        return i16;
    }

    public static void n(OnlineVideoView onlineVideoView, int i16) {
        SnsMethodCalculate.markStartTimeMs("access$4400", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        onlineVideoView.getClass();
        SnsMethodCalculate.markStartTimeMs("handleSendVideoEvent", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        int i17 = onlineVideoView.f156715t;
        String str = onlineVideoView.f156696d;
        if (i17 > 0) {
            com.tencent.mm.sdk.platformtools.m2.s(str, "send video now, do nothing.", null);
            SnsMethodCalculate.markEndTimeMs("handleSendVideoEvent", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        } else {
            String strO = com.tencent.mm.plugin.sns.model.d7.o(onlineVideoView.f156706p, onlineVideoView.f156705o);
            if (!com.tencent.mm.vfs.w6.k(strO)) {
                strO = onlineVideoView.getRelocatedVideoPath();
                com.tencent.mm.sdk.platformtools.m2.s(str, "get relocated video path: " + strO, null);
            }
            com.tencent.mm.sdk.platformtools.m2.j(str, "%d retransmit video req code %d, download finish path %s", Integer.valueOf(onlineVideoView.hashCode()), Integer.valueOf(i16), strO);
            if (com.tencent.mm.sdk.platformtools.x8.K0(strO)) {
                onlineVideoView.f156715t = i16;
                onlineVideoView.P(true, 33, true);
                onlineVideoView.O();
                SnsMethodCalculate.markStartTimeMs("rptDownloadBySendVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 223L, 1L, false);
                SnsMethodCalculate.markEndTimeMs("rptDownloadBySendVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            } else {
                onlineVideoView.L(i16);
            }
            SnsMethodCalculate.markEndTimeMs("handleSendVideoEvent", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        }
        SnsMethodCalculate.markEndTimeMs("access$4400", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public static /* synthetic */ q84 o(OnlineVideoView onlineVideoView) {
        SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        q84 q84Var = onlineVideoView.f156705o;
        SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        return q84Var;
    }

    public void A(int i16) {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        hashCode();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (this.S) {
            SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            return;
        }
        this.B1 = i16;
        this.N = System.currentTimeMillis();
        this.f156710q1 = true;
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        if (this.F1) {
            com.tencent.mm.sdk.platformtools.m2.e(this.f156696d, "what are you doing guys!!! Would you like to invite everyone to eat pizza??? %s", new com.tencent.mm.sdk.platformtools.c4());
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(31L, 3L, 1L);
            SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        } else {
            if (!this.E1) {
                this.E1 = true;
                com.tencent.mm.sdk.platformtools.m2.j(this.f156696d, "%d logic init, create new helper and add listener.", Integer.valueOf(hashCode()));
                this.f156710q1 = true;
                if (this.B instanceof ThumbPlayerVideoView) {
                    SnsMethodCalculate.markStartTimeMs("initTpPlayer", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    c74.w wVar = new c74.w(new TPVideoPlayReportStruct(), this.N, 2);
                    this.H1 = wVar;
                    q84 q84Var = this.f156705o;
                    String str = q84Var != null ? q84Var.f408099d : "";
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TPPlayerReporter", "markMediaId media id:" + str, null);
                    TPVideoPlayReportStruct tPVideoPlayReportStruct = wVar.f20291a;
                    tPVideoPlayReportStruct.f58130g = tPVideoPlayReportStruct.b("MediaId", str, true);
                    this.I1 = new c74.c(this.N);
                    this.H1.f20291a.S = this.f156728y1;
                    ThumbPlayerVideoView thumbPlayerVideoView = (ThumbPlayerVideoView) this.B;
                    boolean zIsInitialized = thumbPlayerVideoView.isInitialized();
                    String str2 = this.f156696d;
                    if (zIsInitialized) {
                        com.tencent.mm.sdk.platformtools.m2.s(str2, "init tp player but the previous stop operation seems not success", null);
                        this.B.stop();
                    }
                    thumbPlayerVideoView.d(this.I1);
                    thumbPlayerVideoView.d(this.H1);
                    thumbPlayerVideoView.setProgressListener(new d74.v0() { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoView.3
                        public AnonymousClass3() {
                        }

                        @Override // d74.v0
                        public void a(long j16) {
                            SnsMethodCalculate.markStartTimeMs("onPlayProgress", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$3");
                            OnlineVideoView.this.X((int) j16);
                            SnsMethodCalculate.markEndTimeMs("onPlayProgress", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$3");
                        }
                    });
                    q84 q84Var2 = this.f156705o;
                    if (q84Var2 == null || this.f156706p == null) {
                        com.tencent.mm.sdk.platformtools.m2.e(str2, "null check failed: media=%s, localId=%s", q84Var2, this.f156706p);
                    } else {
                        String str3 = com.tencent.mm.plugin.sns.model.f6.d(com.tencent.mm.plugin.sns.model.l4.ga(), this.f156705o.f408099d) + pw3.x0.T(this.f156705o);
                        this.f156714s1 = new n04.a0(this.f156705o, this.f156713s, this.f156706p, this.I1, new n04.y() { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoView.4
                            public AnonymousClass4() {
                            }

                            @Override // n04.y
                            public OnlineVideoViewHelper.VideoRptStruct a() {
                                SnsMethodCalculate.markStartTimeMs("provideUiReport", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$4");
                                OnlineVideoViewHelper.VideoRptStruct rptStruct = OnlineVideoView.this.getRptStruct();
                                SnsMethodCalculate.markEndTimeMs("provideUiReport", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$4");
                                return rptStruct;
                            }

                            @Override // n04.y
                            public long c() {
                                SnsMethodCalculate.markStartTimeMs("providePlayVideoDurationByResume", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$4");
                                long playVideoDurationByResume = OnlineVideoView.this.getPlayVideoDurationByResume();
                                SnsMethodCalculate.markEndTimeMs("providePlayVideoDurationByResume", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$4");
                                return playVideoDurationByResume;
                            }
                        });
                        t64.k kVar = new t64.k(this.f156714s1);
                        this.f156712r1 = kVar;
                        kVar.b(this.H1);
                        ((t64.k) this.f156712r1).b(this.I1);
                        this.f156716t1 = new n04.j0(this.f156712r1, new n04.f0() { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoView.5

                            /* renamed from: a */
                            public final /* synthetic */ String f156772a;

                            /* renamed from: b */
                            public final /* synthetic */ ThumbPlayerVideoView f156773b;

                            /* renamed from: c */
                            public final /* synthetic */ String f156774c;

                            public AnonymousClass5(String str4, ThumbPlayerVideoView thumbPlayerVideoView2, String str32) {
                                str = str4;
                                thumbPlayerVideoView = thumbPlayerVideoView2;
                                str = str32;
                            }

                            @Override // n04.f0
                            public void a(Exception exc) {
                                SnsMethodCalculate.markStartTimeMs("onError", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$5");
                                OnlineVideoView onlineVideoView = OnlineVideoView.this;
                                com.tencent.mm.sdk.platformtools.m2.n(OnlineVideoView.b(onlineVideoView), exc, "onError", new Object[0]);
                                OnlineVideoView.g(onlineVideoView, str, false);
                                SnsMethodCalculate.markEndTimeMs("onError", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$5");
                            }

                            @Override // n04.f0
                            public void b(CdnLogic.VideoInfo videoInfo) {
                                SnsMethodCalculate.markStartTimeMs("onMoovReady", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$5");
                                OnlineVideoView onlineVideoView = OnlineVideoView.this;
                                com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(onlineVideoView), "onMoovReady: downloader=%s", onlineVideoView.f156712r1);
                                if (videoInfo != null) {
                                    com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(onlineVideoView), "svrflag:%s vf:%d ovf:%d reqFlag:%s path:%s", videoInfo.svrFlag, Integer.valueOf(videoInfo.videoFormat), Integer.valueOf(videoInfo.oriVideoFormat), videoInfo.requestFlag, videoInfo.videoPath);
                                }
                                if (OnlineVideoView.o(onlineVideoView) == null) {
                                    com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(onlineVideoView), "when moovReady view is destroy", null);
                                    SnsMethodCalculate.markEndTimeMs("onMoovReady", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$5");
                                    return;
                                }
                                String mediaId = str;
                                if (videoInfo != null) {
                                    if (!TextUtils.isEmpty(videoInfo.requestFlag) && !videoInfo.requestFlag.equals(OnlineVideoView.o(onlineVideoView).U)) {
                                        com.tencent.mm.sdk.platformtools.m2.e(OnlineVideoView.b(onlineVideoView), "video flag not equal,do nothing", null);
                                        SnsMethodCalculate.markEndTimeMs("onMoovReady", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$5");
                                        return;
                                    }
                                    SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    c74.w wVar2 = onlineVideoView.H1;
                                    SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    wVar2.a(videoInfo.requestFlag);
                                    SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    c74.w wVar22 = onlineVideoView.H1;
                                    SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    String str4 = videoInfo.svrFlag;
                                    StringBuilder sb6 = new StringBuilder("markRspVideoFlag media id:");
                                    TPVideoPlayReportStruct tPVideoPlayReportStruct2 = wVar22.f20291a;
                                    sb6.append(tPVideoPlayReportStruct2.f58130g);
                                    sb6.append(" flag:");
                                    sb6.append(str4);
                                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TPPlayerReporter", sb6.toString(), null);
                                    if (str4 != null && wk5.i0.w(str4, "x", true)) {
                                        String strSubstring = str4.substring(1);
                                        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                                        tPVideoPlayReportStruct2.R = tPVideoPlayReportStruct2.b("ToVideoFlag", strSubstring, true);
                                    }
                                    c74.u uVar = c74.u.f20288a;
                                    int i162 = videoInfo.oriVideoFormat;
                                    int iD = OnlineVideoView.d(onlineVideoView);
                                    kotlin.jvm.internal.o.g(mediaId, "mediaId");
                                    uVar.e(new c74.o(iD, mediaId, i162));
                                    String reqFlag = videoInfo.requestFlag;
                                    String repFlag = videoInfo.svrFlag;
                                    int iD2 = OnlineVideoView.d(onlineVideoView);
                                    kotlin.jvm.internal.o.g(reqFlag, "reqFlag");
                                    kotlin.jvm.internal.o.g(repFlag, "repFlag");
                                    uVar.e(new c74.n(iD2, mediaId, reqFlag, repFlag));
                                    String videoPath = videoInfo.videoPath;
                                    int iD3 = OnlineVideoView.d(onlineVideoView);
                                    kotlin.jvm.internal.o.g(videoPath, "videoPath");
                                    uVar.e(new c74.s(videoPath, mediaId, iD3));
                                }
                                c74.u uVar2 = c74.u.f20288a;
                                int iD4 = OnlineVideoView.d(onlineVideoView);
                                kotlin.jvm.internal.o.g(mediaId, "mediaId");
                                uVar2.e(new c74.l(iD4, mediaId));
                                SnsMethodCalculate.markStartTimeMs("access$1202", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                onlineVideoView.G1 = videoInfo;
                                SnsMethodCalculate.markEndTimeMs("access$1202", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                if (videoInfo != null) {
                                    SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    if (onlineVideoView.f156730z1) {
                                        SnsMethodCalculate.markStartTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                        TextView textView = onlineVideoView.E;
                                        SnsMethodCalculate.markEndTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                        textView.setText(String.format("svrflag:%s vf:%d ovf:%d \n", videoInfo.svrFlag, Integer.valueOf(videoInfo.videoFormat), Integer.valueOf(videoInfo.oriVideoFormat)));
                                    }
                                }
                                t64.u uVar3 = onlineVideoView.f156712r1;
                                if (uVar3 != null) {
                                    ThumbPlayerVideoView thumbPlayerVideoView2 = thumbPlayerVideoView;
                                    thumbPlayerVideoView2.setResourceDownloader(uVar3);
                                    thumbPlayerVideoView2.prepare();
                                    onlineVideoView.D(thumbPlayerVideoView2.getF164603m(), true);
                                }
                                SnsMethodCalculate.markEndTimeMs("onMoovReady", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$5");
                            }

                            @Override // n04.f0
                            public void d() {
                                SnsMethodCalculate.markStartTimeMs("onCompleted", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$5");
                                OnlineVideoView onlineVideoView = OnlineVideoView.this;
                                com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(onlineVideoView), "onCompleted", null);
                                if (OnlineVideoView.e(onlineVideoView) > 0) {
                                    OnlineVideoView.k(onlineVideoView);
                                    int iE = OnlineVideoView.e(onlineVideoView);
                                    SnsMethodCalculate.markStartTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    onlineVideoView.L(iE);
                                    SnsMethodCalculate.markEndTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                } else if (OnlineVideoView.f(onlineVideoView) > 0) {
                                    OnlineVideoView.k(onlineVideoView);
                                    int iF = OnlineVideoView.f(onlineVideoView);
                                    SnsMethodCalculate.markStartTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    boolean z162 = onlineVideoView.f156719v;
                                    SnsMethodCalculate.markEndTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    SnsMethodCalculate.markStartTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    SnsMethodCalculate.markStartTimeMs("favDownloadedVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    onlineVideoView.U.post(onlineVideoView.new AnonymousClass8(iF, z162));
                                    SnsMethodCalculate.markEndTimeMs("favDownloadedVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    SnsMethodCalculate.markEndTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                } else {
                                    SnsMethodCalculate.markStartTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    boolean z17 = onlineVideoView.f156721w;
                                    SnsMethodCalculate.markEndTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    if (z17) {
                                        OnlineVideoView.k(onlineVideoView);
                                        SnsMethodCalculate.markStartTimeMs("access$2000", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                        onlineVideoView.I();
                                        SnsMethodCalculate.markEndTimeMs("access$2000", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    } else {
                                        t64.u uVar = onlineVideoView.f156712r1;
                                        if (uVar != null) {
                                            onlineVideoView.D(((t64.k) uVar).n(), false);
                                        }
                                    }
                                }
                                SnsMethodCalculate.markStartTimeMs("access$2100", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                n04.j0 j0Var = onlineVideoView.f156716t1;
                                SnsMethodCalculate.markEndTimeMs("access$2100", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                j0Var.getClass();
                                SnsMethodCalculate.markStartTimeMs("stopProgressMonitor", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate");
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoResourceDownloaderDelegate", "stopProgressMonitor", null);
                                kotlinx.coroutines.q2 q2Var = j0Var.f308021d;
                                if (q2Var != null) {
                                    kotlinx.coroutines.o2.a(q2Var, null, 1, null);
                                }
                                j0Var.f308021d = null;
                                SnsMethodCalculate.markEndTimeMs("stopProgressMonitor", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate");
                                OnlineVideoView.k(onlineVideoView);
                                OnlineVideoView.g(onlineVideoView, str, true);
                                SnsMethodCalculate.markEndTimeMs("onCompleted", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$5");
                            }

                            @Override // n04.f0
                            public void onProgress(float f16) {
                                SnsMethodCalculate.markStartTimeMs("onProgress", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$5");
                                OnlineVideoView onlineVideoView = OnlineVideoView.this;
                                com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(onlineVideoView), "onProgress: %f", Float.valueOf(f16));
                                if (OnlineVideoView.h(onlineVideoView) != null && OnlineVideoView.h(onlineVideoView).getVisibility() != 8) {
                                    OnlineVideoView.h(onlineVideoView).setVisibility(8);
                                }
                                if (OnlineVideoView.i(onlineVideoView) != null) {
                                    if (OnlineVideoView.i(onlineVideoView).getVisibility() != 0) {
                                        OnlineVideoView.i(onlineVideoView).setVisibility(0);
                                    }
                                    if (OnlineVideoView.i(onlineVideoView).getMax() != 100 && f16 > 0.0f) {
                                        OnlineVideoView.i(onlineVideoView).setMax(100);
                                    }
                                    OnlineVideoView.i(onlineVideoView).setProgress((int) f16);
                                }
                                SnsMethodCalculate.markEndTimeMs("onProgress", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$5");
                            }
                        });
                    }
                    SnsMethodCalculate.markEndTimeMs("initTpPlayer", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                } else {
                    this.G = new OnlineVideoViewHelper(this);
                    com.tencent.mm.sdk.platformtools.m2.j(this.f156696d, "onlineVideoHelper hash:%d", Integer.valueOf(this.G.hashCode()));
                    this.R1.alive();
                }
                this.P1.alive();
                com.tencent.mm.plugin.sns.model.l4.Zb().c(this.O1);
                if (this.T) {
                    F();
                }
                if (com.tencent.mm.booter.b.c() != null) {
                    ((com.tencent.mm.booter.b) com.tencent.mm.booter.b.c()).a();
                }
            }
            SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        }
        if (!this.f156699g) {
            V();
        }
        this.S = true;
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public void B() {
        SnsMethodCalculate.markStartTimeMs("pauseByDataBlock", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        com.tencent.mm.sdk.platformtools.m2.j(this.f156696d, "%d pauseByDataBlock", Integer.valueOf(hashCode()));
        v();
        O();
        C();
        if (com.tencent.mm.app.x.INSTANCE.f51246n) {
            this.f156710q1 = true;
            com.tencent.mm.sdk.platformtools.m2.j(this.f156696d, "%d pauseByDataBlock and allowStart", Integer.valueOf(hashCode()));
        }
        SnsMethodCalculate.markEndTimeMs("pauseByDataBlock", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public void C() {
        SnsMethodCalculate.markStartTimeMs("pausePlay", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        this.f156710q1 = false;
        boolean zIsPlaying = this.B.isPlaying();
        String str = this.f156696d;
        if (zIsPlaying) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "%d pause play", Integer.valueOf(hashCode()));
            v();
            w();
        }
        this.B.pause();
        IVideoViewCallback iVideoViewCallback = this.f156723x;
        if (iVideoViewCallback instanceof IVideoViewCallbackEx) {
            try {
                ((IVideoViewCallbackEx) iVideoViewCallback).onPause();
            } catch (Throwable unused) {
                com.tencent.mm.sdk.platformtools.m2.e(str, "the pause callback invalid!!", null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("pausePlay", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public void D(String str, boolean z16) {
        h63.n nVar;
        boolean zO;
        SnsMethodCalculate.markStartTimeMs("prepareVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        Object[] objArr = {Integer.valueOf(hashCode()), Boolean.valueOf(z16), str};
        String str2 = this.f156696d;
        com.tencent.mm.sdk.platformtools.m2.j(str2, "%d prepare video isOnlinePlay %b filePath %s", objArr);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.s(str2, "%d prepare video but filepath is null.", Integer.valueOf(hashCode()));
            SnsMethodCalculate.markEndTimeMs("prepareVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            return;
        }
        this.H = z16;
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = this.B;
        if (w3Var != null) {
            if (this.M != -3) {
                if (w3Var instanceof VideoPlayerTextureView) {
                    VideoPlayerTextureView videoPlayerTextureView = (VideoPlayerTextureView) w3Var;
                    SnsMethodCalculate.markStartTimeMs("checkNeedReset", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    if (this.H) {
                        rg0.j1.i();
                        zO = rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_VIDEO_NEED_RESET_EXTRACTOR_BOOLEAN, false);
                        SnsMethodCalculate.markEndTimeMs("checkNeedReset", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    } else {
                        SnsMethodCalculate.markEndTimeMs("checkNeedReset", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        zO = false;
                    }
                    videoPlayerTextureView.setNeedResetExtractor(zO);
                    ((VideoPlayerTextureView) this.B).setIsOnlineVideoType(z16);
                }
                this.B.setOneTimeVideoTextureUpdateCallback(this.S1);
                com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H("TrackDataSource");
                q84 q84Var = this.f156705o;
                r4VarH.putString("media-url", q84Var == null ? "" : q84Var.f408102g);
                q84 q84Var2 = this.f156705o;
                r4VarH.putString("thumb-url", q84Var2 != null ? q84Var2.f408104i : "");
                r4VarH.putLong("prepare-ts", System.currentTimeMillis());
                r4VarH.putString("prepare-path", str);
                com.tencent.mm.pluginsdk.ui.tools.w3 w3Var2 = this.B;
                if (w3Var2 instanceof ThumbPlayerVideoView) {
                    if (!z16) {
                        w3Var2.setVideoPath(str);
                    }
                    if (!this.f156720v1.equals(str)) {
                        U(true, 0.0f);
                    }
                } else {
                    w3Var2.setVideoPath(str);
                    T(true, 0.0f);
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j(str2, "%d prepare video reset source", Integer.valueOf(hashCode()));
                com.tencent.mm.pluginsdk.ui.tools.w3 w3Var3 = this.B;
                if (w3Var3 instanceof VideoPlayerTextureView) {
                    VideoPlayerTextureView videoPlayerTextureView2 = (VideoPlayerTextureView) w3Var3;
                    com.tencent.mm.sdk.platformtools.m2.j(videoPlayerTextureView2.f181006h, "%d reset source ", Integer.valueOf(videoPlayerTextureView2.hashCode()));
                    h63.j jVar = videoPlayerTextureView2.f181008m;
                    if (jVar != null && (nVar = jVar.f259375f) != null) {
                        String strA = nVar.a();
                        h63.g gVar = nVar.f259393i;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoPlayerImpl", "%s reset extractor time[%d]", strA, Long.valueOf(gVar.f259337e));
                        h63.o oVar = nVar.f259396l;
                        if (oVar != null) {
                            oVar.a(gVar.f259337e, -1L);
                            oVar.f();
                            oVar.f259355h = 0L;
                        }
                    }
                }
                J(this.L, true);
            }
        }
        pq3.a3 a3Var = this.A1;
        if (a3Var != null) {
            a3Var.a(true);
        }
        if (this.f156730z1) {
            q84 q84Var3 = this.f156705o;
            if (q84Var3 != null && q84Var3.f408099d != null) {
                this.E.append("mediaId: " + this.f156705o.f408099d + "\n");
            }
            this.E.append(com.tencent.mm.plugin.sight.base.e.d(str));
            this.E.setVisibility(0);
        }
        SnsMethodCalculate.markEndTimeMs("prepareVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public void E() {
        SnsMethodCalculate.markStartTimeMs("reportVideoPause", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        n04.a0 a0Var = this.f156714s1;
        if (a0Var != null) {
            a0Var.m();
        }
        SnsMethodCalculate.markEndTimeMs("reportVideoPause", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public void F() {
        SnsMethodCalculate.markStartTimeMs("requestAudioFocus", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        String str = this.f156696d;
        com.tencent.mm.sdk.platformtools.m2.j(str, "requestAudioFocus: ", null);
        if (this.R != null) {
            ((ho4.k0) bv4.n0.c(ho4.k0.class)).nh(this.R);
        }
        ho4.j0 j0VarIg = ((ho4.k0) bv4.n0.c(ho4.k0.class)).ig(ho4.u.f263812c, new ho4.f() { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoView.6
            public AnonymousClass6() {
            }

            @Override // ho4.f
            public void k(boolean z16) {
                SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$6");
                OnlineVideoView onlineVideoView = OnlineVideoView.this;
                com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(onlineVideoView), "onPause: audio focus", null);
                onlineVideoView.setMute(true);
                SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$6");
            }

            @Override // ho4.f
            public void onResume() {
                SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$6");
                OnlineVideoView onlineVideoView = OnlineVideoView.this;
                com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(onlineVideoView), "onResume: audio focus", null);
                if (js4.d.g()) {
                    SnsMethodCalculate.markStartTimeMs("access$2502", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    onlineVideoView.f156701i = false;
                    SnsMethodCalculate.markEndTimeMs("access$2502", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    onlineVideoView.B.setMute(false);
                } else {
                    onlineVideoView.setMute(false);
                }
                SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$6");
            }

            @Override // ho4.f
            public void onStop() {
                SnsMethodCalculate.markStartTimeMs("onStop", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$6");
                com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(OnlineVideoView.this), "onStop: ", null);
                SnsMethodCalculate.markEndTimeMs("onStop", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$6");
            }
        });
        this.R = j0VarIg;
        if (j0VarIg == null || !((io4.e) j0VarIg).f271784c) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "requestAudioFocus: not gain focus", null);
            setMute(true);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(str, "requestAudioFocus: gain focus", null);
            setMute(false);
        }
        SnsMethodCalculate.markEndTimeMs("requestAudioFocus", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public boolean G() {
        boolean zStart;
        SnsMethodCalculate.markStartTimeMs("resumeByDataGain", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        com.tencent.mm.sdk.platformtools.m2.j(this.f156696d, "%d resumeByDataGain", Integer.valueOf(hashCode()));
        if (!this.f156710q1) {
            SnsMethodCalculate.markEndTimeMs("resumeByDataGain", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            return false;
        }
        if (this.B.isPlaying()) {
            zStart = true;
        } else {
            SnsMethodCalculate.markStartTimeMs("notePlayVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            this.T1 = System.currentTimeMillis();
            hashCode();
            SnsMethodCalculate.markEndTimeMs("notePlayVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            x();
            zStart = this.B.start();
            s();
        }
        SnsMethodCalculate.markEndTimeMs("resumeByDataGain", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        return zStart;
    }

    public void H() {
        SnsMethodCalculate.markStartTimeMs("resumePlay", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        String str = this.f156696d;
        com.tencent.mm.sdk.platformtools.m2.j(str, "resumePlay()", null);
        this.f156710q1 = true;
        if (!this.B.isPlaying()) {
            x();
            int duration = this.B.getDuration();
            int currentPosition = this.B.getCurrentPosition();
            if (currentPosition >= duration) {
                com.tencent.mm.sdk.platformtools.m2.e(str, "the current position is more than duration, current = %d, duration = %d !!!", Integer.valueOf(currentPosition), Integer.valueOf(duration));
            }
            t64.u uVar = this.f156712r1;
            if (uVar != null && !((t64.k) uVar).h() && !((t64.k) this.f156712r1).i()) {
                com.tencent.mm.sdk.platformtools.m2.s(str, "the downloader has been stopped by another instance, restart it", null);
                ((t64.k) this.f156712r1).o();
            }
            this.B.start();
        }
        SnsMethodCalculate.markEndTimeMs("resumePlay", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public final void I() {
        SnsMethodCalculate.markStartTimeMs("saveDownloadedVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        n70.b0 b0Var = (n70.b0) bv4.n0.c(n70.b0.class);
        Context context = getContext();
        AnonymousClass9 anonymousClass9 = new f4.a() { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoView.9

            /* renamed from: com.tencent.mm.plugin.sns.ui.OnlineVideoView$9$1 */
            class AnonymousClass1 implements Runnable {

                /* renamed from: d */
                public final /* synthetic */ String f156782d;

                public AnonymousClass1(String strO2) {
                    str = strO2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$9$1");
                    AnonymousClass9 anonymousClass9 = AnonymousClass9.this;
                    com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = OnlineVideoView.this.B;
                    if (w3Var != null) {
                        if (com.tencent.mm.sdk.platformtools.x8.K0(w3Var.getF164603m())) {
                            com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(OnlineVideoView.this), "%d had not set video path to play", Integer.valueOf(OnlineVideoView.this.hashCode()));
                            String str = str;
                            if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                                OnlineVideoView.this.D(str, false);
                            }
                            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$9$1");
                            return;
                        }
                        if (!OnlineVideoView.this.B.isPlaying()) {
                            OnlineVideoView.this.B.start();
                        }
                    }
                    SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$9$1");
                }
            }

            /* renamed from: com.tencent.mm.plugin.sns.ui.OnlineVideoView$9$2 */
            class AnonymousClass2 implements n70.a0 {

                /* renamed from: a */
                public final /* synthetic */ long f156784a;

                /* renamed from: b */
                public final /* synthetic */ String f156785b;

                /* renamed from: c */
                public final /* synthetic */ Runnable f156786c;

                public AnonymousClass2(long j16, String strO2, Runnable anonymousClass12) {
                    j = j16;
                    str = strO2;
                    runnable = anonymousClass12;
                }

                @Override // n70.a0
                public void a(String str, String str2) {
                    SnsMethodCalculate.markStartTimeMs("onExportSuccess", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$9$2");
                    co.a.makeText(OnlineVideoView.this.getContext(), OnlineVideoView.this.getContext().getString(R.string.k7b, mt4.c.c(str2)), 1).show();
                    mt4.c.f(str2, OnlineVideoView.this.getContext());
                    OnlineVideoView onlineVideoView2 = OnlineVideoView.this;
                    int i162 = OnlineVideoView.f156694a2;
                    SnsMethodCalculate.markStartTimeMs("access$3300", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    onlineVideoView2.getClass();
                    SnsMethodCalculate.markStartTimeMs("rptSaveVideoSuc", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 221L, 1L, false);
                    SnsMethodCalculate.markEndTimeMs("rptSaveVideoSuc", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    SnsMethodCalculate.markEndTimeMs("access$3300", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    OnlineVideoView onlineVideoView22 = OnlineVideoView.this;
                    SnsMethodCalculate.markStartTimeMs("access$3400", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    onlineVideoView22.getClass();
                    SnsMethodCalculate.markStartTimeMs("reportExportAsync", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    ((rd5.t0) rd5.t0.f344539d).h(new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoView.10
                        public AnonymousClass10() {
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            SnsInfo snsInfoJ1;
                            OnlineVideoView onlineVideoView3 = OnlineVideoView.this;
                            SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$10");
                            try {
                                com.tencent.mm.plugin.sns.storage.a2 a2VarIc = com.tencent.mm.plugin.sns.model.l4.ic();
                                int i1622 = OnlineVideoView.f156694a2;
                                SnsMethodCalculate.markStartTimeMs("access$2600", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                String str3 = onlineVideoView3.f156709q;
                                SnsMethodCalculate.markEndTimeMs("access$2600", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                snsInfoJ1 = a2VarIc.J1(str3);
                            } catch (Throwable th6) {
                                com.tencent.mm.sdk.platformtools.m2.n(OnlineVideoView.b(onlineVideoView3), th6, "[-] Exception was thrown when report.", new Object[0]);
                            }
                            if (snsInfoJ1 == null) {
                                com.tencent.mm.sdk.platformtools.m2.e(OnlineVideoView.b(onlineVideoView3), "[-] Fail to get sns info, skip reporting. snsId:%s, url:%s", onlineVideoView3.getSnsId(), OnlineVideoView.o(onlineVideoView3).f408102g);
                                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$10");
                                return;
                            }
                            com.tencent.mm.app.u0 u0Var = new com.tencent.mm.app.u0(3, com.tencent.mm.app.t0.VIDEO, null);
                            u0Var.f51194b = snsInfoJ1.getUserName();
                            u0Var.f51196d = snsInfoJ1.field_snsId;
                            u0Var.f51198f = OnlineVideoView.o(onlineVideoView3).f408102g;
                            SnsMethodCalculate.markStartTimeMs("access$3600", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            int i17 = onlineVideoView3.f156702l1;
                            SnsMethodCalculate.markEndTimeMs("access$3600", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            u0Var.f51199g = i17;
                            SnsMethodCalculate.markStartTimeMs("access$3500", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            int i18 = onlineVideoView3.f156708p1;
                            SnsMethodCalculate.markEndTimeMs("access$3500", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            u0Var.f51200h = i18;
                            u0Var.f51201i = OnlineVideoView.o(onlineVideoView3).f408104i;
                            u0Var.f51202j = onlineVideoView3.B.getDuration();
                            u0Var.f51205m = OnlineVideoView.o(onlineVideoView3).M;
                            com.tencent.mm.app.v0.a(u0Var);
                            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$10");
                        }
                    }, "SnsVideoExportReport");
                    SnsMethodCalculate.markEndTimeMs("reportExportAsync", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    SnsMethodCalculate.markEndTimeMs("access$3400", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    OnlineVideoView onlineVideoView3 = OnlineVideoView.this;
                    SnsMethodCalculate.markStartTimeMs("access$1902", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    onlineVideoView3.f156721w = false;
                    SnsMethodCalculate.markEndTimeMs("access$1902", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(OnlineVideoView.this), "%d save downloaded video finish %d %s", Integer.valueOf(hashCode()), Long.valueOf(SystemClock.elapsedRealtime() - j), str);
                    OnlineVideoView.c(OnlineVideoView.this).post(runnable);
                    SnsMethodCalculate.markEndTimeMs("onExportSuccess", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$9$2");
                }

                @Override // n70.a0
                public void b(String str, String str2) {
                    SnsMethodCalculate.markStartTimeMs("onExportFail", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$9$2");
                    AnonymousClass9 anonymousClass9 = AnonymousClass9.this;
                    Context context3 = OnlineVideoView.this.getContext();
                    OnlineVideoView onlineVideoView2 = OnlineVideoView.this;
                    co.a.makeText(context3, onlineVideoView2.getContext().getString(R.string.k7a), 1).show();
                    OnlineVideoView.l(onlineVideoView2);
                    SnsMethodCalculate.markStartTimeMs("access$1902", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    onlineVideoView2.f156721w = false;
                    SnsMethodCalculate.markEndTimeMs("access$1902", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    String strB = OnlineVideoView.b(onlineVideoView2);
                    Integer numValueOf = Integer.valueOf(hashCode());
                    boolean z162 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    com.tencent.mm.sdk.platformtools.m2.s(strB, "%d save downloaded video finish %d %s", numValueOf, Long.valueOf(SystemClock.elapsedRealtime() - j), str);
                    OnlineVideoView.c(onlineVideoView2).post(runnable);
                    SnsMethodCalculate.markEndTimeMs("onExportFail", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$9$2");
                }
            }

            public AnonymousClass9() {
            }

            @Override // f4.a
            public void accept(Object obj) {
                String strO2;
                SnsMethodCalculate.markStartTimeMs("accept", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$9");
                Boolean bool = (Boolean) obj;
                SnsMethodCalculate.markStartTimeMs("accept", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$9");
                int i16 = OnlineVideoView.f156694a2;
                SnsMethodCalculate.markStartTimeMs("access$3000", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                OnlineVideoView onlineVideoView = OnlineVideoView.this;
                aw0.t2 t2Var = onlineVideoView.f156704n;
                SnsMethodCalculate.markEndTimeMs("access$3000", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                if (t2Var != null) {
                    SnsMethodCalculate.markStartTimeMs("access$3000", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    aw0.t2 t2Var2 = onlineVideoView.f156704n;
                    SnsMethodCalculate.markEndTimeMs("access$3000", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    strO2 = t2Var2.C;
                } else {
                    strO2 = com.tencent.mm.plugin.sns.model.d7.o(OnlineVideoView.j(onlineVideoView), OnlineVideoView.o(onlineVideoView));
                }
                if (!bool.booleanValue() || TextUtils.isEmpty(strO2)) {
                    SnsMethodCalculate.markStartTimeMs("access$3100", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    Context context2 = onlineVideoView.f156703m;
                    SnsMethodCalculate.markEndTimeMs("access$3100", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    SnsMethodCalculate.markStartTimeMs("access$3100", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    Context context22 = onlineVideoView.f156703m;
                    SnsMethodCalculate.markEndTimeMs("access$3100", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    co.a.makeText(context2, context22.getString(R.string.k7a), 1).show();
                    OnlineVideoView.l(onlineVideoView);
                    com.tencent.mm.sdk.platformtools.m2.s(OnlineVideoView.b(onlineVideoView), hashCode() + " save downloaded video fail, granted = " + bool + ", fullPath = " + strO2, null);
                    SnsMethodCalculate.markStartTimeMs("access$1902", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    onlineVideoView.f156721w = false;
                    SnsMethodCalculate.markEndTimeMs("access$1902", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    SnsMethodCalculate.markEndTimeMs("accept", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$9");
                } else {
                    Runnable anonymousClass12 = new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoView.9.1

                        /* renamed from: d */
                        public final /* synthetic */ String f156782d;

                        public AnonymousClass1(String strO22) {
                            str = strO22;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$9$1");
                            AnonymousClass9 anonymousClass92 = AnonymousClass9.this;
                            com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = OnlineVideoView.this.B;
                            if (w3Var != null) {
                                if (com.tencent.mm.sdk.platformtools.x8.K0(w3Var.getF164603m())) {
                                    com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(OnlineVideoView.this), "%d had not set video path to play", Integer.valueOf(OnlineVideoView.this.hashCode()));
                                    String str = str;
                                    if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                                        OnlineVideoView.this.D(str, false);
                                    }
                                    SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$9$1");
                                    return;
                                }
                                if (!OnlineVideoView.this.B.isPlaying()) {
                                    OnlineVideoView.this.B.start();
                                }
                            }
                            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$9$1");
                        }
                    };
                    boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).ga(onlineVideoView.getContext(), strO22, new n70.a0() { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoView.9.2

                        /* renamed from: a */
                        public final /* synthetic */ long f156784a;

                        /* renamed from: b */
                        public final /* synthetic */ String f156785b;

                        /* renamed from: c */
                        public final /* synthetic */ Runnable f156786c;

                        public AnonymousClass2(long j16, String strO22, Runnable anonymousClass122) {
                            j = j16;
                            str = strO22;
                            runnable = anonymousClass122;
                        }

                        @Override // n70.a0
                        public void a(String str, String str2) {
                            SnsMethodCalculate.markStartTimeMs("onExportSuccess", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$9$2");
                            co.a.makeText(OnlineVideoView.this.getContext(), OnlineVideoView.this.getContext().getString(R.string.k7b, mt4.c.c(str2)), 1).show();
                            mt4.c.f(str2, OnlineVideoView.this.getContext());
                            OnlineVideoView onlineVideoView2 = OnlineVideoView.this;
                            int i162 = OnlineVideoView.f156694a2;
                            SnsMethodCalculate.markStartTimeMs("access$3300", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            onlineVideoView2.getClass();
                            SnsMethodCalculate.markStartTimeMs("rptSaveVideoSuc", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 221L, 1L, false);
                            SnsMethodCalculate.markEndTimeMs("rptSaveVideoSuc", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            SnsMethodCalculate.markEndTimeMs("access$3300", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            OnlineVideoView onlineVideoView22 = OnlineVideoView.this;
                            SnsMethodCalculate.markStartTimeMs("access$3400", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            onlineVideoView22.getClass();
                            SnsMethodCalculate.markStartTimeMs("reportExportAsync", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            ((rd5.t0) rd5.t0.f344539d).h(new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoView.10
                                public AnonymousClass10() {
                                }

                                @Override // java.lang.Runnable
                                public void run() {
                                    SnsInfo snsInfoJ1;
                                    OnlineVideoView onlineVideoView3 = OnlineVideoView.this;
                                    SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$10");
                                    try {
                                        com.tencent.mm.plugin.sns.storage.a2 a2VarIc = com.tencent.mm.plugin.sns.model.l4.ic();
                                        int i1622 = OnlineVideoView.f156694a2;
                                        SnsMethodCalculate.markStartTimeMs("access$2600", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                        String str3 = onlineVideoView3.f156709q;
                                        SnsMethodCalculate.markEndTimeMs("access$2600", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                        snsInfoJ1 = a2VarIc.J1(str3);
                                    } catch (Throwable th6) {
                                        com.tencent.mm.sdk.platformtools.m2.n(OnlineVideoView.b(onlineVideoView3), th6, "[-] Exception was thrown when report.", new Object[0]);
                                    }
                                    if (snsInfoJ1 == null) {
                                        com.tencent.mm.sdk.platformtools.m2.e(OnlineVideoView.b(onlineVideoView3), "[-] Fail to get sns info, skip reporting. snsId:%s, url:%s", onlineVideoView3.getSnsId(), OnlineVideoView.o(onlineVideoView3).f408102g);
                                        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$10");
                                        return;
                                    }
                                    com.tencent.mm.app.u0 u0Var = new com.tencent.mm.app.u0(3, com.tencent.mm.app.t0.VIDEO, null);
                                    u0Var.f51194b = snsInfoJ1.getUserName();
                                    u0Var.f51196d = snsInfoJ1.field_snsId;
                                    u0Var.f51198f = OnlineVideoView.o(onlineVideoView3).f408102g;
                                    SnsMethodCalculate.markStartTimeMs("access$3600", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    int i17 = onlineVideoView3.f156702l1;
                                    SnsMethodCalculate.markEndTimeMs("access$3600", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    u0Var.f51199g = i17;
                                    SnsMethodCalculate.markStartTimeMs("access$3500", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    int i18 = onlineVideoView3.f156708p1;
                                    SnsMethodCalculate.markEndTimeMs("access$3500", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    u0Var.f51200h = i18;
                                    u0Var.f51201i = OnlineVideoView.o(onlineVideoView3).f408104i;
                                    u0Var.f51202j = onlineVideoView3.B.getDuration();
                                    u0Var.f51205m = OnlineVideoView.o(onlineVideoView3).M;
                                    com.tencent.mm.app.v0.a(u0Var);
                                    SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$10");
                                }
                            }, "SnsVideoExportReport");
                            SnsMethodCalculate.markEndTimeMs("reportExportAsync", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            SnsMethodCalculate.markEndTimeMs("access$3400", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            OnlineVideoView onlineVideoView3 = OnlineVideoView.this;
                            SnsMethodCalculate.markStartTimeMs("access$1902", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            onlineVideoView3.f156721w = false;
                            SnsMethodCalculate.markEndTimeMs("access$1902", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(OnlineVideoView.this), "%d save downloaded video finish %d %s", Integer.valueOf(hashCode()), Long.valueOf(SystemClock.elapsedRealtime() - j), str);
                            OnlineVideoView.c(OnlineVideoView.this).post(runnable);
                            SnsMethodCalculate.markEndTimeMs("onExportSuccess", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$9$2");
                        }

                        @Override // n70.a0
                        public void b(String str, String str2) {
                            SnsMethodCalculate.markStartTimeMs("onExportFail", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$9$2");
                            AnonymousClass9 anonymousClass92 = AnonymousClass9.this;
                            Context context3 = OnlineVideoView.this.getContext();
                            OnlineVideoView onlineVideoView2 = OnlineVideoView.this;
                            co.a.makeText(context3, onlineVideoView2.getContext().getString(R.string.k7a), 1).show();
                            OnlineVideoView.l(onlineVideoView2);
                            SnsMethodCalculate.markStartTimeMs("access$1902", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            onlineVideoView2.f156721w = false;
                            SnsMethodCalculate.markEndTimeMs("access$1902", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            String strB = OnlineVideoView.b(onlineVideoView2);
                            Integer numValueOf = Integer.valueOf(hashCode());
                            boolean z162 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                            com.tencent.mm.sdk.platformtools.m2.s(strB, "%d save downloaded video finish %d %s", numValueOf, Long.valueOf(SystemClock.elapsedRealtime() - j), str);
                            OnlineVideoView.c(onlineVideoView2).post(runnable);
                            SnsMethodCalculate.markEndTimeMs("onExportFail", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$9$2");
                        }
                    });
                    SnsMethodCalculate.markEndTimeMs("accept", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$9");
                }
                SnsMethodCalculate.markEndTimeMs("accept", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$9");
            }
        };
        ((m70.g) b0Var).getClass();
        ExportFileUtil.h(context, anonymousClass9);
        SnsMethodCalculate.markEndTimeMs("saveDownloadedVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public void J(int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("seek", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        com.tencent.mm.sdk.platformtools.m2.j(this.f156696d, "%d seek second %d afterSeekPlay %b", Integer.valueOf(hashCode()), Integer.valueOf(i16), Boolean.valueOf(z16));
        K(i16 * 1000, z16);
        SnsMethodCalculate.markEndTimeMs("seek", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public void K(int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("seekByMs", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        hashCode();
        this.M = 0;
        s();
        this.B.a(i16, z16);
        R(false);
        SnsMethodCalculate.markEndTimeMs("seekByMs", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public final void L(int i16) {
        SnsMethodCalculate.markStartTimeMs("sendDownloadedVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        if (this.f156705o == null) {
            SnsMethodCalculate.markEndTimeMs("sendDownloadedVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            return;
        }
        String str = com.tencent.mm.plugin.sns.model.f6.d(com.tencent.mm.plugin.sns.model.l4.ga(), this.f156705o.f408099d) + pw3.x0.W(this.f156705o);
        String strO = com.tencent.mm.plugin.sns.model.d7.o(this.f156706p, this.f156705o);
        boolean zK = com.tencent.mm.vfs.w6.k(strO);
        String str2 = this.f156696d;
        if (!zK) {
            strO = getRelocatedVideoPath();
            com.tencent.mm.sdk.platformtools.m2.s(str2, "get relocated video path: " + strO, null);
        }
        VideoData videoData = new VideoData(strO);
        ((tv.y) ((uv.f0) bv4.n0.c(uv.f0.class))).db(5);
        com.tencent.mm.sdk.platformtools.m2.j(str2, "send video path %s reqCode %d finishPath: %s", str, Integer.valueOf(i16), strO);
        if (TextUtils.isEmpty(strO)) {
            com.tencent.mm.sdk.platformtools.m2.e(str2, "finish path is empty", null);
            SnsMethodCalculate.markEndTimeMs("sendDownloadedVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            return;
        }
        if (getActivityContext() instanceof AppCompatActivity) {
            ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
            rz4.a aVar = new rz4.a();
            aVar.r(pw3.x0.U(strO));
            aVar.o(str);
            aVar.s(strO);
            aVar.set(aVar.f25376d + 4, this.f156706p);
            ds2.r rVar = new ds2.r();
            rVar.f215816a = true;
            rVar.f215819d.f215830a = 7;
            ((b45.d0) ((ds2.b0) bv4.n0.c(ds2.b0.class))).da(getActivityContext(), aVar, rVar);
        } else {
            Intent intent = new Intent();
            intent.putExtra("Select_Conv_Type", 3);
            intent.putExtra("select_is_ret", true);
            intent.putExtra("mutil_select_is_ret", true);
            intent.putExtra("image_path", str);
            intent.putExtra("KEY_START_TIME", nt0.kc.c());
            intent.putExtra("Select_Data_Send_To_WeWork", videoData);
            intent.putExtra("content_type_forward_to_wework", 3);
            intent.putExtra("Retr_Msg_Type", 11);
            intent.putExtra("KEY_REPORT_PAGE_ID", 0);
            intent.putExtra("KEY_REPORT_SCENE_TYPE", 1);
            intent.putExtra("KEY_REPORT_MSG_TYPE", 43);
            oq4.l.v(getActivityContext(), ".ui.transmit.SelectConversationUI", intent, i16);
        }
        this.f156715t = 0;
        SnsMethodCalculate.markEndTimeMs("sendDownloadedVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void M(wq4.q84 r11, java.lang.String r12, int r13) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.OnlineVideoView.M(wq4.q84, java.lang.String, int):void");
    }

    @Override // nt0.g
    public void M5() {
        SnsMethodCalculate.markStartTimeMs("lossTransient", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        SnsMethodCalculate.markEndTimeMs("lossTransient", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public String N() {
        SnsMethodCalculate.markStartTimeMs("showInfo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        StringBuffer stringBuffer = new StringBuffer();
        try {
            if (this.f156705o != null) {
                stringBuffer.append("media: " + this.f156705o.f408099d);
            }
            if (this.f156706p != null) {
                stringBuffer.append("localId: " + this.f156706p);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n(this.f156696d, e16, "", new Object[0]);
        }
        String string = stringBuffer.toString();
        SnsMethodCalculate.markEndTimeMs("showInfo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        return string;
    }

    public final void O() {
        SnsMethodCalculate.markStartTimeMs("showLoading", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        com.tencent.mm.sdk.platformtools.m2.j(this.f156696d, "showLoading(), delay=" + this.D1, null);
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.U;
        Runnable runnable = this.L1;
        q3Var.removeCallbacks(runnable);
        q3Var.postDelayed(runnable, this.D1);
        SnsMethodCalculate.markEndTimeMs("showLoading", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public final void P(boolean z16, int i16, boolean z17) {
        int i17;
        boolean z18;
        SnsMethodCalculate.markStartTimeMs("startDownload", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        if (this.f156705o == null) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f156696d, "%d start download video but media is null.", Integer.valueOf(hashCode()));
            SnsMethodCalculate.markEndTimeMs("startDownload", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            return;
        }
        if (this.G == null && this.f156712r1 == null) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f156696d, "%d start download video but helper is null.", Integer.valueOf(hashCode()));
            SnsMethodCalculate.markEndTimeMs("startDownload", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            return;
        }
        if (this.f156705o.f408103h == 2) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f156696d, "%d it start download video, url type is weixin", Integer.valueOf(hashCode()));
            this.f156697e = 3;
            com.tencent.mm.plugin.sns.model.l4.Zb().d(this.f156705o, 4, null, this.f156711r);
            SnsMethodCalculate.markEndTimeMs("startDownload", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            return;
        }
        if (z16 || !com.tencent.mm.plugin.sns.model.d7.a()) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f156696d, "%d it start offline download video", Integer.valueOf(hashCode()));
            this.f156697e = 2;
            i17 = i16 != 0 ? i16 : 31;
            z18 = false;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(this.f156696d, "%d it start online download video", Integer.valueOf(hashCode()));
            this.f156697e = 1;
            i17 = i16 == 0 ? 30 : i16;
            z18 = true;
        }
        if (this.f156712r1 != null && this.f156716t1 != null) {
            n04.a0 a0Var = this.f156714s1;
            if (a0Var != null) {
                a0Var.n(i17);
                this.f156714s1.o(z18);
                q84 q84Var = this.f156705o;
                if (q84Var != null) {
                    c74.u uVar = c74.u.f20288a;
                    String mediaId = q84Var.f408099d;
                    String strE = this.f156714s1.e();
                    int i18 = this.f156728y1;
                    kotlin.jvm.internal.o.g(mediaId, "mediaId");
                    uVar.e(new c74.i(i18, mediaId, strE));
                }
            }
            ((t64.k) this.f156712r1).o();
            q84 q84Var2 = this.f156705o;
            if (q84Var2 != null) {
                c74.u uVar2 = c74.u.f20288a;
                String mediaId2 = q84Var2.f408099d;
                int i19 = this.f156728y1;
                kotlin.jvm.internal.o.g(mediaId2, "mediaId");
                uVar2.e(new c74.p(i19, mediaId2));
                String mediaId3 = this.f156705o.f408099d;
                int i26 = this.f156728y1;
                kotlin.jvm.internal.o.g(mediaId3, "mediaId");
                uVar2.e(new c74.k(i26, mediaId3, false));
            }
            int i27 = this.f156697e;
            if (i27 == 1) {
                n04.j0 j0Var = this.f156716t1;
                j0Var.getClass();
                SnsMethodCalculate.markStartTimeMs("waitForMoovReady", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoResourceDownloaderDelegate", "waitForMoovReady", null);
                kotlinx.coroutines.l.d(j0Var.f308020c, null, null, new n04.i0(new kotlin.jvm.internal.h0(), j0Var, null), 3, null);
                SnsMethodCalculate.markEndTimeMs("waitForMoovReady", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate");
            } else if (i27 == 2) {
                this.f156716t1.b();
                n04.j0 j0Var2 = this.f156716t1;
                j0Var2.getClass();
                SnsMethodCalculate.markStartTimeMs("startProgressMonitor", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoResourceDownloaderDelegate", "startProgressMonitor", null);
                kotlinx.coroutines.q2 q2Var = j0Var2.f308021d;
                if (q2Var != null) {
                    kotlinx.coroutines.o2.a(q2Var, null, 1, null);
                }
                j0Var2.f308021d = kotlinx.coroutines.l.d(j0Var2.f308020c, null, null, new n04.g0(j0Var2, null), 3, null);
                SnsMethodCalculate.markEndTimeMs("startProgressMonitor", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate");
            }
            if (z17) {
                O();
            }
        } else if (this.G != null) {
            OnlineVideoViewHelper onlineVideoViewHelper = this.G;
            q84 q84Var3 = this.f156705o;
            int i28 = this.f156713s;
            String str = this.f156706p;
            onlineVideoViewHelper.getClass();
            SnsMethodCalculate.markStartTimeMs("startDownload", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
            if (onlineVideoViewHelper.A) {
                SnsMethodCalculate.markEndTimeMs("startDownload", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
            } else {
                onlineVideoViewHelper.f156794g = q84Var3;
                onlineVideoViewHelper.f156795h = i28;
                onlineVideoViewHelper.f156796i = str;
                onlineVideoViewHelper.f156797j = com.tencent.mm.plugin.sns.model.d7.p(q84Var3);
                onlineVideoViewHelper.f156798k = com.tencent.mm.plugin.sns.model.d7.c(i28, q84Var3);
                if (com.tencent.mm.sdk.platformtools.x8.K0(onlineVideoViewHelper.f156797j) || com.tencent.mm.sdk.platformtools.x8.K0(onlineVideoViewHelper.f156798k)) {
                    SnsMethodCalculate.markEndTimeMs("startDownload", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j(onlineVideoViewHelper.f156788a, "start online download video %s isPlayMode %b", onlineVideoViewHelper.f156798k, Boolean.valueOf(z18));
                    com.tencent.mm.plugin.sns.model.l4.dd().m(q84Var3, i28, str, z18, true, i17, onlineVideoViewHelper.f156798k);
                    onlineVideoViewHelper.f156789b = 1;
                    onlineVideoViewHelper.f156809v = System.currentTimeMillis();
                    SnsMethodCalculate.markStartTimeMs("rptStartDownload", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                    if (z18) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 201L, 1L, false);
                    } else {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 202L, 1L, false);
                    }
                    SnsMethodCalculate.markEndTimeMs("rptStartDownload", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                    SnsMethodCalculate.markEndTimeMs("startDownload", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                }
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.s(this.f156696d, "onlineVideoHelper is null!!!", null);
        }
        SnsMethodCalculate.markEndTimeMs("startDownload", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    @Override // nt0.g
    public void P0() {
        SnsMethodCalculate.markStartTimeMs("lossTransientCanDuck", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        SnsMethodCalculate.markEndTimeMs("lossTransientCanDuck", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public boolean Q(String str) {
        SnsMethodCalculate.markStartTimeMs("startDownload", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        String str2 = this.f156696d;
        com.tencent.mm.sdk.platformtools.m2.j(str2, "startDownload, mediaPath: %s", str);
        if (this.f156705o == null) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "startDownload, media is null", null);
            SnsMethodCalculate.markEndTimeMs("startDownload", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            return false;
        }
        String str3 = com.tencent.mm.plugin.sns.model.f6.d(com.tencent.mm.plugin.sns.model.l4.ga(), this.f156705o.f408099d) + pw3.x0.T(this.f156705o);
        if (str.equals(str3)) {
            P(true, 33, true);
            SnsMethodCalculate.markEndTimeMs("startDownload", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str2, "startDownload, curMediaPath: %s", str3);
        SnsMethodCalculate.markEndTimeMs("startDownload", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        return false;
    }

    public void R(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("startTimer", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        if (this.B instanceof ThumbPlayerVideoView) {
            SnsMethodCalculate.markEndTimeMs("startTimer", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            return;
        }
        if (!this.H) {
            this.N1.c(500L, 500L);
        } else if (z16) {
            com.tencent.mm.sdk.platformtools.x3.h(new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoView.15
                public AnonymousClass15() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$15");
                    OnlineVideoView onlineVideoView = OnlineVideoView.this;
                    if (onlineVideoView.B != null && onlineVideoView.G != null) {
                        OnlineVideoView.this.G.c(OnlineVideoView.this.B.getCurrentPosition() / 1000);
                    }
                    OnlineVideoView onlineVideoView2 = OnlineVideoView.this;
                    SnsMethodCalculate.markStartTimeMs("access$4200", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    com.tencent.mm.sdk.platformtools.e4 e4Var = onlineVideoView2.M1;
                    SnsMethodCalculate.markEndTimeMs("access$4200", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    e4Var.c(500L, 500L);
                    SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$15");
                }
            });
        } else {
            this.M1.c(500L, 500L);
        }
        SnsMethodCalculate.markEndTimeMs("startTimer", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void R4(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onGetVideoSize", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        com.tencent.mm.sdk.platformtools.m2.j(this.f156696d, "onGetVideoSize width:%d height:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        this.f156702l1 = i16;
        this.f156708p1 = i17;
        SnsMethodCalculate.markEndTimeMs("onGetVideoSize", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public void S() {
        xw3.n nVar;
        String str;
        String str2;
        int i16;
        String str3 = this.f156696d;
        SnsMethodCalculate.markStartTimeMs("switchDefine", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        q84 q84Var = this.f156705o;
        if (q84Var == null || q84Var.N) {
            SnsMethodCalculate.markEndTimeMs("switchDefine", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            return;
        }
        if (!(this.B instanceof ThumbPlayerVideoView)) {
            SnsMethodCalculate.markEndTimeMs("switchDefine", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            return;
        }
        q84 q84Var2 = new q84();
        try {
            q84Var2.parseFrom(this.f156705o.toByteArray());
            this.f156705o = q84Var2;
            long playerBufferedDurationMs = ((ThumbPlayerVideoView) this.B).getPlayerBufferedDurationMs();
            long currentPosition = ((ThumbPlayerVideoView) this.B).getCurrentPosition();
            xw3.n nVar2 = xw3.n.f428006a;
            long j16 = playerBufferedDurationMs - currentPosition;
            q84 q84Var3 = this.f156705o;
            aw0.t2 t2Var = this.f156704n;
            CdnLogic.VideoInfo videoInfo = this.G1;
            SnsMethodCalculate.markStartTimeMs("enableSwitchDefine", "com.tencent.mm.plugin.sns.model.config.SnsVideoDownloadStrategy");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoDownloadStrategy", "check enableSwitchDefine bufferMs:" + j16, null);
            if (!nVar2.a()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoDownloadStrategy", "enableSwitchDefine false by config", null);
                SnsMethodCalculate.markEndTimeMs("enableSwitchDefine", "com.tencent.mm.plugin.sns.model.config.SnsVideoDownloadStrategy");
                nVar = nVar2;
                str = str3;
                str2 = "switchDefine";
                i16 = 2;
            } else if (q84Var3 == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoDownloadStrategy", "enableSwitchDefine false by media null", null);
                SnsMethodCalculate.markEndTimeMs("enableSwitchDefine", "com.tencent.mm.plugin.sns.model.config.SnsVideoDownloadStrategy");
                nVar = nVar2;
                str = str3;
                str2 = "switchDefine";
                i16 = 3;
            } else {
                float f16 = 1000;
                nVar = nVar2;
                if (q84Var3.R * f16 <= q64.a.f333490g) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoDownloadStrategy", "media duration:" + (q84Var3.R * f16) + "ms < " + q64.a.f333490g, null);
                    SnsMethodCalculate.markEndTimeMs("enableSwitchDefine", "com.tencent.mm.plugin.sns.model.config.SnsVideoDownloadStrategy");
                    i16 = 4;
                    str = str3;
                    str2 = "switchDefine";
                } else {
                    str = str3;
                    str2 = "switchDefine";
                    if (j16 < q64.a.f333488e + 3000) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoDownloadStrategy", "bufferMs:" + j16 + " < " + q64.a.f333487d + " return false", null);
                        SnsMethodCalculate.markEndTimeMs("enableSwitchDefine", "com.tencent.mm.plugin.sns.model.config.SnsVideoDownloadStrategy");
                        i16 = 5;
                    } else if (!mu0.r.ga(2)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoDownloadStrategy", "current device not support hevc", null);
                        SnsMethodCalculate.markEndTimeMs("enableSwitchDefine", "com.tencent.mm.plugin.sns.model.config.SnsVideoDownloadStrategy");
                        i16 = 6;
                    } else if (t2Var != null) {
                        String str4 = t2Var.B;
                        if (str4 != null && wk5.n0.y(str4, "V4", true)) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoDownloadStrategy", "enable switch define by local video flag:" + t2Var.B, null);
                            SnsMethodCalculate.markEndTimeMs("enableSwitchDefine", "com.tencent.mm.plugin.sns.model.config.SnsVideoDownloadStrategy");
                            i16 = 1;
                        } else {
                            SnsMethodCalculate.markEndTimeMs("enableSwitchDefine", "com.tencent.mm.plugin.sns.model.config.SnsVideoDownloadStrategy");
                            i16 = 7;
                        }
                    } else {
                        String str5 = videoInfo != null ? videoInfo.svrFlag : null;
                        if (str5 != null && wk5.n0.y(str5, "V4", true)) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoDownloadStrategy", "enable switch define by cdn video flag:" + str5, null);
                            SnsMethodCalculate.markEndTimeMs("enableSwitchDefine", "com.tencent.mm.plugin.sns.model.config.SnsVideoDownloadStrategy");
                            i16 = 1;
                        } else {
                            SnsMethodCalculate.markEndTimeMs("enableSwitchDefine", "com.tencent.mm.plugin.sns.model.config.SnsVideoDownloadStrategy");
                            i16 = 8;
                        }
                    }
                }
            }
            c74.w wVar = this.H1;
            long currentPosition2 = getCurrentPosition();
            StringBuilder sb6 = new StringBuilder("onSwitchDefine media id:");
            TPVideoPlayReportStruct tPVideoPlayReportStruct = wVar.f20291a;
            sb6.append(tPVideoPlayReportStruct.f58130g);
            sb6.append(" playMs:");
            sb6.append(currentPosition2);
            sb6.append(" result:");
            sb6.append(i16);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TPPlayerReporter", sb6.toString(), null);
            tPVideoPlayReportStruct.V = System.currentTimeMillis();
            tPVideoPlayReportStruct.X = currentPosition2;
            tPVideoPlayReportStruct.f58124b0 = i16;
            if (i16 != 1) {
                if (!TextUtils.isEmpty(this.f156705o.U)) {
                    this.f156705o.U = "V2";
                }
                SnsMethodCalculate.markEndTimeMs(str2, "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                return;
            }
            Object[] objArr = new Object[3];
            objArr[0] = Integer.valueOf(hashCode());
            q84 q84Var4 = this.f156705o;
            objArr[1] = q84Var4 != null ? q84Var4.f408099d : "";
            objArr[2] = Integer.valueOf(getCurrentPosition());
            com.tencent.mm.sdk.platformtools.m2.j(str, "[%d]start switch define video %s playtime:%d", objArr);
            c74.w wVar2 = this.H1;
            StringBuilder sb7 = new StringBuilder("markFromVideoFlag media id:");
            TPVideoPlayReportStruct tPVideoPlayReportStruct2 = wVar2.f20291a;
            sb7.append(tPVideoPlayReportStruct2.f58130g);
            sb7.append(" flag:V4");
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TPPlayerReporter", sb7.toString(), null);
            tPVideoPlayReportStruct2.Q = tPVideoPlayReportStruct2.b("FromVideoFlag", "V4", true);
            this.H1.a("V2");
            nVar.c(com.tencent.mm.plugin.sns.model.l4.ic().J1(this.f156706p), this.f156705o, false);
            this.f156722w1 = System.currentTimeMillis();
            aw0.t2 t2VarS = com.tencent.mm.plugin.sns.model.d7.s(this.f156705o);
            String path = t2VarS != null ? t2VarS.C : "";
            if (!com.tencent.mm.sdk.platformtools.x8.K0(path)) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "%d sns video already download finish, play now", Integer.valueOf(hashCode()));
                if (this.B instanceof ThumbPlayerVideoView) {
                    if (!com.tencent.mm.vfs.w6.k(path)) {
                        path = getRelocatedVideoPath();
                        com.tencent.mm.sdk.platformtools.m2.s(str, "get relocated video path: " + path, null);
                    }
                    if (com.tencent.mm.vfs.w6.k(path)) {
                        String mediaId = this.f156706p + this.f156705o.U;
                        SnsMethodCalculate.markStartTimeMs("switchDefineLocalVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        com.tencent.mm.sdk.platformtools.m2.j(str, "switchDefineLocalVideo path:%s", path);
                        this.f156722w1 = System.currentTimeMillis();
                        ThumbPlayerVideoView thumbPlayerVideoView = (ThumbPlayerVideoView) this.B;
                        thumbPlayerVideoView.getClass();
                        kotlin.jvm.internal.o.g(mediaId, "mediaId");
                        kotlin.jvm.internal.o.g(path, "path");
                        com.tencent.mm.sdk.platformtools.m2.j(thumbPlayerVideoView.f164601h, "switchDefineLocal, mediaId:" + mediaId + " path:" + path + ", isExists:" + com.tencent.mm.vfs.w6.k(path), null);
                        TPVideoInfo.Builder builder = new TPVideoInfo.Builder();
                        builder.fileId(mediaId);
                        builder.downloadParam(new TPDownloadParamData(mediaId, 0));
                        y64.c cVar = thumbPlayerVideoView.f164602i;
                        if (cVar != null) {
                            String strI = com.tencent.mm.vfs.w6.i(path, false);
                            kotlin.jvm.internal.o.d(strI);
                            ((y64.f0) cVar).switchDefinition(strI, 0L, builder.build(), 2);
                        }
                        SnsMethodCalculate.markEndTimeMs("switchDefineLocalVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        c74.u uVar = c74.u.f20288a;
                        String mediaId2 = this.f156705o.f408099d;
                        long j17 = this.f156722w1;
                        kotlin.jvm.internal.o.g(mediaId2, "mediaId");
                        uVar.e(new c74.r(mediaId2, j17));
                        SnsMethodCalculate.markEndTimeMs(str2, "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        return;
                    }
                }
            }
            c74.u uVar2 = c74.u.f20288a;
            String mediaId3 = this.f156705o.f408099d;
            long j18 = this.f156722w1;
            kotlin.jvm.internal.o.g(mediaId3, "mediaId");
            uVar2.e(new c74.r(mediaId3, j18));
            SnsMethodCalculate.markStartTimeMs("switchDefineOnlineVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            if (this.f156705o == null || TextUtils.isEmpty(this.f156706p)) {
                SnsMethodCalculate.markEndTimeMs("switchDefineOnlineVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            } else {
                com.tencent.mm.sdk.platformtools.m2.j(str, "switchDefineOnlineVideo", null);
                t64.u uVar3 = this.f156712r1;
                if (uVar3 != null) {
                    ((t64.k) uVar3).p();
                    this.f156712r1 = null;
                }
                this.f156714s1 = new n04.a0(this.f156705o, this.f156713s, this.f156706p, this.I1, new n04.y() { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoView.7
                    public AnonymousClass7() {
                    }

                    @Override // n04.y
                    public OnlineVideoViewHelper.VideoRptStruct a() {
                        SnsMethodCalculate.markStartTimeMs("provideUiReport", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$7");
                        OnlineVideoViewHelper.VideoRptStruct rptStruct = OnlineVideoView.this.getRptStruct();
                        SnsMethodCalculate.markEndTimeMs("provideUiReport", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$7");
                        return rptStruct;
                    }

                    @Override // n04.y
                    public long c() {
                        SnsMethodCalculate.markStartTimeMs("providePlayVideoDurationByResume", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$7");
                        long playVideoDurationByResume = OnlineVideoView.this.getPlayVideoDurationByResume();
                        SnsMethodCalculate.markEndTimeMs("providePlayVideoDurationByResume", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$7");
                        return playVideoDurationByResume;
                    }
                });
                t64.k kVar = new t64.k(this.f156714s1);
                this.f156712r1 = kVar;
                kVar.b(this.H1);
                ((t64.k) this.f156712r1).b(this.I1);
                n04.j0 j0Var = this.f156716t1;
                t64.u downloader = this.f156712r1;
                j0Var.getClass();
                SnsMethodCalculate.markStartTimeMs(str2, "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate");
                kotlin.jvm.internal.o.g(downloader, "downloader");
                j0Var.f308018a = downloader;
                SnsMethodCalculate.markEndTimeMs(str2, "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate");
                this.f156720v1 = ((t64.k) this.f156712r1).n();
                P(false, 0, false);
                ((ThumbPlayerVideoView) this.B).setResourceDownloader(this.f156712r1);
                ThumbPlayerVideoView thumbPlayerVideoView2 = (ThumbPlayerVideoView) this.B;
                String mediaId4 = ((t64.k) this.f156712r1).f();
                t64.u downloader2 = this.f156712r1;
                thumbPlayerVideoView2.getClass();
                kotlin.jvm.internal.o.g(mediaId4, "mediaId");
                kotlin.jvm.internal.o.g(downloader2, "downloader");
                t64.l lVar = thumbPlayerVideoView2.L;
                String str6 = thumbPlayerVideoView2.f164601h;
                if (lVar == null) {
                    com.tencent.mm.sdk.platformtools.m2.s(str6, "switchDefineOnline return for resourceLoader is null.", null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j(str6, "switchDefineOnline, mediaId:".concat(mediaId4), null);
                    t64.l lVar2 = thumbPlayerVideoView2.L;
                    kotlin.jvm.internal.o.d(lVar2);
                    lVar2.a(downloader2);
                    TPVideoInfo.Builder builder2 = new TPVideoInfo.Builder();
                    builder2.fileId(mediaId4);
                    builder2.downloadParam(new TPDownloadParamData(mediaId4, 11));
                    y64.c cVar2 = thumbPlayerVideoView2.f164602i;
                    if (cVar2 != null) {
                        ((y64.f0) cVar2).switchDefinition("http://127.0.0.1/sns", 0L, builder2.build(), 2);
                    }
                }
                SnsMethodCalculate.markEndTimeMs("switchDefineOnlineVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            }
            SnsMethodCalculate.markEndTimeMs(str2, "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n(str3, e16, "copy media error", new Object[0]);
            SnsMethodCalculate.markEndTimeMs("switchDefine", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        }
    }

    public final void T(boolean z16, float f16) {
        SnsMethodCalculate.markStartTimeMs("switchVideoModel", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        this.U.post(new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoView.11

            /* renamed from: d */
            public final /* synthetic */ boolean f156738d;

            /* renamed from: e */
            public final /* synthetic */ float f156739e;

            public AnonymousClass11(boolean z162, float f162) {
                z = z162;
                f = f162;
            }

            @Override // java.lang.Runnable
            public void run() {
                SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$11");
                OnlineVideoView onlineVideoView = OnlineVideoView.this;
                String strB = OnlineVideoView.b(onlineVideoView);
                Integer numValueOf = Integer.valueOf(onlineVideoView.hashCode());
                boolean z162 = z;
                Boolean boolValueOf = Boolean.valueOf(z162);
                float f162 = f;
                com.tencent.mm.sdk.platformtools.m2.j(strB, "%d switch video model isVideoPlay %b %f", numValueOf, boolValueOf, Float.valueOf(f162));
                View view = (View) onlineVideoView.B;
                if (z162) {
                    SnsMethodCalculate.markStartTimeMs("access$3700", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    RelativeLayout relativeLayout = onlineVideoView.f156726y;
                    SnsMethodCalculate.markEndTimeMs("access$3700", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    relativeLayout.setAlpha(f162);
                    SnsMethodCalculate.markStartTimeMs("access$3700", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    RelativeLayout relativeLayout2 = onlineVideoView.f156726y;
                    SnsMethodCalculate.markEndTimeMs("access$3700", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    relativeLayout2.setVisibility(0);
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Float.valueOf(f162));
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/OnlineVideoView$11", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    view.setAlpha(((Float) arrayList.get(0)).floatValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/OnlineVideoView$11", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/OnlineVideoView$11", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/OnlineVideoView$11", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    if (f162 >= 1.0d) {
                        SnsMethodCalculate.markStartTimeMs("access$3800", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        boolean z17 = onlineVideoView.Y1;
                        SnsMethodCalculate.markEndTimeMs("access$3800", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        if (!z17) {
                            SnsMethodCalculate.markStartTimeMs("access$3900", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            ImageView imageView = onlineVideoView.A;
                            SnsMethodCalculate.markEndTimeMs("access$3900", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            imageView.setVisibility(8);
                        }
                    }
                } else {
                    SnsMethodCalculate.markStartTimeMs("access$3700", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    RelativeLayout relativeLayout3 = onlineVideoView.f156726y;
                    SnsMethodCalculate.markEndTimeMs("access$3700", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    relativeLayout3.setVisibility(8);
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ui/OnlineVideoView$11", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/OnlineVideoView$11", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    SnsMethodCalculate.markStartTimeMs("access$4000", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    SnsMethodCalculate.markEndTimeMs("access$4000", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    if (onlineVideoView.X1) {
                        SnsMethodCalculate.markStartTimeMs("access$3900", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        ImageView imageView2 = onlineVideoView.A;
                        SnsMethodCalculate.markEndTimeMs("access$3900", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        imageView2.setVisibility(0);
                    }
                }
                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$11");
            }
        });
        SnsMethodCalculate.markEndTimeMs("switchVideoModel", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public final void U(boolean z16, float f16) {
        SnsMethodCalculate.markStartTimeMs("switchVideoModelSync", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        com.tencent.mm.sdk.platformtools.m2.j(this.f156696d, "%d switch sync video model isVideoPlay %b %f", Integer.valueOf(hashCode()), Boolean.valueOf(z16), Float.valueOf(f16));
        View view = (View) this.B;
        if (z16) {
            this.f156726y.setAlpha(f16);
            this.f156726y.setVisibility(0);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(f16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/OnlineVideoView", "switchVideoModelSync", "(ZF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/OnlineVideoView", "switchVideoModelSync", "(ZF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/OnlineVideoView", "switchVideoModelSync", "(ZF)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/OnlineVideoView", "switchVideoModelSync", "(ZF)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (f16 >= 1.0d && !this.Y1) {
                this.A.setVisibility(8);
            }
        } else {
            this.f156726y.setVisibility(8);
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ui/OnlineVideoView", "switchVideoModelSync", "(ZF)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/OnlineVideoView", "switchVideoModelSync", "(ZF)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (this.X1) {
                this.A.setVisibility(0);
            }
        }
        SnsMethodCalculate.markEndTimeMs("switchVideoModelSync", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public final void V() {
        String relocatedVideoPath;
        String str;
        SnsMethodCalculate.markStartTimeMs("toggleVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        if (this.f156698f) {
            relocatedVideoPath = this.f156700h;
        } else {
            aw0.t2 t2Var = this.f156704n;
            relocatedVideoPath = t2Var != null ? t2Var.C : com.tencent.mm.plugin.sns.model.d7.i(this.f156706p, this.f156705o);
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f156696d, "%d toggleVideo local id %s finish path %s isPreview %b", Integer.valueOf(hashCode()), this.f156706p, relocatedVideoPath, Boolean.valueOf(this.f156698f));
        if (com.tencent.mm.vfs.w6.k(relocatedVideoPath)) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f156696d, "%d sns video already download finish, play now", Integer.valueOf(hashCode()));
            if (this.B instanceof ThumbPlayerVideoView) {
                if (!com.tencent.mm.vfs.w6.k(relocatedVideoPath)) {
                    relocatedVideoPath = getRelocatedVideoPath();
                    com.tencent.mm.sdk.platformtools.m2.s(this.f156696d, "get relocated video path: " + relocatedVideoPath, null);
                }
                U(true, 0.0f);
            } else {
                T(true, 0.0f);
            }
            D(relocatedVideoPath, false);
            String str2 = this.f156696d;
            q84 q84Var = this.f156705o;
            String str3 = this.f156706p;
            String str4 = this.f156709q;
            SnsMethodCalculate.markStartTimeMs("checkReportAdPathErr", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            if (q84Var != null && q84Var.N && (str = q84Var.f408099d) != null && relocatedVideoPath != null && !relocatedVideoPath.contains(str)) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1697, 40);
                com.tencent.mm.sdk.platformtools.m2.e(str2, "toggleVideo, error ad videoPath,  mediaId = " + q84Var.f408099d + ", media localId = " + q84Var.f408116s + ", localId = " + str3 + ", realLocalId = " + str4 + ", path = " + relocatedVideoPath, null);
                ((rd5.t0) rd5.t0.f344539d).g(new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoView.27

                    /* renamed from: d */
                    public final /* synthetic */ String f156766d;

                    /* renamed from: e */
                    public final /* synthetic */ String f156767e;

                    /* renamed from: f */
                    public final /* synthetic */ q84 f156768f;

                    /* renamed from: g */
                    public final /* synthetic */ String f156769g;

                    public AnonymousClass27(String str42, String str22, q84 q84Var2, String str32) {
                        str = str42;
                        str = str22;
                        q84Var = q84Var2;
                        str = str32;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        String str5 = str;
                        q84 q84Var2 = q84Var;
                        String str22 = str;
                        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$27");
                        try {
                            SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(str5);
                            if (snsInfoJ1 == null || !snsInfoJ1.isAd()) {
                                StringBuilder sb6 = new StringBuilder("toggleVideo, error ad videoPath, snsInfo==null?");
                                sb6.append(snsInfoJ1 == null);
                                com.tencent.mm.sdk.platformtools.m2.e(str22, sb6.toString(), null);
                            } else {
                                String strT0 = pw3.x0.t0(snsInfoJ1.field_snsId);
                                String aid = snsInfoJ1.getAid();
                                com.tencent.mm.sdk.platformtools.m2.e(str22, "toggleVideo, error ad videoPath,  snsId = " + strT0 + ", aid = " + aid + ", mediaId = " + q84Var2.f408099d + ", media localId = " + q84Var2.f408116s + ", localId = " + str + ", realLocalId = " + str5, null);
                                StringBuilder sb7 = new StringBuilder();
                                sb7.append(q84Var2.f408099d);
                                sb7.append("|");
                                sb7.append(aid);
                                pw3.d0.a("online_video_path_err", strT0, 0, 0, sb7.toString());
                            }
                        } catch (Throwable th6) {
                            com.tencent.mm.sdk.platformtools.m2.e(str22, "checkReportAdPathErr, exp=" + th6.toString(), null);
                        }
                        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$27");
                    }
                });
            }
            SnsMethodCalculate.markEndTimeMs("checkReportAdPathErr", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        } else {
            if (this.B instanceof ThumbPlayerVideoView) {
                U(false, 0.0f);
            } else {
                T(false, 0.0f);
            }
            P(false, 0, true);
            O();
        }
        SnsMethodCalculate.markEndTimeMs("toggleVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public void W(int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("uiTouchSeek", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        com.tencent.mm.sdk.platformtools.m2.j(this.f156696d, "%d ui touch seek second %d afterSeekPlay %b", Integer.valueOf(hashCode()), Integer.valueOf(i16), Boolean.valueOf(z16));
        boolean z17 = true;
        if (this.H) {
            com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = this.B;
            if (w3Var instanceof ThumbPlayerVideoView) {
                ((ThumbPlayerVideoView) w3Var).a(i16 * 1000, z16);
            } else {
                OnlineVideoViewHelper onlineVideoViewHelper = this.G;
                onlineVideoViewHelper.getClass();
                SnsMethodCalculate.markStartTimeMs("seekVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                int i17 = onlineVideoViewHelper.f156789b;
                if (i17 == 1) {
                    onlineVideoViewHelper.f156790c = 2;
                    PInt pInt = new PInt();
                    PInt pInt2 = new PInt();
                    onlineVideoViewHelper.a(i16, pInt, pInt2);
                    if (onlineVideoViewHelper.n(pInt.value, pInt2.value, true)) {
                        onlineVideoViewHelper.f156802o = -1;
                        onlineVideoViewHelper.f156803p = false;
                        onlineVideoViewHelper.f156804q = pInt2.value;
                        onlineVideoViewHelper.f156790c = 3;
                        onlineVideoViewHelper.s(i16, z16);
                    } else {
                        onlineVideoViewHelper.f156802o = i16;
                        onlineVideoViewHelper.f156803p = true;
                        ((OnlineVideoView) onlineVideoViewHelper.f156793f).B();
                        z17 = false;
                    }
                } else if (i17 == 3) {
                    onlineVideoViewHelper.s(i16, z16);
                }
                com.tencent.mm.sdk.platformtools.m2.j(onlineVideoViewHelper.f156788a, "seek video time %d, download status %d playStatus %d", Integer.valueOf(i16), Integer.valueOf(onlineVideoViewHelper.f156789b), Integer.valueOf(onlineVideoViewHelper.f156790c));
                SnsMethodCalculate.markEndTimeMs("seekVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
            }
        } else {
            J(i16, z16);
        }
        if (z17) {
            R(false);
        }
        SnsMethodCalculate.markEndTimeMs("uiTouchSeek", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    @Override // nt0.g
    public void W3() {
        SnsMethodCalculate.markStartTimeMs("gain", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        SnsMethodCalculate.markEndTimeMs("gain", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public void X(int i16) {
        SnsMethodCalculate.markStartTimeMs("updateVideoUI", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        IVideoViewCallback iVideoViewCallback = this.f156723x;
        if (iVideoViewCallback != null) {
            iVideoViewCallback.c(i16);
        }
        SnsMethodCalculate.markEndTimeMs("updateVideoUI", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public void a() {
        SnsMethodCalculate.markStartTimeMs("abandonAudioFocus", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        com.tencent.mm.sdk.platformtools.m2.j(this.f156696d, "abandonAudioFocus: ", null);
        if (this.R != null) {
            ((ho4.k0) bv4.n0.c(ho4.k0.class)).nh(this.R);
        }
        this.R = null;
        SnsMethodCalculate.markEndTimeMs("abandonAudioFocus", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    @Override // nt0.g
    public void c3() {
        SnsMethodCalculate.markStartTimeMs("loss", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        SnsMethodCalculate.markEndTimeMs("loss", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public Context getActivityContext() {
        SnsMethodCalculate.markStartTimeMs("getActivityContext", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        Activity activity = this.J1;
        if (activity != null) {
            SnsMethodCalculate.markEndTimeMs("getActivityContext", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            return activity;
        }
        Context context = this.f156703m;
        SnsMethodCalculate.markEndTimeMs("getActivityContext", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        return context;
    }

    public int getCurrentPosition() {
        SnsMethodCalculate.markStartTimeMs("getCurrentPosition", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        int currentPosition = this.B.getCurrentPosition();
        SnsMethodCalculate.markEndTimeMs("getCurrentPosition", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        return currentPosition;
    }

    public int getDuration() {
        SnsMethodCalculate.markStartTimeMs("getDuration", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = this.B;
        if (w3Var == null) {
            SnsMethodCalculate.markEndTimeMs("getDuration", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            return 0;
        }
        int duration = w3Var.getDuration();
        SnsMethodCalculate.markEndTimeMs("getDuration", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        return duration;
    }

    public String getFilePath() {
        SnsMethodCalculate.markStartTimeMs("getFilePath", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        String str = this.f156727y0;
        SnsMethodCalculate.markEndTimeMs("getFilePath", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        return str;
    }

    public String getLocalId() {
        SnsMethodCalculate.markStartTimeMs("getLocalId", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        String str = this.f156706p;
        SnsMethodCalculate.markEndTimeMs("getLocalId", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        return str;
    }

    @Override // com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper.IVideoUICallback
    public int getPlayErrorCode() {
        SnsMethodCalculate.markStartTimeMs("getPlayErrorCode", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        int i16 = this.Q;
        SnsMethodCalculate.markEndTimeMs("getPlayErrorCode", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        return i16;
    }

    @Override // com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper.IVideoUICallback
    public int getPlayVideoDuration() {
        SnsMethodCalculate.markStartTimeMs("getPlayVideoDuration", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        if (this.U1 < 0) {
            this.U1 = 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f156696d, "%d get play video duration [%d]", Integer.valueOf(hashCode()), Integer.valueOf(this.U1));
        int i16 = this.U1;
        SnsMethodCalculate.markEndTimeMs("getPlayVideoDuration", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        return i16;
    }

    @Override // com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper.IVideoUICallback
    public int getPlayVideoDurationByResume() {
        SnsMethodCalculate.markStartTimeMs("getPlayVideoDurationByResume", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        if (this.W1 < 0) {
            this.W1 = 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f156696d, "%d get play video duration by resume [%d]", Integer.valueOf(hashCode()), Integer.valueOf(this.W1));
        int i16 = this.W1;
        SnsMethodCalculate.markEndTimeMs("getPlayVideoDurationByResume", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        return i16;
    }

    public View getRoot() {
        SnsMethodCalculate.markStartTimeMs("getRoot", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        RelativeLayout relativeLayout = this.f156726y;
        SnsMethodCalculate.markEndTimeMs("getRoot", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        return relativeLayout;
    }

    @Override // com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper.IVideoUICallback
    public OnlineVideoViewHelper.VideoRptStruct getRptStruct() {
        SnsMethodCalculate.markStartTimeMs("getRptStruct", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        OnlineVideoViewHelper.VideoRptStruct videoRptStruct = new OnlineVideoViewHelper.VideoRptStruct();
        videoRptStruct.f156821c = this.V;
        videoRptStruct.f156820b = this.f156707p0;
        videoRptStruct.f156819a = this.W;
        videoRptStruct.f156822d = this.f156724x0;
        videoRptStruct.f156824f = this.f156727y0;
        CdnLogic.VideoInfo videoInfo = this.G1;
        if (videoInfo != null) {
            videoRptStruct.f156825g = videoInfo.requestFlag;
            videoRptStruct.f156826h = videoInfo.svrFlag;
        }
        videoRptStruct.f156827i = this.f156722w1 + "";
        videoRptStruct.f156828j = this.f156725x1 + "";
        SnsMethodCalculate.markStartTimeMs("getHdVideoExptValue", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(this.f156709q);
        if (snsInfoJ1 != null) {
            LinkedList linkedList = snsInfoJ1.getTimeLine().ContentObj.H;
            if (linkedList != null) {
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    yv5 yv5Var = (yv5) it.next();
                    String str = yv5Var.f415566d;
                    new RCSnsVideoImproveQualityConfig().j();
                    if (str.equals("clicfg_sns_video_improve_quality_multi")) {
                        String str2 = yv5Var.f415567e;
                        try {
                            videoRptStruct.f156829k = Integer.parseInt(str2);
                        } catch (NumberFormatException unused) {
                            com.tencent.mm.sdk.platformtools.m2.j(this.f156696d, "getHdVideoExptValue >> format error %s", str2);
                            videoRptStruct.f156829k = 0;
                        }
                    }
                    String str3 = yv5Var.f415566d;
                    iw1.c0 c0Var = iw1.c0.clicfg_expt_test_1;
                    if (str3.equals("clicfg_sns_video_multi_spec")) {
                        videoRptStruct.f156830l = yv5Var.f415567e;
                    }
                }
            }
            LinkedList linkedList2 = snsInfoJ1.getTimeLine().ContentObj.f408750h;
            if (linkedList2 != null && !linkedList2.isEmpty() && ((q84) linkedList2.get(0)).A1 != null) {
                videoRptStruct.f156830l = ((q84) linkedList2.get(0)).A1.f404483e;
            }
        }
        SnsMethodCalculate.markEndTimeMs("getHdVideoExptValue", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        SnsMethodCalculate.markEndTimeMs("getRptStruct", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        return videoRptStruct;
    }

    public int getScene() {
        SnsMethodCalculate.markStartTimeMs("getScene", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        int i16 = this.V;
        SnsMethodCalculate.markEndTimeMs("getScene", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        return i16;
    }

    public String getSessionId() {
        SnsMethodCalculate.markStartTimeMs("getSessionId", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        String str = this.f156707p0;
        SnsMethodCalculate.markEndTimeMs("getSessionId", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        return str;
    }

    public long getSessionTimestamp() {
        SnsMethodCalculate.markStartTimeMs("getSessionTimestamp", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        long j16 = this.W;
        SnsMethodCalculate.markEndTimeMs("getSessionTimestamp", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        return j16;
    }

    public String getSnsId() {
        SnsMethodCalculate.markStartTimeMs("getSnsId", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        String str = this.f156724x0;
        SnsMethodCalculate.markEndTimeMs("getSnsId", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        return str;
    }

    public ImageView getThumbView() {
        SnsMethodCalculate.markStartTimeMs("getThumbView", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        ImageView imageView = this.A;
        SnsMethodCalculate.markEndTimeMs("getThumbView", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        return imageView;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0019  */
    @Override // com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper.IVideoUICallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int getUiStayTime() {
        /*
            r10 = this;
            java.lang.String r0 = "getUiStayTime"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.OnlineVideoView"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            long r2 = r10.P
            r4 = 0
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r7 = 0
            if (r6 <= 0) goto L19
            long r8 = r10.N
            int r4 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r4 <= 0) goto L19
            long r2 = r2 - r8
            int r2 = (int) r2
            goto L1a
        L19:
            r2 = r7
        L1a:
            if (r2 >= 0) goto L1d
            goto L1e
        L1d:
            r7 = r2
        L1e:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.OnlineVideoView.getUiStayTime():int");
    }

    public View getVideoContainer() {
        SnsMethodCalculate.markStartTimeMs("getVideoContainer", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        RelativeLayout relativeLayout = this.f156729z;
        SnsMethodCalculate.markEndTimeMs("getVideoContainer", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        return relativeLayout;
    }

    public float getVideoSpeedRatio() {
        SnsMethodCalculate.markStartTimeMs("getVideoSpeedRatio", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = this.B;
        if (!(w3Var instanceof ThumbPlayerVideoView)) {
            SnsMethodCalculate.markEndTimeMs("getVideoSpeedRatio", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            return 0.0f;
        }
        float f16 = ((ThumbPlayerVideoView) w3Var).getF();
        SnsMethodCalculate.markEndTimeMs("getVideoSpeedRatio", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        return f16;
    }

    public View getVideoView() {
        SnsMethodCalculate.markStartTimeMs("getVideoView", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        View view = (View) this.B;
        SnsMethodCalculate.markEndTimeMs("getVideoView", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        return view;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onCompletion() {
        SnsMethodCalculate.markStartTimeMs("onCompletion", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        Object[] objArr = {Integer.valueOf(hashCode())};
        String str = this.f156696d;
        com.tencent.mm.sdk.platformtools.m2.j(str, "%d on completion", objArr);
        IVideoViewCallback iVideoViewCallback = this.f156723x;
        if (iVideoViewCallback == null) {
            SnsMethodCalculate.markStartTimeMs("dealCompletion", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            if (eo.h.b(18) || !this.I) {
                J(0, true);
            } else {
                com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = this.B;
                if (w3Var != null) {
                    String f164603m = w3Var.getF164603m();
                    this.B.stop();
                    if (!com.tencent.mm.vfs.w6.k(f164603m)) {
                        String relocatedVideoPath = getRelocatedVideoPath();
                        com.tencent.mm.sdk.platformtools.m2.s(str, "dealCompletion: file path is out of date, old path: %s, new path: %s", f164603m, relocatedVideoPath);
                        if (com.tencent.mm.sdk.platformtools.x8.K0(relocatedVideoPath)) {
                            com.tencent.mm.sdk.platformtools.m2.e(str, "dealCompletion: invalid file", null);
                            SnsMethodCalculate.markEndTimeMs("dealCompletion", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        } else {
                            f164603m = relocatedVideoPath;
                        }
                    }
                    D(f164603m, this.H);
                }
            }
            SnsMethodCalculate.markEndTimeMs("dealCompletion", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        } else {
            iVideoViewCallback.onCompletion();
        }
        pq3.a3 a3Var = this.A1;
        if (a3Var != null) {
            a3Var.reset();
        }
        this.f156718u1 = false;
        SnsMethodCalculate.markEndTimeMs("onCompletion", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x00d3  */
    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onError(int r26, int r27) {
        /*
            Method dump skipped, instructions count: 791
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.OnlineVideoView.onError(int, int):void");
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onPrepared() {
        SnsMethodCalculate.markStartTimeMs("onPrepared", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        Object[] objArr = {Integer.valueOf(hashCode()), Integer.valueOf(this.Q), Integer.valueOf(this.L), Boolean.toString(this.f156710q1)};
        String str = this.f156696d;
        com.tencent.mm.sdk.platformtools.m2.j(str, "%d onPrepared playErrorCode[%d] onErrorPlayTimeSec[%d] allowStart[%s]", objArr);
        this.Q = 0;
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = this.B;
        if (w3Var instanceof ThumbPlayerVideoView) {
            w3Var.setOneTimeVideoTextureUpdateCallback(this.S1);
            U(true, 0.0f);
            n04.j0 j0Var = this.f156716t1;
            if (j0Var != null) {
                SnsMethodCalculate.markStartTimeMs("stopProgressMonitor", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoResourceDownloaderDelegate", "stopProgressMonitor", null);
                kotlinx.coroutines.q2 q2Var = j0Var.f308021d;
                if (q2Var != null) {
                    kotlinx.coroutines.o2.a(q2Var, null, 1, null);
                }
                j0Var.f308021d = null;
                SnsMethodCalculate.markEndTimeMs("stopProgressMonitor", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate");
            }
        }
        if (this.f156710q1) {
            int i16 = this.L;
            if (i16 > 0) {
                J(i16, true);
                this.L = 0;
            } else {
                int i17 = this.B1;
                if (i17 > 0) {
                    K(i17, true);
                    hashCode();
                    this.B1 = 0;
                } else {
                    SnsMethodCalculate.markStartTimeMs("startPlay", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    this.M = 0;
                    s();
                    SnsMethodCalculate.markStartTimeMs("notePlayVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    this.T1 = System.currentTimeMillis();
                    hashCode();
                    SnsMethodCalculate.markEndTimeMs("notePlayVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    x();
                    this.B.start();
                    this.K = this.B.getDuration() / 1000;
                    pq3.a3 a3Var = this.A1;
                    if (a3Var != null) {
                        a3Var.startPlay();
                    }
                    com.tencent.mm.sdk.platformtools.m2.j(str, "%d start play duration %d sns local id %s ", Integer.valueOf(hashCode()), Integer.valueOf(this.K), this.f156706p);
                    R(false);
                    IVideoViewCallback iVideoViewCallback = this.f156723x;
                    if (iVideoViewCallback != null) {
                        iVideoViewCallback.d(this.K);
                    }
                    SnsMethodCalculate.markEndTimeMs("startPlay", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                }
            }
        }
        this.f156718u1 = false;
        SnsMethodCalculate.markEndTimeMs("onPrepared", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public int p(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onPlayTime", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        SnsMethodCalculate.markEndTimeMs("onPlayTime", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        return 0;
    }

    public void q() {
        SnsMethodCalculate.markStartTimeMs("clearTimer", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        if (this.B instanceof ThumbPlayerVideoView) {
            SnsMethodCalculate.markEndTimeMs("clearTimer", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            return;
        }
        this.M1.d();
        this.N1.d();
        SnsMethodCalculate.markEndTimeMs("clearTimer", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public boolean r() {
        SnsMethodCalculate.markStartTimeMs("hasError", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        boolean z16 = this.f156699g;
        SnsMethodCalculate.markEndTimeMs("hasError", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        return z16;
    }

    public final void s() {
        SnsMethodCalculate.markStartTimeMs("hideLoading", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        com.tencent.mm.sdk.platformtools.m2.j(this.f156696d, "hideLoading()", null);
        this.F.setImageBitmap(null);
        this.F.setVisibility(8);
        Runnable runnable = this.L1;
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.U;
        q3Var.removeCallbacks(runnable);
        q3Var.post(new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoView.14
            public AnonymousClass14() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$14");
                OnlineVideoView onlineVideoView = OnlineVideoView.this;
                if (OnlineVideoView.h(onlineVideoView) != null && OnlineVideoView.h(onlineVideoView).getVisibility() != 8) {
                    com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(onlineVideoView), "%d hide loading.", Integer.valueOf(onlineVideoView.hashCode()));
                    OnlineVideoView.h(onlineVideoView).setVisibility(8);
                }
                if (OnlineVideoView.i(onlineVideoView) != null && OnlineVideoView.i(onlineVideoView).getVisibility() != 8) {
                    com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(onlineVideoView), "%d hide progress.", Integer.valueOf(onlineVideoView.hashCode()));
                    OnlineVideoView.i(onlineVideoView).setVisibility(8);
                }
                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$14");
            }
        });
        SnsMethodCalculate.markEndTimeMs("hideLoading", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public void setAllowStart(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setAllowStart", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        this.f156710q1 = z16;
        SnsMethodCalculate.markEndTimeMs("setAllowStart", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public void setFilePath(String str) {
        SnsMethodCalculate.markStartTimeMs("setFilePath", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        this.f156727y0 = str;
        SnsMethodCalculate.markEndTimeMs("setFilePath", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public void setFirstFrameRenderCallback(IVideoViewFirstFrameRenderCallback iVideoViewFirstFrameRenderCallback) {
        SnsMethodCalculate.markStartTimeMs("setFirstFrameRenderCallback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        this.C1 = iVideoViewFirstFrameRenderCallback;
        SnsMethodCalculate.markEndTimeMs("setFirstFrameRenderCallback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public void setMute(boolean z16) {
        boolean z17;
        SnsMethodCalculate.markStartTimeMs("setMute", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        this.f156701i = z16;
        ho4.j0 j0Var = this.R;
        if (j0Var == null || ((io4.e) j0Var).f271784c) {
            z17 = true;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(this.f156696d, "setMute: not gain focus", null);
            z17 = false;
        }
        this.B.setMute(!z17 || this.f156701i);
        SnsMethodCalculate.markEndTimeMs("setMute", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public void setScene(int i16) {
        SnsMethodCalculate.markStartTimeMs("setScene", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        this.V = i16;
        SnsMethodCalculate.markEndTimeMs("setScene", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public void setSeekBarHelperCallback(pq3.a3 a3Var) {
        SnsMethodCalculate.markStartTimeMs("setSeekBarHelperCallback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        this.A1 = a3Var;
        SnsMethodCalculate.markEndTimeMs("setSeekBarHelperCallback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public void setSessionId(String str) {
        SnsMethodCalculate.markStartTimeMs("setSessionId", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        this.f156707p0 = str;
        SnsMethodCalculate.markEndTimeMs("setSessionId", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public void setSessionTimestamp(long j16) {
        SnsMethodCalculate.markStartTimeMs("setSessionTimestamp", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        this.W = j16;
        SnsMethodCalculate.markEndTimeMs("setSessionTimestamp", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public void setShowLoadingDelayTime(long j16) {
        SnsMethodCalculate.markStartTimeMs("setShowLoadingDelayTime", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        if (j16 < 0) {
            j16 = 0;
        }
        this.D1 = j16;
        SnsMethodCalculate.markEndTimeMs("setShowLoadingDelayTime", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public void setSnsId(String str) {
        SnsMethodCalculate.markStartTimeMs("setSnsId", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        this.f156724x0 = str;
        SnsMethodCalculate.markEndTimeMs("setSnsId", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public void setThumbViewScaleType(ImageView.ScaleType scaleType) {
        SnsMethodCalculate.markStartTimeMs("setThumbViewScaleType", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        this.A.setScaleType(scaleType);
        SnsMethodCalculate.markEndTimeMs("setThumbViewScaleType", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public void setThumbViewVisibility(int i16) {
        SnsMethodCalculate.markStartTimeMs("setThumbViewVisibility", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        this.A.setVisibility(i16);
        SnsMethodCalculate.markEndTimeMs("setThumbViewVisibility", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public void setVideoCallback(IVideoViewCallback iVideoViewCallback) {
        SnsMethodCalculate.markStartTimeMs("setVideoCallback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        this.f156723x = iVideoViewCallback;
        SnsMethodCalculate.markEndTimeMs("setVideoCallback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public void setVideoScaleType(com.tencent.mm.pluginsdk.ui.k1 k1Var) {
        SnsMethodCalculate.markStartTimeMs("setVideoScaleType", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = this.B;
        if (w3Var != null) {
            if (w3Var instanceof VideoPlayerTextureView) {
                ((VideoPlayerTextureView) w3Var).setScaleType(k1Var);
            } else if (w3Var instanceof VideoTextureView) {
                ((VideoTextureView) w3Var).setScaleType(k1Var);
            } else if (w3Var instanceof ThumbPlayerVideoView) {
                ((ThumbPlayerVideoView) w3Var).setScaleType(k1Var);
            }
        }
        SnsMethodCalculate.markEndTimeMs("setVideoScaleType", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public void setVideoSpeedRatio(float f16) {
        SnsMethodCalculate.markStartTimeMs("setVideoSpeedRatio", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        Object[] objArr = {Float.valueOf(f16)};
        String str = this.f156696d;
        com.tencent.mm.sdk.platformtools.m2.j(str, "setVideoSpeedRatio value:%f", objArr);
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = this.B;
        if (w3Var instanceof ThumbPlayerVideoView) {
            ((ThumbPlayerVideoView) w3Var).setVideoSpeedRatio(f16);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e(str, "set failed", null);
        }
        SnsMethodCalculate.markEndTimeMs("setVideoSpeedRatio", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public void setWindowType(int i16) {
        SnsMethodCalculate.markStartTimeMs("setWindowType", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        this.f156728y1 = i16;
        c74.w wVar = this.H1;
        if (wVar != null) {
            wVar.f20291a.S = i16;
        }
        SnsMethodCalculate.markEndTimeMs("setWindowType", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public boolean t() {
        SnsMethodCalculate.markStartTimeMs("isPlaying", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        boolean zIsPlaying = this.B.isPlaying();
        SnsMethodCalculate.markEndTimeMs("isPlaying", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        return zIsPlaying;
    }

    public void u(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("needAutoAudioFocus", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        this.T = z16;
        SnsMethodCalculate.markEndTimeMs("needAutoAudioFocus", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public final void v() {
        SnsMethodCalculate.markStartTimeMs("notePauseVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        if (this.T1 > 0) {
            long j16 = this.U1;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            this.U1 = (int) (j16 + ((System.currentTimeMillis() - this.T1) / 1000));
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f156696d, "%d notePauseVideo playVideoDuration %d ", Integer.valueOf(hashCode()), Integer.valueOf(this.U1));
        this.T1 = 0L;
        SnsMethodCalculate.markEndTimeMs("notePauseVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public void w() {
        SnsMethodCalculate.markStartTimeMs("notePauseVideoByResume", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        if (this.V1 > 0) {
            this.W1 = 0;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            this.W1 = (int) (0 + ((System.currentTimeMillis() - this.V1) / 1000));
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f156696d, "%d notePauseVideoByResume playVideoDuration %d ", Integer.valueOf(hashCode()), Integer.valueOf(this.W1));
        this.V1 = 0L;
        SnsMethodCalculate.markEndTimeMs("notePauseVideoByResume", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public final void x() {
        SnsMethodCalculate.markStartTimeMs("noteResumeVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        this.V1 = System.currentTimeMillis();
        hashCode();
        SnsMethodCalculate.markEndTimeMs("noteResumeVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public void y() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        hashCode();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        this.P = System.currentTimeMillis();
        synchronized (this) {
            SnsMethodCalculate.markStartTimeMs("unInit", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            this.f156706p = null;
            this.f156704n = null;
            if (this.E1) {
                this.E1 = false;
                com.tencent.mm.sdk.platformtools.m2.j(this.f156696d, "%d logic unInit", Integer.valueOf(hashCode()));
                v();
                w();
                this.B.stop();
                if (!(this.B instanceof ThumbPlayerVideoView)) {
                    this.R1.dead();
                }
                this.P1.dead();
                com.tencent.mm.plugin.sns.model.l4.Zb().w(this.O1);
                q();
                this.U.removeCallbacksAndMessages(null);
                if (this.G != null) {
                    this.G.p();
                    this.G.d();
                }
                t64.u uVar = this.f156712r1;
                if (uVar != null) {
                    ((t64.k) uVar).p();
                    this.f156712r1 = null;
                }
                n04.j0 j0Var = this.f156716t1;
                if (j0Var != null) {
                    SnsMethodCalculate.markStartTimeMs("release", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate");
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoResourceDownloaderDelegate", "release", null);
                    kotlinx.coroutines.y0.e(j0Var.f308020c, null, 1, null);
                    SnsMethodCalculate.markEndTimeMs("release", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate");
                }
                if (com.tencent.mm.booter.b.c() != null) {
                    ((com.tencent.mm.booter.b) com.tencent.mm.booter.b.c()).b();
                }
                if (this.R != null) {
                    ((ho4.k0) bv4.n0.c(ho4.k0.class)).nh(this.R);
                }
                this.R = null;
                q84 q84Var = this.f156705o;
                if (q84Var != null) {
                    c74.u uVar2 = c74.u.f20288a;
                    String mediaId = q84Var.f408099d;
                    c74.e eVar = c74.e.f20239d;
                    kotlin.jvm.internal.o.g(mediaId, "mediaId");
                    uVar2.e(new c74.h(mediaId, eVar));
                }
                this.f156705o = null;
                this.G = null;
                this.M = 0;
                this.f156718u1 = false;
                SnsMethodCalculate.markEndTimeMs("unInit", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            } else {
                SnsMethodCalculate.markEndTimeMs("unInit", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            }
        }
        this.f156710q1 = false;
        this.S = false;
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public void z() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        A(0);
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }

    public OnlineVideoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public OnlineVideoView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        String str = "MicroMsg.OnlineVideoView[" + hashCode() + ']';
        this.f156696d = str;
        this.f156697e = 0;
        this.f156698f = false;
        this.f156699g = false;
        this.f156701i = false;
        this.f156705o = null;
        this.f156721w = false;
        this.G = null;
        this.f156695J = false;
        this.K = 0;
        this.L = 0;
        this.M = 0;
        this.N = 0L;
        this.P = 0L;
        this.Q = 0;
        this.T = true;
        this.U = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        this.V = 0;
        this.W = 0L;
        this.f156707p0 = "";
        this.f156724x0 = "";
        this.f156727y0 = "";
        this.f156702l1 = 0;
        this.f156708p1 = 0;
        this.f156710q1 = true;
        this.f156718u1 = false;
        this.f156720v1 = "";
        this.f156722w1 = 0L;
        this.f156725x1 = 0L;
        this.f156728y1 = -1;
        rg0.j1.i();
        this.f156730z1 = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_LOCAL_SIGHT_DEBUGINFO_INT_SYNC, 0)).intValue() == 1;
        this.A1 = null;
        this.B1 = 0;
        this.D1 = 0L;
        this.E1 = false;
        this.F1 = false;
        this.K1 = false;
        this.L1 = new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoView.13
            public AnonymousClass13() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$13");
                OnlineVideoView onlineVideoView = OnlineVideoView.this;
                com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(onlineVideoView), "%d show loading. downloadMode %d", Integer.valueOf(onlineVideoView.hashCode()), Integer.valueOf(OnlineVideoView.m(onlineVideoView)));
                if (OnlineVideoView.m(onlineVideoView) == 1) {
                    if (OnlineVideoView.h(onlineVideoView) != null && OnlineVideoView.h(onlineVideoView).getVisibility() != 0) {
                        OnlineVideoView.h(onlineVideoView).setVisibility(0);
                    }
                    if (OnlineVideoView.i(onlineVideoView) != null && OnlineVideoView.i(onlineVideoView).getVisibility() != 8) {
                        OnlineVideoView.i(onlineVideoView).setVisibility(8);
                    }
                }
                if (OnlineVideoView.m(onlineVideoView) == 2) {
                    if (OnlineVideoView.i(onlineVideoView) != null && OnlineVideoView.i(onlineVideoView).getVisibility() != 0) {
                        OnlineVideoView.i(onlineVideoView).setVisibility(0);
                    }
                    if (OnlineVideoView.h(onlineVideoView) != null && OnlineVideoView.h(onlineVideoView).getVisibility() != 8) {
                        OnlineVideoView.h(onlineVideoView).setVisibility(8);
                    }
                }
                if (OnlineVideoView.m(onlineVideoView) == 3) {
                    if (OnlineVideoView.i(onlineVideoView) != null && OnlineVideoView.i(onlineVideoView).getVisibility() != 0) {
                        OnlineVideoView.i(onlineVideoView).setVisibility(0);
                        OnlineVideoView.i(onlineVideoView).a();
                    }
                    if (OnlineVideoView.h(onlineVideoView) != null && OnlineVideoView.h(onlineVideoView).getVisibility() != 8) {
                        OnlineVideoView.h(onlineVideoView).setVisibility(8);
                    }
                }
                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$13");
            }
        };
        this.M1 = new com.tencent.mm.sdk.platformtools.e4(new com.tencent.mm.sdk.platformtools.d4() { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoView.16
            public AnonymousClass16() {
            }

            @Override // com.tencent.mm.sdk.platformtools.d4
            public boolean onTimerExpired() {
                Object obj;
                SnsMethodCalculate.markStartTimeMs("onTimerExpired", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$16");
                if (OnlineVideoView.this.G == null || (obj = OnlineVideoView.this.B) == null) {
                    SnsMethodCalculate.markEndTimeMs("onTimerExpired", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$16");
                    return false;
                }
                if (((View) obj).getAlpha() < 1.0f) {
                    com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(OnlineVideoView.this), "onlineVideoTimer switchVideoModel", null);
                    OnlineVideoView onlineVideoView = OnlineVideoView.this;
                    SnsMethodCalculate.markStartTimeMs("access$4300", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    onlineVideoView.T(true, 1.0f);
                    SnsMethodCalculate.markEndTimeMs("access$4300", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                }
                if (OnlineVideoView.this.B.isPlaying()) {
                    OnlineVideoView.k(OnlineVideoView.this);
                }
                try {
                    OnlineVideoViewHelper onlineVideoViewHelper = OnlineVideoView.this.G;
                    onlineVideoViewHelper.getClass();
                    SnsMethodCalculate.markStartTimeMs("isStreaming", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                    boolean z16 = !com.tencent.mm.sdk.platformtools.x8.K0(onlineVideoViewHelper.f156798k);
                    SnsMethodCalculate.markEndTimeMs("isStreaming", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                    if (!z16) {
                        SnsMethodCalculate.markEndTimeMs("onTimerExpired", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$16");
                        return false;
                    }
                    int currentPosition = OnlineVideoView.this.B.getCurrentPosition();
                    OnlineVideoView.this.X(currentPosition);
                    boolean zC = OnlineVideoView.this.G.c(currentPosition / 1000);
                    SnsMethodCalculate.markEndTimeMs("onTimerExpired", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$16");
                    return zC;
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e(OnlineVideoView.b(OnlineVideoView.this), "online video timer check error : " + e16.toString(), null);
                    SnsMethodCalculate.markEndTimeMs("onTimerExpired", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$16");
                    return false;
                }
            }
        }, true);
        this.N1 = new com.tencent.mm.sdk.platformtools.e4(new com.tencent.mm.sdk.platformtools.d4() { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoView.17
            public AnonymousClass17() {
            }

            @Override // com.tencent.mm.sdk.platformtools.d4
            public boolean onTimerExpired() {
                SnsMethodCalculate.markStartTimeMs("onTimerExpired", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$17");
                OnlineVideoView onlineVideoView = OnlineVideoView.this;
                Object obj = onlineVideoView.B;
                if (obj == null) {
                    SnsMethodCalculate.markEndTimeMs("onTimerExpired", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$17");
                    return false;
                }
                if (((View) obj).getAlpha() < 1.0f) {
                    com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(onlineVideoView), "offlineVideoTimer switchVideoModel", null);
                    SnsMethodCalculate.markStartTimeMs("access$4300", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    onlineVideoView.T(true, 1.0f);
                    SnsMethodCalculate.markEndTimeMs("access$4300", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                }
                if (onlineVideoView.B.isPlaying()) {
                    OnlineVideoView.k(onlineVideoView);
                    onlineVideoView.X(onlineVideoView.B.getCurrentPosition());
                }
                SnsMethodCalculate.markEndTimeMs("onTimerExpired", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$17");
                return true;
            }
        }, true);
        this.O1 = new com.tencent.mm.plugin.sns.model.h0() { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoView.18

            /* renamed from: com.tencent.mm.plugin.sns.ui.OnlineVideoView$18$1 */
            class AnonymousClass1 implements Runnable {

                /* renamed from: d */
                public final /* synthetic */ boolean f156750d;

                /* renamed from: e */
                public final /* synthetic */ String f156751e;

                public AnonymousClass1(boolean z162, String str2) {
                    z = z162;
                    str = str2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$18$1");
                    AnonymousClass18 anonymousClass18 = AnonymousClass18.this;
                    String strB = OnlineVideoView.b(OnlineVideoView.this);
                    OnlineVideoView onlineVideoView = OnlineVideoView.this;
                    Integer numValueOf = Integer.valueOf(onlineVideoView.hashCode());
                    boolean z162 = z;
                    com.tencent.mm.sdk.platformtools.m2.j(strB, "%d weixin download finish[%b], go to prepare video", numValueOf, Boolean.valueOf(z162));
                    if (OnlineVideoView.o(onlineVideoView) != null && z162 && com.tencent.mm.sdk.platformtools.x8.D0(OnlineVideoView.o(onlineVideoView).f408099d, str)) {
                        String strJ = OnlineVideoView.j(onlineVideoView);
                        com.tencent.mm.sdk.platformtools.u2 u2Var = com.tencent.mm.plugin.sns.model.d7.f154375a;
                        SnsMethodCalculate.markStartTimeMs("postSnsVideo", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
                        com.tencent.mm.plugin.sns.model.d7.x(strJ, "", 0);
                        SnsMethodCalculate.markEndTimeMs("postSnsVideo", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
                        String strI = com.tencent.mm.plugin.sns.model.d7.i(OnlineVideoView.j(onlineVideoView), OnlineVideoView.o(onlineVideoView));
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(strI)) {
                            onlineVideoView.D(strI, false);
                        }
                    }
                    SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$18$1");
                }
            }

            public AnonymousClass18() {
            }

            @Override // com.tencent.mm.plugin.sns.model.h0
            public void onImageFinish(String str2, int i162, boolean z16) {
                SnsMethodCalculate.markStartTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$18");
                SnsMethodCalculate.markEndTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$18");
            }

            @Override // com.tencent.mm.plugin.sns.model.h0
            public void onSetbg() {
                SnsMethodCalculate.markStartTimeMs("onSetbg", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$18");
                SnsMethodCalculate.markEndTimeMs("onSetbg", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$18");
            }

            @Override // com.tencent.mm.plugin.sns.model.h0
            public void onSightFinish(String str2, boolean z162) {
                SnsMethodCalculate.markStartTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$18");
                OnlineVideoView.c(OnlineVideoView.this).postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoView.18.1

                    /* renamed from: d */
                    public final /* synthetic */ boolean f156750d;

                    /* renamed from: e */
                    public final /* synthetic */ String f156751e;

                    public AnonymousClass1(boolean z1622, String str22) {
                        z = z1622;
                        str = str22;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$18$1");
                        AnonymousClass18 anonymousClass18 = AnonymousClass18.this;
                        String strB = OnlineVideoView.b(OnlineVideoView.this);
                        OnlineVideoView onlineVideoView = OnlineVideoView.this;
                        Integer numValueOf = Integer.valueOf(onlineVideoView.hashCode());
                        boolean z1622 = z;
                        com.tencent.mm.sdk.platformtools.m2.j(strB, "%d weixin download finish[%b], go to prepare video", numValueOf, Boolean.valueOf(z1622));
                        if (OnlineVideoView.o(onlineVideoView) != null && z1622 && com.tencent.mm.sdk.platformtools.x8.D0(OnlineVideoView.o(onlineVideoView).f408099d, str)) {
                            String strJ = OnlineVideoView.j(onlineVideoView);
                            com.tencent.mm.sdk.platformtools.u2 u2Var = com.tencent.mm.plugin.sns.model.d7.f154375a;
                            SnsMethodCalculate.markStartTimeMs("postSnsVideo", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
                            com.tencent.mm.plugin.sns.model.d7.x(strJ, "", 0);
                            SnsMethodCalculate.markEndTimeMs("postSnsVideo", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
                            String strI = com.tencent.mm.plugin.sns.model.d7.i(OnlineVideoView.j(onlineVideoView), OnlineVideoView.o(onlineVideoView));
                            if (!com.tencent.mm.sdk.platformtools.x8.K0(strI)) {
                                onlineVideoView.D(strI, false);
                            }
                        }
                        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$18$1");
                    }
                }, 100L);
                SnsMethodCalculate.markEndTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$18");
            }

            @Override // com.tencent.mm.plugin.sns.model.h0
            public void onThumbFinish(String str2) {
                SnsMethodCalculate.markStartTimeMs("onThumbFinish", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$18");
                SnsMethodCalculate.markEndTimeMs("onThumbFinish", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$18");
            }
        };
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.P1 = new IListener<SnsVideoMenuEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoView.19
            public AnonymousClass19(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 413312424;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$19");
                SnsVideoMenuEvent snsVideoMenuEvent = (SnsVideoMenuEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$19");
                OnlineVideoView onlineVideoView = OnlineVideoView.this;
                com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(onlineVideoView), "%d sns video menu event local id[%s, %s], enable:%s", Integer.valueOf(onlineVideoView.hashCode()), snsVideoMenuEvent.f52191g.f212873d, OnlineVideoView.j(onlineVideoView), Boolean.valueOf(onlineVideoView.K1));
                dl.fx fxVar = snsVideoMenuEvent.f52191g;
                if (com.tencent.mm.sdk.platformtools.x8.D0(fxVar.f212873d, OnlineVideoView.j(onlineVideoView)) && onlineVideoView.K1) {
                    int i162 = fxVar.f212870a;
                    if (i162 == 1) {
                        OnlineVideoView.n(onlineVideoView, fxVar.f212874e);
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$19");
                    } else {
                        String str2 = onlineVideoView.f156696d;
                        if (i162 == 2) {
                            int i17 = fxVar.f212871b;
                            boolean z16 = fxVar.f212872c;
                            SnsMethodCalculate.markStartTimeMs("access$4500", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            SnsMethodCalculate.markStartTimeMs("handleFavVideoEvent", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            if (onlineVideoView.f156717u > 0) {
                                com.tencent.mm.sdk.platformtools.m2.s(str2, "fav video now, do nothing.", null);
                                SnsMethodCalculate.markEndTimeMs("handleFavVideoEvent", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            } else {
                                String strO = com.tencent.mm.plugin.sns.model.d7.o(onlineVideoView.f156706p, onlineVideoView.f156705o);
                                com.tencent.mm.sdk.platformtools.m2.j(str2, "%d fav video req code %d fromMain %b, download finish path %s", Integer.valueOf(onlineVideoView.hashCode()), Integer.valueOf(i17), Boolean.valueOf(z16), strO);
                                if (com.tencent.mm.sdk.platformtools.x8.K0(strO)) {
                                    onlineVideoView.f156717u = i17;
                                    onlineVideoView.f156719v = z16;
                                    onlineVideoView.P(true, 35, true);
                                    onlineVideoView.O();
                                    SnsMethodCalculate.markStartTimeMs("rptDownloadByFavVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 224L, 1L, false);
                                    SnsMethodCalculate.markEndTimeMs("rptDownloadByFavVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                } else {
                                    SnsMethodCalculate.markStartTimeMs("favDownloadedVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    onlineVideoView.U.post(onlineVideoView.new AnonymousClass8(i17, z16));
                                    SnsMethodCalculate.markEndTimeMs("favDownloadedVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                }
                                SnsMethodCalculate.markEndTimeMs("handleFavVideoEvent", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            }
                            SnsMethodCalculate.markEndTimeMs("access$4500", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$19");
                        } else {
                            if (i162 == 3) {
                                SnsMethodCalculate.markStartTimeMs("access$4600", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                SnsMethodCalculate.markStartTimeMs("handleSaveVideoEvent", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                String strO2 = com.tencent.mm.plugin.sns.model.d7.o(onlineVideoView.f156706p, onlineVideoView.f156705o);
                                com.tencent.mm.sdk.platformtools.m2.j(str2, "%d save video, download finish path %s", Integer.valueOf(onlineVideoView.hashCode()), strO2);
                                if (com.tencent.mm.sdk.platformtools.x8.K0(strO2)) {
                                    onlineVideoView.f156721w = true;
                                    onlineVideoView.P(true, 34, true);
                                    onlineVideoView.O();
                                    SnsMethodCalculate.markStartTimeMs("rptDownloadBySaveVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 220L, 1L, false);
                                    SnsMethodCalculate.markEndTimeMs("rptDownloadBySaveVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                } else {
                                    onlineVideoView.I();
                                }
                                SnsMethodCalculate.markEndTimeMs("handleSaveVideoEvent", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                SnsMethodCalculate.markEndTimeMs("access$4600", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            }
                            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$19");
                        }
                    }
                } else {
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$19");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$19");
                return false;
            }
        };
        this.Q1 = new IListener<SnsFlipUIEvent>(b0Var2) { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoView.20

            /* renamed from: com.tencent.mm.plugin.sns.ui.OnlineVideoView$20$1 */
            class AnonymousClass1 implements Runnable {

                /* renamed from: d */
                public final /* synthetic */ SnsFlipUIEvent f156757d;

                public AnonymousClass1(SnsFlipUIEvent snsFlipUIEvent2) {
                    snsFlipUIEvent = snsFlipUIEvent2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$20$1");
                    String str2 = snsFlipUIEvent.f52150g.f213956c;
                    AnonymousClass20 anonymousClass20 = AnonymousClass20.this;
                    boolean zD0 = com.tencent.mm.sdk.platformtools.x8.D0(str2, OnlineVideoView.j(OnlineVideoView.this));
                    OnlineVideoView onlineVideoView2 = OnlineVideoView.this;
                    if (zD0) {
                        SnsMethodCalculate.markStartTimeMs("access$4700", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        boolean z162 = onlineVideoView2.f156695J;
                        SnsMethodCalculate.markEndTimeMs("access$4700", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        if (z162) {
                            onlineVideoView2.requestLayout();
                        } else {
                            SnsMethodCalculate.markStartTimeMs("access$4702", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            onlineVideoView2.f156695J = true;
                            SnsMethodCalculate.markEndTimeMs("access$4702", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            onlineVideoView2.z();
                        }
                    } else {
                        SnsMethodCalculate.markStartTimeMs("access$4702", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        onlineVideoView2.f156695J = false;
                        SnsMethodCalculate.markEndTimeMs("access$4702", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        onlineVideoView2.getClass();
                        SnsMethodCalculate.markStartTimeMs("unRegSnsFlipUiEvent", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        onlineVideoView2.hashCode();
                        onlineVideoView2.Q1.dead();
                        SnsMethodCalculate.markEndTimeMs("unRegSnsFlipUiEvent", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        onlineVideoView2.y();
                    }
                    SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$20$1");
                }
            }

            public AnonymousClass20(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -1879000847;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$20");
                SnsFlipUIEvent snsFlipUIEvent2 = (SnsFlipUIEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$20");
                OnlineVideoView onlineVideoView = OnlineVideoView.this;
                String strB = OnlineVideoView.b(onlineVideoView);
                Integer numValueOf = Integer.valueOf(onlineVideoView.hashCode());
                String str2 = snsFlipUIEvent2.f52150g.f213956c;
                String strJ = OnlineVideoView.j(onlineVideoView);
                dl.qv qvVar = snsFlipUIEvent2.f52150g;
                Integer numValueOf2 = Integer.valueOf(qvVar.f213955b);
                SnsMethodCalculate.markStartTimeMs("access$4700", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                boolean z16 = onlineVideoView.f156695J;
                SnsMethodCalculate.markEndTimeMs("access$4700", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                com.tencent.mm.sdk.platformtools.m2.j(strB, "%d sns flip ui event. local id[%s, %s] opcode %d hadUiEvent %b", numValueOf, str2, strJ, numValueOf2, Boolean.valueOf(z16));
                int i162 = qvVar.f213955b;
                if (i162 == 2) {
                    Context context2 = qvVar.f213954a;
                    if (context2 != null) {
                        SnsMethodCalculate.markStartTimeMs("access$3100", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        Context context22 = onlineVideoView.f156703m;
                        SnsMethodCalculate.markEndTimeMs("access$3100", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        if (context2 == context22) {
                            SnsMethodCalculate.markStartTimeMs("access$4702", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            onlineVideoView.f156695J = false;
                            SnsMethodCalculate.markEndTimeMs("access$4702", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            SnsMethodCalculate.markStartTimeMs("unRegSnsFlipUiEvent", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            onlineVideoView.hashCode();
                            onlineVideoView.Q1.dead();
                            SnsMethodCalculate.markEndTimeMs("unRegSnsFlipUiEvent", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            onlineVideoView.y();
                        }
                    }
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$20");
                } else {
                    if (i162 == 1) {
                        OnlineVideoView.c(onlineVideoView).post(new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoView.20.1

                            /* renamed from: d */
                            public final /* synthetic */ SnsFlipUIEvent f156757d;

                            public AnonymousClass1(SnsFlipUIEvent snsFlipUIEvent22) {
                                snsFlipUIEvent = snsFlipUIEvent22;
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$20$1");
                                String str22 = snsFlipUIEvent.f52150g.f213956c;
                                AnonymousClass20 anonymousClass20 = AnonymousClass20.this;
                                boolean zD0 = com.tencent.mm.sdk.platformtools.x8.D0(str22, OnlineVideoView.j(OnlineVideoView.this));
                                OnlineVideoView onlineVideoView2 = OnlineVideoView.this;
                                if (zD0) {
                                    SnsMethodCalculate.markStartTimeMs("access$4700", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    boolean z162 = onlineVideoView2.f156695J;
                                    SnsMethodCalculate.markEndTimeMs("access$4700", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    if (z162) {
                                        onlineVideoView2.requestLayout();
                                    } else {
                                        SnsMethodCalculate.markStartTimeMs("access$4702", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                        onlineVideoView2.f156695J = true;
                                        SnsMethodCalculate.markEndTimeMs("access$4702", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                        onlineVideoView2.z();
                                    }
                                } else {
                                    SnsMethodCalculate.markStartTimeMs("access$4702", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    onlineVideoView2.f156695J = false;
                                    SnsMethodCalculate.markEndTimeMs("access$4702", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    onlineVideoView2.getClass();
                                    SnsMethodCalculate.markStartTimeMs("unRegSnsFlipUiEvent", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    onlineVideoView2.hashCode();
                                    onlineVideoView2.Q1.dead();
                                    SnsMethodCalculate.markEndTimeMs("unRegSnsFlipUiEvent", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    onlineVideoView2.y();
                                }
                                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$20$1");
                            }
                        });
                    }
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$20");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$20");
                return false;
            }
        };
        this.R1 = new IListener<OnlineVideoEvent>(b0Var2) { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoView.21
            public AnonymousClass21(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -2133747774;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$21");
                OnlineVideoEvent onlineVideoEvent = (OnlineVideoEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$21");
                if (OnlineVideoView.this.G == null) {
                    com.tencent.mm.sdk.platformtools.m2.s(OnlineVideoView.b(OnlineVideoView.this), "%d online video helper is null.", Integer.valueOf(OnlineVideoView.this.hashCode()));
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$21");
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s(OnlineVideoView.b(OnlineVideoView.this), "OnlineVideoEvent is received, the OnlineVideoEvent opcode is " + onlineVideoEvent.f51936g.f213290a, null);
                    com.tencent.mm.sdk.platformtools.m2.s(OnlineVideoView.b(OnlineVideoView.this), "OnlineVideoEvent is received, the OnlineVideoEvent length is " + onlineVideoEvent.f51936g.f213294e, null);
                    com.tencent.mm.sdk.platformtools.m2.s(OnlineVideoView.b(OnlineVideoView.this), "OnlineVideoEvent is received, the OnlineVideoEvent offset is " + onlineVideoEvent.f51936g.f213293d, null);
                    com.tencent.mm.sdk.platformtools.m2.s(OnlineVideoView.b(OnlineVideoView.this), "OnlineVideoEvent is received, the OnlineVideoEvent mediaId is " + onlineVideoEvent.f51936g.f213292c, null);
                    com.tencent.mm.sdk.platformtools.m2.s(OnlineVideoView.b(OnlineVideoView.this), "OnlineVideoEvent is received, the OnlineVideoEvent retCode is " + onlineVideoEvent.f51936g.f213291b, null);
                    com.tencent.mm.sdk.platformtools.m2.s(OnlineVideoView.b(OnlineVideoView.this), "OnlineVideoEvent is received, the OnlineVideoEvent startDownload is " + onlineVideoEvent.f51936g.f213295f, null);
                    try {
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.e(OnlineVideoView.b(OnlineVideoView.this), "online video callback error: " + e16.toString(), null);
                    }
                    if (OnlineVideoView.this.G.b(onlineVideoEvent.f51936g.f213292c)) {
                        dl.jn jnVar = onlineVideoEvent.f51936g;
                        int i162 = jnVar.f213291b;
                        if (i162 == -21112) {
                            OnlineVideoView onlineVideoView = OnlineVideoView.this;
                            onlineVideoView.getClass();
                            SnsMethodCalculate.markStartTimeMs("dealSnsVideoChange", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            SnsMethodCalculate.markStartTimeMs("rptSnsVideoChange", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 218L, 1L, false);
                            SnsMethodCalculate.markEndTimeMs("rptSnsVideoChange", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            onlineVideoView.U.post(new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoView.26
                                public AnonymousClass26() {
                                }

                                @Override // java.lang.Runnable
                                public void run() {
                                    SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$26");
                                    String strB = OnlineVideoView.b(OnlineVideoView.this);
                                    Integer numValueOf = Integer.valueOf(OnlineVideoView.this.hashCode());
                                    OnlineVideoView onlineVideoView2 = OnlineVideoView.this;
                                    SnsMethodCalculate.markStartTimeMs("access$4800", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    boolean z16 = onlineVideoView2.H;
                                    SnsMethodCalculate.markEndTimeMs("access$4800", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    com.tencent.mm.sdk.platformtools.m2.s(strB, "%d deal sns video change isOnlinePlay[%b]", numValueOf, Boolean.valueOf(z16));
                                    OnlineVideoView onlineVideoView3 = OnlineVideoView.this;
                                    SnsMethodCalculate.markStartTimeMs("access$4800", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    boolean z17 = onlineVideoView3.H;
                                    SnsMethodCalculate.markEndTimeMs("access$4800", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    if (z17) {
                                        OnlineVideoView onlineVideoView4 = OnlineVideoView.this;
                                        SnsMethodCalculate.markStartTimeMs("access$5200", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                        onlineVideoView4.v();
                                        SnsMethodCalculate.markEndTimeMs("access$5200", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                        OnlineVideoView.this.B.stop();
                                        OnlineVideoView.this.q();
                                        String strP = com.tencent.mm.plugin.sns.model.d7.p(OnlineVideoView.o(OnlineVideoView.this));
                                        boolean zH = com.tencent.mm.vfs.w6.h(strP);
                                        if (OnlineVideoView.this.G != null) {
                                            OnlineVideoView.this.G.p();
                                            OnlineVideoView.this.G.d();
                                            OnlineVideoView onlineVideoView5 = OnlineVideoView.this;
                                            onlineVideoView5.G = new OnlineVideoViewHelper(onlineVideoView5);
                                        }
                                        t64.u uVar = OnlineVideoView.this.f156712r1;
                                        if (uVar != null) {
                                            ((t64.k) uVar).p();
                                            OnlineVideoView.this.f156712r1 = null;
                                        }
                                        com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(OnlineVideoView.this), "%d delete video file[%b] [%s]", Integer.valueOf(OnlineVideoView.this.hashCode()), Boolean.valueOf(zH), strP);
                                        OnlineVideoView onlineVideoView6 = OnlineVideoView.this;
                                        SnsMethodCalculate.markStartTimeMs("access$5302", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                        onlineVideoView6.M = 0;
                                        SnsMethodCalculate.markEndTimeMs("access$5302", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                        OnlineVideoView onlineVideoView7 = OnlineVideoView.this;
                                        SnsMethodCalculate.markStartTimeMs("access$5400", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                        onlineVideoView7.V();
                                        SnsMethodCalculate.markEndTimeMs("access$5400", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    }
                                    SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$26");
                                }
                            });
                            SnsMethodCalculate.markEndTimeMs("dealSnsVideoChange", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$21");
                        } else if (i162 == 0 || i162 == -21006) {
                            switch (jnVar.f213290a) {
                                case 1:
                                    OnlineVideoViewHelper onlineVideoViewHelper = OnlineVideoView.this.G;
                                    dl.jn jnVar2 = onlineVideoEvent.f51936g;
                                    onlineVideoViewHelper.g(jnVar2.f213293d, jnVar2.f213295f, jnVar2.f213296g);
                                    OnlineVideoView onlineVideoView2 = OnlineVideoView.this;
                                    SnsMethodCalculate.markStartTimeMs("access$4802", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    onlineVideoView2.H = true;
                                    SnsMethodCalculate.markEndTimeMs("access$4802", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                    break;
                                case 2:
                                    OnlineVideoViewHelper onlineVideoViewHelper2 = OnlineVideoView.this.G;
                                    dl.jn jnVar3 = onlineVideoEvent.f51936g;
                                    onlineVideoViewHelper2.f(jnVar3.f213292c, jnVar3.f213293d, jnVar3.f213294e);
                                    if (onlineVideoEvent.f51936g.f213294e > 0) {
                                        OnlineVideoView.this.R(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    OnlineVideoView.this.R(true);
                                    break;
                                case 4:
                                    com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(OnlineVideoView.this), "%d download finish. cdnMediaId %s sendReqCode %d favFromScene %d", Integer.valueOf(OnlineVideoView.this.hashCode()), onlineVideoEvent.f51936g.f213292c, Integer.valueOf(OnlineVideoView.e(OnlineVideoView.this)), Integer.valueOf(OnlineVideoView.f(OnlineVideoView.this)));
                                    OnlineVideoView.this.G.i();
                                    if (OnlineVideoView.e(OnlineVideoView.this) <= 0) {
                                        if (OnlineVideoView.f(OnlineVideoView.this) <= 0) {
                                            OnlineVideoView onlineVideoView3 = OnlineVideoView.this;
                                            SnsMethodCalculate.markStartTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                            boolean z16 = onlineVideoView3.f156721w;
                                            SnsMethodCalculate.markEndTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                            if (!z16) {
                                                OnlineVideoView.this.R(true);
                                                break;
                                            } else {
                                                OnlineVideoView.k(OnlineVideoView.this);
                                                OnlineVideoView onlineVideoView4 = OnlineVideoView.this;
                                                SnsMethodCalculate.markStartTimeMs("access$2000", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                                onlineVideoView4.I();
                                                SnsMethodCalculate.markEndTimeMs("access$2000", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                                break;
                                            }
                                        } else {
                                            OnlineVideoView.k(OnlineVideoView.this);
                                            OnlineVideoView onlineVideoView5 = OnlineVideoView.this;
                                            int iF = OnlineVideoView.f(onlineVideoView5);
                                            OnlineVideoView onlineVideoView6 = OnlineVideoView.this;
                                            SnsMethodCalculate.markStartTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                            boolean z17 = onlineVideoView6.f156719v;
                                            SnsMethodCalculate.markEndTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                            SnsMethodCalculate.markStartTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                            SnsMethodCalculate.markStartTimeMs("favDownloadedVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                            onlineVideoView5.U.post(onlineVideoView5.new AnonymousClass8(iF, z17));
                                            SnsMethodCalculate.markEndTimeMs("favDownloadedVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                            SnsMethodCalculate.markEndTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                            break;
                                        }
                                    } else {
                                        OnlineVideoView.k(OnlineVideoView.this);
                                        OnlineVideoView onlineVideoView7 = OnlineVideoView.this;
                                        int iE = OnlineVideoView.e(onlineVideoView7);
                                        SnsMethodCalculate.markStartTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                        onlineVideoView7.L(iE);
                                        SnsMethodCalculate.markEndTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                        break;
                                    }
                                case 5:
                                    if (OnlineVideoView.m(OnlineVideoView.this) != 1) {
                                        if (OnlineVideoView.m(OnlineVideoView.this) == 2) {
                                            OnlineVideoView onlineVideoView8 = OnlineVideoView.this;
                                            dl.jn jnVar4 = onlineVideoEvent.f51936g;
                                            int i172 = jnVar4.f213293d;
                                            int i182 = jnVar4.f213294e;
                                            SnsMethodCalculate.markStartTimeMs("access$4900", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                            onlineVideoView8.getClass();
                                            SnsMethodCalculate.markStartTimeMs("updateProgress", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                            onlineVideoView8.U.post(new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoView.12

                                                /* renamed from: d */
                                                public final /* synthetic */ int f156741d;

                                                /* renamed from: e */
                                                public final /* synthetic */ int f156742e;

                                                public AnonymousClass12(int i1722, int i1822) {
                                                    i = i1722;
                                                    i = i1822;
                                                }

                                                @Override // java.lang.Runnable
                                                public void run() {
                                                    SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$12");
                                                    OnlineVideoView onlineVideoView9 = OnlineVideoView.this;
                                                    if (OnlineVideoView.h(onlineVideoView9) != null && OnlineVideoView.h(onlineVideoView9).getVisibility() != 8) {
                                                        OnlineVideoView.h(onlineVideoView9).setVisibility(8);
                                                    }
                                                    if (OnlineVideoView.i(onlineVideoView9) != null) {
                                                        if (OnlineVideoView.i(onlineVideoView9).getVisibility() != 0) {
                                                            OnlineVideoView.i(onlineVideoView9).setVisibility(0);
                                                        }
                                                        String strB = OnlineVideoView.b(onlineVideoView9);
                                                        Integer numValueOf = Integer.valueOf(onlineVideoView9.hashCode());
                                                        int i1622 = i;
                                                        Integer numValueOf2 = Integer.valueOf(i1622);
                                                        int i1722 = i;
                                                        com.tencent.mm.sdk.platformtools.m2.j(strB, "%d update progress %d %d", numValueOf, numValueOf2, Integer.valueOf(i1722));
                                                        if (OnlineVideoView.i(onlineVideoView9).getMax() != i1722 && i1722 > 0) {
                                                            OnlineVideoView.i(onlineVideoView9).setMax(i1722);
                                                        }
                                                        OnlineVideoView.i(onlineVideoView9).setProgress(i1622);
                                                    }
                                                    SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$12");
                                                }
                                            });
                                            SnsMethodCalculate.markEndTimeMs("updateProgress", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                            SnsMethodCalculate.markEndTimeMs("access$4900", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                                            break;
                                        }
                                    } else {
                                        OnlineVideoViewHelper onlineVideoViewHelper3 = OnlineVideoView.this.G;
                                        dl.jn jnVar5 = onlineVideoEvent.f51936g;
                                        onlineVideoViewHelper3.h(jnVar5.f213292c, jnVar5.f213293d, jnVar5.f213294e);
                                        break;
                                    }
                                    break;
                                case 6:
                                    OnlineVideoViewHelper onlineVideoViewHelper4 = OnlineVideoView.this.G;
                                    onlineVideoViewHelper4.getClass();
                                    SnsMethodCalculate.markStartTimeMs("dealHadDupVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                                    com.tencent.mm.sdk.platformtools.m2.j(onlineVideoViewHelper4.f156788a, "deal had dup video. cdnMediaId %s", onlineVideoViewHelper4.f156798k);
                                    onlineVideoViewHelper4.l();
                                    SnsMethodCalculate.markEndTimeMs("dealHadDupVideo", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                                    break;
                                default:
                                    com.tencent.mm.sdk.platformtools.m2.s(OnlineVideoView.b(OnlineVideoView.this), "%d unknown event opcode %d", Integer.valueOf(OnlineVideoView.this.hashCode()), Integer.valueOf(onlineVideoEvent.f51936g.f213290a));
                                    break;
                            }
                            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$21");
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.s(OnlineVideoView.b(OnlineVideoView.this), "%d stream download online video error. retCode %d ", Integer.valueOf(OnlineVideoView.this.hashCode()), Integer.valueOf(onlineVideoEvent.f51936g.f213291b));
                            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$21");
                        }
                    } else {
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$21");
                    }
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$21");
                return false;
            }
        };
        this.S1 = new com.tencent.mm.pluginsdk.ui.tools.v3() { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoView.22
            public AnonymousClass22() {
            }

            @Override // com.tencent.mm.pluginsdk.ui.tools.v3
            public void q() {
                SnsMethodCalculate.markStartTimeMs("onTextureUpdate", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$22");
                OnlineVideoView onlineVideoView = OnlineVideoView.this;
                com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(onlineVideoView), "%d on texture update.", Integer.valueOf(onlineVideoView.hashCode()));
                try {
                    SnsMethodCalculate.markStartTimeMs("access$5000", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    IVideoViewFirstFrameRenderCallback iVideoViewFirstFrameRenderCallback = onlineVideoView.C1;
                    SnsMethodCalculate.markEndTimeMs("access$5000", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    if (iVideoViewFirstFrameRenderCallback != null) {
                        SnsMethodCalculate.markStartTimeMs("access$5000", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        IVideoViewFirstFrameRenderCallback iVideoViewFirstFrameRenderCallback2 = onlineVideoView.C1;
                        SnsMethodCalculate.markEndTimeMs("access$5000", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        jz3.h4 h4Var = (jz3.h4) iVideoViewFirstFrameRenderCallback2;
                        h4Var.getClass();
                        SnsMethodCalculate.markStartTimeMs("readerFirstFrame", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem$play$1");
                        jz3.i4 i4Var = h4Var.f285000a;
                        int i162 = jz3.i4.f285006w1;
                        SnsMethodCalculate.markStartTimeMs("access$getThumbImg$p", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
                        MaskImageView maskImageView = i4Var.f285009s1;
                        SnsMethodCalculate.markEndTimeMs("access$getThumbImg$p", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem");
                        if (maskImageView != null) {
                            maskImageView.setVisibility(4);
                        }
                        SnsMethodCalculate.markEndTimeMs("readerFirstFrame", "com.tencent.mm.plugin.sns.ui.improve.item.VideoImproveTimelineItem$play$1");
                        SnsMethodCalculate.markStartTimeMs("access$5002", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        onlineVideoView.C1 = null;
                        SnsMethodCalculate.markEndTimeMs("access$5002", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    }
                    if (onlineVideoView.B instanceof ThumbPlayerVideoView) {
                        SnsMethodCalculate.markStartTimeMs("access$5100", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        onlineVideoView.U(true, 1.0f);
                        SnsMethodCalculate.markEndTimeMs("access$5100", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    } else {
                        SnsMethodCalculate.markStartTimeMs("access$4300", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        onlineVideoView.T(true, 1.0f);
                        SnsMethodCalculate.markEndTimeMs("access$4300", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e(OnlineVideoView.b(onlineVideoView), "texture view update. error " + e16.toString(), null);
                }
                SnsMethodCalculate.markEndTimeMs("onTextureUpdate", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$22");
            }
        };
        AnonymousClass23 anonymousClass23 = new h63.b() { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoView.23
            public AnonymousClass23() {
            }

            @Override // h63.b
            public long a() {
                SnsMethodCalculate.markStartTimeMs("getOnlineCacheSec", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$23");
                com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(OnlineVideoView.this), "%d sns video get online cache", Integer.valueOf(OnlineVideoView.this.hashCode()));
                rg0.j1.i();
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_VIDEO_NEED_RESET_EXTRACTOR_BOOLEAN, Boolean.TRUE);
                try {
                    OnlineVideoView onlineVideoView = OnlineVideoView.this;
                    SnsMethodCalculate.markStartTimeMs("access$4800", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    boolean z16 = onlineVideoView.H;
                    SnsMethodCalculate.markEndTimeMs("access$4800", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    if (z16 && OnlineVideoView.this.G != null) {
                        OnlineVideoViewHelper onlineVideoViewHelper = OnlineVideoView.this.G;
                        onlineVideoViewHelper.getClass();
                        SnsMethodCalculate.markStartTimeMs("getCacheSec", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                        long j16 = onlineVideoViewHelper.f156804q;
                        SnsMethodCalculate.markEndTimeMs("getCacheSec", "com.tencent.mm.plugin.sns.ui.OnlineVideoViewHelper");
                        SnsMethodCalculate.markEndTimeMs("getOnlineCacheSec", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$23");
                        return j16;
                    }
                } catch (Exception unused) {
                }
                SnsMethodCalculate.markEndTimeMs("getOnlineCacheSec", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$23");
                return 0L;
            }
        };
        this.X1 = true;
        this.Y1 = false;
        this.Z1 = null;
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        this.f156703m = context;
        com.tencent.mm.sdk.platformtools.m2.j(str, "%d ui init view, isAd=%s", Integer.valueOf(hashCode()), Boolean.toString(false));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        SnsMethodCalculate.markStartTimeMs("layoutId", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        SnsMethodCalculate.markEndTimeMs("layoutId", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        layoutInflaterFrom.inflate(R.layout.cuy, this);
        this.A = (ImageView) findViewById(R.id.p0l);
        this.f156726y = (RelativeLayout) findViewById(R.id.p06);
        this.f156729z = (RelativeLayout) findViewById(R.id.oy7);
        ((TextView) findViewById(R.id.oyr)).setVisibility(8);
        this.D = (MMPinProgressBtn) findViewById(R.id.p01);
        this.C = (ProgressBar) findViewById(R.id.ozc);
        this.E = (TextView) findViewById(R.id.p0r);
        SnsMethodCalculate.markStartTimeMs("shouldUseTp", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        SnsMethodCalculate.markStartTimeMs("enableTPPlayer", "com.tencent.mm.plugin.sns.model.config.SnsVideoDownloadStrategy");
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_enable_sns_tp, true);
        SnsMethodCalculate.markEndTimeMs("enableTPPlayer", "com.tencent.mm.plugin.sns.model.config.SnsVideoDownloadStrategy");
        SnsMethodCalculate.markEndTimeMs("shouldUseTp", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
        if (zNa) {
            ThumbPlayerVideoView thumbPlayerVideoView = new ThumbPlayerVideoView(context);
            this.B = thumbPlayerVideoView;
            thumbPlayerVideoView.setLoopStartCallback(new d74.u0() { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoView.1
                public AnonymousClass1() {
                }

                @Override // d74.u0
                public void a() {
                    SnsMethodCalculate.markStartTimeMs("onLoopStart", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$1");
                    OnlineVideoView onlineVideoView = OnlineVideoView.this;
                    com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(onlineVideoView), "onLoopStart", null);
                    SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    pq3.a3 a3Var = onlineVideoView.A1;
                    SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    if (a3Var != null) {
                        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        pq3.a3 a3Var2 = onlineVideoView.A1;
                        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        a3Var2.reset();
                        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        pq3.a3 a3Var3 = onlineVideoView.A1;
                        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        a3Var3.a(true);
                    }
                    SnsMethodCalculate.markEndTimeMs("onLoopStart", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$1");
                }
            });
            this.B.setOnInfoCallback(new com.tencent.mm.pluginsdk.ui.tools.s3() { // from class: com.tencent.mm.plugin.sns.ui.OnlineVideoView.2

                /* renamed from: d */
                public final /* synthetic */ Context f156754d;

                public AnonymousClass2(Context context2) {
                    context = context2;
                }

                @Override // com.tencent.mm.pluginsdk.ui.tools.s3
                public void k(int i162, int i17) {
                    SnsMethodCalculate.markStartTimeMs("onInfo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$2");
                    OnlineVideoView onlineVideoView = OnlineVideoView.this;
                    if (i162 == 701) {
                        onlineVideoView.f156718u1 = true;
                        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        onlineVideoView.O();
                        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                    } else if (i162 == 702) {
                        onlineVideoView.f156718u1 = false;
                        OnlineVideoView.k(onlineVideoView);
                    } else if (i162 == 3) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        int i18 = OnlineVideoView.f156694a2;
                        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        long j16 = onlineVideoView.f156722w1;
                        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        long j17 = jCurrentTimeMillis - j16;
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        SnsMethodCalculate.markStartTimeMs("access$502", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        onlineVideoView.f156725x1 = jCurrentTimeMillis2;
                        SnsMethodCalculate.markEndTimeMs("access$502", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        com.tencent.mm.sdk.platformtools.m2.j(OnlineVideoView.b(onlineVideoView), "finish switch define ,cost:%d", Long.valueOf(j17));
                        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        c74.w wVar = onlineVideoView.H1;
                        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        StringBuilder sb6 = new StringBuilder("onSwitchDefineFinish media id:");
                        TPVideoPlayReportStruct tPVideoPlayReportStruct = wVar.f20291a;
                        sb6.append(tPVideoPlayReportStruct.f58130g);
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TPPlayerReporter", sb6.toString(), null);
                        tPVideoPlayReportStruct.W = System.currentTimeMillis();
                        if (OnlineVideoView.o(onlineVideoView) != null) {
                            c74.u uVar = c74.u.f20288a;
                            String mediaId = OnlineVideoView.o(onlineVideoView).f408099d;
                            kotlin.jvm.internal.o.g(mediaId, "mediaId");
                            uVar.e(new c74.q(mediaId, (int) j17));
                        }
                        n04.a0 a0Var = onlineVideoView.f156714s1;
                        if (a0Var != null) {
                            a0Var.m();
                        }
                        SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
                        if (onlineVideoView.f156730z1) {
                            tw4.u7.makeText(context, String.format("\u7801\u7387\u5207\u6362\u5b8c\u6210\uff0c\u8017\u65f6:%d", Long.valueOf(j17)), 1).show();
                        }
                    }
                    SnsMethodCalculate.markEndTimeMs("onInfo", "com.tencent.mm.plugin.sns.ui.OnlineVideoView$2");
                }
            });
            this.I = false;
            com.tencent.mm.sdk.platformtools.m2.j(str, "initView, use ThumbPlayerVideoView", null);
        } else {
            mu0.r.Ka();
            mu0.r.da();
            this.I = true;
            VideoPlayerTextureView videoPlayerTextureView = new VideoPlayerTextureView(context2, null);
            this.B = videoPlayerTextureView;
            videoPlayerTextureView.setIOnlineCache(anonymousClass23);
            ((VideoPlayerTextureView) this.B).setOpenWithNoneSurface(true);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 148L, 1L, false);
            com.tencent.mm.sdk.platformtools.m2.j(str, "initView, use VideoPlayerTextureView", null);
        }
        this.B.setVideoCallback(this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        int iGenerateViewId = View.generateViewId();
        ((View) this.B).setId(iGenerateViewId);
        this.f156726y.addView((View) this.B, layoutParams);
        this.F = new ImageView(context2);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(6, iGenerateViewId);
        layoutParams2.addRule(8, iGenerateViewId);
        this.f156726y.addView(this.F, layoutParams2);
        this.F.setVisibility(8);
        U(false, 0.0f);
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
    }
}
