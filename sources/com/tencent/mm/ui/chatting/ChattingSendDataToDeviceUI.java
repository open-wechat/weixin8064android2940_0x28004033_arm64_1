package com.tencent.mm.ui.chatting;

import android.content.res.Configuration;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.transition.Slide;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ExDeviceCancelNetworkDeviceTaskEvent;
import com.tencent.mm.autogen.events.ExDeviceCheckNetworkDeviceUploadCdnEvent;
import com.tencent.mm.autogen.events.ExDeviceScanNetworkDeviceResultEvent;
import com.tencent.mm.autogen.events.ExDeviceSendDataToNetworkDeviceStateEvent;
import com.tencent.mm.autogen.events.ExDeviceStopScanNetworkDeviceEvent;
import com.tencent.mm.feature.exdevice.NetworkDeviceInfo;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import kotlin.Metadata;
import wq4.qh5;
import wq4.y44;
import wq4.z44;

@tw4.a(3)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/ui/chatting/ChattingSendDataToDeviceUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "com/tencent/mm/ui/chatting/b7", "com/tencent/mm/ui/chatting/e7", "feature-exdevice_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public class ChattingSendDataToDeviceUI extends MMActivity {
    public TextView A;
    public final String A1;
    public Button B;
    public final String B1;
    public Button C;
    public final String C1;
    public TextView D;
    public final String D1;
    public ProgressBar E;
    public final String E1;
    public RecyclerView F;
    public final String F1;
    public RecyclerView G;
    public final int G1;
    public RecyclerView H;
    public final int H1;
    public com.tencent.mm.ui.widget.dialog.r1 I;
    public int I1;

    /* renamed from: J, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r1 f186593J;
    public final String J1;
    public WxRecyclerAdapter K;
    public final IListener K1;
    public WxRecyclerAdapter L;
    public final IListener L1;
    public WxRecyclerAdapter M;
    public final View.OnClickListener M1;
    public boolean N;
    public final View.OnClickListener N1;
    public boolean P;
    public String Q;
    public long U;
    public int V;
    public com.tencent.mm.storage.i8 W;
    public rn0.q X;
    public int Y;
    public boolean Z;

    /* renamed from: f, reason: collision with root package name */
    public ViewGroup f186595f;

    /* renamed from: g, reason: collision with root package name */
    public ViewGroup f186596g;

    /* renamed from: h, reason: collision with root package name */
    public ViewGroup f186597h;

    /* renamed from: i, reason: collision with root package name */
    public View f186598i;

    /* renamed from: l1, reason: collision with root package name */
    public String f186599l1;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f186600m;

    /* renamed from: n, reason: collision with root package name */
    public View f186601n;

    /* renamed from: o, reason: collision with root package name */
    public ViewGroup f186602o;

    /* renamed from: p, reason: collision with root package name */
    public ViewGroup f186603p;

    /* renamed from: p0, reason: collision with root package name */
    public long f186604p0;

    /* renamed from: p1, reason: collision with root package name */
    public String f186605p1;

    /* renamed from: q, reason: collision with root package name */
    public ImageView f186606q;

    /* renamed from: q1, reason: collision with root package name */
    public qh5 f186607q1;

    /* renamed from: r, reason: collision with root package name */
    public ImageView f186608r;

    /* renamed from: r1, reason: collision with root package name */
    public final wu0.g f186609r1;

    /* renamed from: s, reason: collision with root package name */
    public ImageView f186610s;

    /* renamed from: s1, reason: collision with root package name */
    public e7 f186611s1;

    /* renamed from: t, reason: collision with root package name */
    public ViewGroup f186612t;

    /* renamed from: t1, reason: collision with root package name */
    public boolean f186613t1;

    /* renamed from: u, reason: collision with root package name */
    public ViewGroup f186614u;

    /* renamed from: u1, reason: collision with root package name */
    public NetworkDeviceInfo f186615u1;

    /* renamed from: v, reason: collision with root package name */
    public ViewGroup f186616v;

    /* renamed from: v1, reason: collision with root package name */
    public int f186617v1;

    /* renamed from: w, reason: collision with root package name */
    public ViewGroup f186618w;

    /* renamed from: w1, reason: collision with root package name */
    public int f186619w1;

    /* renamed from: x, reason: collision with root package name */
    public ImageView f186620x;

    /* renamed from: x0, reason: collision with root package name */
    public String f186621x0;

    /* renamed from: x1, reason: collision with root package name */
    public boolean f186622x1;

    /* renamed from: y, reason: collision with root package name */
    public TextView f186623y;

    /* renamed from: y0, reason: collision with root package name */
    public y44 f186624y0;

    /* renamed from: y1, reason: collision with root package name */
    public boolean f186625y1;

    /* renamed from: z, reason: collision with root package name */
    public TextView f186626z;

    /* renamed from: z1, reason: collision with root package name */
    public final String f186627z1;

    /* renamed from: e, reason: collision with root package name */
    public final String f186594e = "MicroMsg.chatting.ChattingSendDataToDeviceUI";
    public final ArrayList R = new ArrayList();
    public final ArrayList S = new ArrayList();
    public final ArrayList T = new ArrayList();

    public ChattingSendDataToDeviceUI() {
        wu0.f fVar = new wu0.f();
        fVar.f417294o = R.drawable.c1n;
        this.f186609r1 = fVar.a();
        this.f186617v1 = 2;
        this.f186619w1 = -1;
        this.f186627z1 = "send_data_idle";
        this.A1 = "send_data_click";
        this.B1 = "send_data_sucess";
        this.C1 = "send_data_failed";
        this.D1 = "send_data_sending";
        this.E1 = "send_data_outdate";
        this.F1 = "send_data_too_large";
        this.G1 = 1;
        this.H1 = 2;
        this.I1 = -1;
        this.J1 = "ohter_entrance";
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.K1 = new IListener<ExDeviceScanNetworkDeviceResultEvent>(b0Var) { // from class: com.tencent.mm.ui.chatting.ChattingSendDataToDeviceUI$exDeviceScanNetworkDeviceResultListener$1
            {
                this.__eventId = 1609109263;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ExDeviceScanNetworkDeviceResultEvent event = (ExDeviceScanNetworkDeviceResultEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                ChattingSendDataToDeviceUI chattingSendDataToDeviceUI = this.f186628d;
                if (chattingSendDataToDeviceUI.f186611s1 == null) {
                    chattingSendDataToDeviceUI.f186611s1 = new e7(chattingSendDataToDeviceUI);
                }
                e7 e7Var = chattingSendDataToDeviceUI.f186611s1;
                if (e7Var == null) {
                    return false;
                }
                e7Var.a(event);
                return true;
            }
        };
        this.L1 = new IListener<ExDeviceSendDataToNetworkDeviceStateEvent>(b0Var) { // from class: com.tencent.mm.ui.chatting.ChattingSendDataToDeviceUI$exDeviceSendDataToNetworkDeviceStateListener$1
            {
                this.__eventId = 882974087;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ExDeviceSendDataToNetworkDeviceStateEvent event = (ExDeviceSendDataToNetworkDeviceStateEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                ChattingSendDataToDeviceUI chattingSendDataToDeviceUI = this.f186629d;
                if (chattingSendDataToDeviceUI.f186611s1 == null) {
                    chattingSendDataToDeviceUI.f186611s1 = new e7(chattingSendDataToDeviceUI);
                }
                e7 e7Var = chattingSendDataToDeviceUI.f186611s1;
                kotlin.jvm.internal.o.d(e7Var);
                e7Var.a(event);
                return true;
            }
        };
        this.M1 = new f7(this);
        this.N1 = new h7(this);
    }

    public static void S6(ChattingSendDataToDeviceUI chattingSendDataToDeviceUI, String newSendState, y44 y44Var, z44 z44Var, String str, int i16, Object obj) {
        com.tencent.mm.ui.widget.dialog.g0 g0Var;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showSendState");
        }
        String msgHint = (i16 & 8) != 0 ? "" : str;
        chattingSendDataToDeviceUI.getClass();
        kotlin.jvm.internal.o.g(newSendState, "newSendState");
        kotlin.jvm.internal.o.g(msgHint, "msgHint");
        NetworkDeviceInfo networkDeviceInfo = chattingSendDataToDeviceUI.f186615u1;
        if (networkDeviceInfo == null) {
            return;
        }
        boolean zB = kotlin.jvm.internal.o.b(networkDeviceInfo.f62749m, newSendState);
        String str2 = chattingSendDataToDeviceUI.f186594e;
        if (zB) {
            com.tencent.mm.sdk.platformtools.m2.s(str2, "duplicate state ".concat(newSendState), null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.s(str2, "new state ".concat(newSendState), null);
        networkDeviceInfo.f62749m = newSendState;
        chattingSendDataToDeviceUI.f186624y0 = y44Var;
        if (kotlin.jvm.internal.o.b(newSendState, chattingSendDataToDeviceUI.A1)) {
            ViewGroup viewGroup = chattingSendDataToDeviceUI.f186602o;
            if (viewGroup == null) {
                kotlin.jvm.internal.o.o("otherDeviceLayout");
                throw null;
            }
            T6(chattingSendDataToDeviceUI, viewGroup, 8, 0L, 2, null);
            ViewGroup viewGroup2 = chattingSendDataToDeviceUI.f186595f;
            if (viewGroup2 == null) {
                kotlin.jvm.internal.o.o("deviceMainLayout");
                throw null;
            }
            T6(chattingSendDataToDeviceUI, viewGroup2, 8, 0L, 2, null);
            ViewGroup viewGroup3 = chattingSendDataToDeviceUI.f186603p;
            if (viewGroup3 == null) {
                kotlin.jvm.internal.o.o("sendingDeviceLayout");
                throw null;
            }
            T6(chattingSendDataToDeviceUI, viewGroup3, 0, 0L, 2, null);
            ImageView imageView = chattingSendDataToDeviceUI.f186606q;
            if (imageView == null) {
                kotlin.jvm.internal.o.o("sendingBackIv");
                throw null;
            }
            imageView.setVisibility(0);
            ViewGroup viewGroup4 = chattingSendDataToDeviceUI.f186612t;
            if (viewGroup4 == null) {
                kotlin.jvm.internal.o.o("sendingCurLayout");
                throw null;
            }
            viewGroup4.setVisibility(0);
            if (networkDeviceInfo.f62751o) {
                ImageView imageView2 = chattingSendDataToDeviceUI.f186610s;
                if (imageView2 == null) {
                    kotlin.jvm.internal.o.o("sendingCurIv");
                    throw null;
                }
                imageView2.setColorFilter(chattingSendDataToDeviceUI.I1, PorterDuff.Mode.SRC_IN);
            } else {
                ImageView imageView3 = chattingSendDataToDeviceUI.f186610s;
                if (imageView3 == null) {
                    kotlin.jvm.internal.o.o("sendingCurIv");
                    throw null;
                }
                imageView3.setColorFilter((ColorFilter) null);
            }
            vu0.a aVarB = vu0.a.b();
            String str3 = networkDeviceInfo.f62746g;
            ImageView imageView4 = chattingSendDataToDeviceUI.f186610s;
            if (imageView4 == null) {
                kotlin.jvm.internal.o.o("sendingCurIv");
                throw null;
            }
            aVarB.h(str3, imageView4, chattingSendDataToDeviceUI.f186609r1);
            Button button = chattingSendDataToDeviceUI.B;
            if (button == null) {
                kotlin.jvm.internal.o.o("sendingConfirmBtn");
                throw null;
            }
            button.setVisibility(0);
            Button button2 = chattingSendDataToDeviceUI.B;
            if (button2 == null) {
                kotlin.jvm.internal.o.o("sendingConfirmBtn");
                throw null;
            }
            button2.setText(R.string.ihp);
            ViewGroup viewGroup5 = chattingSendDataToDeviceUI.f186616v;
            if (viewGroup5 == null) {
                kotlin.jvm.internal.o.o("sendingStatusTvContainer");
                throw null;
            }
            viewGroup5.setVisibility(0);
            TextView textView = chattingSendDataToDeviceUI.f186626z;
            if (textView == null) {
                kotlin.jvm.internal.o.o("sendingStatusTv");
                throw null;
            }
            textView.setVisibility(0);
            TextView textView2 = chattingSendDataToDeviceUI.f186626z;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("sendingStatusTv");
                throw null;
            }
            String string = chattingSendDataToDeviceUI.getContext().getString(R.string.c4u);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            Object[] objArr = new Object[2];
            objArr[0] = chattingSendDataToDeviceUI.K6();
            String str4 = networkDeviceInfo.f62745f;
            objArr[1] = str4 == null || str4.length() == 0 ? chattingSendDataToDeviceUI.getContext().getString(R.string.c3_) : networkDeviceInfo.f62745f;
            String str5 = String.format(string, Arrays.copyOf(objArr, 2));
            kotlin.jvm.internal.o.f(str5, "format(...)");
            textView2.setText(str5);
            ViewGroup viewGroup6 = chattingSendDataToDeviceUI.f186614u;
            if (viewGroup6 == null) {
                kotlin.jvm.internal.o.o("sendingIvLayout");
                throw null;
            }
            viewGroup6.setVisibility(8);
            ImageView imageView5 = chattingSendDataToDeviceUI.f186608r;
            if (imageView5 == null) {
                kotlin.jvm.internal.o.o("sendingStatusIv");
                throw null;
            }
            imageView5.setVisibility(8);
            Button button3 = chattingSendDataToDeviceUI.C;
            if (button3 == null) {
                kotlin.jvm.internal.o.o("sendingFinishBtn");
                throw null;
            }
            button3.setVisibility(8);
            TextView textView3 = chattingSendDataToDeviceUI.D;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("sendingSettingTv");
                throw null;
            }
            textView3.setVisibility(8);
            TextView textView4 = chattingSendDataToDeviceUI.A;
            if (textView4 == null) {
                kotlin.jvm.internal.o.o("sendingHintTv");
                throw null;
            }
            textView4.setVisibility(8);
            ProgressBar progressBar = chattingSendDataToDeviceUI.E;
            if (progressBar != null) {
                progressBar.setVisibility(8);
                return;
            } else {
                kotlin.jvm.internal.o.o("sendingProgress");
                throw null;
            }
        }
        boolean zB2 = kotlin.jvm.internal.o.b(newSendState, chattingSendDataToDeviceUI.C1) ? true : kotlin.jvm.internal.o.b(newSendState, chattingSendDataToDeviceUI.E1);
        String str6 = chattingSendDataToDeviceUI.F1;
        if (zB2 ? true : kotlin.jvm.internal.o.b(newSendState, str6)) {
            ViewGroup viewGroup7 = chattingSendDataToDeviceUI.f186602o;
            if (viewGroup7 == null) {
                kotlin.jvm.internal.o.o("otherDeviceLayout");
                throw null;
            }
            T6(chattingSendDataToDeviceUI, viewGroup7, 8, 0L, 2, null);
            ViewGroup viewGroup8 = chattingSendDataToDeviceUI.f186595f;
            if (viewGroup8 == null) {
                kotlin.jvm.internal.o.o("deviceMainLayout");
                throw null;
            }
            T6(chattingSendDataToDeviceUI, viewGroup8, 8, 0L, 2, null);
            ViewGroup viewGroup9 = chattingSendDataToDeviceUI.f186603p;
            if (viewGroup9 == null) {
                kotlin.jvm.internal.o.o("sendingDeviceLayout");
                throw null;
            }
            T6(chattingSendDataToDeviceUI, viewGroup9, 0, 0L, 2, null);
            ViewGroup viewGroup10 = chattingSendDataToDeviceUI.f186614u;
            if (viewGroup10 == null) {
                kotlin.jvm.internal.o.o("sendingIvLayout");
                throw null;
            }
            viewGroup10.setVisibility(0);
            ImageView imageView6 = chattingSendDataToDeviceUI.f186608r;
            if (imageView6 == null) {
                kotlin.jvm.internal.o.o("sendingStatusIv");
                throw null;
            }
            imageView6.setImageResource(R.raw.exdevice_send_failed);
            ImageView imageView7 = chattingSendDataToDeviceUI.f186608r;
            if (imageView7 == null) {
                kotlin.jvm.internal.o.o("sendingStatusIv");
                throw null;
            }
            imageView7.setVisibility(0);
            Button button4 = chattingSendDataToDeviceUI.C;
            if (button4 == null) {
                kotlin.jvm.internal.o.o("sendingFinishBtn");
                throw null;
            }
            button4.setVisibility(0);
            if (z44Var != null) {
                com.tencent.mm.sdk.platformtools.m2.j(str2, z44Var.f415732d, null);
                TextView textView5 = chattingSendDataToDeviceUI.f186626z;
                if (textView5 == null) {
                    kotlin.jvm.internal.o.o("sendingStatusTv");
                    throw null;
                }
                textView5.setText(z44Var.f415732d);
                String subtitle_wording = z44Var.f415733e;
                kotlin.jvm.internal.o.f(subtitle_wording, "subtitle_wording");
                if (!wk5.n0.K(subtitle_wording)) {
                    TextView textView6 = chattingSendDataToDeviceUI.A;
                    if (textView6 == null) {
                        kotlin.jvm.internal.o.o("sendingHintTv");
                        throw null;
                    }
                    textView6.setText(z44Var.f415733e);
                    TextView textView7 = chattingSendDataToDeviceUI.A;
                    if (textView7 == null) {
                        kotlin.jvm.internal.o.o("sendingHintTv");
                        throw null;
                    }
                    textView7.setVisibility(0);
                }
            } else if (kotlin.jvm.internal.o.b(networkDeviceInfo.f62749m, str6)) {
                TextView textView8 = chattingSendDataToDeviceUI.f186626z;
                if (textView8 == null) {
                    kotlin.jvm.internal.o.o("sendingStatusTv");
                    throw null;
                }
                textView8.setText(R.string.b7i);
            } else {
                TextView textView9 = chattingSendDataToDeviceUI.f186626z;
                if (textView9 == null) {
                    kotlin.jvm.internal.o.o("sendingStatusTv");
                    throw null;
                }
                textView9.setText(R.string.c4v);
            }
            ViewGroup viewGroup11 = chattingSendDataToDeviceUI.f186612t;
            if (viewGroup11 == null) {
                kotlin.jvm.internal.o.o("sendingCurLayout");
                throw null;
            }
            viewGroup11.setVisibility(8);
            Button button5 = chattingSendDataToDeviceUI.B;
            if (button5 == null) {
                kotlin.jvm.internal.o.o("sendingConfirmBtn");
                throw null;
            }
            button5.setVisibility(8);
            ImageView imageView8 = chattingSendDataToDeviceUI.f186606q;
            if (imageView8 == null) {
                kotlin.jvm.internal.o.o("sendingBackIv");
                throw null;
            }
            imageView8.setVisibility(8);
            ProgressBar progressBar2 = chattingSendDataToDeviceUI.E;
            if (progressBar2 != null) {
                progressBar2.setVisibility(8);
                return;
            } else {
                kotlin.jvm.internal.o.o("sendingProgress");
                throw null;
            }
        }
        if (kotlin.jvm.internal.o.b(newSendState, chattingSendDataToDeviceUI.D1)) {
            ViewGroup viewGroup12 = chattingSendDataToDeviceUI.f186602o;
            if (viewGroup12 == null) {
                kotlin.jvm.internal.o.o("otherDeviceLayout");
                throw null;
            }
            T6(chattingSendDataToDeviceUI, viewGroup12, 8, 0L, 2, null);
            ViewGroup viewGroup13 = chattingSendDataToDeviceUI.f186595f;
            if (viewGroup13 == null) {
                kotlin.jvm.internal.o.o("deviceMainLayout");
                throw null;
            }
            T6(chattingSendDataToDeviceUI, viewGroup13, 8, 0L, 2, null);
            ViewGroup viewGroup14 = chattingSendDataToDeviceUI.f186603p;
            if (viewGroup14 == null) {
                kotlin.jvm.internal.o.o("sendingDeviceLayout");
                throw null;
            }
            T6(chattingSendDataToDeviceUI, viewGroup14, 0, 0L, 2, null);
            TextView textView10 = chattingSendDataToDeviceUI.f186626z;
            if (textView10 == null) {
                kotlin.jvm.internal.o.o("sendingStatusTv");
                throw null;
            }
            textView10.setText(R.string.iij);
            ViewGroup viewGroup15 = chattingSendDataToDeviceUI.f186616v;
            if (viewGroup15 == null) {
                kotlin.jvm.internal.o.o("sendingStatusTvContainer");
                throw null;
            }
            viewGroup15.setVisibility(0);
            TextView textView11 = chattingSendDataToDeviceUI.f186626z;
            if (textView11 == null) {
                kotlin.jvm.internal.o.o("sendingStatusTv");
                throw null;
            }
            textView11.setVisibility(0);
            ProgressBar progressBar3 = chattingSendDataToDeviceUI.E;
            if (progressBar3 == null) {
                kotlin.jvm.internal.o.o("sendingProgress");
                throw null;
            }
            progressBar3.setVisibility(0);
            ImageView imageView9 = chattingSendDataToDeviceUI.f186606q;
            if (imageView9 == null) {
                kotlin.jvm.internal.o.o("sendingBackIv");
                throw null;
            }
            imageView9.setVisibility(0);
            ViewGroup viewGroup16 = chattingSendDataToDeviceUI.f186612t;
            if (viewGroup16 == null) {
                kotlin.jvm.internal.o.o("sendingCurLayout");
                throw null;
            }
            viewGroup16.setVisibility(8);
            TextView textView12 = chattingSendDataToDeviceUI.D;
            if (textView12 == null) {
                kotlin.jvm.internal.o.o("sendingSettingTv");
                throw null;
            }
            textView12.setVisibility(8);
            Button button6 = chattingSendDataToDeviceUI.B;
            if (button6 == null) {
                kotlin.jvm.internal.o.o("sendingConfirmBtn");
                throw null;
            }
            button6.setVisibility(8);
            Button button7 = chattingSendDataToDeviceUI.C;
            if (button7 == null) {
                kotlin.jvm.internal.o.o("sendingFinishBtn");
                throw null;
            }
            button7.setVisibility(8);
            TextView textView13 = chattingSendDataToDeviceUI.A;
            if (textView13 == null) {
                kotlin.jvm.internal.o.o("sendingHintTv");
                throw null;
            }
            textView13.setVisibility(8);
            ViewGroup viewGroup17 = chattingSendDataToDeviceUI.f186614u;
            if (viewGroup17 == null) {
                kotlin.jvm.internal.o.o("sendingIvLayout");
                throw null;
            }
            viewGroup17.setVisibility(8);
            ImageView imageView10 = chattingSendDataToDeviceUI.f186608r;
            if (imageView10 != null) {
                imageView10.setVisibility(8);
                return;
            } else {
                kotlin.jvm.internal.o.o("sendingStatusIv");
                throw null;
            }
        }
        if (kotlin.jvm.internal.o.b(newSendState, chattingSendDataToDeviceUI.B1)) {
            ViewGroup viewGroup18 = chattingSendDataToDeviceUI.f186602o;
            if (viewGroup18 == null) {
                kotlin.jvm.internal.o.o("otherDeviceLayout");
                throw null;
            }
            T6(chattingSendDataToDeviceUI, viewGroup18, 8, 0L, 2, null);
            ViewGroup viewGroup19 = chattingSendDataToDeviceUI.f186595f;
            if (viewGroup19 == null) {
                kotlin.jvm.internal.o.o("deviceMainLayout");
                throw null;
            }
            T6(chattingSendDataToDeviceUI, viewGroup19, 8, 0L, 2, null);
            ViewGroup viewGroup20 = chattingSendDataToDeviceUI.f186603p;
            if (viewGroup20 == null) {
                kotlin.jvm.internal.o.o("sendingDeviceLayout");
                throw null;
            }
            T6(chattingSendDataToDeviceUI, viewGroup20, 0, 0L, 2, null);
            ViewGroup viewGroup21 = chattingSendDataToDeviceUI.f186614u;
            if (viewGroup21 == null) {
                kotlin.jvm.internal.o.o("sendingIvLayout");
                throw null;
            }
            viewGroup21.setVisibility(0);
            ImageView imageView11 = chattingSendDataToDeviceUI.f186608r;
            if (imageView11 == null) {
                kotlin.jvm.internal.o.o("sendingStatusIv");
                throw null;
            }
            imageView11.setVisibility(0);
            Button button8 = chattingSendDataToDeviceUI.B;
            if (button8 == null) {
                kotlin.jvm.internal.o.o("sendingConfirmBtn");
                throw null;
            }
            button8.setVisibility(0);
            ViewGroup viewGroup22 = chattingSendDataToDeviceUI.f186616v;
            if (viewGroup22 == null) {
                kotlin.jvm.internal.o.o("sendingStatusTvContainer");
                throw null;
            }
            viewGroup22.setVisibility(0);
            TextView textView14 = chattingSendDataToDeviceUI.f186626z;
            if (textView14 == null) {
                kotlin.jvm.internal.o.o("sendingStatusTv");
                throw null;
            }
            textView14.setVisibility(0);
            Button button9 = chattingSendDataToDeviceUI.C;
            if (button9 == null) {
                kotlin.jvm.internal.o.o("sendingFinishBtn");
                throw null;
            }
            button9.setVisibility(0);
            if (chattingSendDataToDeviceUI.f186624y0 != null || z44Var == null) {
                TextView textView15 = chattingSendDataToDeviceUI.f186626z;
                if (textView15 == null) {
                    kotlin.jvm.internal.o.o("sendingStatusTv");
                    throw null;
                }
                textView15.setText(R.string.f46857b64);
            } else {
                TextView textView16 = chattingSendDataToDeviceUI.f186626z;
                if (textView16 == null) {
                    kotlin.jvm.internal.o.o("sendingStatusTv");
                    throw null;
                }
                textView16.setText(z44Var.f415732d);
                String subtitle_wording2 = z44Var.f415733e;
                kotlin.jvm.internal.o.f(subtitle_wording2, "subtitle_wording");
                if (!wk5.n0.K(subtitle_wording2)) {
                    TextView textView17 = chattingSendDataToDeviceUI.A;
                    if (textView17 == null) {
                        kotlin.jvm.internal.o.o("sendingHintTv");
                        throw null;
                    }
                    textView17.setText(z44Var.f415733e);
                    TextView textView18 = chattingSendDataToDeviceUI.A;
                    if (textView18 == null) {
                        kotlin.jvm.internal.o.o("sendingHintTv");
                        throw null;
                    }
                    textView18.setVisibility(0);
                }
            }
            if (chattingSendDataToDeviceUI.f186607q1 != null) {
                ViewGroup viewGroup23 = chattingSendDataToDeviceUI.f186618w;
                if (viewGroup23 == null) {
                    kotlin.jvm.internal.o.o("sendingSsvContainer");
                    throw null;
                }
                viewGroup23.setVisibility(0);
                TextView textView19 = chattingSendDataToDeviceUI.f186623y;
                if (textView19 == null) {
                    kotlin.jvm.internal.o.o("sendingSsvTv");
                    throw null;
                }
                qh5 qh5Var = chattingSendDataToDeviceUI.f186607q1;
                textView19.setText(qh5Var != null ? qh5Var.f408276d : null);
                vu0.a aVarB2 = vu0.a.b();
                qh5 qh5Var2 = chattingSendDataToDeviceUI.f186607q1;
                String str7 = qh5Var2 != null ? qh5Var2.f408280h : null;
                ImageView imageView12 = chattingSendDataToDeviceUI.f186620x;
                if (imageView12 == null) {
                    kotlin.jvm.internal.o.o("sendingSsvIv");
                    throw null;
                }
                aVarB2.h(str7, imageView12, new wu0.f().a());
                Button button10 = chattingSendDataToDeviceUI.C;
                if (button10 == null) {
                    kotlin.jvm.internal.o.o("sendingFinishBtn");
                    throw null;
                }
                button10.setText(R.string.f46425vi);
            } else if (chattingSendDataToDeviceUI.f186624y0 != null) {
                Button button11 = chattingSendDataToDeviceUI.C;
                if (button11 == null) {
                    kotlin.jvm.internal.o.o("sendingFinishBtn");
                    throw null;
                }
                button11.setText(R.string.fs9);
                TextView textView20 = chattingSendDataToDeviceUI.A;
                if (textView20 == null) {
                    kotlin.jvm.internal.o.o("sendingHintTv");
                    throw null;
                }
                textView20.setVisibility(0);
                TextView textView21 = chattingSendDataToDeviceUI.A;
                if (textView21 == null) {
                    kotlin.jvm.internal.o.o("sendingHintTv");
                    throw null;
                }
                String string2 = chattingSendDataToDeviceUI.getContext().getString(R.string.c4x);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                Object[] objArr2 = new Object[1];
                String str8 = networkDeviceInfo.f62745f;
                objArr2[0] = str8 == null || str8.length() == 0 ? chattingSendDataToDeviceUI.getContext().getString(R.string.c3_) : networkDeviceInfo.f62745f;
                String str9 = String.format(string2, Arrays.copyOf(objArr2, 1));
                kotlin.jvm.internal.o.f(str9, "format(...)");
                textView21.setText(str9);
            } else {
                Button button12 = chattingSendDataToDeviceUI.C;
                if (button12 == null) {
                    kotlin.jvm.internal.o.o("sendingFinishBtn");
                    throw null;
                }
                button12.setText(R.string.f46425vi);
            }
            Button button13 = chattingSendDataToDeviceUI.B;
            if (button13 == null) {
                kotlin.jvm.internal.o.o("sendingConfirmBtn");
                throw null;
            }
            button13.setVisibility(8);
            TextView textView22 = chattingSendDataToDeviceUI.D;
            if (textView22 == null) {
                kotlin.jvm.internal.o.o("sendingSettingTv");
                throw null;
            }
            textView22.setVisibility(8);
            ViewGroup viewGroup24 = chattingSendDataToDeviceUI.f186612t;
            if (viewGroup24 == null) {
                kotlin.jvm.internal.o.o("sendingCurLayout");
                throw null;
            }
            viewGroup24.setVisibility(8);
            ProgressBar progressBar4 = chattingSendDataToDeviceUI.E;
            if (progressBar4 == null) {
                kotlin.jvm.internal.o.o("sendingProgress");
                throw null;
            }
            progressBar4.setVisibility(8);
            ImageView imageView13 = chattingSendDataToDeviceUI.f186606q;
            if (imageView13 == null) {
                kotlin.jvm.internal.o.o("sendingBackIv");
                throw null;
            }
            imageView13.setVisibility(8);
            ImageView imageView14 = chattingSendDataToDeviceUI.f186608r;
            if (imageView14 == null) {
                kotlin.jvm.internal.o.o("sendingStatusIv");
                throw null;
            }
            imageView14.setImageResource(R.raw.exdevice_send_success);
            com.tencent.mm.ui.widget.dialog.r1 r1Var = chattingSendDataToDeviceUI.I;
            if (r1Var == null || (g0Var = r1Var.f198589c) == null) {
                return;
            }
            String string3 = g0Var.getContext().getString(R.string.c4w);
            kotlin.jvm.internal.o.f(string3, "getString(...)");
            String str10 = String.format(string3, Arrays.copyOf(new Object[]{chattingSendDataToDeviceUI.K6()}, 1));
            kotlin.jvm.internal.o.f(str10, "format(...)");
            g0Var.s(str10);
            g0Var.k(-2, false);
            g0Var.x(chattingSendDataToDeviceUI.getString(R.string.f46478x1), true, new p7(chattingSendDataToDeviceUI));
        }
    }

    public static void T6(ChattingSendDataToDeviceUI chattingSendDataToDeviceUI, View view, int i16, long j16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: slideVisibility");
        }
        if ((i17 & 2) != 0) {
            j16 = 300;
        }
        chattingSendDataToDeviceUI.getClass();
        kotlin.jvm.internal.o.g(view, "<this>");
        if (i16 == view.getVisibility()) {
            return;
        }
        if (i16 == 8) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/ChattingSendDataToDeviceUI", "slideVisibility", "(Landroid/view/View;IJ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/ChattingSendDataToDeviceUI", "slideVisibility", "(Landroid/view/View;IJ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        Slide slide = new Slide(80);
        slide.f8065f = j16;
        slide.c(view);
        ViewParent parent = view.getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        n5.g1.a((ViewGroup) parent, slide);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(i16));
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/ui/chatting/ChattingSendDataToDeviceUI", "slideVisibility", "(Landroid/view/View;IJ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/chatting/ChattingSendDataToDeviceUI", "slideVisibility", "(Landroid/view/View;IJ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final String K6() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f186594e, "hwDeviceMsgType: " + this.f186619w1, null);
        switch (this.f186619w1) {
            case 1:
                String string = getContext().getString(R.string.f46380u6);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                return string;
            case 2:
                String string2 = getContext().getString(R.string.ggf);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                return string2;
            case 3:
                String string3 = getContext().getString(R.string.lax);
                kotlin.jvm.internal.o.f(string3, "getString(...)");
                return string3;
            case 4:
                String string4 = getContext().getString(R.string.f46371tx);
                kotlin.jvm.internal.o.f(string4, "getString(...)");
                return string4;
            case 5:
                String string5 = getContext().getString(R.string.c5j);
                kotlin.jvm.internal.o.f(string5, "getString(...)");
                return string5;
            case 6:
                String string6 = getContext().getString(R.string.f46395ul);
                kotlin.jvm.internal.o.f(string6, "getString(...)");
                return string6;
            default:
                String string7 = getContext().getString(R.string.f46371tx);
                kotlin.jvm.internal.o.f(string7, "getString(...)");
                return string7;
        }
    }

    public final boolean L6(NetworkDeviceInfo networkDeviceInfo) {
        LinkedList linkedList;
        String strJ = this.f186621x0;
        long j16 = this.U;
        String str = this.f186594e;
        boolean zN2 = false;
        if (j16 == -1 && strJ == null) {
            com.tencent.mm.sdk.platformtools.m2.e(str, "isNeedToShowNormal null", null);
            return false;
        }
        com.tencent.mm.storage.i8 i8Var = this.W;
        if (i8Var == null) {
            i8Var = null;
        }
        String str2 = networkDeviceInfo.f62747h;
        boolean z16 = networkDeviceInfo.f62751o;
        if ((!z16 && str2 == null) || (z16 && ((linkedList = networkDeviceInfo.f62753q) == null || linkedList.isEmpty()))) {
            com.tencent.mm.sdk.platformtools.m2.e(str, "isNeedToShowNormal " + networkDeviceInfo, null);
            return false;
        }
        if (i8Var != null && i8Var.getMsgId() != 0) {
            zN2 = i8Var.n2();
            this.V = i8Var.getType();
            strJ = i8Var.j();
        } else if (this.f186621x0 == null) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "isNeedToShowNormal: " + com.tencent.mm.sdk.platformtools.x8.G1(strJ) + ' ' + zN2, null);
        return nb.f189799a.b(this.V, i8Var, strJ, networkDeviceInfo);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean M6(com.tencent.mm.feature.exdevice.NetworkDeviceInfo r8, java.lang.String r9) {
        /*
            r7 = this;
            r0 = 0
            if (r9 != 0) goto L4
            return r0
        L4:
            com.tencent.mm.autogen.events.GetSnsTimeLineObjectEvent r1 = new com.tencent.mm.autogen.events.GetSnsTimeLineObjectEvent
            r1.<init>()
            dl.qg r2 = r1.f51761g
            r2.f213915a = r9
            r1.e()
            dl.rg r9 = r1.f51762h
            com.tencent.mm.protocal.protobuf.TimeLineObject r9 = r9.f213993a
            wq4.r50 r1 = r9.ContentObj
            int r1 = r1.f408747e
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r3 = r7.f186594e
            java.lang.String r4 = "isNeedToShowSnsInfo contentStyle %d"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r2)
            java.lang.String r2 = r8.f62747h
            if (r2 != 0) goto L32
            r8 = 0
            java.lang.String r9 = "ability is null"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r9, r8)
            return r0
        L32:
            r3 = 1
            if (r1 == r3) goto L7b
            r4 = 15
            if (r1 == r4) goto L71
            r4 = 42
            if (r1 == r4) goto L67
            r4 = 54
            if (r1 == r4) goto L7b
            r4 = 3
            java.lang.String r5 = "Url"
            com.tencent.mm.ui.chatting.nb r6 = com.tencent.mm.ui.chatting.nb.f189799a
            if (r1 == r4) goto L5b
            r4 = 4
            if (r1 == r4) goto L67
            r2 = 5
            if (r1 == r2) goto L4f
            goto L85
        L4f:
            wq4.r50 r9 = r9.ContentObj
            java.lang.String r9 = r9.f408749g
            kotlin.jvm.internal.o.f(r9, r5)
            boolean r0 = r6.a(r9, r8)
            goto L85
        L5b:
            wq4.r50 r9 = r9.ContentObj
            java.lang.String r9 = r9.f408749g
            kotlin.jvm.internal.o.f(r9, r5)
            boolean r0 = r6.a(r9, r8)
            goto L85
        L67:
            java.lang.String r8 = "wxmsg_music"
            boolean r8 = wk5.n0.y(r2, r8, r0)
            if (r8 == 0) goto L85
            goto L84
        L71:
            java.lang.String r8 = "wxmsg_video"
            boolean r8 = wk5.n0.y(r2, r8, r0)
            if (r8 == 0) goto L85
            goto L84
        L7b:
            java.lang.String r8 = "wxmsg_image"
            boolean r8 = wk5.n0.y(r2, r8, r0)
            if (r8 == 0) goto L85
        L84:
            r0 = r3
        L85:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.ChattingSendDataToDeviceUI.M6(com.tencent.mm.feature.exdevice.NetworkDeviceInfo, java.lang.String):boolean");
    }

    public final void N6(NetworkDeviceInfo item) {
        kotlin.jvm.internal.o.g(item, "item");
        StringBuilder sb6 = new StringBuilder("onDeviceClick ");
        sb6.append(this.f186615u1 != null);
        com.tencent.mm.sdk.platformtools.m2.j(this.f186594e, sb6.toString(), null);
        this.f186613t1 = true;
        if (this.f186615u1 != null) {
            return;
        }
        this.f186615u1 = item;
        S6(this, this.A1, null, null, null, 8, null);
    }

    public final void O6() {
        ViewGroup viewGroup = this.f186595f;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("deviceMainLayout");
            throw null;
        }
        T6(this, viewGroup, 8, 0L, 2, null);
        ViewGroup viewGroup2 = this.f186602o;
        if (viewGroup2 != null) {
            T6(this, viewGroup2, 0, 0L, 2, null);
        } else {
            kotlin.jvm.internal.o.o("otherDeviceLayout");
            throw null;
        }
    }

    public final void P6(int i16) {
        rn0.q qVarU;
        String str = "";
        if (this.N) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13197, Integer.valueOf(i16), Integer.valueOf(this.f186619w1), "", 2, Integer.valueOf(this.f186617v1));
            return;
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[5];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Integer.valueOf(this.f186619w1);
        com.tencent.mm.storage.i8 i8VarN = sn0.g0.U0.n(this.f186599l1, this.U);
        if (i8VarN != null && i8VarN.getMsgId() != 0) {
            String strJ = i8VarN.j();
            if (i8VarN.getType() == 49 && (qVarU = rn0.q.u(strJ)) != null && qVarU.f347435i == 6) {
                str = qVarU.f347455n;
            }
        }
        objArr[2] = str;
        objArr[3] = 1;
        objArr[4] = Integer.valueOf(this.f186617v1);
        g0Var.c(13197, objArr);
    }

    public final void Q6() {
        View view = this.f186598i;
        if (view == null) {
            kotlin.jvm.internal.o.o("nearbyBtn");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        if (this.S.isEmpty() && this.R.isEmpty()) {
            layoutParams2.topMargin = s65.x.a(this, 40.0f);
            layoutParams2.bottomMargin = s65.x.a(this, 59.0f);
        } else {
            layoutParams2.topMargin = s65.x.a(this, 24.0f);
            layoutParams2.bottomMargin = s65.x.a(this, 30.0f);
        }
        View view2 = this.f186598i;
        if (view2 != null) {
            view2.setLayoutParams(layoutParams2);
        } else {
            kotlin.jvm.internal.o.o("nearbyBtn");
            throw null;
        }
    }

    public void R6() {
        NetworkDeviceInfo networkDeviceInfo = this.f186615u1;
        if (networkDeviceInfo != null) {
            networkDeviceInfo.f62749m = this.f186627z1;
        }
        this.f186615u1 = null;
        ViewGroup viewGroup = this.f186602o;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("otherDeviceLayout");
            throw null;
        }
        T6(this, viewGroup, 8, 0L, 2, null);
        ViewGroup viewGroup2 = this.f186603p;
        if (viewGroup2 == null) {
            kotlin.jvm.internal.o.o("sendingDeviceLayout");
            throw null;
        }
        T6(this, viewGroup2, 8, 0L, 2, null);
        if (this.P) {
            return;
        }
        ViewGroup viewGroup3 = this.f186595f;
        if (viewGroup3 != null) {
            T6(this, viewGroup3, 0, 0L, 2, null);
        } else {
            kotlin.jvm.internal.o.o("deviceMainLayout");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.f34573p, R.anim.f34567j);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44705y3;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (isFinishing()) {
            return;
        }
        ViewGroup viewGroup = this.f186603p;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("sendingDeviceLayout");
            throw null;
        }
        if (viewGroup.getVisibility() == 0) {
            NetworkDeviceInfo networkDeviceInfo = this.f186615u1;
            if (networkDeviceInfo == null || kotlin.jvm.internal.o.b(networkDeviceInfo.f62749m, this.A1) || kotlin.jvm.internal.o.b(networkDeviceInfo.f62749m, this.C1)) {
                R6();
            } else if (kotlin.jvm.internal.o.b(networkDeviceInfo.f62749m, this.D1)) {
                ExDeviceCheckNetworkDeviceUploadCdnEvent exDeviceCheckNetworkDeviceUploadCdnEvent = new ExDeviceCheckNetworkDeviceUploadCdnEvent();
                dl.j5 j5Var = exDeviceCheckNetworkDeviceUploadCdnEvent.f51469g;
                j5Var.getClass();
                j5Var.f213260b = networkDeviceInfo.f62751o;
                j5Var.f213259a = this.U;
                exDeviceCheckNetworkDeviceUploadCdnEvent.e();
                boolean z16 = exDeviceCheckNetworkDeviceUploadCdnEvent.f51470h.f213384a;
                String str = this.f186594e;
                if (z16) {
                    com.tencent.mm.sdk.platformtools.m2.j(str, "upload dialog", null);
                    if (this.I == null && this.f186593J == null) {
                        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(this);
                        this.I = r1Var;
                        r1Var.g(getString(R.string.f46853b60));
                        r1Var.j(getString(R.string.f46854b61));
                        r1Var.n(getString(R.string.f46855b62));
                        r1Var.a(false);
                        r1Var.b(new q7(this));
                        r1Var.o();
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j(str, "quit dialog", null);
                    if (this.I == null && this.f186593J == null) {
                        com.tencent.mm.ui.widget.dialog.r1 r1Var2 = new com.tencent.mm.ui.widget.dialog.r1(this);
                        this.f186593J = r1Var2;
                        r1Var2.g(getString(R.string.c2n));
                        r1Var2.j(getString(R.string.c3y));
                        r1Var2.n(getString(R.string.b9a));
                        r1Var2.a(false);
                        r1Var2.b(new o7(this));
                        r1Var2.o();
                    }
                }
            } else {
                finish();
            }
        } else {
            ViewGroup viewGroup2 = this.f186602o;
            if (viewGroup2 == null) {
                kotlin.jvm.internal.o.o("otherDeviceLayout");
                throw null;
            }
            if (viewGroup2.getVisibility() == 0) {
                R6();
            }
        }
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        com.tencent.mm.sdk.platformtools.m2.j(this.f186594e, "config change", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:246:0x0931  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x09ae  */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r25) {
        /*
            Method dump skipped, instructions count: 2656
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.ChattingSendDataToDeviceUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        String str = this.f186594e;
        com.tencent.mm.sdk.platformtools.m2.j(str, "onDestroy", null);
        NetworkDeviceInfo networkDeviceInfo = this.f186615u1;
        String str2 = networkDeviceInfo != null ? networkDeviceInfo.f62743d : null;
        if (str2 != null) {
            ExDeviceCancelNetworkDeviceTaskEvent exDeviceCancelNetworkDeviceTaskEvent = new ExDeviceCancelNetworkDeviceTaskEvent();
            exDeviceCancelNetworkDeviceTaskEvent.f51462g.f212465a = str2;
            exDeviceCancelNetworkDeviceTaskEvent.e();
        }
        if (this.f186622x1) {
            if (!this.f186613t1) {
                P6(2);
            }
            this.K1.dead();
            this.L1.dead();
            ExDeviceStopScanNetworkDeviceEvent exDeviceStopScanNetworkDeviceEvent = new ExDeviceStopScanNetworkDeviceEvent();
            exDeviceStopScanNetworkDeviceEvent.e();
            if (exDeviceStopScanNetworkDeviceEvent.f51530g.f214077a) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "Stop scan Network success!", null);
            }
        }
    }
}
