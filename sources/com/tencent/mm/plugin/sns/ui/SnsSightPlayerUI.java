package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SnsForwardFeedToChatRoomForDataReportEvent;
import com.tencent.mm.autogen.events.SnsForwardFeedToSingleChatForDataReportEvent;
import com.tencent.mm.autogen.events.UIStatusChangedEvent;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.tools.VideoSightView;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMPinProgressBtn;
import dl.jz;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import wq4.q84;
import wq4.t26;
import wq4.u26;

@tw4.a(3)
/* loaded from: classes4.dex */
public class SnsSightPlayerUI extends MMActivity implements nt0.g, com.tencent.mm.plugin.sns.model.h0 {
    public static final /* synthetic */ int Z = 0;
    public ImageView F;
    public com.tencent.mm.ui.tools.n3 K;
    public Bundle L;
    public GestureDetector T;
    public VelocityTracker U;

    /* renamed from: t, reason: collision with root package name */
    public com.tencent.mm.ui.tools.m5 f157600t;

    /* renamed from: u, reason: collision with root package name */
    public ViewGroup f157601u;

    /* renamed from: y, reason: collision with root package name */
    public nt0.i f157605y;

    /* renamed from: e, reason: collision with root package name */
    public final mt3.b1 f157588e = new mt3.b1("SnsSightPlayerUI");

    /* renamed from: f, reason: collision with root package name */
    public String f157589f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f157590g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f157591h = "";

    /* renamed from: i, reason: collision with root package name */
    public boolean f157592i = false;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.pluginsdk.ui.tools.w3 f157593m = null;

    /* renamed from: n, reason: collision with root package name */
    public TextView f157594n = null;

    /* renamed from: o, reason: collision with root package name */
    public TextView f157595o = null;

    /* renamed from: p, reason: collision with root package name */
    public MMPinProgressBtn f157596p = null;

    /* renamed from: q, reason: collision with root package name */
    public int f157597q = 0;

    /* renamed from: r, reason: collision with root package name */
    public int f157598r = 0;

    /* renamed from: s, reason: collision with root package name */
    public boolean f157599s = false;

    /* renamed from: v, reason: collision with root package name */
    public int f157602v = 0;

    /* renamed from: w, reason: collision with root package name */
    public int f157603w = 0;

    /* renamed from: x, reason: collision with root package name */
    public boolean f157604x = false;

    /* renamed from: z, reason: collision with root package name */
    public boolean f157606z = false;
    public SnsInfo A = null;
    public ADInfo B = null;
    public q84 C = null;
    public TextView D = null;
    public boolean E = false;
    public int G = 0;
    public int H = 0;
    public int I = 0;

    /* renamed from: J, reason: collision with root package name */
    public int f157587J = 0;
    public boolean M = false;
    public boolean N = false;
    public boolean P = false;
    public float Q = 1.0f;
    public int R = 0;
    public int S = 0;
    public boolean V = false;
    public final View.OnCreateContextMenuListener W = new jn(this);
    public final tw4.t4 X = new kn(this);
    public int Y = 0;

