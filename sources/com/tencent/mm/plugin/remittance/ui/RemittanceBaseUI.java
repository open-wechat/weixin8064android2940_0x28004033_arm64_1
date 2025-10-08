package com.tencent.mm.plugin.remittance.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.F2fDynamicStartPayEvent;
import com.tencent.mm.autogen.events.F2fPayCheckEvent;
import com.tencent.mm.autogen.events.WalletErrorCodeDialogClickEvent;
import com.tencent.mm.autogen.mmdata.rpt.WCPayLargeAmountTransferReportStruct;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tenpay.android.wechat.MyKeyboardWindow;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import wq4.uy;

@tw4.a(2)
/* loaded from: classes10.dex */
public abstract class RemittanceBaseUI extends WalletBaseUI implements rt.e0 {
    public static final /* synthetic */ int C1 = 0;
    public TextView A;
    public String A1;
    public TextView B;
    public final IListener B1;
    public ScrollView C;
    public LinearLayout D;
    public LinearLayout E;
    public LinearLayout F;
    public TextView G;
    public TextView H;
    public String I;

    /* renamed from: J */
    public String f147812J;
    public String K;
    public String L;
    public boolean M;
    public String N;
    public String P;
    public int Q;
    public String R;
    public String S;
    public String T;
    public int U;
    public int V;
    public String W;
    public String X;
    public final Map Y;
    public String Z;

    /* renamed from: e */
    public ee4.a f147813e;

    /* renamed from: f */
    public double f147814f;

    /* renamed from: g */
    public String f147815g;

    /* renamed from: h */
    public String f147816h;

    /* renamed from: i */
    public String f147817i;

    /* renamed from: l1 */
    public String f147818l1;

    /* renamed from: m */
    public String f147819m;

    /* renamed from: n */
    public int f147820n;

    /* renamed from: o */
    public int f147821o;

    /* renamed from: p */
    public int f147822p;

    /* renamed from: p0 */
    public com.tencent.mm.plugin.remittance.model.q0 f147823p0;

    /* renamed from: p1 */
    public final IListener f147824p1;

    /* renamed from: q */
    public String f147825q;

    /* renamed from: q1 */
    public boolean f147826q1;

    /* renamed from: r */
    public Button f147827r;

    /* renamed from: r1 */
    public boolean f147828r1;

    /* renamed from: s */
    public WalletFormView f147829s;

    /* renamed from: s1 */
    public boolean f147830s1;

    /* renamed from: t */
    public ImageView f147831t;

    /* renamed from: t1 */
    public boolean f147832t1;

    /* renamed from: u */
    public TextView f147833u;

    /* renamed from: u1 */
    public uy f147834u1;

    /* renamed from: v */
    public TextView f147835v;

    /* renamed from: v1 */
    public final IListener f147836v1;

    /* renamed from: w */
    public TextView f147837w;

    /* renamed from: w1 */
    public int f147838w1;

    /* renamed from: x */
    public TextView f147839x;

    /* renamed from: x0 */
    public WCPayLargeAmountTransferReportStruct f147840x0;

    /* renamed from: x1 */
    public double f147841x1;

    /* renamed from: y */
    public TextView f147842y;

    /* renamed from: y0 */
    public boolean f147843y0;

    /* renamed from: y1 */
    public String f147844y1;

    /* renamed from: z */
    public TextView f147845z;

