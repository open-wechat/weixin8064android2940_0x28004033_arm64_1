package com.tencent.mm.plugin.offline.ui;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.hilive.mediasdk.SdkInfo;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.CardOfflinePayFinishButtonEvent;
import com.tencent.mm.autogen.events.DoOfflineShowCodeEventEvent;
import com.tencent.mm.autogen.events.JsApiOfflineUserBindQueryResultCallBackEvent;
import com.tencent.mm.autogen.events.KindaBindCardEvent;
import com.tencent.mm.autogen.events.OfflineBindCardEventEvent;
import com.tencent.mm.autogen.events.OfflineCreateEvent;
import com.tencent.mm.autogen.events.OfflinePayResultNewEvent;
import com.tencent.mm.autogen.events.OpenECardFinishEvent;
import com.tencent.mm.autogen.events.ShowWalletOrderInfoEvent;
import com.tencent.mm.autogen.events.WalletGetBulletinEvent;
import com.tencent.mm.autogen.events.WalletOfflineRealNameNotifyEvent;
import com.tencent.mm.autogen.events.WalletPayResultEvent;
import com.tencent.mm.autogen.mmdata.rpt.ClickFFOfflineCoinPurseStruct;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.i7;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import dl.ei;
import dl.vh;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import nt0.z9;
import org.json.JSONException;
import org.json.JSONObject;
import tw4.d5;
import tw4.g4;
import wq4.hg0;
import wq4.nm4;
import wq4.om4;
import wq4.tp5;

@rg0.a2
/* loaded from: classes10.dex */
public class WalletOfflineCoinPurseUI extends WalletBaseUI implements nd3.s, s20.e, com.tencent.mm.plugin.offline.f, e, i7, pd3.d {

    /* renamed from: v2 */
    public static final /* synthetic */ int f143701v2 = 0;
    public TextView A;
    public String B;
    public ye4.d B1;
    public View C;
    public TextView D;
    public WeImageView E;
    public RelativeLayout F;
    public LinearLayout G;
    public CdnImageView H;
    public TextView I;
    public com.tencent.mm.wallet_core.ui.w I1;

    /* renamed from: J */
    public TextView f143702J;
    public a1 J1;
    public j3 K;
    public boolean K1;
    public p3 L;
    public OfflineAlertView L1;
    public b3 M;
    public l3 N;
    public int N1;
    public g3 P;
    public LinearLayout Q;
    public CdnImageView R;
    public TextView S;
    public String S1;
    public m3 T;
    public int U1;
    public LinearLayout V;
    public LinearLayout W;
    public LinearLayout X;
    public LinearLayout Y;
    public rf4.r0 Y1;
    public LinearLayout Z;

    /* renamed from: b2 */
    public String f143704b2;

    /* renamed from: c2 */
    public JsApiOfflineUserBindQueryResultCallBackEvent f143705c2;

    /* renamed from: d2 */
    public final IListener f143706d2;

    /* renamed from: e2 */
    public final IListener f143708e2;

    /* renamed from: f2 */
    public final IListener f143710f2;

    /* renamed from: g2 */
    public final IListener f143712g2;

    /* renamed from: h2 */
    public final IListener f143714h2;

    /* renamed from: i2 */
    public final IListener f143716i2;

    /* renamed from: j2 */
    public final IListener f143717j2;

    /* renamed from: k2 */
    public final IListener f143718k2;

    /* renamed from: l1 */
    public Dialog f143719l1;

    /* renamed from: l2 */
    public final IListener f143720l2;

    /* renamed from: m2 */
    public final IListener f143722m2;

    /* renamed from: n2 */
    public final View.OnClickListener f143724n2;

    /* renamed from: o2 */
    public boolean f143726o2;

    /* renamed from: p0 */
    public LinearLayout f143728p0;

    /* renamed from: p2 */
    public final HashMap f143730p2;

    /* renamed from: q2 */
    public final int f143733q2;

    /* renamed from: r2 */
    public final e4 f143736r2;

    /* renamed from: s2 */
    public final e4 f143739s2;

    /* renamed from: t1 */
    public com.tencent.mm.plugin.offline.q f143741t1;

    /* renamed from: t2 */
    public final e4 f143742t2;

    /* renamed from: u1 */
    public int f143744u1;

    /* renamed from: u2 */
    public final IListener f143745u2;

    /* renamed from: v */
    public Bankcard f143746v;

    /* renamed from: w */
    public ScrollView f143748w;

    /* renamed from: x */
    public View f143750x;

    /* renamed from: x0 */
    public TextView f143751x0;

    /* renamed from: y */
    public ImageView f143753y;

    /* renamed from: y0 */
    public c4 f143754y0;

    /* renamed from: z */
    public ImageView f143756z;

    /* renamed from: e */
    public long f143707e = 0;

    /* renamed from: f */
    public int f143709f = 3;

    /* renamed from: g */
    public final HashMap f143711g = new HashMap();

    /* renamed from: h */
    public final HashMap f143713h = new HashMap();

    /* renamed from: i */
    public int f143715i = -1;

    /* renamed from: m */
    public Bitmap f143721m = null;

    /* renamed from: n */
    public Bitmap f143723n = null;

    /* renamed from: o */
    public boolean f143725o = false;

    /* renamed from: p */
    public boolean f143727p = false;

    /* renamed from: q */
    public final ArrayList f143731q = new ArrayList();

    /* renamed from: r */
    public final ArrayList f143734r = new ArrayList();

    /* renamed from: s */
    public final ArrayList f143737s = new ArrayList();

    /* renamed from: t */
    public String f143740t = "";

    /* renamed from: u */
    public String f143743u = "";
    public boolean U = false;

    /* renamed from: p1 */
    public String f143729p1 = "";

    /* renamed from: q1 */
    public String f143732q1 = "";

    /* renamed from: r1 */
    public boolean f143735r1 = true;

    /* renamed from: s1 */
    public boolean f143738s1 = false;

    /* renamed from: v1 */
    public boolean f143747v1 = false;

    /* renamed from: w1 */
    public boolean f143749w1 = false;

    /* renamed from: x1 */
    public boolean f143752x1 = false;

    /* renamed from: y1 */
    public boolean f143755y1 = true;

    /* renamed from: z1 */
    public boolean f143757z1 = false;
    public int A1 = -1;
    public int C1 = 1;
    public boolean D1 = false;
    public boolean E1 = false;
    public boolean F1 = false;
    public final ArrayList G1 = new ArrayList();
    public final ArrayList H1 = new ArrayList();
    public boolean M1 = false;
    public boolean O1 = false;
    public String P1 = null;
    public boolean Q1 = false;
    public int R1 = 0;
    public boolean T1 = false;
    public boolean V1 = true;
    public boolean W1 = false;
    public boolean X1 = false;
    public boolean Z1 = false;

    /* renamed from: a2 */
    public boolean f143703a2 = false;

    /* renamed from: com.tencent.mm.plugin.offline.ui.WalletOfflineCoinPurseUI$1 */
    /* loaded from: classes9.dex */
    public class AnonymousClass1 extends IListener<WalletPayResultEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 520089918;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            WalletPayResultEvent walletPayResultEvent = (WalletPayResultEvent) iEvent;
            if (walletPayResultEvent.f52306g.f213973e) {
                com.tencent.mm.sdk.platformtools.m2.f("MicroMsg.WalletOfflineCoinPurseUI", "WalletPayResultEvent is from kinda, ScanQRCodePay", null);
            } else {
                dead();
                if (walletPayResultEvent.f52306g.f213971c == 0) {
                    WalletOfflineCoinPurseUI.this.f143738s1 = false;
                }
            }
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.offline.ui.WalletOfflineCoinPurseUI$10 */
    public class AnonymousClass10 extends IListener<WalletOfflineRealNameNotifyEvent> {
        public AnonymousClass10(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 201806318;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            WalletOfflineRealNameNotifyEvent walletOfflineRealNameNotifyEvent = (WalletOfflineRealNameNotifyEvent) iEvent;
            if (!(walletOfflineRealNameNotifyEvent instanceof WalletOfflineRealNameNotifyEvent)) {
                return false;
            }
            nd3.a0 a0Var = walletOfflineRealNameNotifyEvent.f52303g.f213736a;
            int i16 = WalletOfflineCoinPurseUI.f143701v2;
            WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = WalletOfflineCoinPurseUI.this;
            walletOfflineCoinPurseUI.getClass();
            if ("1".equals(a0Var.f310267a)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "need realname verify", null);
                Bundle bundle = new Bundle();
                bundle.putString("realname_verify_process_jump_activity", ".ui.WalletOfflineCoinPurseUI");
                bundle.putString("realname_verify_process_jump_plugin", "offline");
                qf4.q.g(walletOfflineCoinPurseUI, a0Var.f310268b, 0, a0Var.f310269c, a0Var.f310270d, bundle, walletOfflineCoinPurseUI.isTransparent(), null, null, 0, 2);
                return false;
            }
            String str = a0Var.f310267a;
            if ("2".equals(str)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "need upload credit", null);
                qf4.q.h(walletOfflineCoinPurseUI, a0Var.f310268b, a0Var.f310271e, a0Var.f310269c, a0Var.f310270d, false, null);
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "realnameGuideFlag =  " + str, null);
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.offline.ui.WalletOfflineCoinPurseUI$11 */
    public class AnonymousClass11 extends IListener<CardOfflinePayFinishButtonEvent> {
        public AnonymousClass11(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 2018267472;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            CardOfflinePayFinishButtonEvent cardOfflinePayFinishButtonEvent = (CardOfflinePayFinishButtonEvent) iEvent;
            if (pd3.l.f326664g != 3 || !(cardOfflinePayFinishButtonEvent instanceof CardOfflinePayFinishButtonEvent) || !cardOfflinePayFinishButtonEvent.f51376g.f214198a) {
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "finish button event!", null);
            WalletOfflineCoinPurseUI.this.finish();
            return true;
        }
    }