    public static /* synthetic */ ADInfo K6(SnsSightPlayerUI snsSightPlayerUI) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        ADInfo aDInfo = snsSightPlayerUI.B;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        return aDInfo;
    }

    public static /* synthetic */ int L6(SnsSightPlayerUI snsSightPlayerUI) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        int i16 = snsSightPlayerUI.f157597q;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        return i16;
    }

    public static /* synthetic */ TextView M6(SnsSightPlayerUI snsSightPlayerUI) {
        SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        TextView textView = snsSightPlayerUI.f157594n;
        SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        return textView;
    }

    public static /* synthetic */ boolean N6(SnsSightPlayerUI snsSightPlayerUI) {
        SnsMethodCalculate.markStartTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        boolean z16 = snsSightPlayerUI.M;
        SnsMethodCalculate.markEndTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        return z16;
    }

    public static /* synthetic */ boolean O6(SnsSightPlayerUI snsSightPlayerUI, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("access$1302", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        snsSightPlayerUI.P = z16;
        SnsMethodCalculate.markEndTimeMs("access$1302", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        return z16;
    }

    public static /* synthetic */ VelocityTracker P6(SnsSightPlayerUI snsSightPlayerUI) {
        SnsMethodCalculate.markStartTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        VelocityTracker velocityTracker = snsSightPlayerUI.U;
        SnsMethodCalculate.markEndTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        return velocityTracker;
    }

    public static /* synthetic */ TextView Q6(SnsSightPlayerUI snsSightPlayerUI) {
        SnsMethodCalculate.markStartTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        TextView textView = snsSightPlayerUI.D;
        SnsMethodCalculate.markEndTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        return textView;
    }

    public static /* synthetic */ SnsInfo R6(SnsSightPlayerUI snsSightPlayerUI) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        SnsInfo snsInfo = snsSightPlayerUI.A;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        return snsInfo;
    }

    public static /* synthetic */ q84 S6(SnsSightPlayerUI snsSightPlayerUI) {
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        q84 q84Var = snsSightPlayerUI.C;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        return q84Var;
    }

    public static /* synthetic */ String T6(SnsSightPlayerUI snsSightPlayerUI) {
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        String str = snsSightPlayerUI.f157590g;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        return str;
    }

    public static /* synthetic */ String U6(SnsSightPlayerUI snsSightPlayerUI) {
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        String str = snsSightPlayerUI.f157591h;
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        return str;
    }

    public static /* synthetic */ com.tencent.mm.pluginsdk.ui.tools.w3 V6(SnsSightPlayerUI snsSightPlayerUI) {
        SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = snsSightPlayerUI.f157593m;
        SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        return w3Var;
    }

    @Override // nt0.g
    public void M5() {
        SnsMethodCalculate.markStartTimeMs("lossTransient", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        SnsMethodCalculate.markEndTimeMs("lossTransient", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
    }

    @Override // nt0.g
    public void P0() {
        SnsMethodCalculate.markStartTimeMs("lossTransientCanDuck", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        SnsMethodCalculate.markEndTimeMs("lossTransientCanDuck", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
    }

    @Override // nt0.g
    public void W3() {
        SnsMethodCalculate.markStartTimeMs("gain", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        SnsMethodCalculate.markEndTimeMs("gain", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
    }

    public final void W6() {
        SnsMethodCalculate.markStartTimeMs("pausePlay", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsSightPlayerUI", "snsSightplayui pauseplay", null);
        this.f157593m.pause();
        this.f157593m.onDetach();
        this.f157605y.a();
        SnsMethodCalculate.markEndTimeMs("pausePlay", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
    }

    public final void X6(int i16) {
        SnsMethodCalculate.markStartTimeMs("pushVideoPlay", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        if (!this.f157592i) {
            SnsMethodCalculate.markEndTimeMs("pushVideoPlay", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
            return;
        }
        if (this.f157593m.isPlaying()) {
            if (this.f157598r == 0) {
                this.f157598r = this.f157593m.getDuration();
            }
            int i17 = this.f157598r;
            mt3.b1 b1Var = this.f157588e;
            b1Var.e(i17);
            nt3.b bVar = b1Var.f306647i;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            bVar.f314653g = SystemClock.elapsedRealtime();
            nt3.b bVar2 = b1Var.f306647i;
            bVar2.f314652f = i16 == 2 ? 2 : 1;
            bVar2.f314651e = 2;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsSightPlayerUI", "duration " + this.f157598r + " orient " + b1Var.f306647i.f314652f, null);
        }
        SnsMethodCalculate.markEndTimeMs("pushVideoPlay", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
    }

    public void Y6() {
        int i16;
        SnsMethodCalculate.markStartTimeMs("runExitAnimation", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        int width = this.f157601u.getWidth();
        int height = this.f157601u.getHeight();
        int i17 = this.I;
        if (i17 != 0 && (i16 = this.f157587J) != 0) {
            height = (int) ((width / i17) * i16);
        }
        com.tencent.mm.ui.tools.n3 n3Var = this.K;
        n3Var.f197277f = width;
        n3Var.f197278g = height;
        n3Var.e(this.H, this.G, i17, this.f157587J);
        if (this.Q != 1.0d) {
            int iJ = com.tencent.mm.ui.oj.j(getContext());
            this.K.f197285n = 1.0f / this.Q;
            if (this.R != 0 || this.S != 0) {
                int width2 = ((int) ((this.f157601u.getWidth() / 2) * (1.0f - this.Q))) + this.R;
                int height2 = (int) ((((this.f157601u.getHeight() + iJ) / 2) - ((height / 2) * this.Q)) + this.S);
                com.tencent.mm.ui.tools.n3 n3Var2 = this.K;
                n3Var2.f197286o = width2;
                n3Var2.f197287p = height2;
            }
        }
        this.K.d(this.f157601u, this.F, false, new in(this), null);
        SnsMethodCalculate.markEndTimeMs("runExitAnimation", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
    }

    public final void Z6(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("startPlay", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        this.f157593m.start();
        this.f157598r = this.f157593m.getDuration();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsSightPlayerUI", "startplay get duration " + this.f157598r, null);
        this.f157605y.c(this);
        if (z16) {
            mt3.b1 b1Var = this.f157588e;
            b1Var.f306647i.f314652f = getResources().getConfiguration().orientation == 2 ? 2 : 1;
            nt3.b bVar = b1Var.f306647i;
            boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            bVar.f314653g = SystemClock.elapsedRealtime();
            b1Var.f306647i.f314651e = 2;
        }
        SnsMethodCalculate.markEndTimeMs("startPlay", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
    }

    public final void a7(int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("updateVideoView", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        if (this.f157603w == 0 || this.f157602v == 0) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            this.f157603w = displayMetrics.heightPixels;
            this.f157602v = displayMetrics.widthPixels;
        }
        ViewGroup.LayoutParams layoutParams = this.f157601u.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f157595o.getLayoutParams();
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        if (i16 == 1) {
            int i17 = this.f157602v;
            layoutParams3.width = i17;
            layoutParams3.height = (int) (((i17 * 1.0d) * 240.0d) / 320.0d);
            layoutParams2.addRule(12, 0);
            layoutParams2.addRule(1, 0);
            layoutParams2.addRule(11, -1);
            layoutParams2.addRule(3, this.f157601u.getId());
            View viewFindViewById = findViewById(R.id.f43513ob5);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsSightPlayerUI", "updateVideoView", "(IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/sns/ui/SnsSightPlayerUI", "updateVideoView", "(IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            int i18 = this.f157602v;
            layoutParams3.height = i18;
            layoutParams3.width = (int) (((i18 * 1.0d) * 320.0d) / 240.0d);
            layoutParams2.addRule(11, 0);
            layoutParams2.addRule(3, 0);
            layoutParams2.addRule(12, -1);
            layoutParams2.addRule(1, this.f157601u.getId());
            View viewFindViewById2 = findViewById(R.id.f43513ob5);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/SnsSightPlayerUI", "updateVideoView", "(IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/sns/ui/SnsSightPlayerUI", "updateVideoView", "(IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsSightPlayerUI", "orientation " + i16 + " " + layoutParams3.width + " " + layoutParams3.height, null);
        ((View) this.f157593m).setLayoutParams(layoutParams3);
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = this.f157593m;
        if (w3Var instanceof com.tencent.mm.plugin.sight.decode.model.a) {
            ((com.tencent.mm.plugin.sight.decode.model.a) w3Var).d(layoutParams3.width, layoutParams3.height);
        }
        layoutParams.height = layoutParams3.height;
        layoutParams.width = layoutParams3.width;
        this.f157594n.setLayoutParams(layoutParams2);
        this.f157601u.setLayoutParams(layoutParams);
        ((View) this.f157593m).requestLayout();
        if (!z16) {
            X6(i16);
        }
        SnsMethodCalculate.markEndTimeMs("updateVideoView", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
    }

    @Override // nt0.g
    public void c3() {
        SnsMethodCalculate.markStartTimeMs("loss", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        SnsMethodCalculate.markEndTimeMs("loss", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        SnsMethodCalculate.markStartTimeMs("finish", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        if (!this.V) {
            super.finish();
            this.V = true;
        }
        SnsMethodCalculate.markEndTimeMs("finish", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        SnsMethodCalculate.markStartTimeMs("getForceOrientation", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        SnsMethodCalculate.markEndTimeMs("getForceOrientation", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        return 7;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        return R.layout.ctj;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws IOException {
        String str;
        String str2;
        String str3;
        String str4;
        SnsInfo snsInfoJ1;
        String str5 = "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI";
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        if (4097 != i16) {
            str = str5;
        } else if (-1 == i17) {
            String stringExtra = intent.getStringExtra("Select_Conv_User");
            String stringExtra2 = intent.getStringExtra("custom_send_text");
            Iterator it = com.tencent.mm.sdk.platformtools.x8.P1(stringExtra.split(",")).iterator();
            while (it.hasNext()) {
                String str6 = (String) it.next();
                if (this.f157597q == 0 && (snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(this.f157591h)) != null) {
                    if (com.tencent.mm.storage.d3.E4(str6)) {
                        SnsForwardFeedToChatRoomForDataReportEvent snsForwardFeedToChatRoomForDataReportEvent = new SnsForwardFeedToChatRoomForDataReportEvent();
                        String strV = pw3.x0.V(snsInfoJ1);
                        dl.rv rvVar = snsForwardFeedToChatRoomForDataReportEvent.f52151g;
                        rvVar.f214022a = strV;
                        snsInfoJ1.getLocalid();
                        rvVar.getClass();
                        snsForwardFeedToChatRoomForDataReportEvent.e();
                    } else {
                        SnsForwardFeedToSingleChatForDataReportEvent snsForwardFeedToSingleChatForDataReportEvent = new SnsForwardFeedToSingleChatForDataReportEvent();
                        String strV2 = pw3.x0.V(snsInfoJ1);
                        dl.sv svVar = snsForwardFeedToSingleChatForDataReportEvent.f52152g;
                        svVar.f214127a = strV2;
                        snsInfoJ1.getLocalid();
                        svVar.getClass();
                        snsForwardFeedToSingleChatForDataReportEvent.e();
                    }
                }
                TimeLineObject timeLine = this.A.getTimeLine();
                if (this.f157592i) {
                    ADXml adXml = this.A.getAdXml();
                    u26 u26Var = new u26();
                    q84 q84Var = this.C;
                    u26Var.f411250e = q84Var.A;
                    u26Var.f411249d = q84Var.f408126x;
                    if (timeLine.ContentObj.f408747e == 15) {
                        u26Var.f411255m = this.B.uxInfo;
                        u26Var.f411256n = timeLine.Id;
                    } else {
                        t26 t26Var = timeLine.streamvideo;
                        u26Var.f411255m = t26Var.f410423m;
                        u26Var.f411256n = t26Var.f410424n;
                    }
                    u26Var.f411253h = com.tencent.mm.sdk.platformtools.x8.K0(q84Var.C) ? timeLine.ContentDesc : this.C.C;
                    u26Var.f411254i = com.tencent.mm.sdk.platformtools.x8.K0(this.C.B) ? this.C.f408104i : this.C.B;
                    if (adXml != null && adXml.attachShareLinkIsHidden == 0) {
                        u26Var.f411252g = adXml.attachShareLinkUrl;
                        u26Var.f411251f = adXml.attachShareLinkWording;
                    }
                    if (adXml != null) {
                        u26Var.f411252g = adXml.adActionLink;
                    }
                    int iU = pw3.x0.U(this.f157589f);
                    String str7 = this.f157589f;
                    String str8 = this.f157590g;
                    q84 q84Var2 = this.C;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsSightPlayerUI", "send adsight to %s, videopath %s, thumbpath %s url: %s time: %d streamvideothumburl %s, duration: %s", str6, str7, str8, q84Var2.f408126x, Integer.valueOf(q84Var2.A), u26Var.f411254i, Integer.valueOf(iU));
                    str2 = stringExtra2;
                    str3 = str5;
                    ((b45.u5) p53.s1.a()).Ka(this, str6, this.f157589f, this.f157590g, 43, iU, u26Var, false, false, timeLine.statExtStr, null, null);
                    str4 = str6;
                } else {
                    str2 = stringExtra2;
                    str3 = str5;
                    int iU2 = pw3.x0.U(this.f157589f);
                    str4 = str6;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsSightPlayerUI", "send sight to %s, videopath %s, thumbpath %s, duration: %s", str4, this.f157589f, this.f157590g, Integer.valueOf(iU2));
                    ((b45.u5) p53.s1.a()).Na(this, str4, this.f157589f, this.f157590g, 43, iU2, false, false, timeLine.statExtStr, null);
                }
                String str9 = str2;
                if (str9 != null) {
                    ((b45.u5) p53.s1.a()).ma(str9, str4);
                }
                com.tencent.mm.ui.widget.snackbar.j.b(getString(R.string.fw6), null, this, null, null);
                if (this.f157592i) {
                    pw3.x0.x0(new SnsAdClick(this.f157597q, 5, this.A.field_snsId, 12, 0));
                    boolean zE4 = com.tencent.mm.storage.d3.E4(str4);
                    mt3.s1.d(mt3.q1.Sight, zE4 ? mt3.p1.Chatroom : mt3.p1.Chat, mt3.r1.Full, zE4 ? ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).aa(str4) : 0, this.A, this.f157597q);
                }
                stringExtra2 = str9;
                str5 = str3;
            }
            str = str5;
        } else {
            str = "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI";
            if (this.f157592i) {
                pw3.x0.x0(new SnsAdClick(this.f157597q, 5, this.A.field_snsId, 13, 0));
            }
        }
        super.onActivityResult(i16, i17, intent);
        SnsMethodCalculate.markEndTimeMs("onActivityResult", str);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        SnsMethodCalculate.markStartTimeMs("onBackPressed", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        Y6();
        SnsMethodCalculate.markEndTimeMs("onBackPressed", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        SnsMethodCalculate.markStartTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        super.onConfigurationChanged(configuration);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsSightPlayerUI", "onConfigurationChanged " + configuration.orientation + " " + this.Y, null);
        int i16 = this.Y;
        int i17 = configuration.orientation;
        if (i16 == i17) {
            SnsMethodCalculate.markEndTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
            return;
        }
        a7(i17, false);
        this.Y = configuration.orientation;
        SnsMethodCalculate.markEndTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        ADInfo adInfo;
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        getIntent().setExtrasClassLoader(getClass().getClassLoader());
        this.f157597q = getIntent().getIntExtra("intent_from_scene", -1);
        System.currentTimeMillis();
        super.onCreate(bundle);
        hideTitleView();
        com.tencent.mm.plugin.sns.model.l4.Zb().c(this);
        getWindow().setStatusBarColor(getResources().getColor(R.color.f35550f3));
        if (eo.h.c(19)) {
            getWindow().setFlags(201327616, 201327616);
        } else {
            getWindow().setFlags(1024, 1024);
        }
        this.L = bundle;
        this.f157605y = new nt0.i();
        this.f157589f = getIntent().getStringExtra("intent_videopath");
        this.f157590g = getIntent().getStringExtra("intent_thumbpath");
        this.f157591h = getIntent().getStringExtra("intent_localid");
        this.f157592i = getIntent().getBooleanExtra("intent_isad", false);
        this.A = com.tencent.mm.plugin.sns.model.l4.ic().J1(this.f157591h);
        if (this.f157592i) {
            SnsMethodCalculate.markStartTimeMs("initSightPath", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
            SnsInfo snsInfo = this.A;
            if (snsInfo == null) {
                SnsMethodCalculate.markEndTimeMs("initSightPath", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
                z16 = false;
            } else {
                this.C = (q84) snsInfo.getTimeLine().ContentObj.f408750h.get(0);
                com.tencent.mm.plugin.sns.model.f6.d(com.tencent.mm.plugin.sns.model.l4.ga(), this.C.f408099d);
                pw3.x0.K(this.C);
                pw3.x0.W(this.C);
                SnsMethodCalculate.markEndTimeMs("initSightPath", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
                z16 = true;
            }
            if (!z16) {
                finish();
                SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
                return;
            }
        }
        if (com.tencent.mm.booter.b.c() != null) {
            ((com.tencent.mm.booter.b) com.tencent.mm.booter.b.c()).a();
        }
        SnsMethodCalculate.markStartTimeMs("getAdInfo", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        SnsInfo snsInfo2 = this.A;
        if (snsInfo2 == null) {
            SnsMethodCalculate.markEndTimeMs("getAdInfo", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
            adInfo = null;
        } else if (this.f157597q == 2) {
            adInfo = snsInfo2.getAtAdInfo();
            SnsMethodCalculate.markEndTimeMs("getAdInfo", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        } else {
            adInfo = snsInfo2.getAdInfo();
            SnsMethodCalculate.markEndTimeMs("getAdInfo", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        }
        this.B = adInfo;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        mt3.b1 b1Var = this.f157588e;
        b1Var.f306642d = jElapsedRealtime;
        ((RelativeLayout) findViewById(R.id.chq)).setOnTouchListener(new ln(this));
        eo.k.b();
        this.K = new com.tencent.mm.ui.tools.n3(getContext());
        this.F = (ImageView) findViewById(R.id.ght);
        this.f157594n = (TextView) findViewById(R.id.f43513ob5);
        this.f157596p = (MMPinProgressBtn) findViewById(R.id.mwj);
        this.f157601u = (ViewGroup) findViewById(R.id.oy7);
        com.tencent.mm.pluginsdk.ui.tools.w3 w3VarA = com.tencent.mm.pluginsdk.ui.tools.i8.a(getContext());
        this.f157593m = w3VarA;
        if (w3VarA instanceof VideoSightView) {
            ((VideoSightView) w3VarA).setIsAdVideo(this.f157592i);
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        TextView textView = (TextView) findViewById(R.id.mva);
        this.D = textView;
        textView.setTextColor(Color.parseColor("#888888"));
        this.f157601u.addView((View) this.f157593m, 0, layoutParams);
        TextView textView2 = (TextView) findViewById(R.id.o7o);
        this.f157595o = textView2;
        textView2.setText("");
        if (!this.f157592i) {
            this.f157595o.setVisibility(8);
        }
        if (this.f157592i) {
            q84 q84Var = this.C;
            if (q84Var == null) {
                this.D.setVisibility(8);
            } else if (com.tencent.mm.sdk.platformtools.x8.K0(q84Var.f408126x)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsSightPlayerUI", "onCreate: there is no attachurl, show more info btn", null);
                TimeLineObject timeLine = this.A.getTimeLine();
                ADXml adXml = this.A.getAdXml();
                String str = adXml.attachShareLinkWording;
                String str2 = adXml.attachShareLinkUrl;
                if (com.tencent.mm.sdk.platformtools.x8.K0(str) || com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                    this.D.setVisibility(8);
                } else {
                    this.D.setVisibility(0);
                    this.D.setText(str);
                    this.D.setOnClickListener(new nn(this, timeLine, str2));
                }
            } else {
                String string = getResources().getString(R.string.j8h);
                if (this.C.A / 60 > 0) {
                    string = string + getResources().getString(R.string.j8j, Integer.valueOf(this.C.A / 60));
                }
                if (this.C.A % 60 > 0) {
                    string = string + getResources().getString(R.string.j8k, Integer.valueOf(this.C.A % 60));
                }
                this.D.setText(string + getResources().getString(R.string.j8i));
                this.D.setVisibility(0);
                this.D.setOnClickListener(new on(this));
            }
            com.tencent.mm.pluginsdk.ui.tools.q7.a(this.D, (VideoSightView) this.f157593m);
        } else {
            this.D.setVisibility(8);
        }
        this.f157593m.setVideoCallback(new rn(this));
        findViewById(R.id.oy7).setOnClickListener(new sn(this));
        ((View) this.f157593m).setOnClickListener(new tn(this));
        this.T = new GestureDetector(getContext(), new un(this));
        ((View) this.f157593m).setOnTouchListener(new vn(this));
        if (com.tencent.mm.vfs.w6.k(this.f157589f)) {
            if (this.f157589f != null) {
                this.f157593m.stop();
                this.f157593m.setVideoPath(this.f157589f);
            }
            this.f157596p.setVisibility(8);
            b1Var.f306640b = 1;
        } else {
            com.tencent.mm.plugin.sns.model.l4.Zb().d(this.C, 6, null, com.tencent.mm.storage.w6.f183865k);
            this.f157596p.setVisibility(0);
            this.f157596p.a();
            b1Var.f306640b = 0;
        }
        System.currentTimeMillis();
        UIStatusChangedEvent uIStatusChangedEvent = new UIStatusChangedEvent();
        uIStatusChangedEvent.f52246g.f213363a = 1;
        uIStatusChangedEvent.e();
        if (this.f157600t == null) {
            this.f157600t = new com.tencent.mm.ui.tools.m5(getContext());
        }
        this.f157600t.c((View) this.f157593m, this.W, this.X);
        ((View) this.f157593m).post(new wn(this));
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        SnsInfo snsInfo;
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        super.onDestroy();
        SnsMethodCalculate.markStartTimeMs("reportVideo", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        if (this.f157592i) {
            SnsInfo snsInfo2 = this.A;
            String str = snsInfo2 == null ? "" : this.B.viewId;
            if (snsInfo2 == null) {
                SnsMethodCalculate.markEndTimeMs("reportVideo", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
            } else {
                mt3.b1 b1Var = this.f157588e;
                String strD = b1Var.d();
                SnsInfo snsInfo3 = this.A;
                int adRecSrc = snsInfo3 == null ? 0 : snsInfo3.getAdRecSrc();
                int i16 = b1Var.f306641c;
                long j16 = i16 - b1Var.f306643e;
                if (j16 < 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsSightPlayerUI", "reportVideo minus staytime found! totaltime[%d], offscreenTime[%ld]", Integer.valueOf(i16), Long.valueOf(b1Var.f306643e));
                    j16 = b1Var.f306641c;
                }
                int i17 = (int) j16;
                ADInfo aDInfo = this.B;
                String str2 = aDInfo != null ? aDInfo.waidPkg : "";
                rg0.j1.i();
                com.tencent.mm.modelbase.s1 s1Var = rg0.j1.n().f345592b;
                int i18 = this.f157597q;
                s1Var.g(new mt3.l0(str, i18 == 0 ? 1 : 2, 2, b1Var.f306641c, null, null, 2, strD, -1, adRecSrc, i17, i17, 0, i18 == 2 ? this.A.getAdSnsInfo().getAtFriendRemindInfoSourceInfo() : this.A.getAdSnsInfo().getTimelineRemindInfoSourceInfo(), this.f157597q == 2 ? this.A.getAdSnsInfo().getAtFriendRemindInfoSelfInfo() : this.A.getAdSnsInfo().getTimelineRemindInfoSelfInfo(), str2));
                SnsMethodCalculate.markEndTimeMs("reportVideo", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
            }
        } else {
            SnsMethodCalculate.markEndTimeMs("reportVideo", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        }
        if (this.f157592i && (snsInfo = this.A) != null && snsInfo.isAd()) {
            mt3.s1.a(mt3.o1.Sight, mt3.n1.LeavelFullScreen, this.A, this.f157597q);
        }
        com.tencent.mm.plugin.sns.model.l4.Zb().w(this);
        if (tv0.w.f(getIntent()) != null && this.f157592i) {
            com.tencent.mm.sdk.platformtools.x8.K0(this.C.f408126x);
        }
        if (com.tencent.mm.booter.b.c() != null) {
            ((com.tencent.mm.booter.b) com.tencent.mm.booter.b.c()).b();
        }
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = this.f157593m;
        if (w3Var != null) {
            w3Var.setVideoCallback(null);
            this.f157593m.stop();
            this.f157593m.onDetach();
        }
        UIStatusChangedEvent uIStatusChangedEvent = new UIStatusChangedEvent();
        jz jzVar = uIStatusChangedEvent.f52246g;
        jzVar.f213363a = 0;
        jzVar.f213364b = 0;
        jzVar.f213365c = 0;
        jzVar.f213366d = 0;
        uIStatusChangedEvent.e();
        this.f157605y.a();
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onImageFinish(String str, int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        SnsMethodCalculate.markEndTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        super.onPause();
        int i16 = getResources().getConfiguration().orientation;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsSightPlayerUI", "onpause  " + i16, null);
        X6(i16);
        if (this.f157599s) {
            W6();
        } else {
            W6();
            SnsMethodCalculate.markStartTimeMs("closePopup", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
            new com.tencent.mm.sdk.platformtools.q3().post(new fn(this));
            SnsMethodCalculate.markEndTimeMs("closePopup", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        }
        mt3.b1 b1Var = this.f157588e;
        if (b1Var != null) {
            b1Var.b();
        }
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        super.onResume();
        if (!this.f157604x) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsSightPlayerUI", "initOrientation " + getResources().getConfiguration().orientation, null);
            if (getResources().getConfiguration().orientation == 2) {
                a7(getResources().getConfiguration().orientation, true);
            }
            this.f157604x = true;
        }
        if (this.f157603w == 0 || this.f157602v == 0) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            this.f157603w = displayMetrics.heightPixels;
            this.f157602v = displayMetrics.widthPixels;
        }
        if (this.f157599s && com.tencent.mm.vfs.w6.k(this.f157589f)) {
            Z6(false);
            this.f157599s = false;
        }
        mt3.b1 b1Var = this.f157588e;
        if (b1Var != null) {
            b1Var.c();
        }
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onSetbg() {
        SnsMethodCalculate.markStartTimeMs("onSetbg", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        SnsMethodCalculate.markEndTimeMs("onSetbg", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onSightFinish(String str, boolean z16) {
        q84 q84Var;
        SnsMethodCalculate.markStartTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsSightPlayerUI", "onSightFinish " + str, null);
        if (this.f157592i && !com.tencent.mm.sdk.platformtools.x8.K0(str) && (q84Var = this.C) != null && str.equals(q84Var.f408099d) && com.tencent.mm.vfs.w6.k(this.f157589f)) {
            this.f157588e.f306640b = 1;
            this.f157593m.setVideoPath(this.f157589f);
            Z6(true);
            MMPinProgressBtn mMPinProgressBtn = this.f157596p;
            if (mMPinProgressBtn != null) {
                mMPinProgressBtn.setVisibility(8);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        SnsMethodCalculate.markStartTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        Bundle bundle = this.L;
        SnsMethodCalculate.markStartTimeMs("handleAnimation", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        if (this.E) {
            SnsMethodCalculate.markEndTimeMs("handleAnimation", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        } else {
            this.E = true;
            this.G = getIntent().getIntExtra("img_gallery_top", 0);
            this.H = getIntent().getIntExtra("img_gallery_left", 0);
            this.I = getIntent().getIntExtra("img_gallery_width", 0);
            int intExtra = getIntent().getIntExtra("img_gallery_height", 0);
            this.f157587J = intExtra;
            this.K.e(this.H, this.G, this.I, intExtra);
            if (bundle == null) {
                this.f157601u.getViewTreeObserver().addOnPreDrawListener(new gn(this));
            }
            SnsMethodCalculate.markEndTimeMs("handleAnimation", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        }
        super.onStart();
        SnsMethodCalculate.markEndTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onThumbFinish(String str) {
        SnsMethodCalculate.markStartTimeMs("onThumbFinish", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
        SnsMethodCalculate.markEndTimeMs("onThumbFinish", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
    }
}