    /* renamed from: z1 */
    public String f147846z1;

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBaseUI$13 */
    public class AnonymousClass13 extends IListener<WalletErrorCodeDialogClickEvent> {
        public AnonymousClass13(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -260010650;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            RemittanceBaseUI remittanceBaseUI = RemittanceBaseUI.this;
            if (com.tencent.mm.sdk.platformtools.x8.D0(remittanceBaseUI.f147823p0.getUri(), ((WalletErrorCodeDialogClickEvent) iEvent).f52295g.f212894a)) {
                if (remittanceBaseUI.f147823p0.T == 1) {
                    remittanceBaseUI.finish();
                }
            }
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBaseUI$29 */
    public class AnonymousClass29 extends IListener<F2fDynamicStartPayEvent> {
        public AnonymousClass29(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1113934945;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            F2fDynamicStartPayEvent f2fDynamicStartPayEvent = (F2fDynamicStartPayEvent) iEvent;
            if (f2fDynamicStartPayEvent.f51570g.f212915c == 1) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15386, 4, 1);
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15386, 5, 1);
            }
            dl.g9 g9Var = f2fDynamicStartPayEvent.f51570g;
            String str = g9Var.f212913a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBaseUI", "receive dynamic req: %s, %s", Integer.valueOf(g9Var.f212915c), str);
            RemittanceBaseUI remittanceBaseUI = RemittanceBaseUI.this;
            if (remittanceBaseUI.f147821o == 33) {
                remittanceBaseUI.Q6(remittanceBaseUI.I, remittanceBaseUI.f147822p, remittanceBaseUI.f147812J, remittanceBaseUI.K, remittanceBaseUI.L, remittanceBaseUI.N, str, f2fDynamicStartPayEvent);
                return false;
            }
            remittanceBaseUI.Q6(remittanceBaseUI.I, remittanceBaseUI.f147822p, remittanceBaseUI.f147812J, remittanceBaseUI.K, remittanceBaseUI.L, null, str, f2fDynamicStartPayEvent);
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBaseUI$32 */
    public class AnonymousClass32 extends IListener<F2fPayCheckEvent> {
        public AnonymousClass32(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1822922800;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            F2fPayCheckEvent f2fPayCheckEvent = (F2fPayCheckEvent) iEvent;
            dl.i9 i9Var = f2fPayCheckEvent.f51572g;
            boolean z16 = i9Var.f213135c;
            RemittanceBaseUI remittanceBaseUI = RemittanceBaseUI.this;
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.f("MicroMsg.RemittanceBaseUI", "F2fPayCheckEvent is from kinda", null);
                dl.i9 i9Var2 = f2fPayCheckEvent.f51572g;
                int i16 = i9Var2.f213136d;
                boolean z17 = true;
                if (i16 == 1) {
                    RemittanceBaseUI.L6(remittanceBaseUI, i9Var2.f213133a, i9Var2.f213134b);
                    if (i9Var2.f213137e == remittanceBaseUI.getContext().hashCode()) {
                        rk3.p.da().ga().d(remittanceBaseUI.Z, remittanceBaseUI.f147815g, "");
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RemittanceBaseUI", "callback to wrong page: %s, %s", Integer.valueOf(i9Var2.f213137e), Integer.valueOf(remittanceBaseUI.getContext().hashCode()));
                    }
                } else if (i16 == 2) {
                    int i17 = remittanceBaseUI.f147820n;
                    if (i17 != 2 && i17 != 5) {
                        z17 = false;
                    }
                    if (com.tencent.mm.sdk.platformtools.x8.K0(remittanceBaseUI.f147815g) || z17) {
                        remittanceBaseUI.finish();
                    } else {
                        Intent intent = new Intent();
                        intent.putExtra("Chat_User", remittanceBaseUI.f147815g);
                        intent.putExtra("finish_direct", false);
                        oq4.l.u(remittanceBaseUI, ".ui.chatting.ChattingUI", intent, null);
                    }
                }
            } else {
                RemittanceBaseUI.L6(remittanceBaseUI, i9Var.f213133a, i9Var.f213134b);
            }
            return false;
        }
    }