    /* renamed from: com.tencent.mm.plugin.offline.ui.WalletOfflineCoinPurseUI$2 */
    public class AnonymousClass2 extends IListener<JsApiOfflineUserBindQueryResultCallBackEvent> {
        public AnonymousClass2(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1878810586;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            JsApiOfflineUserBindQueryResultCallBackEvent jsApiOfflineUserBindQueryResultCallBackEvent = (JsApiOfflineUserBindQueryResultCallBackEvent) iEvent;
            vh vhVar = jsApiOfflineUserBindQueryResultCallBackEvent.f51792g;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "FQOpenResultCallBackEvent callback\uff0cappid\uff1a%s,event.data.nonceStr\uff1a%s\uff0cevent.data.paySign\uff1a%s,event.data.signType:%s\uff0cevent.data.bankType:%s\uff0cevent.data.bindSerial:%s\uff0cevent.data.openSuccess:%s", vhVar.f214359a, vhVar.f214362d, vhVar.f214365g, vhVar.f214366h, vhVar.f214367i, vhVar.f214368j, vhVar.f214369k);
            WalletOfflineCoinPurseUI.this.f143705c2 = jsApiOfflineUserBindQueryResultCallBackEvent;
            ((rd5.t0) rd5.t0.f344539d).B(new o1(this, jsApiOfflineUserBindQueryResultCallBackEvent));
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.offline.ui.WalletOfflineCoinPurseUI$3 */
    public class AnonymousClass3 extends IListener<WalletPayResultEvent> {
        public AnonymousClass3(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 520089918;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            Bankcard bankcardG;
            WalletPayResultEvent walletPayResultEvent = (WalletPayResultEvent) iEvent;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "callback from kinda", null);
            Intent intent = walletPayResultEvent.f52306g.f213969a;
            if (intent == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "event.data.intent == null", null);
            } else {
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    int i16 = extras.getInt("isFromKinda");
                    WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = WalletOfflineCoinPurseUI.this;
                    if (i16 == 1 && extras.getInt("payScene") == 8) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "pay from Kinda ", null);
                        walletOfflineCoinPurseUI.X1 = true;
                        walletOfflineCoinPurseUI.W1 = false;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "kinda offline pay cashier callback, with data.", null);
                    if (extras.getInt("payScene") == 8 && walletPayResultEvent.f52306g.f213971c == -1) {
                        String string = extras.getString("pay_bind_serial");
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "tempBindSerial:%s", string);
                        if (!x8.K0(string) && (bankcardG = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().g(string, true, true)) != null) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "bindSerial\uff1anow bindSerial:%s\u3001pay serial:%s", walletOfflineCoinPurseUI.f143740t, bankcardG.field_bindSerial);
                            if (rf4.l1.b(bankcardG)) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "after pay\uff1aset as default bankcard", null);
                                pd3.l.s(bankcardG.field_bindSerial);
                                com.tencent.mm.plugin.offline.c0.da().aa().f143674b = bankcardG.field_bindSerial;
                            } else {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "after pay\uff1ado not set as default bankcard", null);
                            }
                        }
                        OfflinePayResultNewEvent offlinePayResultNewEvent = new OfflinePayResultNewEvent();
                        offlinePayResultNewEvent.f51903g.f212503a = "ok";
                        offlinePayResultNewEvent.e();
                        walletOfflineCoinPurseUI.finish();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "kinda offline pay cashier callback, finish.", null);
                    }
                }
            }
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.offline.ui.WalletOfflineCoinPurseUI$4 */
    public class AnonymousClass4 extends IListener<DoOfflineShowCodeEventEvent> {
        public AnonymousClass4(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1811648750;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            DoOfflineShowCodeEventEvent doOfflineShowCodeEventEvent = (DoOfflineShowCodeEventEvent) iEvent;
            nd3.n nVar = new nd3.n(com.tencent.mm.plugin.offline.c0.da().aa().b(), WalletOfflineCoinPurseUI.this.f143715i, 0, doOfflineShowCodeEventEvent.f51439g.f212786a, "", pd3.l.f() == 2 ? "1" : "0");
            rg0.j1.i();
            rg0.j1.n().f345592b.g(nVar);
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.offline.ui.WalletOfflineCoinPurseUI$49 */
    public class AnonymousClass49 extends IListener<KindaBindCardEvent> {
        public AnonymousClass49(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 572563856;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            KindaBindCardEvent kindaBindCardEvent = (KindaBindCardEvent) iEvent;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "KindaBindCardEvent callback", null);
            if (kindaBindCardEvent == null) {
                return false;
            }
            com.tencent.mm.wallet_core.model.i1.a();
            WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = WalletOfflineCoinPurseUI.this;
            ei eiVar = kindaBindCardEvent.f51801g;
            if (eiVar != null) {
                if (eiVar.f212703a) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "KindaBindCardEvent bindCard Succ", null);
                    if (((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().w()) {
                        walletOfflineCoinPurseUI.doSceneForceProgress(new jf4.e0(null, 13));
                    } else {
                        walletOfflineCoinPurseUI.doSceneForceProgress(new jf4.e0(null, 22));
                    }
                    walletOfflineCoinPurseUI.O1 = true;
                    walletOfflineCoinPurseUI.P1 = eiVar.f212706d;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "KindaBindCardEvent bindCard Cancel", null);
                }
            }
            walletOfflineCoinPurseUI.f143745u2.dead();
            return true;
        }
    }

    /* renamed from: com.tencent.mm.plugin.offline.ui.WalletOfflineCoinPurseUI$5 */
    public class AnonymousClass5 extends IListener<OpenECardFinishEvent> {
        public AnonymousClass5(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1883130380;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            ((OpenECardFinishEvent) iEvent).f51942g.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", " ecard finish: %s", 0);
            WalletOfflineCoinPurseUI.this.doSceneProgress(new jf4.e0(null, 8), false);
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.offline.ui.WalletOfflineCoinPurseUI$7 */
    public class AnonymousClass7 extends IListener<OfflineBindCardEventEvent> {
        public AnonymousClass7(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 619332608;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            jf4.e0 e0Var = new jf4.e0(null, 8);
            WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = WalletOfflineCoinPurseUI.this;
            walletOfflineCoinPurseUI.doSceneProgress(e0Var, false);
            int i16 = WalletOfflineCoinPurseUI.f143701v2;
            walletOfflineCoinPurseUI.g7();
            walletOfflineCoinPurseUI.h7();
            walletOfflineCoinPurseUI.c7();
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.offline.ui.WalletOfflineCoinPurseUI$8 */
    public class AnonymousClass8 extends IListener<OfflineCreateEvent> {
        public AnonymousClass8(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1771437899;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            if (((OfflineCreateEvent) iEvent).f51902g.f212428a == hashCode()) {
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "has create a new ui, finish self", null);
            WalletOfflineCoinPurseUI.this.finish();
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.offline.ui.WalletOfflineCoinPurseUI$9 */
    public class AnonymousClass9 extends IListener<ShowWalletOrderInfoEvent> {
        public AnonymousClass9(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -837480444;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = WalletOfflineCoinPurseUI.this;
            if (walletOfflineCoinPurseUI.isFinishing()) {
                return false;
            }
            walletOfflineCoinPurseUI.finish();
            return false;
        }
    }

    public WalletOfflineCoinPurseUI() {
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f143706d2 = new IListener<WalletPayResultEvent>(b0Var) { // from class: com.tencent.mm.plugin.offline.ui.WalletOfflineCoinPurseUI.1
            public AnonymousClass1(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 520089918;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                WalletPayResultEvent walletPayResultEvent = (WalletPayResultEvent) iEvent;
                if (walletPayResultEvent.f52306g.f213973e) {
                    com.tencent.mm.sdk.platformtools.m2.f("MicroMsg.WalletOfflineCoinPurseUI", "WalletPayResultEvent is from kinda, ScanQRCodePay", null);
                } else {
                    dead();
                    if (walletPayResultEvent.f52306g.f213971c == 0) {
                        WalletOfflineCoinPurseUI.this.f143738s1 = false;
                    }
                }
                return false;
            }
        };
        this.f143708e2 = new AnonymousClass2(b0Var2);
        this.f143710f2 = new IListener<WalletPayResultEvent>(b0Var2) { // from class: com.tencent.mm.plugin.offline.ui.WalletOfflineCoinPurseUI.3
            public AnonymousClass3(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 520089918;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                Bankcard bankcardG;
                WalletPayResultEvent walletPayResultEvent = (WalletPayResultEvent) iEvent;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "callback from kinda", null);
                Intent intent = walletPayResultEvent.f52306g.f213969a;
                if (intent == null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "event.data.intent == null", null);
                } else {
                    Bundle extras = intent.getExtras();
                    if (extras != null) {
                        int i16 = extras.getInt("isFromKinda");
                        WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = WalletOfflineCoinPurseUI.this;
                        if (i16 == 1 && extras.getInt("payScene") == 8) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "pay from Kinda ", null);
                            walletOfflineCoinPurseUI.X1 = true;
                            walletOfflineCoinPurseUI.W1 = false;
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "kinda offline pay cashier callback, with data.", null);
                        if (extras.getInt("payScene") == 8 && walletPayResultEvent.f52306g.f213971c == -1) {
                            String string = extras.getString("pay_bind_serial");
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "tempBindSerial:%s", string);
                            if (!x8.K0(string) && (bankcardG = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().g(string, true, true)) != null) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "bindSerial\uff1anow bindSerial:%s\u3001pay serial:%s", walletOfflineCoinPurseUI.f143740t, bankcardG.field_bindSerial);
                                if (rf4.l1.b(bankcardG)) {
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "after pay\uff1aset as default bankcard", null);
                                    pd3.l.s(bankcardG.field_bindSerial);
                                    com.tencent.mm.plugin.offline.c0.da().aa().f143674b = bankcardG.field_bindSerial;
                                } else {
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "after pay\uff1ado not set as default bankcard", null);
                                }
                            }
                            OfflinePayResultNewEvent offlinePayResultNewEvent = new OfflinePayResultNewEvent();
                            offlinePayResultNewEvent.f51903g.f212503a = "ok";
                            offlinePayResultNewEvent.e();
                            walletOfflineCoinPurseUI.finish();
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "kinda offline pay cashier callback, finish.", null);
                        }
                    }
                }
                return false;
            }
        };
        this.f143712g2 = new IListener<DoOfflineShowCodeEventEvent>(b0Var2) { // from class: com.tencent.mm.plugin.offline.ui.WalletOfflineCoinPurseUI.4
            public AnonymousClass4(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -1811648750;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                DoOfflineShowCodeEventEvent doOfflineShowCodeEventEvent = (DoOfflineShowCodeEventEvent) iEvent;
                nd3.n nVar = new nd3.n(com.tencent.mm.plugin.offline.c0.da().aa().b(), WalletOfflineCoinPurseUI.this.f143715i, 0, doOfflineShowCodeEventEvent.f51439g.f212786a, "", pd3.l.f() == 2 ? "1" : "0");
                rg0.j1.i();
                rg0.j1.n().f345592b.g(nVar);
                return false;
            }
        };
        this.f143714h2 = new IListener<OpenECardFinishEvent>(b0Var2) { // from class: com.tencent.mm.plugin.offline.ui.WalletOfflineCoinPurseUI.5
            public AnonymousClass5(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 1883130380;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ((OpenECardFinishEvent) iEvent).f51942g.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", " ecard finish: %s", 0);
                WalletOfflineCoinPurseUI.this.doSceneProgress(new jf4.e0(null, 8), false);
                return false;
            }
        };
        this.f143716i2 = new IListener<OfflineBindCardEventEvent>(b0Var2) { // from class: com.tencent.mm.plugin.offline.ui.WalletOfflineCoinPurseUI.7
            public AnonymousClass7(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 619332608;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                jf4.e0 e0Var = new jf4.e0(null, 8);
                WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = WalletOfflineCoinPurseUI.this;
                walletOfflineCoinPurseUI.doSceneProgress(e0Var, false);
                int i16 = WalletOfflineCoinPurseUI.f143701v2;
                walletOfflineCoinPurseUI.g7();
                walletOfflineCoinPurseUI.h7();
                walletOfflineCoinPurseUI.c7();
                return false;
            }
        };
        this.f143717j2 = new IListener<OfflineCreateEvent>(b0Var2) { // from class: com.tencent.mm.plugin.offline.ui.WalletOfflineCoinPurseUI.8
            public AnonymousClass8(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 1771437899;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                if (((OfflineCreateEvent) iEvent).f51902g.f212428a == hashCode()) {
                    return false;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "has create a new ui, finish self", null);
                WalletOfflineCoinPurseUI.this.finish();
                return false;
            }
        };
        this.f143718k2 = new IListener<ShowWalletOrderInfoEvent>(b0Var2) { // from class: com.tencent.mm.plugin.offline.ui.WalletOfflineCoinPurseUI.9
            public AnonymousClass9(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -837480444;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = WalletOfflineCoinPurseUI.this;
                if (walletOfflineCoinPurseUI.isFinishing()) {
                    return false;
                }
                walletOfflineCoinPurseUI.finish();
                return false;
            }
        };
        this.f143720l2 = new IListener<WalletOfflineRealNameNotifyEvent>(b0Var2) { // from class: com.tencent.mm.plugin.offline.ui.WalletOfflineCoinPurseUI.10
            public AnonymousClass10(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 201806318;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                WalletOfflineRealNameNotifyEvent walletOfflineRealNameNotifyEvent = (WalletOfflineRealNameNotifyEvent) iEvent;
                if (!(walletOfflineRealNameNotifyEvent instanceof WalletOfflineRealNameNotifyEvent)) {
                    return false;
                }
                nd3.a0 a0Var = walletOfflineRealNameNotifyEvent.f52303g.f213736a;
                int i16 = WalletOfflineCoinPurseUI.f143701v2;
                WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = WalletOfflineCoinPurseUI.this;
                walletOfflineCoinPurseUI.getClass();
                if ("1".equals(a0Var.f310267a)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "need realname verify", null);
                    Bundle bundle = new Bundle();
                    bundle.putString("realname_verify_process_jump_activity", ".ui.WalletOfflineCoinPurseUI");
                    bundle.putString("realname_verify_process_jump_plugin", "offline");
                    qf4.q.g(walletOfflineCoinPurseUI, a0Var.f310268b, 0, a0Var.f310269c, a0Var.f310270d, bundle, walletOfflineCoinPurseUI.isTransparent(), null, null, 0, 2);
                    return false;
                }
                String str = a0Var.f310267a;
                if ("2".equals(str)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "need upload credit", null);
                    qf4.q.h(walletOfflineCoinPurseUI, a0Var.f310268b, a0Var.f310271e, a0Var.f310269c, a0Var.f310270d, false, null);
                    return false;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "realnameGuideFlag =  " + str, null);
                return false;
            }
        };
        this.f143722m2 = new IListener<CardOfflinePayFinishButtonEvent>(b0Var2) { // from class: com.tencent.mm.plugin.offline.ui.WalletOfflineCoinPurseUI.11
            public AnonymousClass11(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 2018267472;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                CardOfflinePayFinishButtonEvent cardOfflinePayFinishButtonEvent = (CardOfflinePayFinishButtonEvent) iEvent;
                if (pd3.l.f326664g != 3 || !(cardOfflinePayFinishButtonEvent instanceof CardOfflinePayFinishButtonEvent) || !cardOfflinePayFinishButtonEvent.f51376g.f214198a) {
                    return false;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "finish button event!", null);
                WalletOfflineCoinPurseUI.this.finish();
                return true;
            }
        };
        this.f143724n2 = new q1(this);
        this.f143726o2 = false;
        this.f143730p2 = new HashMap();
        this.f143733q2 = CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
        this.f143736r2 = new e4(new v2(this), false);
        this.f143739s2 = new e4(new w2(this), false);
        this.f143742t2 = new e4(new x2(this), false);
        this.f143745u2 = new IListener<KindaBindCardEvent>(b0Var2) { // from class: com.tencent.mm.plugin.offline.ui.WalletOfflineCoinPurseUI.49
            public AnonymousClass49(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 572563856;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                KindaBindCardEvent kindaBindCardEvent = (KindaBindCardEvent) iEvent;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "KindaBindCardEvent callback", null);
                if (kindaBindCardEvent == null) {
                    return false;
                }
                com.tencent.mm.wallet_core.model.i1.a();
                WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = WalletOfflineCoinPurseUI.this;
                ei eiVar = kindaBindCardEvent.f51801g;
                if (eiVar != null) {
                    if (eiVar.f212703a) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "KindaBindCardEvent bindCard Succ", null);
                        if (((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().w()) {
                            walletOfflineCoinPurseUI.doSceneForceProgress(new jf4.e0(null, 13));
                        } else {
                            walletOfflineCoinPurseUI.doSceneForceProgress(new jf4.e0(null, 22));
                        }
                        walletOfflineCoinPurseUI.O1 = true;
                        walletOfflineCoinPurseUI.P1 = eiVar.f212706d;
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "KindaBindCardEvent bindCard Cancel", null);
                    }
                }
                walletOfflineCoinPurseUI.f143745u2.dead();
                return true;
            }
        };
    }

    public static void W6(int i16) {
        ClickFFOfflineCoinPurseStruct clickFFOfflineCoinPurseStruct = new ClickFFOfflineCoinPurseStruct();
        clickFFOfflineCoinPurseStruct.f52959d = i16;
        clickFFOfflineCoinPurseStruct.k();
    }

    @Override // s20.e
    public void K4(String str, Bitmap bitmap) {
        if (TextUtils.isEmpty(str) || bitmap == null || bitmap.isRecycled()) {
            return;
        }
        ImageView imageView = (ImageView) this.f143711g.get(str);
        Integer num = (Integer) this.f143713h.get(str);
        if (imageView == null || num == null) {
            return;
        }
        new com.tencent.mm.sdk.platformtools.q3(getMainLooper()).post(new a2(this, num, imageView, bitmap));
    }

    public final int N6(long j16) {
        return Color.argb((int) ((j16 >> 24) & 255), (int) ((j16 >> 16) & 255), (int) ((j16 >> 8) & 255), (int) (j16 & 255));
    }

    public final boolean O6() {
        if (!this.L1.d(2)) {
            return false;
        }
        OfflineAlertView offlineAlertView = this.L1;
        if (offlineAlertView.f143689d == 2) {
            offlineAlertView.a();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayListC = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().c(true);
        for (int i16 = 0; i16 < arrayListC.size(); i16++) {
            arrayList.add((Bankcard) arrayListC.get(i16));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineUtil", "getOfflineBindBankCardList() list size is " + arrayList.size(), null);
        if (arrayList.size() < 1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletOfflineCoinPurseUI", "getBindBankCardList == null or size < 1", null);
            return false;
        }
        for (int i17 = 0; i17 < arrayList.size(); i17++) {
            Bankcard bankcard = (Bankcard) arrayList.get(i17);
            if (bankcard != null && bankcard.field_support_micropay && x8.K0(bankcard.field_forbidWord)) {
                return true;
            }
        }
        OfflineAlertView offlineAlertView2 = this.L1;
        View view = this.f143750x;
        j2 j2Var = new j2(this);
        k2 k2Var = new k2(this);
        offlineAlertView2.f143689d = 2;
        offlineAlertView2.setVisibility(0);
        offlineAlertView2.f143691f.removeAllViews();
        View viewInflate = LayoutInflater.from(offlineAlertView2.getContext()).inflate(R.layout.d7g, (ViewGroup) null);
        offlineAlertView2.f143691f.addView(viewInflate);
        view.post(new t(offlineAlertView2, j2Var, k2Var, view, viewInflate));
        return false;
    }

    public void P6(int i16, String str, String str2, String str3) {
        doSceneProgress(new nd3.f(i16, str, str2, str3), pd3.l.m());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Q6(boolean z16) {
        Bitmap bitmapB;
        Bitmap bitmapB2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z16 && (x8.K0(this.f143729p1) || x8.K0(this.f143732q1))) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "empty code!", null);
            if (this.L1.d(5)) {
                OfflineAlertView offlineAlertView = this.L1;
                if (offlineAlertView.f143689d == 5) {
                    offlineAlertView.a();
                }
                OfflineAlertView offlineAlertView2 = this.L1;
                View view = this.f143750x;
                f2 f2Var = new f2(this);
                offlineAlertView2.f143689d = 5;
                offlineAlertView2.setVisibility(0);
                offlineAlertView2.f143692g = false;
                offlineAlertView2.f143691f.removeAllViews();
                View viewInflate = LayoutInflater.from(offlineAlertView2.getContext()).inflate(R.layout.d7j, (ViewGroup) null);
                offlineAlertView2.f143691f.addView(viewInflate);
                ((TextView) viewInflate.findViewById(R.id.s7)).setText(R.string.hdy);
                Button button = (Button) viewInflate.findViewById(R.id.h5h);
                button.setText(R.string.hdx);
                button.setOnClickListener(f2Var);
                ViewGroup viewGroup = (ViewGroup) viewInflate.findViewById(R.id.m9c);
                if (viewGroup != null) {
                    viewGroup.setVisibility(8);
                }
                view.post(new i(offlineAlertView2, view, viewInflate));
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(135L, 73L, 1L, true);
            }
        } else if (this.L1.e()) {
            OfflineAlertView offlineAlertView3 = this.L1;
            if (offlineAlertView3.f143689d == 5) {
                offlineAlertView3.a();
            }
        }
        Bitmap bitmap = this.f143721m;
        if (TextUtils.isEmpty(this.f143729p1)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletOfflineCoinPurseUI", "getBitmap mQRcode == null", null);
            bitmapB = null;
        } else {
            w80.b2 b2Var = (w80.b2) bv4.n0.c(w80.b2.class);
            String str = this.f143729p1;
            ((v80.w1) b2Var).getClass();
            bitmapB = cr4.a.b(this, str, 12, 3, 0.0d);
        }
        this.f143721m = bitmapB;
        this.f143753y.setImageBitmap(bitmapB);
        this.G1.add(0, bitmap);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "doRefresh cost time for fresh qrcode is " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        Bitmap bitmap2 = this.f143723n;
        if (TextUtils.isEmpty(this.f143732q1)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletOfflineCoinPurseUI", "getBarcodeBitmap mBarcode == null", null);
            bitmapB2 = null;
        } else {
            w80.b2 b2Var2 = (w80.b2) bv4.n0.c(w80.b2.class);
            String str2 = this.f143732q1;
            ((v80.w1) b2Var2).getClass();
            bitmapB2 = cr4.a.b(this, str2, 5, 0, 0.0d);
        }
        this.f143723n = bitmapB2;
        this.f143756z.setImageBitmap(bitmapB2);
        int i16 = this.f143709f;
        if ((i16 == 2 || i16 == 1 || i16 == 7) == true) {
            this.f143756z.setAlpha(10);
        } else {
            this.f143756z.setAlpha(255);
        }
        this.H1.add(0, bitmap2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "doRefresh cost time for fresh is " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        ArrayList arrayList = this.G1;
        if (arrayList.size() >= 2) {
            for (int size = arrayList.size() - 1; size > 1; size--) {
                com.tencent.mm.wallet_core.ui.r1.p0((Bitmap) arrayList.remove(size));
            }
        }
        ArrayList arrayList2 = this.H1;
        if (arrayList2.size() >= 2) {
            for (int size2 = arrayList2.size() - 1; size2 > 1; size2--) {
                com.tencent.mm.wallet_core.ui.r1.p0((Bitmap) arrayList2.remove(size2));
            }
        }
        com.tencent.mm.wallet_core.ui.w wVar = this.I1;
        if (wVar != null) {
            wVar.f200892e = this.f143732q1;
            wVar.f200889b = this.f143721m;
            wVar.f200890c = this.f143723n;
            d5 d5Var = wVar.f200895h;
            if (d5Var != null && d5Var.isShowing()) {
                wVar.d();
            }
        }
        l7();
        rg0.j1.i();
        String str3 = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_PAY_OFFLINE_JUMPINFOPAGE_DATA_STRING_SYNC, "");
        if (x8.K0(str3)) {
            this.Q.setVisibility(8);
        } else {
            this.T = new m3(null);
            try {
                m3.a(this.T, new JSONObject(str3));
                if (x8.K0(this.T.f143872b)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletOfflineCoinPurseUI", "title is null, can not show info page", null);
                    this.Q.setVisibility(8);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "show jump info layout", null);
                    if (!this.U) {
                        this.U = true;
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14515, 5);
                    }
                    this.Q.setVisibility(0);
                    if (x8.K0(this.T.f143871a)) {
                        this.R.setVisibility(8);
                    } else {
                        this.R.setUrl(this.T.f143871a);
                        this.R.setVisibility(0);
                    }
                    this.S.setText(this.T.f143872b);
                    this.Q.setOnClickListener(new l1(this));
                }
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletOfflineCoinPurseUI", "parse jumpinfo json fail : %s", e16.getMessage());
                this.Q.setVisibility(8);
            }
        }
        com.tencent.mm.wallet_core.model.n1.d(10, 0);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        com.tencent.mm.app.x xVar = com.tencent.mm.app.x.INSTANCE;
        g0Var.c(14163, 3, Integer.valueOf(1 ^ (xVar.f51246n ? 1 : 0)), Integer.valueOf(w4.s(com.tencent.mm.sdk.platformtools.a3.f181960a) ? 1 : 0), Integer.valueOf(com.tencent.mm.plugin.offline.c0.da().aa().b()));
        g0Var.idkeyStat(135L, 67L, 1L, true);
        if (w4.s(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
            g0Var.idkeyStat(135L, 32L, 1L, true);
        } else {
            g0Var.idkeyStat(135L, 33L, 1L, true);
        }
        if (xVar.f51246n) {
            g0Var.idkeyStat(135L, 34L, 1L, true);
        } else {
            g0Var.idkeyStat(135L, 35L, 1L, true);
        }
    }

    public final void R6(Bankcard bankcard, boolean z16) {
        if (bankcard == null) {
            return;
        }
        String str = bankcard.field_bindSerial;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "doSelectBackcard tempSerial:%s\uff0cmBindSerial\uff1a%s", str, this.f143740t);
        if (TextUtils.isEmpty(str) || str.equals(this.f143740t)) {
            return;
        }
        Z6(bankcard);
        Y6();
        i7(0, z16);
        Q6(true);
    }

    public final void S6(final Bankcard bankcard, final boolean z16, final Runnable runnable) throws Throwable {
        if (bankcard == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "doSelectPaymentCompat: %s", bankcard.field_bindSerial);
        if (bankcard.field_bindSerial.equals(this.f143740t)) {
            return;
        }
        if (pd3.l.f() == 2) {
            if (nd3.b.f310273n) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WalletOfflineCoinPurseUI", "is doing setpayment, skip", null);
                f7();
                return;
            } else {
                showLoading(false);
                new nd3.b(bankcard.field_bindSerial, bankcard.field_bankcardType, bankcard.field_defaultCardState).j().s(new a65.a() { // from class: com.tencent.mm.plugin.offline.ui.WalletOfflineCoinPurseUI$$a
                    @Override // a65.a
                    public final Object call(Object obj) throws Throwable {
                        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
                        int i16 = WalletOfflineCoinPurseUI.f143701v2;
                        WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = this.f143758a;
                        walletOfflineCoinPurseUI.hideLoading();
                        if (!walletOfflineCoinPurseUI.isFinishing() && !walletOfflineCoinPurseUI.isDestroyed()) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "setpayment response: %s, %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
                            if (fVar.f66520a == 0 && fVar.f66521b == 0) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "setpayment response retcode: %s, %s", Integer.valueOf(((tp5) fVar.f66523d).f410925d), ((tp5) fVar.f66523d).f410926e);
                                tp5 tp5Var = (tp5) fVar.f66523d;
                                if (tp5Var.f410925d == 0) {
                                    walletOfflineCoinPurseUI.f143704b2 = null;
                                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_OFFLINE_PREFER_CARD_CHANGE_WORDING_STRING_SYNC, "");
                                    walletOfflineCoinPurseUI.l7();
                                    walletOfflineCoinPurseUI.R6(bankcard, z16);
                                    Runnable runnable2 = runnable;
                                    if (runnable2 != null) {
                                        runnable2.run();
                                    }
                                } else if (!x8.K0(tp5Var.f410926e)) {
                                    tw4.e1.s(walletOfflineCoinPurseUI.getContext(), ((tp5) fVar.f66523d).f410926e, "", new WalletOfflineCoinPurseUI$$c());
                                }
                            } else {
                                tw4.e1.x(walletOfflineCoinPurseUI.getContext(), walletOfflineCoinPurseUI.getString(R.string.krq), "", walletOfflineCoinPurseUI.getString(R.string.vj), new WalletOfflineCoinPurseUI$$d());
                            }
                        }
                        return null;
                    }
                }).m(this);
                return;
            }
        }
        this.f143704b2 = null;
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_OFFLINE_PREFER_CARD_CHANGE_WORDING_STRING_SYNC, "");
        l7();
        R6(bankcard, z16);
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void T6() {
        Bankcard bankcardA = pd3.e.f326649a.a(false);
        this.f143746v = bankcardA;
        if (bankcardA != null) {
            this.f143740t = bankcardA.field_bindSerial;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "initBindSerial(): %s", this.f143740t);
    }

    public final void U6() {
        int size = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().a(true).size();
        Bankcard bankcardD = pd3.l.d(false);
        this.J1.getClass();
        if (com.tencent.mm.plugin.offline.c0.da().sa().f310277b != null) {
            this.f143709f = 7;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "refreshState STATE_FREEZE", null);
            return;
        }
        if (!w4.s(getBaseContext())) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "refreshState STATE_DISCONNECT_NETWORK", null);
            this.f143709f = 6;
            return;
        }
        if (pd3.l.k()) {
            if (size == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "refreshState offline is create bindCount == 0", null);
                this.f143709f = 1;
                return;
            } else if (size == 0 || bankcardD != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "refreshState STATE_FEE_CAN_USE", null);
                this.f143709f = 5;
                return;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "refreshState offline is create bindCount != 0 && bankcard == null", null);
                this.f143709f = 2;
                return;
            }
        }
        if (size == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "refreshState offline is not create bindCount == 0", null);
            this.f143709f = 1;
        } else if (size == 0 || bankcardD != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "refreshState STATE_FEE_CAN_USE", null);
            this.f143709f = 5;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "refreshState offline is not create bindCount != 0 && bankcard == null", null);
            this.f143709f = 2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void V6(boolean r23, boolean r24) {
        /*
            r22 = this;
            r0 = r22
            r1 = 1
            java.util.List r2 = pd3.l.c(r1)
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            int r2 = r2.size()
            r3 = 0
            java.lang.String r4 = "MicroMsg.WalletOfflineCoinPurseUI"
            r5 = 0
            java.lang.Integer r6 = java.lang.Integer.valueOf(r5)
            if (r2 < r1) goto L64
            java.lang.String r2 = "refreshUI tempList size > 0"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r2, r3)
            r22.T6()
            r22.Y6()
            android.view.View r2 = r0.C
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.lang.ThreadLocal r4 = je0.c.f279565a
            r3.add(r6)
            java.util.Collections.reverse(r3)
            java.lang.Object[] r8 = r3.toArray()
            java.lang.String r9 = "com/tencent/mm/plugin/offline/ui/WalletOfflineCoinPurseUI"
            java.lang.String r10 = "refreshUI"
            java.lang.String r11 = "(ZZ)V"
            java.lang.String r12 = "android/view/View_EXEC_"
            java.lang.String r13 = "setVisibility"
            java.lang.String r14 = "(I)V"
            r7 = r2
            ie0.a.d(r7, r8, r9, r10, r11, r12, r13, r14)
            java.lang.Object r3 = r3.get(r5)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r2.setVisibility(r3)
            java.lang.String r8 = "com/tencent/mm/plugin/offline/ui/WalletOfflineCoinPurseUI"
            java.lang.String r9 = "refreshUI"
            java.lang.String r10 = "(ZZ)V"
            java.lang.String r11 = "android/view/View_EXEC_"
            java.lang.String r12 = "setVisibility"
            java.lang.String r13 = "(I)V"
            ie0.a.f(r7, r8, r9, r10, r11, r12, r13)
            goto Laa
        L64:
            android.view.View r2 = r0.C
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.lang.ThreadLocal r8 = je0.c.f279565a
            r7.add(r6)
            java.util.Collections.reverse(r7)
            java.lang.Object[] r15 = r7.toArray()
            java.lang.String r16 = "com/tencent/mm/plugin/offline/ui/WalletOfflineCoinPurseUI"
            java.lang.String r17 = "refreshUI"
            java.lang.String r18 = "(ZZ)V"
            java.lang.String r19 = "android/view/View_EXEC_"
            java.lang.String r20 = "setVisibility"
            java.lang.String r21 = "(I)V"
            r14 = r2
            ie0.a.d(r14, r15, r16, r17, r18, r19, r20, r21)
            java.lang.Object r6 = r7.get(r5)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            r2.setVisibility(r6)
            java.lang.String r15 = "com/tencent/mm/plugin/offline/ui/WalletOfflineCoinPurseUI"
            java.lang.String r16 = "refreshUI"
            java.lang.String r17 = "(ZZ)V"
            java.lang.String r18 = "android/view/View_EXEC_"
            java.lang.String r19 = "setVisibility"
            java.lang.String r20 = "(I)V"
            ie0.a.f(r14, r15, r16, r17, r18, r19, r20)
            java.lang.String r2 = "refreshUI tempList== null or size is 0"
            com.tencent.mm.sdk.platformtools.m2.e(r4, r2, r3)
        Laa:
            if (r23 == 0) goto Laf
            r0.i7(r5, r5)
        Laf:
            r2 = r24
            r0.Q6(r2)
            boolean r2 = pd3.l.k()
            if (r2 == 0) goto Ld4
            java.lang.Class<com.tencent.mm.plugin.offline.ui.z3> r2 = com.tencent.mm.plugin.offline.ui.z3.class
            androidx.lifecycle.c1 r2 = r0.component(r2)
            com.tencent.mm.plugin.offline.ui.z3 r2 = (com.tencent.mm.plugin.offline.ui.z3) r2
            wq4.hg0 r2 = r2.f143966d
            if (r2 == 0) goto Lcc
            int r2 = r2.f400772d
            if (r2 != 0) goto Lcb
            goto Lcc
        Lcb:
            r1 = r5
        Lcc:
            if (r1 == 0) goto Ld4
            android.widget.RelativeLayout r1 = r0.F
            r1.setVisibility(r5)
            goto Lda
        Ld4:
            android.widget.RelativeLayout r1 = r0.F
            r2 = 4
            r1.setVisibility(r2)
        Lda:
            r22.e7()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.offline.ui.WalletOfflineCoinPurseUI.V6(boolean, boolean):void");
    }

    public final void X6(boolean z16) throws Throwable {
        Bankcard bankcardA;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "resetDefaultBankcard", null);
        pd3.e eVar = pd3.e.f326649a;
        pd3.c cVar = pd3.e.f326650b;
        if (cVar == null) {
            kotlin.jvm.internal.o.o("sImpl");
            throw null;
        }
        cVar.a();
        if (!z16 || (bankcardA = eVar.a(true)) == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "newCard : %s\uff0coldCard\uff1a\uff1a%s", bankcardA.field_bindSerial, this.f143740t);
        if (pd3.l.f() != 2) {
            S6(bankcardA, false, null);
        }
        Bankcard bankcard = this.f143746v;
        if (!(bankcard != null && bankcard.I0())) {
            this.E1 = false;
        } else {
            W6(8);
            this.E1 = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Y6() {
        /*
            Method dump skipped, instructions count: 685
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.offline.ui.WalletOfflineCoinPurseUI.Y6():void");
    }

    public final void Z6(Bankcard bankcard) {
        if (bankcard == null) {
            return;
        }
        String bindSerial = bankcard.field_bindSerial;
        this.f143740t = bindSerial;
        this.f143746v = bankcard;
        pd3.e eVar = pd3.e.f326649a;
        kotlin.jvm.internal.o.g(bindSerial, "bindSerial");
        pd3.c cVar = pd3.e.f326650b;
        if (cVar == null) {
            kotlin.jvm.internal.o.o("sImpl");
            throw null;
        }
        cVar.d(bindSerial);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "set current bindSerial: %s, %s", this.f143740t, bankcard.field_bankcardType);
    }

    public final void a7(boolean z16) throws Resources.NotFoundException {
        boolean z17;
        if (!pd3.l.k()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "unOpen %s", Boolean.valueOf(pd3.l.k()));
            return;
        }
        if (pd3.l.f() == 2) {
            int iO = rg0.j1.d().o();
            if (iO == 6 || iO == 4) {
                z17 = true;
            } else {
                f7();
                z17 = false;
            }
            if (!z17) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WalletOfflineCoinPurseUI", "network disabled", null);
                return;
            }
        }
        if (((ArrayList) pd3.l.c(false)).size() < 1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletOfflineCoinPurseUI", "getBindBankCardList == null or size < 1", null);
            this.D.setVisibility(8);
            return;
        }
        ArrayList arrayListA = rf4.l1.a(true);
        if (z16 && this.B1 == null) {
            this.B1 = new ye4.d(this);
        } else {
            this.B1 = null;
            this.B1 = new ye4.d(this);
        }
        this.A1 = -1;
        this.B1.c();
        Bankcard bankcard = null;
        int i16 = 0;
        for (int i17 = 0; i17 < arrayListA.size(); i17++) {
            Bankcard bankcard2 = (Bankcard) arrayListA.get(i17);
            if (!x8.K0(bankcard2.field_bindSerial) && this.f143740t.equals(bankcard2.field_bindSerial)) {
                i16 = i17;
                bankcard = bankcard2;
            }
        }
        if (bankcard != null) {
            arrayListA.remove(bankcard);
            arrayListA.add(0, bankcard);
            i16 = 0;
        }
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_payment_select_remove_confirm_button_android, false);
        ye4.d dVar = this.B1;
        dVar.f435242c = new p2(this, arrayListA);
        if (zNa) {
            dVar.f435243d = new q2(this, arrayListA);
        } else {
            dVar.f435240a.F = new r2(this, arrayListA);
        }
        if (zNa && zNa) {
            g4 g4Var = new g4(this);
            g4Var.t(0, "", true);
            ye4.d dVar2 = this.B1;
            s2 s2Var = new s2(this);
            dVar2.f435246g = g4Var;
            dVar2.f435244e = s2Var;
        }
        View viewInflate = View.inflate(this, R.layout.d79, null);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.khl);
        linearLayout.setFocusable(true);
        linearLayout.setContentDescription(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.hdr) + com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.hdq));
        com.tencent.mm.wallet_core.ui.r1.d((TextView) viewInflate.findViewById(R.id.khk));
        viewInflate.findViewById(R.id.khf).setOnClickListener(new t2(this));
        viewInflate.findViewById(R.id.khf).setContentDescription(getString(R.string.kdv));
        ye4.d dVar3 = this.B1;
        dVar3.f435250k = true;
        dVar3.f435240a.w(getResources().getString(R.string.kl_));
        ye4.d dVar4 = this.B1;
        dVar4.f435252m = i16;
        dVar4.f435251l = true;
        dVar4.f435240a.s(viewInflate);
        dVar4.f435249j = viewInflate;
        this.B1.d();
        com.tencent.mm.sdk.platformtools.x3.i(new u2(this, linearLayout), 500L);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13955, 3);
    }

    @Override // com.tencent.mm.ui.MMActivity, tw4.b1
    public void addDialog(Dialog dialog) {
        if ((dialog instanceof com.tencent.mm.ui.widget.dialog.g0) && this.f143749w1) {
            this.f143752x1 = true;
            dialog.setOnDismissListener(new x1(this, ((com.tencent.mm.ui.widget.dialog.g0) dialog).L));
        } else if ((dialog instanceof com.tencent.mm.ui.widget.dialog.h2) && this.f143749w1) {
            this.f143752x1 = true;
            dialog.setOnDismissListener(new y1(this));
        }
        super.addDialog(dialog);
    }

    public final void b7() {
        rf4.r0 r0Var = this.Y1;
        if (r0Var == null || !r0Var.f345106a) {
            OfflineAlertView offlineAlertView = this.L1;
            if (offlineAlertView.f143689d == 8) {
                offlineAlertView.a();
                return;
            }
            return;
        }
        if (this.L1.d(8)) {
            OfflineAlertView offlineAlertView2 = this.L1;
            if (offlineAlertView2.f143689d == 8) {
                offlineAlertView2.a();
            }
            OfflineAlertView offlineAlertView3 = this.L1;
            View view = this.f143750x;
            rf4.r0 r0Var2 = this.Y1;
            offlineAlertView3.f143689d = 8;
            offlineAlertView3.setVisibility(0);
            offlineAlertView3.f143692g = false;
            offlineAlertView3.f143691f.removeAllViews();
            View viewInflate = LayoutInflater.from(offlineAlertView3.getContext()).inflate(R.layout.d7e, offlineAlertView3.f143691f, false);
            offlineAlertView3.f143691f.addView(viewInflate);
            TextView textView = (TextView) viewInflate.findViewById(R.id.j97);
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.nqv);
            Button button = (Button) viewInflate.findViewById(R.id.h5h);
            WeImageView weImageView = (WeImageView) viewInflate.findViewById(R.id.h7o);
            weImageView.setImageResource(R.raw.icons_outlined_info);
            weImageView.setIconColor(offlineAlertView3.getResources().getColor(R.color.aa2));
            String strF = com.tencent.mm.sdk.platformtools.k2.f(com.tencent.mm.sdk.platformtools.a3.f181960a);
            rf4.q0 q0VarB = (strF.equals("zh_CN") || strF.equals("zh_HK") || strF.equals("zh_TW")) ? offlineAlertView3.b(r0Var2, strF) : offlineAlertView3.b(r0Var2, "en");
            if (q0VarB != null) {
                textView.setText(q0VarB.f345098a);
                textView2.setText(q0VarB.f345099b);
                button.setText(q0VarB.f345100c);
            }
            button.setTextColor(offlineAlertView3.getResources().getColor(R.color.io));
            button.setBackgroundResource(R.drawable.jk);
            button.setOnClickListener(new n(offlineAlertView3, r0Var2));
            view.post(new o(offlineAlertView3, view, viewInflate));
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20258, 1);
        }
    }

    public final void c7() {
        if (!this.f143747v1 && this.L1.d(4)) {
            rg0.j1.i();
            if (((Boolean) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_ADDRESS_HAS_SHOW_WALLETOFFLINE2_DIALOG_BOOLEAN_SYNC, Boolean.FALSE)).booleanValue() || this.L1.e()) {
                return;
            }
            d7();
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean checkProcLife() {
        return false;
    }

    public final void d7() {
        if (this.L1.d(4)) {
            OfflineAlertView offlineAlertView = this.L1;
            View view = this.f143750x;
            offlineAlertView.setVisibility(0);
            offlineAlertView.f143691f.removeAllViews();
            View viewInflate = LayoutInflater.from(offlineAlertView.getContext()).inflate(R.layout.d7b, (ViewGroup) null);
            offlineAlertView.f143691f.addView(viewInflate);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13750, 1);
            offlineAlertView.f143689d = 4;
            TextView textView = (TextView) offlineAlertView.f143690e.findViewById(R.id.h5h);
            if (textView != null) {
                textView.setOnClickListener(new u(offlineAlertView));
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OfflineAlertView", "iKnowBtn is null!", null);
            }
            TextView textView2 = (TextView) offlineAlertView.f143690e.findViewById(R.id.nxl);
            if (textView2 != null) {
                textView2.setText(R.string.krp);
                com.tencent.mm.wallet_core.ui.r1.y0(textView2, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.krp), 0, textView2.length(), new com.tencent.mm.wallet_core.ui.a0((com.tencent.mm.wallet_core.ui.z) new v(offlineAlertView), true), offlineAlertView.f143690e.getContext());
                com.tencent.mm.wallet_core.ui.r1.k(textView2, is4.a.h(offlineAlertView.getContext(), R.dimen.c9));
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OfflineAlertView", "moreTV is null!", null);
            }
            view.post(new w(offlineAlertView, view, viewInflate));
        }
    }

    public final void e7() {
        if (this.f143726o2 || w4.s(getBaseContext()) || com.tencent.mm.plugin.offline.c0.da().aa().b() != 0) {
            return;
        }
        this.f143726o2 = true;
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OfflineErrorHelper", "offline code size is 0, show check network error dialog", null);
        tw4.e1.F(this, getString(R.string.l1f), null, false, new g0(this));
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletOfflineCoinPurseUI", "network disconnect and code count == 0", null);
    }

    public final void f7() {
        if (this.f143754y0 != null && getContext() != null && (getContext() instanceof Activity) && !getContext().isDestroyed()) {
            this.f143754y0.cancel();
        }
        AppCompatActivity context = getContext();
        int i16 = c4.f198366n;
        b4 b4Var = new b4(context);
        b4Var.f198353c = getString(R.string.krq);
        b4Var.b(R.raw.icons_filled_info);
        this.f143754y0 = b4Var.c();
    }

    public final void g7() {
        if (this.L1.d(1)) {
            OfflineAlertView offlineAlertView = this.L1;
            if (offlineAlertView.f143689d == 1) {
                offlineAlertView.a();
            }
            boolean zY = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().y();
            boolean zX = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().x();
            rf4.v1 v1Var = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().f345168f;
            boolean z16 = false;
            if (v1Var != null) {
                if ((v1Var.field_is_reg == 1) && v1Var.field_isDomesticUser) {
                    if (v1Var.field_authen_account_type == 0) {
                        z16 = true;
                    }
                }
            }
            if (zY || zX || z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "unreg: %B, simplereg: %B, isRegButUnRealname: %B", Boolean.valueOf(zY), Boolean.valueOf(zX), Boolean.valueOf(z16));
                this.L1.f(this.f143750x, new d2(this), 1);
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d7a;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return super.getResources();
    }

    public final void h7() {
        if (this.L1.d(3)) {
            OfflineAlertView offlineAlertView = this.L1;
            if (offlineAlertView.f143689d == 3) {
                offlineAlertView.a();
            }
            String strMa = com.tencent.mm.plugin.offline.c0.da().ma(196617);
            boolean zG = com.tencent.mm.wallet_core.model.g.c().g(strMa);
            boolean zK = pd3.l.k();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "show unopened alert, %B, %B", Boolean.valueOf(zG), Boolean.valueOf(zK));
            if (zG && zK) {
                return;
            }
            if (!zG) {
                rg0.j1.i();
                String str = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_OFFLINE_IEMI_STRING_SYNC, "");
                if (str == null || !str.equals(vn.w0.g(true))) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", " WalletOfflineEntranceUI iemi is diff between create and getToken", null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", " WalletOfflineEntranceUI iemi is same between create and getToken", null);
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "WalletOfflineEntranceUI CertUtil.getInstance().isCertExist(cn) is false ,cn == " + strMa + " ,recreate offline", null);
                pd3.l.a();
            }
            this.F.setVisibility(4);
            this.L1.f(this.f143750x, new e2(this), 3);
        }
    }

    public final void i7(final int i16, boolean z16) {
        if (!pd3.l.k()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WalletOfflineCoinPurseUI", "offline is not create!", null);
            return;
        }
        hg0 hg0Var = ((z3) component(z3.class)).f143966d;
        if (!(hg0Var == null || hg0Var.f400772d == 0)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WalletOfflineCoinPurseUI", "token is disabled", null);
            return;
        }
        if (nd3.b.f310273n) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WalletOfflineCoinPurseUI", "is doing setofflinepayment, skip update code", null);
            return;
        }
        if (this.f143746v == null || pd3.l.f() != 2 || z16 || rf4.l1.b(this.f143746v)) {
            k7(i16);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "update undefault card, need do setpayment", null);
        Bankcard bankcard = this.f143746v;
        new nd3.b(bankcard.field_bindSerial, bankcard.field_bankcardType, bankcard.field_defaultCardState).j().s(new a65.a() { // from class: com.tencent.mm.plugin.offline.ui.WalletOfflineCoinPurseUI$$b
            @Override // a65.a
            public final Object call(Object obj) throws NumberFormatException {
                com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
                int i17 = WalletOfflineCoinPurseUI.f143701v2;
                WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = this.f143762a;
                if (walletOfflineCoinPurseUI.isFinishing() || walletOfflineCoinPurseUI.isDestroyed()) {
                    return null;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "setpayment response: %s, %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
                if (fVar.f66520a != 0 || fVar.f66521b != 0) {
                    return null;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "setpayment response retcode: %s, %s", Integer.valueOf(((tp5) fVar.f66523d).f410925d), ((tp5) fVar.f66523d).f410926e);
                if (((tp5) fVar.f66523d).f410925d != 0) {
                    return null;
                }
                walletOfflineCoinPurseUI.k7(i16);
                walletOfflineCoinPurseUI.Q6(true);
                return null;
            }
        }).m(this);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        ScrollView scrollView = (ScrollView) findViewById(R.id.khh);
        this.f143748w = scrollView;
        scrollView.setBackgroundColor(getResources().getColor(R.color.af));
        OfflineAlertView offlineAlertView = (OfflineAlertView) findViewById(R.id.khc);
        this.L1 = offlineAlertView;
        offlineAlertView.a();
        this.L1.setDialogState(new i1(this));
        com.tencent.mm.wallet_core.model.g.c().f(getApplicationContext());
        int i16 = this.f143715i;
        if (i16 == 3 || i16 == 10 || i16 == 11 || i16 == 12) {
            setMMTitle(R.string.l1l);
        } else {
            setMMTitle(R.string.l1m);
        }
        a1 a1Var = new a1(this, this);
        this.J1 = a1Var;
        a1Var.f143784d = (Vibrator) a1Var.f143781a.getSystemService("vibrator");
        com.tencent.mm.wallet_core.ui.w wVar = new com.tencent.mm.wallet_core.ui.w(this, true);
        this.I1 = wVar;
        wVar.a();
        this.f143750x = findViewById(R.id.pev);
        this.f143753y = (ImageView) findViewById(R.id.peu);
        this.f143756z = (ImageView) findViewById(R.id.pau);
        this.A = (TextView) findViewById(R.id.paw);
        this.C = findViewById(R.id.pf7);
        this.D = (TextView) findViewById(R.id.pf9);
        WeImageView weImageView = (WeImageView) findViewById(R.id.pf6);
        this.E = weImageView;
        weImageView.setEnableColorFilter(false);
        this.F = (RelativeLayout) findViewById(R.id.pd1);
        this.G = (LinearLayout) findViewById(R.id.pfb);
        this.H = (CdnImageView) findViewById(R.id.pfc);
        this.I = (TextView) findViewById(R.id.pfa);
        this.f143702J = (TextView) findViewById(R.id.pf_);
        this.C.post(new m1(this));
        this.F.setOnClickListener(new n1(this));
        ImageView imageView = this.f143753y;
        View.OnClickListener onClickListener = this.f143724n2;
        imageView.setOnClickListener(onClickListener);
        this.f143756z.setOnClickListener(onClickListener);
        this.A.setOnClickListener(onClickListener);
        this.C.setClickable(true);
        this.C.setOnClickListener(new p1(this));
        this.f143707e = System.currentTimeMillis();
        j3 j3Var = new j3(this);
        this.K = j3Var;
        ((i60.o) ((j60.m) bv4.n0.c(j60.m.class))).getClass();
        com.tencent.mm.plugin.newtips.model.i.a(j3Var);
        ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
        ke0.a aVarG = ke0.a.g();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.NEW_BANDAGE_DATASOURCE_F2F_COLLECT_STRING_SYNC;
        com.tencent.mm.storage.y2 y2Var2 = com.tencent.mm.storage.y2.NEW_BANDAGE_WATCHER_WALLET_COMMON_STRING_SYNC;
        boolean zD = aVarG.d(y2Var, y2Var2);
        com.tencent.mm.plugin.newtips.model.q qVar = com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_NEW;
        if (zD) {
            rg0.j1.i();
            String str = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_FACING_REDDOT_WORDING_STRING_SYNC, "");
            if (x8.K0(str)) {
                j3Var.f143963d.setVisibility(0);
                j3Var.p(qVar, true);
            } else {
                j3Var.f143964e.setText(str);
                j3Var.f143964e.setVisibility(0);
                j3Var.f143965f.setVisibility(0);
                j3Var.p(com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_REDPOINT_TITLE, true);
            }
        }
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        jc3.i.ga().k(this.K);
        p3 p3Var = new p3(this);
        this.L = p3Var;
        ((i60.o) ((j60.m) bv4.n0.c(j60.m.class))).getClass();
        com.tencent.mm.plugin.newtips.model.i.a(p3Var);
        ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
        if (ke0.a.g().d(com.tencent.mm.storage.y2.NEW_BANDAGE_DATASOURCE_QR_REWARD_STRING_SYNC, y2Var2)) {
            p3Var.f143963d.setVisibility(0);
            p3Var.p(qVar, true);
        }
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        jc3.i.ga().k(this.L);
        b3 b3Var = new b3(this);
        this.M = b3Var;
        ((i60.o) ((j60.m) bv4.n0.c(j60.m.class))).getClass();
        com.tencent.mm.plugin.newtips.model.i.a(b3Var);
        ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
        if (ke0.a.g().d(com.tencent.mm.storage.y2.NEW_BANDAGE_DATASOURCE_GROUP_PAY_STRING_SYNC, y2Var2)) {
            b3Var.f143963d.setVisibility(0);
            b3Var.p(qVar, true);
        }
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        jc3.i.ga().k(this.M);
        l3 l3Var = new l3(this);
        this.N = l3Var;
        ((i60.o) ((j60.m) bv4.n0.c(j60.m.class))).getClass();
        com.tencent.mm.plugin.newtips.model.i.a(l3Var);
        ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
        if (ke0.a.g().d(com.tencent.mm.storage.y2.NEW_BANDAGE_DATASOURCE_F2F_HB_STRING_SYNC, y2Var2)) {
            l3Var.f143963d.setVisibility(0);
            l3Var.p(qVar, true);
        }
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        jc3.i.ga().k(this.N);
        this.P = new g3(this);
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        jc3.i.ga().k(this.P);
        int i17 = this.f143715i;
        if (i17 == 3 || i17 == 10 || i17 == 11 || i17 == 12) {
            this.V.setVisibility(8);
            this.W.setVisibility(8);
            this.X.setVisibility(8);
            this.Y.setVisibility(8);
        } else {
            this.Y.setVisibility(0);
            this.Z.setVisibility(0);
            boolean zAa = ((i60.o) ((j60.m) bv4.n0.c(j60.m.class))).aa(this.K);
            boolean zAa2 = ((i60.o) ((j60.m) bv4.n0.c(j60.m.class))).aa(this.M);
            boolean zAa3 = ((i60.o) ((j60.m) bv4.n0.c(j60.m.class))).aa(this.N);
            boolean zAa4 = ((i60.o) ((j60.m) bv4.n0.c(j60.m.class))).aa(this.L);
            boolean zAa5 = ((i60.o) ((j60.m) bv4.n0.c(j60.m.class))).aa(this.P);
            if (((Boolean) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_PAY_OR_RECV_HAS_SHOW_RED_DOT_BOOLEAN_SYNC, Boolean.FALSE)).booleanValue()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "no need scroll", null);
            } else {
                getWindow().getDecorView().post(new k1(this, zAa, zAa4, zAa2, zAa3, zAa5));
            }
            TextView textView = (TextView) findViewById(R.id.ade);
            ImageView imageView2 = (ImageView) findViewById(R.id.adc);
            if (this.Q1) {
                textView.setText(R.string.ado);
                imageView2.setImageResource(R.raw.icons_outlined_transfer);
                imageView2.getDrawable().setColorFilter(getResources().getColor(R.color.BW_100_Alpha_0_9), PorterDuff.Mode.SRC_ATOP);
            } else {
                textView.setText(R.string.af0);
                imageView2.setImageResource(R.raw.bank_remit_transfer);
                imageView2.clearColorFilter();
            }
        }
        this.Q = (LinearLayout) findViewById(R.id.pcz);
        this.R = (CdnImageView) findViewById(R.id.pcy);
        this.S = (TextView) findViewById(R.id.pd0);
        this.f143728p0 = (LinearLayout) findViewById(R.id.pd2);
        this.f143751x0 = (TextView) findViewById(R.id.pd3);
        if (pd3.l.k()) {
            this.J1.getClass();
            if (com.tencent.mm.plugin.offline.c0.da().sa().f310277b != null) {
                this.J1.e(com.tencent.mm.plugin.offline.c0.da().sa().f310277b);
            }
        }
        U6();
        V6(true, true);
        e4 e4Var = this.f143736r2;
        long j16 = this.f143733q2;
        e4Var.c(j16, j16);
        int i18 = pd3.l.f326664g;
        if (i18 == 3 && pd3.l.f326667j) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "The scene is from card detail ui, is marked!", null);
            int i19 = pd3.l.f326665h;
            long j17 = pd3.l.f326666i;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j18 = ((i19 * 1000) + j17) - jCurrentTimeMillis;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "expire_time:" + i19 + " beginTime:" + j17 + " now:" + jCurrentTimeMillis + " interval:" + j18, null);
            if (pd3.l.f326665h <= 0 || pd3.l.f326666i <= 0 || j18 <= 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletOfflineCoinPurseUI", "not to start card expire timer!", null);
            } else {
                e4 e4Var2 = this.f143742t2;
                if (!e4Var2.e()) {
                    e4Var2.d();
                }
                e4Var2.c(j18, j18);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "start card expire timer!", null);
            }
        } else if (i18 == 3) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "The scene is from card detail ui, not need to mark!", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "The scene is from %d, not need to start timer!", Integer.valueOf(i18));
        }
        e7();
        WalletGetBulletinEvent walletGetBulletinEvent = new WalletGetBulletinEvent();
        walletGetBulletinEvent.f52296g.f212979a = "5";
        walletGetBulletinEvent.f181874d = new j1(this, walletGetBulletinEvent);
        walletGetBulletinEvent.e();
    }

    public void j7() {
        e4 e4Var = this.f143736r2;
        if (!e4Var.e()) {
            e4Var.d();
        }
        i7(0, false);
        Q6(true);
        this.f143738s1 = false;
        long j16 = this.f143733q2;
        e4Var.c(j16, j16);
    }

    public final void k7(int i16) throws NumberFormatException {
        com.tencent.mm.plugin.offline.n nVarAa = com.tencent.mm.plugin.offline.c0.da().aa();
        int i17 = this.f143715i;
        String str = this.B;
        nVarAa.getClass();
        Integer numValueOf = Integer.valueOf(i17);
        Integer numValueOf2 = Integer.valueOf(i16);
        boolean z16 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineCodesMgr", "generatetKey scene %s isSnapshot %s stack: %s", numValueOf, numValueOf2, com.tencent.mm.sdk.platformtools.c4.b(true));
        String strA = nVarAa.a(i17, i16, str);
        this.f143732q1 = strA;
        this.f143729p1 = strA;
        com.tencent.mm.sdk.platformtools.c4.b(true);
        wq4.r1 r1VarB = rf4.g0.b();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f143729p1);
        rg0.j1.i();
        sb6.append(rj.v.a(rg0.j1.b().h()));
        String strA2 = com.tencent.mm.sdk.platformtools.z2.a(sb6.toString());
        if (r1VarB != null) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13444, r1VarB.f408632i, r1VarB.f408633m, Long.valueOf(r1VarB.f408631h), strA2, r1VarB.f408634n, r1VarB.f408635o, r1VarB.f408636p);
        }
        if (x8.K0(strA)) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.c(14163, 1, Integer.valueOf(!com.tencent.mm.app.x.INSTANCE.f51246n ? 1 : 0), Integer.valueOf(w4.s(getBaseContext()) ? 1 : 0));
            g0Var.idkeyStat(135L, 26L, 1L, true);
            if (w4.s(getBaseContext())) {
                g0Var.idkeyStat(135L, 28L, 1L, true);
            } else {
                g0Var.idkeyStat(135L, 27L, 1L, true);
            }
        }
    }

    public final void l7() throws Throwable {
        boolean z16;
        String str;
        if (!(pd3.l.f() == 2) || x8.K0(this.f143704b2)) {
            this.f143728p0.setVisibility(8);
            z16 = false;
        } else {
            this.f143728p0.setVisibility(0);
            this.f143751x0.setText(this.f143704b2);
            z16 = true;
        }
        if (z16) {
            return;
        }
        nm4 nm4Var = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().f345176n;
        if (nm4Var == null) {
            this.G.setVisibility(8);
            return;
        }
        if (nm4Var.f405777d == 1) {
            om4 om4Var = nm4Var.f405778e;
            if (om4Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletOfflineCoinPurseUI", "offlineGuideBar.guide_data == null", null);
                this.G.setVisibility(8);
                return;
            }
            String str2 = om4Var.f406677d;
            if (((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().g(str2, false, false) == null) {
                Object[] objArr = new Object[1];
                boolean z17 = x8.f182599a;
                objArr[0] = str2 != null ? str2 : "";
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletOfflineCoinPurseUI", "updateOfflineGuideBar bindSerial(%s) is null bankcard!", objArr);
                this.G.setVisibility(8);
                return;
            }
            Bankcard bankcard = this.f143746v;
            if (bankcard != null && (str = bankcard.field_bindSerial) != null && x8.D0(nm4Var.f405778e.f406677d, str)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "updateOfflineGuideBar defaultBankcard(%s) == bindSerial(%s)", bankcard.field_bindSerial, nm4Var.f405778e.f406677d);
                this.G.setVisibility(8);
                return;
            }
        }
        if (this.G.isShown() && this.G.getTag() != null && (this.G.getTag() instanceof nm4) && x8.C0((nm4) this.G.getTag(), nm4Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "", null);
            return;
        }
        if (nm4Var.f405779f == 0) {
            this.G.setVisibility(8);
            return;
        }
        if (!this.f143755y1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletOfflineCoinPurseUI", "isShowGuideBar == false", null);
            return;
        }
        int visibility = this.G.getVisibility();
        this.G.setTag(nm4Var);
        this.G.setVisibility(0);
        int iD = com.tencent.mm.sdk.platformtools.j.d(this, 20.0f);
        this.H.b(nm4Var.f405785o, iD, iD, -1);
        this.I.setText(nm4Var.f405780g);
        this.f143702J.setText(nm4Var.f405782i);
        oj.o0(this.f143702J.getPaint(), 0.8f);
        int i16 = nm4Var.f405777d;
        if (i16 == 1) {
            if (!x8.K0(nm4Var.f405786p) && this.G.getBackground() != null) {
                this.G.getBackground().setColorFilter(Color.parseColor(nm4Var.f405786p), PorterDuff.Mode.SRC);
            }
            this.I.setTextColor(Color.parseColor(nm4Var.f405781h));
            this.f143702J.setTextColor(Color.parseColor(nm4Var.f405783m));
            this.f143702J.setTag(nm4Var.f405778e.f406677d);
            this.f143702J.setOnClickListener(new r1(this));
            W6(1);
            this.F1 = true;
        } else if (i16 == 2) {
            if (!x8.K0(nm4Var.f405786p) && this.G.getBackground() != null) {
                this.G.getBackground().setColorFilter(N6(Long.parseLong(nm4Var.f405786p.substring(2), 16)), PorterDuff.Mode.SRC);
            }
            this.I.setTextColor(N6(Long.parseLong(nm4Var.f405781h.substring(2), 16)));
            this.f143702J.setTextColor(N6(Long.parseLong(nm4Var.f405783m.substring(2), 16)));
            if (!x8.K0(nm4Var.f405784n)) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f143702J.getLayoutParams();
                layoutParams.rightMargin = is4.a.b(getContext(), 8);
                this.f143702J.setLayoutParams(layoutParams);
                this.f143702J.setPadding(is4.a.b(getContext(), 12), is4.a.b(getContext(), 4), is4.a.b(getContext(), 12), is4.a.b(getContext(), 4));
                int iN6 = N6(Long.parseLong(nm4Var.f405784n.substring(2), 16));
                this.f143702J.setBackgroundDrawable(getContext().getResources().getDrawable(R.drawable.bad));
                ((GradientDrawable) this.f143702J.getBackground()).setColor(iN6);
                this.f143702J.setOnTouchListener(new s1(this, iN6));
            }
            this.f143702J.setOnClickListener(new u1(this, nm4Var));
            W6(4);
            this.F1 = false;
        }
        if (visibility == 8 && this.L1.e()) {
            c7();
            if (!this.f143747v1 && this.L1.d(4)) {
                rg0.j1.i();
                if (((Boolean) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_ADDRESS_HAS_SHOW_WALLETOFFLINE2_DIALOG_BOOLEAN_SYNC, Boolean.FALSE)).booleanValue()) {
                    return;
                }
                d7();
            }
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        super.onCreate(bundle);
        if (pd3.l.i()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "invalid create coinpurse ui, go offline kinda", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1105, 161);
            ((mq4.p) bv4.n0.c(mq4.p.class)).startOfflinePrePay(getContext(), 4, 0, 0, null);
            finish();
            return;
        }
        pd3.e.f326649a.c();
        this.Q1 = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Sa();
        boolean z16 = true;
        com.tencent.mm.plugin.offline.c0.f143653m = true;
        com.tencent.mm.wallet_core.ui.r1.s0(41, 1);
        Intent intent = getIntent();
        this.f143747v1 = intent.getBooleanExtra("is_offline_create", false);
        if (intent.hasExtra("key_entry_scene")) {
            this.f143715i = intent.getIntExtra("key_entry_scene", this.f143715i);
        }
        this.f143744u1 = intent.getIntExtra("key_from_scene", 0);
        String stringExtra = intent.getStringExtra("key_business_attach");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.B = stringExtra;
        this.N1 = 1;
        int i16 = this.f143715i;
        if (i16 == 2) {
            this.N1 = 1;
        } else if (i16 == 1) {
            this.N1 = 2;
        } else if (i16 == 8) {
            this.N1 = 4;
        } else if (i16 == 4) {
            this.N1 = 6;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "unknown scene: %d", 1);
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (!vs4.c.a()) {
            getWindow().addFlags(8192);
        }
        ((sg4.i) ((tg4.k) bv4.n0.c(tg4.k.class))).aa().c(this, null);
        setContentViewVisibility(0);
        setActionbarColor(getResources().getColor(R.color.af));
        setActionbarElementColor(getResources().getColor(R.color.an));
        setNavigationbarColor(getResources().getColor(R.color.af));
        hideActionbarLine();
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        if (attributes.screenBrightness < 0.85f) {
            attributes.screenBrightness = 0.85f;
            getWindow().setAttributes(attributes);
        }
        setBackBtn(new y2(this));
        try {
            ((a15.c0) ((vr.b2) bv4.n0.c(vr.b2.class))).aa(this, this);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WalletOfflineCoinPurseUI", e16, "", new Object[0]);
            getWindow().setFlags(8192, 8192);
            z16 = false;
        }
        if (!z16) {
            ((a15.c0) ((vr.b2) bv4.n0.c(vr.b2.class))).fa(this, this);
        }
        rg0.j1.i();
        rg0.j1.n().f345592b.g(new z9(new com.tencent.mm.wallet_core.ui.h1(), null));
        int i17 = nd3.p.f310338h;
        if (!pd3.l.k()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "doNetSceneUserBindQuery on create when not open offlinepay", null);
            nd3.p pVar = new nd3.p(this.f143715i, null, 8, this.R1, this.S1, this.C1);
            this.C1 = 0;
            doSceneProgress(pVar, false);
        }
        if (((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().s()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletOfflineCoinPurseUI", "coin purse onCreate data is invalid", null);
        } else if (((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().y()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletOfflineCoinPurseUI", "coin purse onCreate data is isUnreg", null);
            pd3.l.a();
            com.tencent.mm.plugin.offline.c0.da().Ba(196648, "0");
        } else if (((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().w()) {
            pd3.l.k();
        }
        initView();
        String str2 = (String) ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().i(com.tencent.mm.storage.y2.USERINFO_WALLET_OFFLINE_DISABLE_BLOCK_LAYER_STRING_SYNC, "");
        if (!x8.K0(str2)) {
            try {
                this.Y1 = rf4.r0.a(new JSONObject(str2));
            } catch (JSONException e17) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WalletOfflineCoinPurseUI", e17, "", new Object[0]);
            }
        }
        this.f143704b2 = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_OFFLINE_PREFER_CARD_CHANGE_WORDING_STRING_SYNC, "");
        l7();
        ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).aa(this);
        com.tencent.mm.plugin.offline.c0.da().sa().j(this);
        addSceneEndListener(606);
        addSceneEndListener(SdkInfo.ErrCode.kErrCodeFormatUnSupport);
        addSceneEndListener(com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi.v.CTRL_INDEX);
        addSceneEndListener(580);
        com.tencent.mm.plugin.offline.n nVarAa = com.tencent.mm.plugin.offline.c0.da().aa();
        if (nVarAa.f143644a != null) {
            nVarAa.f143644a = new ArrayList();
        }
        ((ArrayList) nVarAa.f143644a).add(new WeakReference(this));
        this.f143722m2.alive();
        com.tencent.mm.plugin.offline.c0.da().Ba(196643, "1");
        this.f143718k2.alive();
        this.f143716i2.alive();
        this.f143706d2.alive();
        this.f143708e2.alive();
        ArrayList arrayList = pd3.e.f326651c;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        this.f143710f2.alive();
        this.f143712g2.alive();
        this.f143714h2.alive();
        this.f143741t1 = new com.tencent.mm.plugin.offline.q();
        OfflineCreateEvent offlineCreateEvent = new OfflineCreateEvent();
        offlineCreateEvent.f51902g.f212428a = hashCode();
        offlineCreateEvent.e();
        this.f143717j2.alive();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws Throwable {
        Object obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "onDestory()", null);
        if (pd3.l.i()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "onDestory() from kindaOffline enable", null);
            super.onDestroy();
            return;
        }
        Bankcard bankcard = this.f143746v;
        if (bankcard != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "mBindSerial:%s serial:%s", this.f143740t, bankcard.field_bindSerial);
            if (rf4.l1.b(this.f143746v)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "onDestory\uff1ado set as default card", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "onDestory\uff1ado not set as default card", null);
                X6(false);
            }
        }
        this.L1.a();
        com.tencent.mm.plugin.offline.c0.f143653m = false;
        com.tencent.mm.wallet_core.ui.r1.p0(this.f143721m);
        com.tencent.mm.wallet_core.ui.r1.p0(this.f143723n);
        ArrayList arrayList = this.G1;
        com.tencent.mm.wallet_core.ui.r1.q0(arrayList);
        ArrayList arrayList2 = this.H1;
        com.tencent.mm.wallet_core.ui.r1.q0(arrayList2);
        arrayList.clear();
        arrayList2.clear();
        this.f143731q.clear();
        this.f143734r.clear();
        this.f143737s.clear();
        ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).getClass();
        yy0.w0.e(this);
        com.tencent.mm.plugin.offline.c0.da().sa().k(this);
        removeSceneEndListener(606);
        removeSceneEndListener(SdkInfo.ErrCode.kErrCodeFormatUnSupport);
        removeSceneEndListener(com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi.v.CTRL_INDEX);
        removeSceneEndListener(580);
        com.tencent.mm.plugin.offline.n nVarAa = com.tencent.mm.plugin.offline.c0.da().aa();
        if (nVarAa.f143644a != null) {
            for (int i16 = 0; i16 < ((ArrayList) nVarAa.f143644a).size(); i16++) {
                WeakReference weakReference = (WeakReference) ((ArrayList) nVarAa.f143644a).get(i16);
                if (weakReference != null && (obj = weakReference.get()) != null && obj.equals(this)) {
                    weakReference.clear();
                    ((ArrayList) nVarAa.f143644a).remove(weakReference);
                }
            }
        }
        this.f143722m2.dead();
        this.f143718k2.dead();
        this.f143706d2.dead();
        this.f143708e2.dead();
        e4 e4Var = this.f143736r2;
        if (!e4Var.e()) {
            e4Var.d();
        }
        e4 e4Var2 = this.f143742t2;
        if (!e4Var2.e()) {
            e4Var2.d();
        }
        e4 e4Var3 = this.f143739s2;
        if (!e4Var3.e()) {
            e4Var3.d();
        }
        com.tencent.mm.wallet_core.ui.w wVar = this.I1;
        if (wVar != null) {
            wVar.b();
        }
        a1 a1Var = this.J1;
        if (a1Var != null) {
            a1Var.f143784d.cancel();
            a1Var.f143781a = null;
        }
        this.f143716i2.dead();
        this.f143712g2.dead();
        this.f143714h2.dead();
        com.tencent.mm.plugin.offline.q qVar = this.f143741t1;
        qVar.g();
        com.tencent.mm.plugin.offline.q.e();
        rg0.j1.i();
        rg0.j1.n().f345592b.s(385, qVar.f143679a);
        qVar.f143680b = null;
        this.f143717j2.dead();
        this.f143710f2.dead();
        al3.b.f4143a = 0;
        pd3.e eVar = pd3.e.f326649a;
        pd3.e.f326651c.remove(this);
        eVar.c();
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_OFFLINE_PREFER_CARD_CHANGE_WORDING_STRING_SYNC, "");
        super.onDestroy();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        OfflineAlertView offlineAlertView;
        if (i16 == 4 && (offlineAlertView = this.L1) != null && offlineAlertView.getVisibility() == 0) {
            OfflineAlertView offlineAlertView2 = this.L1;
            if (offlineAlertView2.f143692g) {
                offlineAlertView2.a();
                return true;
            }
        }
        return super.onKeyUp(i16, keyEvent);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "hy: on new intent", null);
        this.f143725o = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:241:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0453  */
    @Override // nd3.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onNotify(nd3.v r25) {
        /*
            Method dump skipped, instructions count: 1114
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.offline.ui.WalletOfflineCoinPurseUI.onNotify(nd3.v):boolean");
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        com.tencent.mm.plugin.offline.a0 a0VarYa = com.tencent.mm.plugin.offline.c0.da().ya();
        a0VarYa.f143647f.removeCallbacks(a0VarYa.f143649h);
        ((a15.c0) ((vr.b2) bv4.n0.c(vr.b2.class))).fa(this, this);
        this.K1 = false;
        this.f143720l2.dead();
        this.f143741t1.g();
        c4 c4Var = this.f143754y0;
        if (c4Var != null) {
            c4Var.cancel();
        }
        super.onPause();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        boolean z16;
        String str;
        super.onResume();
        com.tencent.mm.plugin.offline.c0.f143653m = true;
        this.f143720l2.alive();
        try {
            ((a15.c0) ((vr.b2) bv4.n0.c(vr.b2.class))).aa(this, this);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WalletOfflineCoinPurseUI", e16, "", new Object[0]);
        }
        if (!this.M1) {
            g7();
            O6();
            h7();
            b7();
            c7();
            this.M1 = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "hy: on resume", null);
        this.K1 = true;
        tg4.g gVarAa = ((sg4.i) ((tg4.k) bv4.n0.c(tg4.k.class))).aa();
        gVarAa.h(this, gVarAa.j(), null);
        if (w4.s(getBaseContext())) {
            if (((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().s()) {
                doSceneForceProgress(new jf4.e0(null, 8));
            }
            if (pd3.l.k() && this.V1) {
                com.tencent.mm.plugin.offline.c0.da().ya().e(false);
                this.J1.getClass();
                if (!(com.tencent.mm.plugin.offline.c0.da().sa().f310277b != null)) {
                    int i16 = nd3.p.f310338h;
                    if (this.D1) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "do not doNetSceneUserBindQuery()", null);
                        this.D1 = false;
                    } else if (this.X1) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "callbackFromKinda\uff0cdo not doSceneUserBindQuery", null);
                        this.X1 = false;
                        this.W1 = false;
                    } else if (this.W1) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "is paying in kinda\uff0cdo not doSceneUserBindQuery", null);
                    } else {
                        nd3.p pVar = new nd3.p(this.f143715i, null, 8, this.R1, this.S1, this.C1);
                        this.C1 = 0;
                        doSceneProgress(pVar, false);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "do doNetSceneUserBindQuery()", null);
                    }
                }
            }
        }
        if (!this.V1) {
            this.V1 = true;
        }
        U6();
        Bankcard bankcardA = pd3.e.f326649a.a(false);
        if (bankcardA == null || (str = bankcardA.field_bindSerial) == null || str.equals(this.f143740t)) {
            z16 = false;
        } else {
            Z6(bankcardA);
            z16 = true;
        }
        if (z16 || (this.f143727p && this.f143725o)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "onresume BindSerial isChange", null);
            this.f143727p = false;
            this.f143725o = false;
            Y6();
            i7(0, false);
            Q6(true);
        }
        com.tencent.mm.plugin.offline.q qVar = this.f143741t1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineGetMsgLogic", "OFFLINEGETMSGLOGIN START; IS stopped=" + qVar.f143680b.e(), null);
        e4 e4Var = qVar.f143680b;
        if (e4Var == null || e4Var.e()) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(135L, 61L, 1L, true);
            com.tencent.mm.plugin.offline.q.e();
            long j16 = 5000;
            qVar.f143680b.c(j16, j16);
        }
        if (this.T1) {
            this.T1 = false;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(18930, Integer.valueOf(this.U1), 4);
        }
        this.Z1 = false;
        this.f143703a2 = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:417:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x0551  */
    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onSceneEnd(int r26, int r27, java.lang.String r28, com.tencent.mm.modelbase.n1 r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1513
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.offline.ui.WalletOfflineCoinPurseUI.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):boolean");
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(e3.class);
        hashSet.add(z3.class);
    }

    @Override // com.tencent.mm.sdk.platformtools.i7
    public void t0(String str, long j16, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "setScreenShotCallback", null);
        i7(1, false);
        Q6(true);
        com.tencent.mm.wallet_core.ui.r1.s0(40, 1);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(135L, 21L, 1L, true);
        if (!this.I1.f200895h.isShowing()) {
            d7();
            return;
        }
        com.tencent.mm.wallet_core.ui.w wVar = this.I1;
        if (wVar.f200893f) {
            ViewGroup viewGroup = wVar.f200901n;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
                wVar.f200901n.post(new com.tencent.mm.wallet_core.ui.u(wVar));
                return;
            }
            return;
        }
        d5 d5Var = wVar.f200895h;
        if (d5Var != null && d5Var.isShowing()) {
            wVar.f200895h.dismiss();
        }
        d7();
    }
}
