package com.tencent.mm.plugin.rtos.ui;

import android.app.ProgressDialog;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Message;
import android.text.SpannableString;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.RtosCancelLoginEvent;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.ui.widget.loading.MMProgressLoading;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import gl.d4;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mm3.e;
import mm3.f;
import pm3.d;
import qm3.b;
import rg0.j1;
import rm3.n;
import sm3.l;
import tw4.a;
import um3.a0;
import um3.c0;
import um3.g0;
import um3.h;
import um3.h0;
import um3.i;
import um3.k0;
import um3.l0;
import um3.m;
import um3.m0;
import um3.o0;
import um3.s;
import um3.t;
import um3.u;
import um3.v;
import um3.w;
import um3.x;
import um3.y;
import um3.z;
import wk5.c;
import wk5.i0;
import wq4.z73;

@a(3)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/rtos/ui/RtosWatchLoginUI;", "Lcom/tencent/mm/ui/MMActivity;", "Lcom/tencent/mm/modelbase/u0;", "<init>", "()V", "feature-exdevice_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class RtosWatchLoginUI extends MMActivity implements u0 {

    /* renamed from: J, reason: collision with root package name */
    public static final /* synthetic */ int f149253J = 0;
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public final IListener G;
    public final f H;
    public final q3 I;

    /* renamed from: e, reason: collision with root package name */
    public Button f149254e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f149255f;

    /* renamed from: g, reason: collision with root package name */
    public WeImageView f149256g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f149257h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f149258i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f149259m;

    /* renamed from: n, reason: collision with root package name */
    public ProgressBar f149260n;

    /* renamed from: o, reason: collision with root package name */
    public MMProgressLoading f149261o;

    /* renamed from: p, reason: collision with root package name */
    public WeImageView f149262p;

    /* renamed from: q, reason: collision with root package name */
    public LinearLayout f149263q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f149264r;

    /* renamed from: s, reason: collision with root package name */
    public ProgressDialog f149265s;

    /* renamed from: t, reason: collision with root package name */
    public String f149266t;

    /* renamed from: u, reason: collision with root package name */
    public String f149267u;

    /* renamed from: v, reason: collision with root package name */
    public String f149268v;

    /* renamed from: w, reason: collision with root package name */
    public String f149269w;

    /* renamed from: x, reason: collision with root package name */
    public String f149270x;

    /* renamed from: y, reason: collision with root package name */
    public final b f149271y = new b();

    /* renamed from: z, reason: collision with root package name */
    public int f149272z;

    public RtosWatchLoginUI() {
        final b0 b0Var = b0.f50648d;
        this.G = new IListener<RtosCancelLoginEvent>(b0Var) { // from class: com.tencent.mm.plugin.rtos.ui.RtosWatchLoginUI$rtosCancelLoginEventListener$1
            {
                this.__eventId = 353192129;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                RtosCancelLoginEvent event = (RtosCancelLoginEvent) iEvent;
                o.g(event, "event");
                m2.j("MicroMsg.Rtos.RtosWatchLoginUI", "callback rtos cancel login event.", null);
                RtosWatchLoginUI rtosWatchLoginUI = this.f149273d;
                rtosWatchLoginUI.I.sendEmptyMessage(1008);
                rtosWatchLoginUI.I.postUI(new g0(rtosWatchLoginUI));
                rtosWatchLoginUI.M6();
                return true;
            }
        };
        this.H = new c0(this);
        this.I = new q3(new s(this));
    }

    public static final void K6(RtosWatchLoginUI rtosWatchLoginUI) throws Throwable {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        SharedPreferences.Editor editorPutString2;
        rtosWatchLoginUI.getClass();
        e eVar = (e) n0.c(e.class);
        String str = rtosWatchLoginUI.f149266t;
        String strK = j1.b().k();
        l lVar = (l) eVar;
        lVar.getClass();
        m2.j("MicroMsg.Rtos.RtosServiceImpl", "saveRtosBindInfo mac:%s username:%s", str, strK);
        SharedPreferences sharedPreferences = lVar.f357506d;
        if (sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null && (editorPutString = editorEdit.putString(TPDownloadProxyEnum.USER_MAC, str)) != null && (editorPutString2 = editorPutString.putString(d4.COL_USERNAME, strK)) != null) {
            editorPutString2.commit();
        }
        lVar.f357507e = str;
        lVar.f357508f = strK;
        b bVar = rtosWatchLoginUI.f149271y;
        bVar.f338139d = 1;
        ((l) ((e) n0.c(e.class))).sa(bVar);
        ((l) ((e) n0.c(e.class))).ya();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1904, 1);
        q3 q3Var = rtosWatchLoginUI.I;
        q3Var.postUI(new t(rtosWatchLoginUI));
        q3Var.postUI(new h0(rtosWatchLoginUI));
        q3Var.postUIDelayed(new w(rtosWatchLoginUI), 2000L);
    }

    public static final void L6(RtosWatchLoginUI rtosWatchLoginUI, h hVar, int i16) {
        rtosWatchLoginUI.getClass();
        m2.j("MicroMsg.Rtos.RtosWatchLoginUI", "switchStatusView status: " + hVar, null);
        switch (hVar.ordinal()) {
            case 0:
                WeImageView weImageView = rtosWatchLoginUI.f149256g;
                if (weImageView != null) {
                    weImageView.setVisibility(8);
                }
                MMProgressLoading mMProgressLoading = rtosWatchLoginUI.f149261o;
                if (mMProgressLoading != null) {
                    mMProgressLoading.setVisibility(0);
                }
                ProgressBar progressBar = rtosWatchLoginUI.f149260n;
                if (progressBar != null) {
                    progressBar.setVisibility(8);
                }
                Button button = rtosWatchLoginUI.f149254e;
                if (button != null) {
                    button.setVisibility(4);
                }
                rtosWatchLoginUI.B = false;
                rtosWatchLoginUI.P6();
                TextView textView = rtosWatchLoginUI.f149258i;
                if (textView != null) {
                    textView.setText(R.string.l3o);
                }
                LinearLayout linearLayout = rtosWatchLoginUI.f149263q;
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                    break;
                }
                break;
            case 1:
                WeImageView weImageView2 = rtosWatchLoginUI.f149256g;
                if (weImageView2 != null) {
                    weImageView2.setVisibility(8);
                }
                MMProgressLoading mMProgressLoading2 = rtosWatchLoginUI.f149261o;
                if (mMProgressLoading2 != null) {
                    mMProgressLoading2.setVisibility(8);
                }
                ProgressBar progressBar2 = rtosWatchLoginUI.f149260n;
                if (progressBar2 != null) {
                    progressBar2.setVisibility(8);
                }
                WeImageView weImageView3 = rtosWatchLoginUI.f149262p;
                if (weImageView3 != null) {
                    weImageView3.setVisibility(0);
                }
                Button button2 = rtosWatchLoginUI.f149254e;
                if (button2 != null) {
                    button2.setVisibility(8);
                }
                rtosWatchLoginUI.B = false;
                rtosWatchLoginUI.P6();
                TextView textView2 = rtosWatchLoginUI.f149258i;
                if (textView2 != null) {
                    textView2.setText(R.string.l3a);
                }
                TextView textView3 = rtosWatchLoginUI.f149255f;
                if (textView3 != null) {
                    textView3.setText(R.string.f48130fz1);
                }
                TextView textView4 = rtosWatchLoginUI.f149255f;
                if (textView4 != null) {
                    textView4.setTextAppearance(R.style.f49881kz);
                }
                TextView textView5 = rtosWatchLoginUI.f149255f;
                if (textView5 != null) {
                    textView5.setBackgroundResource(R.drawable.f37871jy);
                }
                TextView textView6 = rtosWatchLoginUI.f149255f;
                if (textView6 != null) {
                    textView6.setOnClickListener(new k0(rtosWatchLoginUI));
                }
                LinearLayout linearLayout2 = rtosWatchLoginUI.f149263q;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(8);
                    break;
                }
                break;
            case 2:
                WeImageView weImageView4 = rtosWatchLoginUI.f149256g;
                if (weImageView4 != null) {
                    weImageView4.setVisibility(8);
                }
                MMProgressLoading mMProgressLoading3 = rtosWatchLoginUI.f149261o;
                if (mMProgressLoading3 != null) {
                    mMProgressLoading3.setVisibility(8);
                }
                ProgressBar progressBar3 = rtosWatchLoginUI.f149260n;
                if (progressBar3 != null) {
                    progressBar3.setVisibility(0);
                }
                Button button3 = rtosWatchLoginUI.f149254e;
                if (button3 != null) {
                    button3.setVisibility(4);
                }
                rtosWatchLoginUI.B = false;
                rtosWatchLoginUI.P6();
                TextView textView7 = rtosWatchLoginUI.f149258i;
                if (textView7 != null) {
                    textView7.setText(R.string.l39);
                }
                LinearLayout linearLayout3 = rtosWatchLoginUI.f149263q;
                if (linearLayout3 != null) {
                    linearLayout3.setVisibility(8);
                    break;
                }
                break;
            case 3:
                WeImageView weImageView5 = rtosWatchLoginUI.f149256g;
                if (weImageView5 != null) {
                    weImageView5.setVisibility(8);
                }
                MMProgressLoading mMProgressLoading4 = rtosWatchLoginUI.f149261o;
                if (mMProgressLoading4 != null) {
                    mMProgressLoading4.setVisibility(8);
                }
                ProgressBar progressBar4 = rtosWatchLoginUI.f149260n;
                if (progressBar4 != null) {
                    progressBar4.setVisibility(8);
                }
                WeImageView weImageView6 = rtosWatchLoginUI.f149262p;
                if (weImageView6 != null) {
                    weImageView6.setVisibility(0);
                }
                if (rtosWatchLoginUI.F && i16 == 19) {
                    Button button4 = rtosWatchLoginUI.f149254e;
                    if (button4 != null) {
                        button4.setVisibility(0);
                    }
                    rtosWatchLoginUI.B = true;
                    Button button5 = rtosWatchLoginUI.f149254e;
                    if (button5 != null) {
                        button5.setText(R.string.f49377n31);
                    }
                    Button button6 = rtosWatchLoginUI.f149254e;
                    if (button6 != null) {
                        button6.setOnClickListener(new l0(rtosWatchLoginUI));
                    }
                } else {
                    Button button7 = rtosWatchLoginUI.f149254e;
                    if (button7 != null) {
                        button7.setVisibility(8);
                    }
                    rtosWatchLoginUI.B = false;
                }
                rtosWatchLoginUI.P6();
                TextView textView8 = rtosWatchLoginUI.f149258i;
                if (textView8 != null) {
                    textView8.setText(R.string.l3g);
                }
                TextView textView9 = rtosWatchLoginUI.f149255f;
                if (textView9 != null) {
                    textView9.setText(R.string.f48130fz1);
                }
                TextView textView10 = rtosWatchLoginUI.f149255f;
                if (textView10 != null) {
                    textView10.setTextAppearance(R.style.f49881kz);
                }
                TextView textView11 = rtosWatchLoginUI.f149255f;
                if (textView11 != null) {
                    textView11.setBackgroundResource(R.drawable.f37871jy);
                }
                TextView textView12 = rtosWatchLoginUI.f149255f;
                if (textView12 != null) {
                    textView12.setOnClickListener(new m0(rtosWatchLoginUI));
                }
                if (i16 == 9) {
                    TextView textView13 = rtosWatchLoginUI.f149258i;
                    if (textView13 != null) {
                        textView13.setText(R.string.l3l);
                    }
                } else if (i16 == 11) {
                    TextView textView14 = rtosWatchLoginUI.f149258i;
                    if (textView14 != null) {
                        textView14.setText(R.string.l3h);
                    }
                } else if (i16 == 19) {
                    TextView textView15 = rtosWatchLoginUI.f149258i;
                    if (textView15 != null) {
                        textView15.setText(R.string.n2z);
                    }
                } else if (i16 == 13) {
                    TextView textView16 = rtosWatchLoginUI.f149258i;
                    if (textView16 != null) {
                        textView16.setText(R.string.l38);
                    }
                } else if (i16 != 14) {
                    TextView textView17 = rtosWatchLoginUI.f149258i;
                    if (textView17 != null) {
                        textView17.setText(R.string.l3g);
                    }
                } else {
                    TextView textView18 = rtosWatchLoginUI.f149258i;
                    if (textView18 != null) {
                        textView18.setText(R.string.l3k);
                    }
                }
                LinearLayout linearLayout4 = rtosWatchLoginUI.f149263q;
                if (linearLayout4 != null) {
                    linearLayout4.setVisibility(8);
                    break;
                }
                break;
            case 4:
                WeImageView weImageView7 = rtosWatchLoginUI.f149256g;
                if (weImageView7 != null) {
                    weImageView7.setVisibility(0);
                }
                MMProgressLoading mMProgressLoading5 = rtosWatchLoginUI.f149261o;
                if (mMProgressLoading5 != null) {
                    mMProgressLoading5.setVisibility(8);
                }
                ProgressBar progressBar5 = rtosWatchLoginUI.f149260n;
                if (progressBar5 != null) {
                    progressBar5.setVisibility(8);
                }
                if (rtosWatchLoginUI.F) {
                    Button button8 = rtosWatchLoginUI.f149254e;
                    if (button8 != null) {
                        button8.setVisibility(8);
                    }
                } else {
                    Button button9 = rtosWatchLoginUI.f149254e;
                    if (button9 != null) {
                        button9.setVisibility(0);
                    }
                }
                rtosWatchLoginUI.B = true;
                rtosWatchLoginUI.P6();
                TextView textView19 = rtosWatchLoginUI.f149258i;
                if (textView19 != null) {
                    textView19.setText(R.string.l3j);
                }
                boolean z16 = rtosWatchLoginUI.A;
                LinearLayout linearLayout5 = rtosWatchLoginUI.f149263q;
                if (!z16) {
                    if (linearLayout5 != null) {
                        linearLayout5.setVisibility(0);
                        break;
                    }
                } else if (linearLayout5 != null) {
                    linearLayout5.setVisibility(8);
                    break;
                }
                break;
            case 5:
                WeImageView weImageView8 = rtosWatchLoginUI.f149256g;
                if (weImageView8 != null) {
                    weImageView8.setVisibility(0);
                }
                MMProgressLoading mMProgressLoading6 = rtosWatchLoginUI.f149261o;
                if (mMProgressLoading6 != null) {
                    mMProgressLoading6.setVisibility(8);
                }
                ProgressBar progressBar6 = rtosWatchLoginUI.f149260n;
                if (progressBar6 != null) {
                    progressBar6.setVisibility(8);
                }
                if (rtosWatchLoginUI.F) {
                    Button button10 = rtosWatchLoginUI.f149254e;
                    if (button10 != null) {
                        button10.setVisibility(8);
                    }
                } else {
                    Button button11 = rtosWatchLoginUI.f149254e;
                    if (button11 != null) {
                        button11.setVisibility(0);
                    }
                }
                rtosWatchLoginUI.B = true;
                rtosWatchLoginUI.P6();
                TextView textView20 = rtosWatchLoginUI.f149258i;
                if (textView20 != null) {
                    textView20.setText(R.string.l3j);
                    break;
                }
                break;
            case 6:
                WeImageView weImageView9 = rtosWatchLoginUI.f149256g;
                if (weImageView9 != null) {
                    weImageView9.setVisibility(0);
                }
                MMProgressLoading mMProgressLoading7 = rtosWatchLoginUI.f149261o;
                if (mMProgressLoading7 != null) {
                    mMProgressLoading7.setVisibility(8);
                }
                ProgressBar progressBar7 = rtosWatchLoginUI.f149260n;
                if (progressBar7 != null) {
                    progressBar7.setVisibility(8);
                }
                Button button12 = rtosWatchLoginUI.f149254e;
                if (button12 != null) {
                    button12.setVisibility(0);
                }
                rtosWatchLoginUI.B = false;
                rtosWatchLoginUI.P6();
                TextView textView21 = rtosWatchLoginUI.f149258i;
                if (textView21 != null) {
                    textView21.setText(R.string.l3j);
                    break;
                }
                break;
        }
    }

    public final void M6() {
        m2.j("MicroMsg.Rtos.RtosWatchLoginUI", "cancelLogin", null);
        this.D = true;
        b bVar = this.f149271y;
        bVar.f338140e = 1;
        ((l) ((e) n0.c(e.class))).sa(bVar);
        if (!this.C) {
            finish();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt(StateEvent.Name.ERROR_CODE, this.f149272z);
        d0.d(z9.f182653e, bundle, om3.l.class, new i(this));
    }

    public final void N6() {
        boolean z16 = false;
        SharedPreferences sharedPreferences = a3.f181960a.getSharedPreferences(a3.e() + "_rtos_account", 0);
        String string = sharedPreferences != null ? sharedPreferences.getString(TPDownloadProxyEnum.USER_MAC, "") : null;
        String string2 = sharedPreferences != null ? sharedPreferences.getString(d4.COL_USERNAME, "") : null;
        m2.j("MicroMsg.Rtos.RtosWatchLoginUI", "checkMac store:" + string + " -- scan: " + this.f149266t + " username:" + string2 + " reconnect:" + this.F, null);
        boolean zK0 = x8.K0(string2);
        f fVar = this.H;
        q3 q3Var = this.I;
        if (zK0 || x8.K0(string)) {
            if (this.F) {
                if (string != null) {
                    if (string.length() == 0) {
                        z16 = true;
                    }
                }
                if (z16) {
                    this.f149272z = 19;
                    Message message = new Message();
                    message.what = 1004;
                    message.arg1 = this.f149272z;
                    q3Var.sendMessage(message);
                    return;
                }
            }
            m2.j("MicroMsg.Rtos.RtosWatchLoginUI", "immediately startRtosService", null);
            ((l) ((e) n0.c(e.class))).Ba(fVar);
            return;
        }
        String str = this.f149266t;
        if (str != null && i0.n(str, string, true)) {
            z16 = true;
        }
        if (!z16) {
            this.f149272z = 11;
            Message message2 = new Message();
            message2.what = 1004;
            message2.arg1 = this.f149272z;
            q3Var.sendMessage(message2);
            return;
        }
        if (this.F) {
            ((l) ((e) n0.c(e.class))).Ba(fVar);
            return;
        }
        q3Var.postUI(new h0(this));
        q3Var.postUI(new um3.l(this));
        int i16 = this.f149272z;
        b bVar = this.f149271y;
        bVar.f338139d = i16;
        ((l) ((e) n0.c(e.class))).sa(bVar);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1904, this.f149272z);
        q3Var.postUIDelayed(new m(this), 2000L);
    }

    public final void O6(int i16, int i17) {
        Bundle bundle = new Bundle();
        bundle.putInt("error_type", i16);
        bundle.putInt(StateEvent.Name.ERROR_CODE, i17);
        d0.f(z9.f182653e, bundle, om3.w.class);
    }

    public final void P6() {
        Button button = this.f149254e;
        if (button == null) {
            return;
        }
        button.setEnabled(this.B && this.A);
    }

    public final void Q6(int i16) {
        m2.j("MicroMsg.Rtos.RtosWatchLoginUI", "updateViewWhenError " + i16, null);
        q3 q3Var = this.I;
        q3Var.postUI(new t(this));
        this.f149271y.f338139d = i16;
        q3Var.postUI(new o0(i16, this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.f34573p, R.anim.f34702dd);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.chd;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        M6();
        super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setActionbarColor(getResources().getColor(R.color.aao));
        setMMTitle(R.string.l3f);
        setBackBtn(new x(this), R.raw.actionbar_icon_close_black);
        this.f149266t = getIntent().getStringExtra(TPDownloadProxyEnum.USER_MAC);
        this.f149267u = getIntent().getStringExtra("native_ver");
        this.f149268v = getIntent().getStringExtra("jsapp_ver");
        this.F = getIntent().getBooleanExtra("reconnect", false);
        this.f149269w = getIntent().getStringExtra("channel_type");
        m2.j("MicroMsg.Rtos.RtosWatchLoginUI", "native_ver:" + this.f149267u + "  jsapp_ver:" + this.f149268v + " channel_type:" + this.f149269w + " reconnect:" + this.F, null);
        Object objM = j1.u().d().m(y2.USERINOF_WATCH_READ_PRIVACY_BOOLEAN_SYNC, Boolean.FALSE);
        o.e(objM, "null cannot be cast to non-null type kotlin.Boolean");
        this.A = ((Boolean) objM).booleanValue();
        this.f149270x = getIntent().getStringExtra("avatar");
        WeImageView weImageView = (WeImageView) findViewById(R.id.nhu);
        this.f149256g = weImageView;
        if (weImageView != null) {
            weImageView.setImageResource(R.raw.rtos_connect_watch);
        }
        this.f149258i = (TextView) findViewById(R.id.f43313ni1);
        this.f149259m = (TextView) findViewById(R.id.nhp);
        this.f149260n = (ProgressBar) findViewById(R.id.nho);
        this.f149261o = (MMProgressLoading) findViewById(R.id.nhr);
        this.f149262p = (WeImageView) findViewById(R.id.nht);
        this.f149263q = (LinearLayout) findViewById(R.id.o2m);
        CheckBox checkBox = (CheckBox) findViewById(R.id.lrt);
        if (checkBox != null) {
            checkBox.setOnCheckedChangeListener(new y(this));
        }
        this.f149264r = (TextView) findViewById(R.id.lrs);
        k2.e();
        String string = getString(R.string.gb7);
        o.f(string, "getString(...)");
        String string2 = getString(R.string.l3d);
        o.f(string2, "getString(...)");
        String string3 = getString(R.string.l37);
        o.f(string3, "getString(...)");
        String string4 = getString(R.string.l3m);
        o.f(string4, "getString(...)");
        String str = string + string2 + string3 + string4;
        com.tencent.mm.pluginsdk.ui.span.s sVar = new com.tencent.mm.pluginsdk.ui.span.s(str, string.length(), string.length() + string2.length());
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        String string5 = j1.u().d().l(274436, "").toString();
        h0Var.f292782d = string5;
        if (x8.K0(string5)) {
            h0Var.f292782d = k2.e();
        }
        if (!x8.K0((String) h0Var.f292782d) && !x8.w0((String) h0Var.f292782d)) {
            h0Var.f292782d = "";
        }
        sVar.f180818f = new u(this, h0Var);
        com.tencent.mm.pluginsdk.ui.span.s sVar2 = new com.tencent.mm.pluginsdk.ui.span.s(str, string.length() + string2.length() + 1, str.length());
        sVar2.f180818f = new v(this, h0Var);
        ArrayList arrayList = new ArrayList();
        arrayList.add(sVar);
        arrayList.add(sVar2);
        if (((x90.u) n0.c(x90.u.class)) != null) {
            TextView textView = this.f149264r;
            o.g(textView, "textView");
            SpannableString spannableString = new SpannableString(str);
            Iterator it = arrayList.iterator();
            int i16 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                com.tencent.mm.pluginsdk.ui.span.s sVar3 = (com.tencent.mm.pluginsdk.ui.span.s) next;
                spannableString.setSpan(new com.tencent.mm.pluginsdk.ui.span.t(i16, sVar3), sVar3.f180814b, sVar3.f180815c, 17);
                i16 = i17;
            }
            textView.setText(spannableString);
            textView.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.v(spannableString, textView));
        }
        this.f149257h = (TextView) findViewById(R.id.kbf);
        Button button = (Button) findViewById(R.id.iol);
        this.f149254e = button;
        if (button != null) {
            button.setOnClickListener(new z(this));
        }
        TextView textView2 = (TextView) findViewById(R.id.b5p);
        this.f149255f = textView2;
        if (textView2 != null) {
            textView2.setOnClickListener(new a0(this));
        }
        this.B = false;
        P6();
        overridePendingTransition(R.anim.f34704df, R.anim.f34573p);
        this.G.alive();
        j1.n().f345592b.a(9076, this);
        this.I.sendEmptyMessage(1001);
        e eVar = (e) n0.c(e.class);
        um3.i0 i0Var = new um3.i0(this);
        l lVar = (l) eVar;
        lVar.getClass();
        n nVar = lVar.f357514o;
        nVar.getClass();
        m2.j("MicroMsg.Rtos.SoResMgr", "manualCheckSoRes", null);
        nVar.f347140b.g(i0Var);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        this.G.dead();
        j1.n().f345592b.s(9076, this);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        o.g(permissions, "permissions");
        o.g(grantResults, "grantResults");
        super.onRequestPermissionsResult(i16, permissions, grantResults);
        m2.j("MicroMsg.Rtos.RtosWatchLoginUI", "onRequestPermissionsResult " + grantResults[0], null);
        if (i16 == 8848) {
            if (grantResults[0] == 0) {
                N6();
                return;
            }
            m2.e("MicroMsg.Rtos.RtosWatchLoginUI", "request bluetooth permission fail", null);
            this.f149272z = 14;
            Message message = new Message();
            message.what = 1004;
            message.arg1 = this.f149272z;
            this.I.sendMessage(message);
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        g gVar;
        if (!(n1Var instanceof d)) {
            m2.j("MicroMsg.Rtos.RtosWatchLoginUI", "onSceneEnd no NetSceneGetIlinkDeviceOauthTicket", null);
            return;
        }
        m2.j("MicroMsg.Rtos.RtosWatchLoginUI", "errType:" + i16 + ", errCode:" + i17 + ", errMsg:" + str, null);
        if (i16 != 0 || i17 != 0) {
            if (i17 == -2047) {
                m2.s("MicroMsg.Rtos.RtosWatchLoginUI", "second device login no allow", null);
                this.f149272z = 15;
                O6(i16, i17);
                Q6(this.f149272z);
                return;
            }
            if (i17 == -2039) {
                m2.s("MicroMsg.Rtos.RtosWatchLoginUI", "license not register", null);
                this.f149272z = 3;
                O6(i16, i17);
                Q6(this.f149272z);
                return;
            }
            m2.s("MicroMsg.Rtos.RtosWatchLoginUI", "Get Ticket Fail", null);
            this.f149272z = 7;
            O6(i16, i17);
            Q6(this.f149272z);
            return;
        }
        d dVar = (d) n1Var;
        if (dVar.K() == null) {
            m2.s("MicroMsg.Rtos.RtosWatchLoginUI", "ticketScene.getResp() == null", null);
            this.f149272z = 7;
            O6(i16, i17);
            Q6(this.f149272z);
            return;
        }
        z73 z73VarK = dVar.K();
        byte[] bArrG = (z73VarK == null || (gVar = z73VarK.f415778d) == null) ? null : gVar.g();
        String str2 = bArrG != null ? new String(bArrG, c.f393260a) : null;
        String strK = j1.b().k();
        m2.j("MicroMsg.Rtos.RtosWatchLoginUI", "rtosLogin " + str2 + ' ' + strK, null);
        if (x8.K0(str2) || x8.K0(strK)) {
            m2.s("MicroMsg.Rtos.RtosWatchLoginUI", "username or ticket is empty", null);
            this.f149272z = 7;
            Q6(7);
        } else {
            Bundle bundle = new Bundle();
            bundle.putString(d4.COL_USERNAME, strK);
            bundle.putString("ticket", str2);
            d0.d(z9.f182653e, bundle, om3.n.class, new um3.b0(this));
        }
    }
}