    public RemittanceBaseUI() {
        is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 270);
        this.f147813e = null;
        this.f147822p = -1;
        this.M = true;
        this.S = null;
        this.T = null;
        this.Y = new HashMap();
        this.f147843y0 = false;
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f147824p1 = new IListener<WalletErrorCodeDialogClickEvent>(b0Var) { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBaseUI.13
            public AnonymousClass13(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -260010650;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                RemittanceBaseUI remittanceBaseUI = RemittanceBaseUI.this;
                if (com.tencent.mm.sdk.platformtools.x8.D0(remittanceBaseUI.f147823p0.getUri(), ((WalletErrorCodeDialogClickEvent) iEvent).f52295g.f212894a)) {
                    if (remittanceBaseUI.f147823p0.T == 1) {
                        remittanceBaseUI.finish();
                    }
                }
                return false;
            }
        };
        this.f147826q1 = false;
        this.f147828r1 = false;
        this.f147830s1 = false;
        this.f147832t1 = false;
        this.f147834u1 = null;
        this.f147836v1 = new IListener<F2fDynamicStartPayEvent>(b0Var2) { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBaseUI.29
            public AnonymousClass29(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -1113934945;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                F2fDynamicStartPayEvent f2fDynamicStartPayEvent = (F2fDynamicStartPayEvent) iEvent;
                if (f2fDynamicStartPayEvent.f51570g.f212915c == 1) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15386, 4, 1);
                } else {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15386, 5, 1);
                }
                dl.g9 g9Var = f2fDynamicStartPayEvent.f51570g;
                String str = g9Var.f212913a;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBaseUI", "receive dynamic req: %s, %s", Integer.valueOf(g9Var.f212915c), str);
                RemittanceBaseUI remittanceBaseUI = RemittanceBaseUI.this;
                if (remittanceBaseUI.f147821o == 33) {
                    remittanceBaseUI.Q6(remittanceBaseUI.I, remittanceBaseUI.f147822p, remittanceBaseUI.f147812J, remittanceBaseUI.K, remittanceBaseUI.L, remittanceBaseUI.N, str, f2fDynamicStartPayEvent);
                    return false;
                }
                remittanceBaseUI.Q6(remittanceBaseUI.I, remittanceBaseUI.f147822p, remittanceBaseUI.f147812J, remittanceBaseUI.K, remittanceBaseUI.L, null, str, f2fDynamicStartPayEvent);
                return false;
            }
        };
        this.f147838w1 = 0;
        this.f147841x1 = 0.0d;
        this.f147844y1 = "";
        this.f147846z1 = "";
        this.A1 = "";
        this.B1 = new IListener<F2fPayCheckEvent>(b0Var2) { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBaseUI.32
            public AnonymousClass32(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 1822922800;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                F2fPayCheckEvent f2fPayCheckEvent = (F2fPayCheckEvent) iEvent;
                dl.i9 i9Var = f2fPayCheckEvent.f51572g;
                boolean z16 = i9Var.f213135c;
                RemittanceBaseUI remittanceBaseUI = RemittanceBaseUI.this;
                if (z16) {
                    com.tencent.mm.sdk.platformtools.m2.f("MicroMsg.RemittanceBaseUI", "F2fPayCheckEvent is from kinda", null);
                    dl.i9 i9Var2 = f2fPayCheckEvent.f51572g;
                    int i16 = i9Var2.f213136d;
                    boolean z17 = true;
                    if (i16 == 1) {
                        RemittanceBaseUI.L6(remittanceBaseUI, i9Var2.f213133a, i9Var2.f213134b);
                        if (i9Var2.f213137e == remittanceBaseUI.getContext().hashCode()) {
                            rk3.p.da().ga().d(remittanceBaseUI.Z, remittanceBaseUI.f147815g, "");
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RemittanceBaseUI", "callback to wrong page: %s, %s", Integer.valueOf(i9Var2.f213137e), Integer.valueOf(remittanceBaseUI.getContext().hashCode()));
                        }
                    } else if (i16 == 2) {
                        int i17 = remittanceBaseUI.f147820n;
                        if (i17 != 2 && i17 != 5) {
                            z17 = false;
                        }
                        if (com.tencent.mm.sdk.platformtools.x8.K0(remittanceBaseUI.f147815g) || z17) {
                            remittanceBaseUI.finish();
                        } else {
                            Intent intent = new Intent();
                            intent.putExtra("Chat_User", remittanceBaseUI.f147815g);
                            intent.putExtra("finish_direct", false);
                            oq4.l.u(remittanceBaseUI, ".ui.chatting.ChattingUI", intent, null);
                        }
                    }
                } else {
                    RemittanceBaseUI.L6(remittanceBaseUI, i9Var.f213133a, i9Var.f213134b);
                }
                return false;
            }
        };
    }

    public static void L6(RemittanceBaseUI remittanceBaseUI, String str, String str2) {
        HashMap map = (HashMap) remittanceBaseUI.Y;
        p1 p1Var = (p1) map.get(str);
        map.size();
        if (p1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBaseUI", "no data for: %s", str);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBaseUI", "pay check: %d", Integer.valueOf(remittanceBaseUI.f147821o));
            if (com.tencent.mm.sdk.platformtools.x8.K0(p1Var.f148567g)) {
                p1Var.f148567g = str2;
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(p1Var.f148562b)) {
                p1Var.f148562b = str2;
            }
            if (remittanceBaseUI.f147821o == 31) {
                rg0.j1.d().g(new com.tencent.mm.plugin.remittance.model.k0(str, p1Var.f148566f, p1Var.f148567g, p1Var.f148568h, p1Var.f148569i, p1Var.f148563c));
            } else {
                rg0.j1.d().g(new com.tencent.mm.plugin.remittance.model.w(p1Var.f148561a, p1Var.f148562b, p1Var.f148563c, p1Var.f148564d, p1Var.f148565e));
            }
        }
        map.clear();
    }

    public static void M6(RemittanceBaseUI remittanceBaseUI) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(remittanceBaseUI.I)) {
            remittanceBaseUI.f147839x.setVisibility(8);
            if (remittanceBaseUI.f147820n == 1) {
                remittanceBaseUI.f147842y.setText(R.string.hyd);
            } else {
                remittanceBaseUI.f147842y.setText(R.string.hyc);
            }
            remittanceBaseUI.f147842y.setVisibility(0);
            return;
        }
        new com.tencent.mm.plugin.wallet_core.ui.b4(remittanceBaseUI.getContext());
        String string = remittanceBaseUI.getString(R.string.i05);
        String string2 = remittanceBaseUI.getString(R.string.b9z, remittanceBaseUI.I, string);
        ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
        SpannableString spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(remittanceBaseUI, string2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannableStringI);
        spannableStringBuilder.setSpan(remittanceBaseUI.f147822p == 0 ? new ForegroundColorSpan(-15970418) : new ForegroundColorSpan(remittanceBaseUI.getContext().getResources().getColor(R.color.vo)), spannableStringI.length() - string.length(), spannableStringI.length(), 34);
        remittanceBaseUI.f147839x.setText(spannableStringBuilder);
        remittanceBaseUI.f147842y.setVisibility(8);
        remittanceBaseUI.f147839x.setVisibility(0);
    }

    public static void Y6(Context context, String str, String str2, String str3, String str4, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2) {
        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
        aVar.f198315a = str2;
        aVar.f198335s = str;
        aVar.f198338v = str3;
        aVar.E = onClickListener;
        aVar.f198339w = str4;
        aVar.F = onClickListener2;
        aVar.A = false;
        aVar.B = true;
        com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.wd);
        g0Var.e(aVar);
        com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        g0Var.show();
        tw4.e1.a(context, g0Var);
    }

    public void N6() {
    }

    public abstract void O6();

    public void P6() {
        com.tencent.mm.plugin.remittance.model.l0 l0Var = new com.tencent.mm.plugin.remittance.model.l0(this.f147815g, this.f147825q);
        l0Var.setProcessName("RemittanceProcess");
        doSceneProgress(l0Var);
    }

    public abstract void Q6(String str, int i16, String str2, String str3, String str4, String str5, String str6, F2fDynamicStartPayEvent f2fDynamicStartPayEvent);

    public final void R6(boolean z16, Intent intent) {
        if (z16) {
            String stringExtra = intent.getStringExtra("key_trans_id");
            if (com.tencent.mm.sdk.platformtools.x8.K0(this.Z)) {
                this.Z = stringExtra;
            }
            int i16 = this.f147821o;
            if (i16 != 33 && i16 != 32) {
                com.tencent.mm.plugin.remittance.model.u1.a(this.f147815g);
            }
            if (this.f147820n == 1) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12689, 17, 1);
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12689, 8, 1);
            }
            finish();
        } else if (com.tencent.mm.wallet_core.model.b2.b(intent)) {
            finish();
            return;
        } else {
            if (com.tencent.mm.wallet_core.model.b2.c(intent)) {
                return;
            }
            if (this.f147820n == 1) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12689, 16, 1);
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12689, 7, 1);
            }
        }
        int i17 = this.f147822p;
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (i17 == 0) {
            if (z16) {
                this.f147838w1 = 1;
            } else {
                if (intent == null) {
                    return;
                }
                this.f147838w1 = intent.getIntExtra("key_pay_reslut_type", 3);
                this.f147841x1 = this.f147814f;
                this.f147844y1 = this.I;
                this.f147846z1 = this.L;
                this.A1 = this.Z;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBaseUI", "savePayInfoInReRemittanceUI() mLastPayResult:%s mlastTotalFee:%s mLastDesc:%s mLastAddress:%s mLastTransferId:%s", Integer.valueOf(this.f147838w1), Double.valueOf(this.f147841x1), this.f147844y1, this.f147846z1, this.A1);
        }
    }

    public void S6() throws Throwable {
        com.tencent.mm.modelavatar.q0 q0VarQ0;
        String strK = com.tencent.mm.wallet_core.ui.r1.K(com.tencent.mm.wallet_core.ui.r1.z(this.f147815g), 10);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.R)) {
            strK = getString(R.string.hyz, strK, this.R);
        }
        int i16 = this.f147820n;
        boolean z16 = false;
        if (i16 == 1) {
            strK = getIntent().getStringExtra("receiver_tips");
            this.f147833u.setTextColor(getResources().getColor(R.color.a0c));
            this.f147835v.setVisibility(0);
            String string = com.tencent.mm.sdk.platformtools.x8.K0(this.f147815g) ? getString(R.string.hz2, this.R) : getString(R.string.hz1, com.tencent.mm.wallet_core.ui.r1.K(com.tencent.mm.wallet_core.ui.r1.z(this.f147815g), 10), this.R);
            TextView textView = this.f147835v;
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            float textSize = this.f147835v.getTextSize();
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, string, textSize));
        } else if (i16 == 6) {
            String stringExtra = getIntent().getStringExtra("receiver_tips");
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f147817i)) {
                strK = this.f147817i;
            }
            strK = com.tencent.mm.sdk.platformtools.x8.K0(stringExtra) ? getString(R.string.hz0, strK) : com.tencent.mm.sdk.platformtools.x8.z1(stringExtra, strK);
        }
        TextView textView2 = this.f147833u;
        x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
        float textSize2 = this.f147833u.getTextSize();
        ((w90.e) xVar2).getClass();
        textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, strK, textSize2));
        if (rg0.j1.a()) {
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            com.tencent.mm.modelavatar.r0 r0VarMa = com.tencent.mm.modelavatar.b1.ma();
            if (r0VarMa != null && !com.tencent.mm.sdk.platformtools.x8.K0(this.f147815g) && ((q0VarQ0 = r0VarMa.q0(this.f147815g)) == null || com.tencent.mm.sdk.platformtools.x8.K0(q0VarQ0.d()))) {
                ((nt0.w6) nt0.x7.a()).a(this.f147815g, "", new l1(this, System.currentTimeMillis()));
                z16 = true;
            }
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f147815g) || com.tencent.mm.sdk.platformtools.x8.K0(this.f147816h)) {
            if (z16) {
                return;
            }
            a7();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBaseUI", "use mRecvHeadimgurl(%s) to avatar, mReceiverAvatarIv:%s", this.f147816h, this.f147831t.getClass().getSimpleName());
            if (this.f147831t instanceof CdnImageView) {
                int iD = com.tencent.mm.sdk.platformtools.j.d(this, 44.0f);
                ((CdnImageView) this.f147831t).setRoundCorner(true);
                ((CdnImageView) this.f147831t).b(this.f147816h, iD, iD, R.drawable.bhm);
            }
        }
    }

    public final void T6(int i16, int i17, String str) {
        WCPayLargeAmountTransferReportStruct wCPayLargeAmountTransferReportStruct = new WCPayLargeAmountTransferReportStruct();
        this.f147840x0 = wCPayLargeAmountTransferReportStruct;
        wCPayLargeAmountTransferReportStruct.f59177d = i16;
        wCPayLargeAmountTransferReportStruct.f59178e = i17;
        wCPayLargeAmountTransferReportStruct.f59179f = wCPayLargeAmountTransferReportStruct.b("OrderId", str, true);
        this.f147840x0.k();
    }

    @Override // rt.e0
    public void U(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBaseUI", "onGet", null);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if ((str == null ? "" : str).length() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceBaseUI", "notifyChanged: user = " + str, null);
        } else if (str.equals(this.f147815g)) {
            a7();
        }
    }

    public void U6() throws ClassNotFoundException {
        Intent intent = new Intent();
        intent.putExtra("recent_remittance_contact_list", com.tencent.mm.plugin.remittance.model.u1.b());
        intent.setClass(getContext(), SelectRemittanceContactUI.class);
        startActivityForResult(intent, 2);
    }

    public final boolean V6(com.tencent.mm.plugin.remittance.model.q0 q0Var) {
        rf4.a aVar = q0Var.f147673z;
        if (aVar == null || !aVar.a()) {
            return false;
        }
        this.f147832t1 = true;
        rf4.a aVar2 = q0Var.f147673z;
        tw4.e1.z(this, aVar2.f344966a, "", aVar2.f344968c, aVar2.f344967b, new l0(this, q0Var), new m0(this));
        return true;
    }

    public abstract void W6();

    public final boolean X6(com.tencent.mm.plugin.remittance.model.q0 q0Var) {
        boolean zV6;
        ViewGroup viewGroup;
        boolean z16;
        boolean z17;
        if (this.f147826q1 || com.tencent.mm.sdk.platformtools.x8.K0(q0Var.f147659i)) {
            zV6 = false;
        } else {
            this.f147826q1 = true;
            T6(2, 1, q0Var.D);
            tw4.e1.z(this, q0Var.f147659i, getString(R.string.xy), getString(R.string.hz5), getString(R.string.sg), new n0(this, q0Var), new o0(this, q0Var));
            zV6 = true;
        }
        if (!zV6 && !this.f147828r1) {
            if (q0Var.f147655e > 0) {
                this.f147828r1 = true;
                com.tencent.mm.plugin.remittance.model.p0 p0Var = q0Var.f147656f;
                if (p0Var != null) {
                    Y6(this, com.tencent.mm.sdk.platformtools.x8.K0(p0Var.f147642a) ? getString(R.string.i0z, Integer.valueOf(q0Var.f147655e)) : q0Var.f147656f.f147642a, "", getString(R.string.hz5), com.tencent.mm.sdk.platformtools.x8.K0(q0Var.f147656f.f147643b) ? getString(R.string.i0o) : q0Var.f147656f.f147643b, new p0(this, q0Var), new q0(this, q0Var));
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBaseUI", "scene.zaituMessage == null", null);
                    Y6(this, getString(R.string.i0z, Integer.valueOf(q0Var.f147655e)), getString(R.string.xy), getString(R.string.hz5), getString(R.string.i0o), new s0(this, q0Var), new t0(this));
                }
                zV6 = true;
            } else {
                zV6 = false;
            }
        }
        if (zV6 || this.f147830s1) {
            viewGroup = null;
            z16 = true;
        } else {
            if (q0Var.f147663p) {
                this.f147830s1 = true;
                viewGroup = null;
                z16 = true;
                a2.d(this, this.f147820n, this.f147814f, q0Var.f147665r / 100.0d, null, q0Var.f147664q / 100.0d, q0Var.f147661n / 100.0d, q0Var.f147662o, new u0(this, q0Var));
                z17 = true;
            } else {
                viewGroup = null;
                z16 = true;
                z17 = false;
            }
            zV6 = z17;
        }
        if (!zV6 && !this.f147832t1) {
            zV6 = V6(q0Var);
        }
        boolean z18 = zV6;
        if (z18 || com.tencent.mm.sdk.platformtools.x8.K0(q0Var.B) || com.tencent.mm.sdk.platformtools.x8.K0(q0Var.C)) {
            return z18;
        }
        String strK = com.tencent.mm.wallet_core.ui.r1.K(com.tencent.mm.wallet_core.ui.r1.z(this.f147815g), 10);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f147817i)) {
            strK = this.f147817i;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.R)) {
            strK = getString(R.string.hyz, strK, this.R);
        }
        String str = q0Var.f147654d;
        String str2 = q0Var.C;
        String str3 = q0Var.B;
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.ceh, viewGroup);
        TextView textView = (TextView) viewInflate.findViewById(R.id.m8a);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.m8_);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.m89);
        textView.setText(str2);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        float textSize = textView2.getTextSize();
        ((w90.e) xVar).getClass();
        textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, strK, textSize));
        textView3.setText(String.format("%s%.2f", com.tencent.mm.wallet_core.model.c2.b(), Double.valueOf(Double.valueOf(com.tencent.mm.sdk.platformtools.x8.F(str3, 0.0d)).doubleValue() / 100.0d)));
        com.tencent.mm.ui.widget.dialog.f0 f0Var = new com.tencent.mm.ui.widget.dialog.f0(this);
        com.tencent.mm.ui.widget.dialog.a aVar = f0Var.f198396b;
        aVar.A = false;
        f0Var.g(R.string.i1b);
        aVar.L = viewInflate;
        f0Var.f(R.string.hz5);
        f0Var.e(R.string.apj);
        aVar.F = new g1(this);
        aVar.E = new h1(this, str, q0Var);
        f0Var.a().show();
        return z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x0314  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Z6(java.lang.String r20, java.lang.String r21, java.lang.String r22, com.tencent.mm.plugin.remittance.model.q0 r23) throws java.lang.ClassNotFoundException {
        /*
            Method dump skipped, instructions count: 887
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.remittance.ui.RemittanceBaseUI.Z6(java.lang.String, java.lang.String, java.lang.String, com.tencent.mm.plugin.remittance.model.q0):void");
    }

    public final void a7() {
        m1 m1Var = new m1(this);
        if (com.tencent.mm.sdk.platformtools.x3.e()) {
            m1Var.run();
        } else {
            com.tencent.mm.sdk.platformtools.x3.h(new n1(this, m1Var));
        }
    }

    public abstract void b7();

    public final void c7() {
        int i16 = this.f147820n;
        if (!(i16 == 0 || i16 == 2) || com.tencent.mm.sdk.platformtools.x8.K0(this.T) || this.V == 0 || this.U != 1) {
            removeAllOptionMenu();
        } else {
            addIconOptionMenu(0, R.drawable.chy, new k1(this));
        }
    }

    public final void d7() {
        int i16;
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.S) || (i16 = this.V) == 0) {
            this.f147837w.setText("");
            this.f147837w.setVisibility(8);
            return;
        }
        int i17 = i16 == 1 ? 2 : 24;
        try {
            this.f147837w.setText(String.format(this.S, Integer.valueOf(i17)));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.RemittanceBaseUI", e16, "", new Object[0]);
            this.f147837w.setText(getString(R.string.i0g, Integer.valueOf(i17)));
        }
        this.f147837w.setVisibility(0);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        int i16 = this.f147821o;
        if (i16 == 33 || i16 == 32) {
            return R.layout.cea;
        }
        int i17 = this.f147822p;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (!(i17 == 0)) {
            return R.layout.ce_;
        }
        hideActionbarLine();
        return R.layout.ced;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Throwable {
        int i16 = this.f147821o;
        if (i16 == 33 || i16 == 32) {
            setMMTitle(R.string.hys);
        } else {
            setMMTitle(R.string.i1h);
        }
        setBackBtn(new r0(this));
        this.mKeyboard = (MyKeyboardWindow) findViewById(R.id.tenpay_num_keyboard);
        this.mKBLayout = findViewById(R.id.o1v);
        this.C = (ScrollView) findViewById(R.id.root_view);
        this.f147831t = (ImageView) findViewById(R.id.lwn);
        this.f147833u = (TextView) findViewById(R.id.lwo);
        TextView textView = (TextView) findViewById(R.id.lwp);
        this.f147835v = textView;
        textView.setVisibility(8);
        this.E = (LinearLayout) findViewById(R.id.lw0);
        this.D = (LinearLayout) findViewById(R.id.lw5);
        this.A = (TextView) findViewById(R.id.lw3);
        this.B = (TextView) findViewById(R.id.lw4);
        this.f147845z = (TextView) findViewById(R.id.lw2);
        int i17 = this.f147822p;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (i17 == 0) {
            this.F = (LinearLayout) findViewById(R.id.lu9);
            this.G = (TextView) findViewById(R.id.k3r);
            this.H = (TextView) findViewById(R.id.mn);
        }
        S6();
        WalletFormView walletFormView = (WalletFormView) findViewById(R.id.jq4);
        this.f147829s = walletFormView;
        if (this.f147821o == 33) {
            this.A.setText(com.tencent.mm.wallet_core.ui.r1.o(this.f147814f));
            this.B.setText(com.tencent.mm.wallet_core.model.c2.b());
            String stringExtra = getIntent().getStringExtra("desc");
            this.N = stringExtra;
            if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
                this.f147845z.setVisibility(8);
            } else {
                TextView textView2 = this.f147845z;
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                AppCompatActivity context = getContext();
                String str = this.N;
                float textSize = this.f147845z.getTextSize();
                ((w90.e) xVar).getClass();
                textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str, textSize));
                this.f147845z.setVisibility(0);
            }
            this.D.setVisibility(0);
            this.E.setVisibility(8);
        } else {
            walletFormView.setOnClickListener(new o1(this));
            this.f147829s.getTitleTv().setText(String.format(getString(R.string.i09), "\u00a5"));
            this.f147829s.b(new j0(this));
            setEditFocusListener(this.f147829s, 2, false);
            View viewFindViewById = findViewById(R.id.lwe);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceBaseUI", "initFeeView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/remittance/ui/RemittanceBaseUI", "initFeeView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.D.setVisibility(8);
            this.E.setVisibility(0);
            setTenpayKBStateListener(new k0(this));
        }
        Button button = (Button) findViewById(R.id.kao);
        this.f147827r = button;
        button.setOnClickListener(new c1(this));
        this.f147839x = (TextView) findViewById(R.id.lv4);
        TextView textView3 = (TextView) findViewById(R.id.lu);
        this.f147842y = textView3;
        int i18 = this.f147820n;
        if (i18 == 1 || i18 == 6) {
            textView3.setText(R.string.hyd);
        } else {
            textView3.setText(R.string.hyc);
        }
        if (!nt0.w1.J()) {
            findViewById(R.id.lv5).setOnClickListener(new i1(this));
        }
        if (this.f147820n == 1) {
            rg0.j1.i();
            if (((String) rg0.j1.u().d().l(327732, "0")).equals("0")) {
                tw4.e1.m(getContext(), R.string.i0b, R.string.i0c, new j1(this));
                rg0.j1.i();
                rg0.j1.u().d().w(327732, "1");
                rg0.j1.i();
                rg0.j1.u().d().i(true);
            }
        }
        this.f147837w = (TextView) findViewById(R.id.kw8);
        d7();
        b7();
        c7();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean needLockPage() {
        int i16 = this.f147821o;
        return i16 == 33 || i16 == 32;
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x01fb  */
    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onActivityResult(int r21, int r22, android.content.Intent r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 574
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.remittance.ui.RemittanceBaseUI.onActivityResult(int, int, android.content.Intent):void");
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        this.f147820n = getIntent().getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        this.f147821o = getIntent().getIntExtra("pay_scene", 31);
        int i16 = this.f147820n;
        if (!(i16 == 0 || i16 == 2)) {
            String string = UUID.randomUUID().toString();
            this.f147818l1 = string;
            qe4.b.d(string);
        }
        if (this instanceof RemittanceHKUI) {
            this.f147822p = 1;
        } else if (this instanceof RemittanceOSUI) {
            this.f147822p = 2;
        }
        super.onCreate(bundle);
        this.f147813e = ee4.a.d(getIntent());
        this.f147825q = getIntent().getStringExtra("scan_remittance_id");
        this.f147814f = getIntent().getDoubleExtra("fee", 0.0d);
        this.f147815g = getIntent().getStringExtra("receiver_name");
        this.f147816h = getIntent().getStringExtra("recv_headimgurl");
        this.f147817i = getIntent().getStringExtra("receiver_nick_name");
        this.R = getIntent().getStringExtra("receiver_true_name");
        getIntent().getStringExtra("mch_name");
        this.f147819m = getIntent().getStringExtra("mch_info");
        this.Q = getIntent().getIntExtra("pay_channel", 0);
        String stringExtra = getIntent().getStringExtra("rcvr_open_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.W = stringExtra;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBaseUI", "mUserName %s", this.f147815g);
        rg0.j1.i();
        long jLongValue = ((Long) rg0.j1.u().d().l(147457, 0L)).longValue();
        if ((16 & jLongValue) != 0) {
            this.V = 1;
        } else if ((jLongValue & 32) != 0) {
            this.V = 2;
        } else {
            this.V = 0;
        }
        O6();
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        com.tencent.mm.modelavatar.b1.da().a(this);
        initView();
        this.B1.alive();
        com.tencent.mm.wallet_core.b.a().getClass();
        this.mKindaEnable = true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f147824p1.dead();
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        com.tencent.mm.modelavatar.b1.da().n(this);
        this.B1.dead();
        this.f147836v1.dead();
        qe4.b.c(this.f147818l1);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws ClassNotFoundException {
        if (i16 != 0 || i17 != 0) {
            if (n1Var instanceof jf4.k0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBaseUI", "net error, use hardcode wording", null);
                this.f147837w.setText("");
                this.f147837w.setVisibility(8);
                return false;
            }
            if (!(n1Var instanceof com.tencent.mm.plugin.remittance.model.q0)) {
                return false;
            }
            if (this.mKindaEnable) {
                hideLoading();
            }
            com.tencent.mm.plugin.remittance.model.q0 q0Var = (com.tencent.mm.plugin.remittance.model.q0) n1Var;
            this.f147823p0 = q0Var;
            this.f147824p1.alive();
            com.tencent.mm.wallet_core.model.a2.b(this.f147821o, "", i17);
            return V6(q0Var);
        }
        if (n1Var instanceof com.tencent.mm.plugin.remittance.model.q0) {
            com.tencent.mm.plugin.remittance.model.q0 q0Var2 = (com.tencent.mm.plugin.remittance.model.q0) n1Var;
            com.tencent.mm.wallet_core.model.a2.b(this.f147821o, q0Var2.f147654d, i17);
            this.P = q0Var2.f147660m;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(q0Var2.f147666s)) {
                this.R = q0Var2.f147666s;
            }
            int i18 = this.f147821o;
            if (i18 == 32 || i18 == 33) {
                this.Z = q0Var2.f147668u;
            } else {
                this.Z = q0Var2.D;
            }
            ee4.a aVar = this.f147813e;
            if (aVar != null) {
                aVar.b(10000, Integer.valueOf(i18), this.f147815g, Double.valueOf(q0Var2.f147672y));
            }
            uy uyVar = q0Var2.R;
            this.X = uyVar != null ? com.tencent.mm.sdk.platformtools.x8.K0(uyVar.f412080g) ? this.X : q0Var2.R.f412080g : "";
            if (!X6(q0Var2)) {
                Z6(q0Var2.f147654d, this.f147815g, this.R, q0Var2);
            } else if (this.mKindaEnable) {
                hideLoading();
            }
            ((HashMap) this.Y).put(q0Var2.f147654d, new p1(q0Var2.f147667t, q0Var2.f147668u, q0Var2.f147669v, q0Var2.f147670w, q0Var2.f147671x, q0Var2.D, q0Var2.E, q0Var2.F, com.tencent.mm.sdk.platformtools.x8.U(q0Var2.B, 0L)));
        } else if (n1Var instanceof jf4.k0) {
            jf4.k0 k0Var = (jf4.k0) n1Var;
            this.S = k0Var.f279703d;
            this.T = k0Var.f279708i;
            this.U = k0Var.f279709m;
            d7();
            c7();
        }
        return true;
    }
}
