package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.app.Dialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WCPayLqtDetailUIShowDialogEvent;
import com.tencent.mm.autogen.events.WCPayUpdateSaveFetchUIEvent;
import com.tencent.mm.plugin.wallet_core.ui.view.WcPayMoneyLoadingView;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.wallet_core.ui.WalletTextView;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.aw3;
import wq4.co0;
import wq4.fo;
import wq4.gy4;
import wq4.hy4;
import wq4.pb0;
import wq4.qi4;
import wq4.tb4;
import wq4.x30;
import wq4.xu3;
import wq4.y45;
import wq4.yv3;
import wq4.z95;
import wq4.zv3;

/* loaded from: classes10.dex */
public class WalletLqtDetailUI extends WalletLqtBasePresenterUI {
    public static final int L1 = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 16);
    public LinearLayout A;
    public boolean A1;
    public LinearLayout B;
    public d B1;
    public TextView C;
    public LinearLayout C1;
    public TextView D;
    public LinearLayout D1;
    public LinearLayout E;
    public boolean E1;
    public TextView F;
    public com.tencent.mm.ui.widget.dialog.o3 F1;
    public View G;
    public com.tencent.mm.ui.widget.dialog.o3 G1;
    public TextView H;
    public com.tencent.mm.ui.widget.dialog.o3 H1;
    public View I;
    public boolean I1;

    /* renamed from: J */
    public TextView f167921J;
    public final IListener J1;
    public WeImageView K;
    public final IListener K1;
    public View L;
    public View M;
    public CdnImageView N;
    public TextView P;
    public TextView Q;
    public LinearLayout R;
    public TextView S;
    public TextView T;
    public TextView U;
    public LinearLayout V;
    public TextView W;
    public WcPayMoneyLoadingView X;
    public ProgressBar Y;
    public Dialog Z;

    /* renamed from: f */
    public com.tencent.mm.plugin.wallet.balance.model.lqt.z0 f167922f;

    /* renamed from: g */
    public y45 f167923g;

    /* renamed from: h */
    public ScrollView f167924h;

    /* renamed from: i */
    public ViewGroup f167925i;

    /* renamed from: l1 */
    public boolean f167926l1;

    /* renamed from: m */
    public TextView f167927m;

    /* renamed from: n */
    public ViewGroup f167928n;

    /* renamed from: o */
    public TextView f167929o;

    /* renamed from: p */
    public TextView f167930p;

    /* renamed from: p0 */
    public boolean f167931p0;

    /* renamed from: p1 */
    public boolean f167932p1;

    /* renamed from: q */
    public ViewGroup f167933q;

    /* renamed from: q1 */
    public boolean f167934q1;

    /* renamed from: r */
    public TextView f167935r;

    /* renamed from: r1 */
    public boolean f167936r1;

    /* renamed from: s */
    public WalletTextView f167937s;

    /* renamed from: s1 */
    public boolean f167938s1;

    /* renamed from: t */
    public LinearLayout f167939t;

    /* renamed from: t1 */
    public LinearLayout f167940t1;

    /* renamed from: u */
    public Button f167941u;

    /* renamed from: u1 */
    public LinearLayout f167942u1;

    /* renamed from: v */
    public Button f167943v;

    /* renamed from: v1 */
    public CdnImageView f167944v1;

    /* renamed from: w */
    public LinearLayout f167945w;

    /* renamed from: w1 */
    public TextView f167946w1;

    /* renamed from: x */
    public CdnImageView f167947x;

    /* renamed from: x0 */
    public final com.tencent.mm.sdk.platformtools.q3 f167948x0;

    /* renamed from: x1 */
    public ImageView f167949x1;

    /* renamed from: y */
    public TextView f167950y;

    /* renamed from: y0 */
    public boolean f167951y0;

    /* renamed from: y1 */
    public WeImageView f167952y1;

    /* renamed from: z */
    public LinearLayout f167953z;

    /* renamed from: z1 */
    public boolean f167954z1;

    /* renamed from: com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtDetailUI$25 */
    public class AnonymousClass25 extends IListener<WCPayUpdateSaveFetchUIEvent> {
        public AnonymousClass25(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 2351806;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            int i16 = ((WCPayUpdateSaveFetchUIEvent) iEvent).f52291g.f212457a;
            WalletLqtDetailUI walletLqtDetailUI = WalletLqtDetailUI.this;
            if (i16 == 1) {
                walletLqtDetailUI.f167922f.f167732e.b(walletLqtDetailUI.f167923g.C, 1);
                return false;
            }
            if (i16 != 2) {
                return false;
            }
            com.tencent.mm.plugin.wallet.balance.model.lqt.y0 y0Var = walletLqtDetailUI.f167922f.f167731d;
            int i17 = walletLqtDetailUI.f167923g.C;
            y0Var.getClass();
            ((e65.q) e65.u.f(Integer.valueOf(i17), 1)).u(y0Var);
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtDetailUI$26 */
    /* loaded from: classes4.dex */
    public class AnonymousClass26 extends IListener<WCPayLqtDetailUIShowDialogEvent> {
        public AnonymousClass26(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -391684019;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            WalletLqtDetailUI.this.B1.a(((WCPayLqtDetailUIShowDialogEvent) iEvent).f52288g.f214691a, null);
            return false;
        }
    }

    public WalletLqtDetailUI() {
        this.f167922f = (com.tencent.mm.plugin.wallet.balance.model.lqt.z0) this.f167917e.a(this, com.tencent.mm.plugin.wallet.balance.model.lqt.z0.class);
        this.f167931p0 = true;
        this.f167948x0 = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        this.f167951y0 = false;
        this.f167926l1 = false;
        this.f167932p1 = false;
        this.f167934q1 = false;
        this.f167936r1 = false;
        this.f167938s1 = false;
        this.f167954z1 = false;
        this.A1 = false;
        this.E1 = false;
        this.I1 = false;
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.J1 = new IListener<WCPayUpdateSaveFetchUIEvent>(b0Var) { // from class: com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtDetailUI.25
            public AnonymousClass25(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 2351806;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                int i16 = ((WCPayUpdateSaveFetchUIEvent) iEvent).f52291g.f212457a;
                WalletLqtDetailUI walletLqtDetailUI = WalletLqtDetailUI.this;
                if (i16 == 1) {
                    walletLqtDetailUI.f167922f.f167732e.b(walletLqtDetailUI.f167923g.C, 1);
                    return false;
                }
                if (i16 != 2) {
                    return false;
                }
                com.tencent.mm.plugin.wallet.balance.model.lqt.y0 y0Var = walletLqtDetailUI.f167922f.f167731d;
                int i17 = walletLqtDetailUI.f167923g.C;
                y0Var.getClass();
                ((e65.q) e65.u.f(Integer.valueOf(i17), 1)).u(y0Var);
                return false;
            }
        };
        this.K1 = new IListener<WCPayLqtDetailUIShowDialogEvent>(b0Var2) { // from class: com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtDetailUI.26
            public AnonymousClass26(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -391684019;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                WalletLqtDetailUI.this.B1.a(((WCPayLqtDetailUIShowDialogEvent) iEvent).f52288g.f214691a, null);
                return false;
            }
        };
    }

    public static void L6(WalletLqtDetailUI walletLqtDetailUI, JSONObject jSONObject, qi4 qi4Var, ViewGroup viewGroup) {
        z95 z95Var;
        TextView textView;
        walletLqtDetailUI.P6(viewGroup);
        if (jSONObject == null || (z95Var = qi4Var.f408302n) == null || x8.K0(z95Var.f415859e)) {
            return;
        }
        if (qi4Var.f408302n.f415858d == 4 && (textView = (TextView) viewGroup.findViewById(R.id.iux)) != null) {
            textView.setText("");
        }
        com.tencent.mm.plugin.wallet.balance.model.lqt.x0 x0Var = walletLqtDetailUI.f167922f.f167734g;
        String str = qi4Var.f408302n.f415859e;
        x0Var.getClass();
        ((e65.q) e65.u.e(str)).u(x0Var);
        jSONObject.remove(qi4Var.f408302n.f415859e);
        jSONObject.remove(String.format("%s_expiretime", qi4Var.f408302n.f415859e));
        jSONObject.remove(String.format("%s_wording", qi4Var.f408302n.f415859e));
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_New_MALL_UI_ITEM_REDDOT_CONFIG_STRING_SYNC, jSONObject.toString());
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22735, qi4Var.f408302n.f415859e, 3, "");
        qi4Var.f408302n = null;
    }

    public static void M6(WalletLqtDetailUI walletLqtDetailUI, boolean z16, xu3 xu3Var) {
        if (xu3Var == null) {
            if (!z16) {
                walletLqtDetailUI.S6("");
                return;
            } else {
                walletLqtDetailUI.getClass();
                walletLqtDetailUI.T6("", new Intent(walletLqtDetailUI, (Class<?>) WalletLqtSaveFetchUI.class));
                return;
            }
        }
        walletLqtDetailUI.getClass();
        if (xu3Var.f414648d == 1 && !x8.K0(xu3Var.f414649e)) {
            String strA = com.tencent.mm.plugin.wallet.balance.model.lqt.b3.a(xu3Var.f414649e);
            if (z16) {
                walletLqtDetailUI.T6(strA, new Intent(walletLqtDetailUI, (Class<?>) WalletLqtSaveFetchUI.class));
                return;
            } else {
                walletLqtDetailUI.S6(strA);
                return;
            }
        }
        int i16 = xu3Var.f414648d;
        if (i16 == 2) {
            com.tencent.mm.wallet_core.ui.r1.a0(walletLqtDetailUI.getContext(), xu3Var.f414649e, true);
            return;
        }
        if (i16 == 3) {
            com.tencent.mm.wallet_core.ui.r1.d0(xu3Var.f414650f, xu3Var.f414649e, 0, 1061);
        } else if (z16) {
            walletLqtDetailUI.T6("", new Intent(walletLqtDetailUI, (Class<?>) WalletLqtSaveFetchUI.class));
        } else {
            walletLqtDetailUI.S6("");
        }
    }

    public static void N6(WalletLqtDetailUI walletLqtDetailUI, com.tencent.mm.ui.widget.dialog.o3 o3Var, fo foVar) {
        String str;
        walletLqtDetailUI.getClass();
        if (o3Var != null) {
            o3Var.z();
        }
        if (foVar == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "performDialogButtonAction action:%s url:%s", Integer.valueOf(foVar.f399230d), foVar.f399231e);
        int i16 = foVar.f399230d;
        if (i16 == 1) {
            walletLqtDetailUI.finish();
            return;
        }
        if (i16 == 2) {
            com.tencent.mm.wallet_core.ui.r1.Y(walletLqtDetailUI.getContext(), foVar.f399231e, true);
            return;
        }
        if (i16 == 3) {
            com.tencent.mm.wallet_core.ui.r1.d0(foVar.f399232f, foVar.f399231e, 0, 1000);
            return;
        }
        if (i16 == 4 && (str = foVar.f399231e) != null && str.startsWith("weixin://wcpay/lqt/save")) {
            com.tencent.mm.plugin.wallet.balance.model.lqt.b3.b(foVar.f399231e);
            String strA = com.tencent.mm.plugin.wallet.balance.model.lqt.b3.a(foVar.f399231e);
            Intent intent = new Intent(walletLqtDetailUI.getContext(), (Class<?>) WalletLqtSaveFetchUI.class);
            try {
                Uri uri = Uri.parse(foVar.f399231e);
                String queryParameter = uri.getQueryParameter("default_amount");
                String queryParameter2 = uri.getQueryParameter("default_card_bind_serial");
                String queryParameter3 = uri.getQueryParameter("pull_keyboard");
                intent.putExtra("fill_money", com.tencent.mm.wallet_core.ui.r1.o(Double.parseDouble(queryParameter) / 100.0d));
                intent.putExtra("card_serial", queryParameter2);
                intent.putExtra("need_pull_keyboard", "1".equals(queryParameter3));
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WalletLqtDetailUI", e16, "", new Object[0]);
            }
            walletLqtDetailUI.T6(strA, intent);
        }
    }

    public static void O6(WalletLqtDetailUI walletLqtDetailUI) {
        if (walletLqtDetailUI.f167923g.R != null) {
            o9.i iVar = new o9.i(walletLqtDetailUI.getContext(), 0);
            int i16 = walletLqtDetailUI.f167923g.R.f395774h;
            if (i16 == 0) {
                View viewInflate = View.inflate(walletLqtDetailUI.getContext(), R.layout.btf, null);
                TextView textView = (TextView) viewInflate.findViewById(R.id.iws);
                TextView textView2 = (TextView) viewInflate.findViewById(R.id.iwj);
                ViewGroup viewGroup = (ViewGroup) viewInflate.findViewById(R.id.iwr);
                TextView textView3 = (TextView) viewInflate.findViewById(R.id.iwq);
                ViewGroup viewGroup2 = (ViewGroup) viewInflate.findViewById(R.id.i07);
                textView.setText(walletLqtDetailUI.f167923g.R.f395770d);
                if (x8.K0(walletLqtDetailUI.f167923g.R.f395773g)) {
                    textView2.setVisibility(8);
                } else {
                    textView2.setText(walletLqtDetailUI.f167923g.R.f395773g);
                    textView2.setVisibility(0);
                }
                if (x8.K0(walletLqtDetailUI.f167923g.R.f395777n)) {
                    textView3.setText(walletLqtDetailUI.getString(R.string.kpo));
                } else {
                    textView3.setText(walletLqtDetailUI.f167923g.R.f395777n);
                }
                if (walletLqtDetailUI.f167923g.R.f395772f != null) {
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams.topMargin = L1;
                    Iterator it = walletLqtDetailUI.f167923g.R.f395772f.iterator();
                    while (it.hasNext()) {
                        co0 co0Var = (co0) it.next();
                        ViewGroup viewGroup3 = (ViewGroup) View.inflate(walletLqtDetailUI.getContext(), R.layout.btg, null);
                        CdnImageView cdnImageView = (CdnImageView) viewGroup3.findViewById(R.id.iwo);
                        TextView textView4 = (TextView) viewGroup3.findViewById(R.id.iwp);
                        TextView textView5 = (TextView) viewGroup3.findViewById(R.id.iwn);
                        cdnImageView.setUrl(co0Var.f396605d);
                        textView4.setText(co0Var.f396606e);
                        textView5.setText(co0Var.f396607f);
                        viewGroup.addView(viewGroup3, layoutParams);
                    }
                }
                viewGroup2.setOnClickListener(new j1(walletLqtDetailUI, iVar));
                iVar.setContentView(viewInflate);
                BottomSheetBehavior bottomSheetBehaviorY = BottomSheetBehavior.y((View) viewInflate.getParent());
                if (bottomSheetBehaviorY != null) {
                    bottomSheetBehaviorY.A(is4.a.b(walletLqtDetailUI.getContext(), com.tencent.mm.plugin.appbrand.jsapi.advertise.e.CTRL_INDEX));
                    bottomSheetBehaviorY.f26074p = false;
                }
            } else if (i16 == 1) {
                View viewInflate2 = View.inflate(walletLqtDetailUI.getContext(), R.layout.btf, null);
                TextView textView6 = (TextView) viewInflate2.findViewById(R.id.iws);
                TextView textView7 = (TextView) viewInflate2.findViewById(R.id.iwj);
                ViewGroup viewGroup4 = (ViewGroup) viewInflate2.findViewById(R.id.iwr);
                TextView textView8 = (TextView) viewInflate2.findViewById(R.id.iwq);
                ViewGroup viewGroup5 = (ViewGroup) viewInflate2.findViewById(R.id.i07);
                View viewFindViewById = viewInflate2.findViewById(R.id.iwk);
                textView6.setText(walletLqtDetailUI.f167923g.R.f395770d);
                textView7.setVisibility(8);
                if (x8.K0(walletLqtDetailUI.f167923g.R.f395777n)) {
                    textView8.setText(walletLqtDetailUI.getString(R.string.kpo));
                } else {
                    textView8.setText(walletLqtDetailUI.f167923g.R.f395777n);
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI", "configStaticVideoFinancialInfoDialog", "(Lcom/google/android/material/bottomsheet/BottomSheetDialog;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI", "configStaticVideoFinancialInfoDialog", "(Lcom/google/android/material/bottomsheet/BottomSheetDialog;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                if (walletLqtDetailUI.f167923g.R.f395775i != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) View.inflate(walletLqtDetailUI.getContext(), R.layout.bth, null);
                    String str = walletLqtDetailUI.f167923g.R.f395775i.f405305d;
                    CdnImageView cdnImageView2 = (CdnImageView) constraintLayout.findViewById(R.id.iwl);
                    cdnImageView2.setUrl(str);
                    viewGroup4.setPadding(0, viewGroup4.getPaddingTop(), 0, viewGroup4.getPaddingBottom());
                    ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) cdnImageView2.getLayoutParams();
                    ((ViewGroup.MarginLayoutParams) layoutParams2).width = (nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).x - ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin) - ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
                    ((ViewGroup.MarginLayoutParams) layoutParams2).height = (int) ((((nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).x - ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin) - ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin) / 366.0d) * 196.0d);
                    cdnImageView2.setLayoutParams(layoutParams2);
                    viewGroup4.addView(constraintLayout);
                    constraintLayout.setOnClickListener(new k1(walletLqtDetailUI));
                }
                viewGroup5.setOnClickListener(new l1(walletLqtDetailUI, iVar));
                iVar.setContentView(viewInflate2);
                BottomSheetBehavior bottomSheetBehaviorY2 = BottomSheetBehavior.y((View) viewInflate2.getParent());
                if (bottomSheetBehaviorY2 != null) {
                    bottomSheetBehaviorY2.A(is4.a.b(walletLqtDetailUI.getContext(), com.tencent.mm.plugin.appbrand.jsapi.advertise.e.CTRL_INDEX));
                    bottomSheetBehaviorY2.f26074p = false;
                }
            } else if (i16 == 2) {
                View viewInflate3 = View.inflate(walletLqtDetailUI.getContext(), R.layout.btf, null);
                TextView textView9 = (TextView) viewInflate3.findViewById(R.id.iws);
                TextView textView10 = (TextView) viewInflate3.findViewById(R.id.iwj);
                ViewGroup viewGroup6 = (ViewGroup) viewInflate3.findViewById(R.id.iwr);
                TextView textView11 = (TextView) viewInflate3.findViewById(R.id.iwq);
                ViewGroup viewGroup7 = (ViewGroup) viewInflate3.findViewById(R.id.i07);
                View viewFindViewById2 = viewInflate3.findViewById(R.id.iwk);
                textView9.setText(walletLqtDetailUI.f167923g.R.f395770d);
                textView10.setVisibility(8);
                if (x8.K0(walletLqtDetailUI.f167923g.R.f395777n)) {
                    textView11.setText(walletLqtDetailUI.getString(R.string.kpo));
                } else {
                    textView11.setText(walletLqtDetailUI.f167923g.R.f395777n);
                }
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI", "configVideoFeedFinancialInfoDialog", "(Lcom/google/android/material/bottomsheet/BottomSheetDialog;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI", "configVideoFeedFinancialInfoDialog", "(Lcom/google/android/material/bottomsheet/BottomSheetDialog;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                if (walletLqtDetailUI.f167923g.R.f395776m != null) {
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) View.inflate(walletLqtDetailUI.getContext(), R.layout.bth, null);
                    String str2 = walletLqtDetailUI.f167923g.R.f395776m.f398318d;
                    CdnImageView cdnImageView3 = (CdnImageView) constraintLayout2.findViewById(R.id.iwl);
                    cdnImageView3.setUrl(str2);
                    viewGroup6.setPadding(0, viewGroup6.getPaddingTop(), 0, viewGroup6.getPaddingBottom());
                    ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) cdnImageView3.getLayoutParams();
                    ((ViewGroup.MarginLayoutParams) layoutParams3).width = (nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).x - ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin) - ((ViewGroup.MarginLayoutParams) layoutParams3).rightMargin;
                    ((ViewGroup.MarginLayoutParams) layoutParams3).height = (int) ((((nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).x - ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin) - ((ViewGroup.MarginLayoutParams) layoutParams3).rightMargin) / 366.0d) * 196.0d);
                    cdnImageView3.setLayoutParams(layoutParams3);
                    viewGroup6.addView(constraintLayout2);
                    constraintLayout2.setOnClickListener(new m1(walletLqtDetailUI));
                }
                viewGroup7.setOnClickListener(new n1(walletLqtDetailUI, iVar));
                iVar.setContentView(viewInflate3);
                BottomSheetBehavior bottomSheetBehaviorY3 = BottomSheetBehavior.y((View) viewInflate3.getParent());
                if (bottomSheetBehaviorY3 != null) {
                    bottomSheetBehaviorY3.A(is4.a.b(walletLqtDetailUI.getContext(), com.tencent.mm.plugin.appbrand.jsapi.advertise.e.CTRL_INDEX));
                    bottomSheetBehaviorY3.f26074p = false;
                }
            }
            iVar.show();
        }
    }

    public final void P6(ViewGroup viewGroup) {
        ImageView imageView = (ImageView) viewGroup.findViewById(R.id.k2n);
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        ImageView imageView2 = (ImageView) viewGroup.findViewById(R.id.k2o);
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        TextView textView = (TextView) viewGroup.findViewById(R.id.k2k);
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = (TextView) viewGroup.findViewById(R.id.k2l);
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
    }

    public void Q6(int i16, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "fetch detail: %s", Integer.valueOf(i16));
        if (this.f167922f == null) {
            return;
        }
        if (z16) {
            Dialog dialog = this.Z;
            if (dialog == null) {
                this.Z = com.tencent.mm.wallet_core.ui.b2.e(this, false, false, null);
            } else {
                dialog.show();
            }
        }
        ((e65.q) this.f167922f.f167729b.b().s(new e1(this))).p(new v0(this, i16));
    }

    public final JSONObject R6() {
        rg0.j1.i();
        String str = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_New_MALL_UI_ITEM_REDDOT_CONFIG_STRING_SYNC, "");
        if (!x8.K0(str)) {
            try {
                return new JSONObject(str);
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WalletLqtDetailUI", e16, "", new Object[0]);
            }
        }
        return null;
    }

    public final void S6(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "go to fetch ui", null);
        Intent intent = new Intent(this, (Class<?>) WalletLqtSaveFetchUI.class);
        intent.putExtra("lqt_save_fetch_mode", 2);
        intent.putExtra("lqt_balance", this.f167923g.f414899f);
        intent.putExtra("lqt_max_redeem_amount", this.f167923g.f414924x);
        intent.putExtra("lqt_redeem_invalid_amount_hint", this.f167923g.f414927y);
        intent.putExtra("lqt_account_type", this.f167923g.C);
        intent.putExtra("operate_id", str);
        intent.putExtra("entrance_type", 1);
        if (((mq4.p) bv4.n0.c(mq4.p.class)).startLqtFetchUseCase(getContext(), intent, new c1(this))) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI", "gotoFetchUI", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI", "gotoFetchUI", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void T6(String str, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "go to save ui", null);
        y45 y45Var = this.f167923g;
        intent.putExtra("lqt_save_fund_code", y45Var != null ? y45Var.f414912r : null);
        intent.putExtra("lqt_save_fetch_mode", 1);
        intent.putExtra("lqt_is_show_protocol", this.f167923g.f414906o == 1);
        intent.putExtra("lqt_is_agree_protocol", this.f167923g.f414907p == 1);
        ArrayList<String> arrayList = new ArrayList<>();
        LinkedList linkedList = this.f167923g.f414910q;
        if (linkedList != null && linkedList.size() > 0) {
            Iterator it = this.f167923g.f414910q.iterator();
            while (it.hasNext()) {
                pb0 pb0Var = (pb0) it.next();
                if (!x8.K0(pb0Var.f407255d) && !x8.K0(pb0Var.f407257f)) {
                    arrayList.add(String.format("%s||%s", pb0Var.f407255d, pb0Var.f407257f));
                }
            }
        }
        intent.putStringArrayListExtra("lqt_protocol_list", arrayList);
        intent.putExtra("lqt_profile_wording", this.f167923g.f414930z);
        intent.putExtra("lqt_account_type", this.f167923g.C);
        intent.putExtra("lqt_fund_spid", this.f167923g.D);
        intent.putExtra("operate_id", str);
        intent.putExtra("entrance_type", 1);
        if (((mq4.p) bv4.n0.c(mq4.p.class)).startLqtSaveUseCase(getContext(), intent, new b1(this))) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(this, arrayList2.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI", "gotoSaveUI", "(Ljava/lang/String;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList2.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI", "gotoSaveUI", "(Ljava/lang/String;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final boolean U6() {
        return this.f167923g.f414923w1 == 2;
    }

    public final void V6(qi4 qi4Var) {
        if (qi4Var == null) {
            return;
        }
        if ("wxpay://lqt/fixeddeposit/makeplan".equals(qi4Var.f408297f) || "wxpay://lqt/fixeddeposit/planlist".equals(qi4Var.f408297f)) {
            if (!this.A1) {
                this.A1 = true;
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22449, 1);
            }
            if (((Boolean) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_LQT_FIXED_DEPOSIT_HAS_SHOW_ENTRANCE_TIPS_BOOLEAN_SYNC, Boolean.FALSE)).booleanValue() || !x8.K0(qi4Var.f408296e)) {
                return;
            }
            qi4Var.f408296e = getContext().getResources().getText(R.string.kpp).toString();
        }
    }

    public final void W6(boolean z16) {
        aw3 aw3Var;
        hy4 hy4Var;
        View viewFindViewById;
        char c16;
        gy4 gy4Var;
        if (this.f167923g != null) {
            this.f167924h.setOnScrollChangeListener(new p1(this));
            if (this.f167923g.Z == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "svr not return data, hide security entry", null);
                this.f167942u1.setVisibility(8);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "show lqt security entry with svr data", null);
                this.f167942u1.setVisibility(0);
                if (x8.K0(this.f167923g.Z.f408301m)) {
                    this.f167944v1.setVisibility(8);
                } else {
                    this.f167944v1.setVisibility(0);
                    this.f167944v1.setUrl(this.f167923g.Z.f408301m);
                }
                this.f167946w1.setText(this.f167923g.Z.f408295d);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f167940t1.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.topMargin = is4.a.b(getContext(), 16);
                    this.f167940t1.setLayoutParams(layoutParams);
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "has click reddot", null);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f167952y1.getLayoutParams();
                this.f167949x1.setVisibility(8);
                if (layoutParams2 != null) {
                    layoutParams2.leftMargin = is4.a.b(getContext(), 4);
                    this.f167952y1.setLayoutParams(layoutParams2);
                }
                if (!this.f167954z1) {
                    this.f167954z1 = true;
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17084, 20);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "report show security entry", null);
                }
                this.f167942u1.setOnClickListener(new a2(this));
            }
            if (!z16 && (gy4Var = this.f167923g.f414917t1) != null) {
                if (this.E1) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "has showed dialog, ignore", null);
                } else {
                    this.E1 = true;
                    this.F1 = new com.tencent.mm.ui.widget.dialog.o3(getContext(), 2, 0, false);
                    if (x8.K0(gy4Var.f400380h.f399233g)) {
                        this.F1.w(getResources().getString(R.string.fz1));
                    } else {
                        this.F1.w(gy4Var.f400380h.f399233g);
                    }
                    this.F1.v(0);
                    this.F1.F = new b2(this);
                    View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.d71, (ViewGroup) null);
                    CdnImageView cdnImageView = (CdnImageView) viewInflate.findViewById(R.id.ivh);
                    TextView textView = (TextView) viewInflate.findViewById(R.id.ivi);
                    TextView textView2 = (TextView) viewInflate.findViewById(R.id.ivg);
                    if (x8.K0(gy4Var.f400382m)) {
                        cdnImageView.setVisibility(8);
                    } else {
                        cdnImageView.setVisibility(0);
                        if (!oj.C() || x8.K0(gy4Var.f400383n)) {
                            cdnImageView.setUrl(gy4Var.f400382m);
                        } else {
                            cdnImageView.setUrl(gy4Var.f400383n);
                        }
                    }
                    if (x8.K0(gy4Var.f400384o)) {
                        textView.setVisibility(8);
                    } else {
                        textView.setVisibility(0);
                        textView.setText(gy4Var.f400384o);
                    }
                    if (x8.K0(gy4Var.f400379g.f413967d)) {
                        textView2.setVisibility(8);
                    } else {
                        textView2.setVisibility(0);
                        textView2.setText(gy4Var.f400379g.f413967d);
                    }
                    this.F1.j(viewInflate);
                    this.F1.A();
                }
            }
            this.f167925i.setVisibility(0);
            long jLongValue = ((Long) ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().i(com.tencent.mm.storage.y2.USERINFO_NEW_LQT_LONG_SYNC, 0L)).longValue();
            this.X.e(com.tencent.mm.wallet_core.ui.r1.o(com.tencent.mm.wallet_core.ui.r1.j("" + jLongValue, "100", 2, RoundingMode.HALF_UP)), !z16);
            ImageView imageView = (ImageView) findViewById(R.id.iun);
            if (imageView != null) {
                if (x8.K0(this.f167923g.E)) {
                    imageView.setVisibility(8);
                } else {
                    imageView.setVisibility(0);
                }
            }
            ImageView imageView2 = (ImageView) findViewById(R.id.ivd);
            if (imageView2 != null) {
                if (x8.K0(this.f167923g.E)) {
                    imageView2.setVisibility(8);
                } else {
                    imageView2.setVisibility(0);
                }
            }
            this.D1.setOnClickListener(new f2(this));
            if (!x8.K0(this.f167923g.f414909p1)) {
                this.f167927m.setText(this.f167923g.f414909p1);
            }
            this.f167928n.setOnClickListener(new m2(this));
            this.f167929o.setText(this.f167923g.f414900g);
            this.f167930p.setText(this.f167923g.f414901h);
            this.f167935r.setText(this.f167923g.f414902i);
            this.f167937s.setText(com.tencent.mm.wallet_core.ui.r1.m(com.tencent.mm.wallet_core.ui.r1.j("" + this.f167923g.f414904m, "100", 2, RoundingMode.HALF_UP)));
            this.f167933q.setOnClickListener(new n2(this));
            if (x8.K0(this.f167923g.H)) {
                this.T.setVisibility(4);
            } else {
                this.T.setText(this.f167923g.H);
                this.T.setVisibility(0);
            }
            if (x8.K0(this.f167923g.P)) {
                this.U.setVisibility(4);
            } else {
                this.U.setText(this.f167923g.P);
                this.U.setVisibility(0);
            }
            this.f167953z.removeAllViews();
            this.A.removeAllViews();
            if (this.f167923g.f414921v1.size() <= 0 || !U6()) {
                yv3 yv3Var = this.f167923g.Y;
                if (yv3Var != null && yv3Var.f415562d == 1) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "showLctOperationView", null);
                    com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                    g0Var.c(29559, "11", Long.valueOf(System.currentTimeMillis()));
                    if (!this.f167926l1) {
                        g0Var.c(17084, 10);
                        this.f167926l1 = true;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "ReportShowLctOperationView", null);
                    }
                    RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.A.getLayoutParams();
                    layoutParams3.setMargins(0, is4.a.b(getContext(), 24), 0, 0);
                    this.A.setLayoutParams(layoutParams3);
                    ViewGroup viewGroup = (ViewGroup) getLayoutInflater().inflate(R.layout.bti, (ViewGroup) this.A, false);
                    TextView textView3 = (TextView) viewGroup.findViewById(R.id.ix7);
                    TextView textView4 = (TextView) viewGroup.findViewById(R.id.ix6);
                    textView3.setText(this.f167923g.Y.f415563e.f408295d);
                    textView4.setText(this.f167923g.Y.f415563e.f408296e);
                    qi4 qi4Var = this.f167923g.Y.f415563e;
                    int i16 = qi4Var.f408299h;
                    if (i16 != 1) {
                        if (i16 == 2) {
                            if (!x8.K0(qi4Var.f408297f)) {
                                viewGroup.setTag(this.f167923g.Y.f415563e.f408297f);
                                viewGroup.setOnClickListener(new c2(this, viewGroup));
                            }
                        } else if (i16 == 3 && !x8.K0(qi4Var.f408300i) && !x8.K0(this.f167923g.Y.f415563e.f408297f)) {
                            viewGroup.setOnClickListener(new d2(this));
                        }
                    }
                    this.A.addView(viewGroup);
                } else if (yv3Var != null && yv3Var.f415562d == 2 && (aw3Var = yv3Var.f415564f) != null) {
                    LinkedList linkedList = aw3Var.f395139e;
                    if (linkedList == null || linkedList.isEmpty()) {
                        X6(this.f167923g.Y);
                    } else {
                        Y6();
                    }
                }
            } else {
                Z6(this.f167923g.f414921v1);
            }
            if (!U6()) {
                LinkedList linkedList2 = this.f167923g.G;
                int i17 = R.id.hzj;
                int i18 = R.id.iux;
                int i19 = R.id.iuz;
                int i26 = R.layout.bt_;
                if (linkedList2 == null || linkedList2.isEmpty()) {
                    LinkedList linkedList3 = this.f167923g.f414905n;
                    if (linkedList3 != null && linkedList3.size() > 0) {
                        Iterator it = this.f167923g.f414905n.iterator();
                        int i27 = 0;
                        while (it.hasNext()) {
                            pb0 pb0Var = (pb0) it.next();
                            ViewGroup viewGroup2 = (ViewGroup) getLayoutInflater().inflate(R.layout.bt_, (ViewGroup) this.f167953z, false);
                            TextView textView5 = (TextView) viewGroup2.findViewById(R.id.iuz);
                            TextView textView6 = (TextView) viewGroup2.findViewById(R.id.iux);
                            View viewFindViewById2 = viewGroup2.findViewById(R.id.hzj);
                            if (i27 == this.f167923g.f414905n.size() - 1) {
                                je0.a aVar = new je0.a();
                                je0.c.d(8, aVar);
                                ie0.a.d(viewFindViewById2, aVar.b(), "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI", "setViewData", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                viewFindViewById2.setVisibility(((Integer) aVar.a(0)).intValue());
                                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI", "setViewData", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                viewGroup2.setBackgroundResource(R.drawable.j1);
                            }
                            textView5.setText(pb0Var.f407255d);
                            textView6.setText(pb0Var.f407256e);
                            if (!x8.K0(pb0Var.f407257f)) {
                                viewGroup2.setTag(pb0Var.f407257f);
                                viewGroup2.setOnClickListener(new q0(this, viewGroup2));
                            }
                            this.f167953z.addView(viewGroup2, new LinearLayout.LayoutParams(-1, -2, -1.0f));
                            i27++;
                        }
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "show old info node list", null);
                    Iterator it5 = this.f167923g.G.iterator();
                    int i28 = 0;
                    while (it5.hasNext()) {
                        qi4 qi4Var2 = (qi4) it5.next();
                        ViewGroup viewGroup3 = (ViewGroup) getLayoutInflater().inflate(i26, (ViewGroup) this.f167953z, false);
                        TextView textView7 = (TextView) viewGroup3.findViewById(i19);
                        TextView textView8 = (TextView) viewGroup3.findViewById(i18);
                        CdnImageView cdnImageView2 = (CdnImageView) viewGroup3.findViewById(R.id.hzh);
                        View viewFindViewById3 = viewGroup3.findViewById(i17);
                        if (i28 == this.f167923g.G.size() - 1) {
                            ArrayList arrayList = new ArrayList();
                            ThreadLocal threadLocal = je0.c.f279565a;
                            arrayList.add(8);
                            Collections.reverse(arrayList);
                            ie0.a.d(viewFindViewById3, arrayList.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI", "setViewData", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            viewFindViewById3.setVisibility(((Integer) arrayList.get(0)).intValue());
                            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI", "setViewData", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            viewGroup3.setBackgroundResource(R.drawable.j1);
                        }
                        V6(qi4Var2);
                        textView7.setText(qi4Var2.f408295d);
                        JSONObject jSONObjectR6 = R6();
                        z95 z95Var = qi4Var2.f408302n;
                        if (z95Var == null || jSONObjectR6 == null) {
                            P6(viewGroup3);
                            textView8.setText(qi4Var2.f408296e);
                        } else {
                            b7(jSONObjectR6, z95Var, qi4Var2, viewGroup3);
                        }
                        if (x8.K0(qi4Var2.f408301m)) {
                            cdnImageView2.setVisibility(8);
                        } else {
                            cdnImageView2.setUseSdcardCache(true);
                            cdnImageView2.setUrl(qi4Var2.f408301m);
                            cdnImageView2.setVisibility(0);
                        }
                        int i29 = qi4Var2.f408299h;
                        if (i29 == 1) {
                            if ("wxpay://lqt/planindex".equals(qi4Var2.f408297f)) {
                                viewGroup3.setOnClickListener(new o2(this, jSONObjectR6, qi4Var2, viewGroup3));
                            } else if ("wxpay://lqt/autochargesetting".equals(qi4Var2.f408297f)) {
                                viewGroup3.setOnClickListener(new p2(this, jSONObjectR6, qi4Var2, viewGroup3));
                            } else if ("wxpay://lqt/fixeddeposit/makeplan".equals(qi4Var2.f408297f)) {
                                viewGroup3.setOnClickListener(new q2(this, jSONObjectR6, qi4Var2, viewGroup3));
                            } else if ("wxpay://lqt/fixeddeposit/planlist".equals(qi4Var2.f408297f)) {
                                viewGroup3.setOnClickListener(new j0(this, jSONObjectR6, qi4Var2, viewGroup3));
                            } else if ("wxpay://lqt/spenddeposit/makeplan".equals(qi4Var2.f408297f)) {
                                viewGroup3.setOnClickListener(new l0(this, jSONObjectR6, qi4Var2, viewGroup3));
                            } else if ("wxpay://lqt/spenddeposit/plandetail".equals(qi4Var2.f408297f)) {
                                viewGroup3.setOnClickListener(new n0(this, jSONObjectR6, qi4Var2, viewGroup3));
                            }
                        } else if (i29 != 2) {
                            c16 = 3;
                            if (i29 == 3 && !x8.K0(qi4Var2.f408300i) && !x8.K0(qi4Var2.f408297f)) {
                                viewGroup3.setOnClickListener(new p0(this, jSONObjectR6, qi4Var2, viewGroup3));
                            }
                            this.f167953z.addView(viewGroup3, new LinearLayout.LayoutParams(-1, -2, -1.0f));
                            i28++;
                            i26 = R.layout.bt_;
                            i19 = R.id.iuz;
                            i17 = R.id.hzj;
                            i18 = R.id.iux;
                        } else if (!x8.K0(qi4Var2.f408297f)) {
                            viewGroup3.setTag(qi4Var2.f408297f);
                            viewGroup3.setOnClickListener(new o0(this, jSONObjectR6, qi4Var2, viewGroup3));
                        }
                        c16 = 3;
                        this.f167953z.addView(viewGroup3, new LinearLayout.LayoutParams(-1, -2, -1.0f));
                        i28++;
                        i26 = R.layout.bt_;
                        i19 = R.id.iuz;
                        i17 = R.id.hzj;
                        i18 = R.id.iux;
                    }
                }
            }
            if (this.f167953z.getChildCount() == 0 && (viewFindViewById = findViewById(R.id.iw7)) != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI", "setViewData", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI", "setViewData", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (this.f167923g.f414928y0) {
                this.f167943v.setEnabled(false);
            } else {
                this.f167943v.setEnabled(true);
            }
            if (this.f167923g.f414925x0) {
                this.f167941u.setEnabled(false);
            } else {
                this.f167941u.setEnabled(true);
            }
            if (this.f167923g.f414899f <= 0) {
                this.f167943v.setEnabled(false);
            }
            if (U6()) {
                this.f167939t.removeAllViews();
                LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
                LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
                if (this.f167923g.f414929y1 == 2) {
                    layoutParams5.setMargins(is4.a.b(getContext(), 16), 0, 0, 0);
                    this.f167939t.addView(this.f167941u);
                    this.f167939t.addView(this.f167943v);
                } else {
                    layoutParams4.setMargins(is4.a.b(getContext(), 16), 0, 0, 0);
                    this.f167939t.addView(this.f167943v);
                    this.f167939t.addView(this.f167941u);
                }
                LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams6.setMargins(0, is4.a.b(getContext(), 32), 0, 0);
                layoutParams6.gravity = 1;
                this.f167939t.setOrientation(0);
                this.f167939t.setLayoutParams(layoutParams6);
                layoutParams4.width = is4.a.b(getContext(), 120);
                this.f167941u.setLayoutParams(layoutParams4);
                layoutParams5.width = is4.a.b(getContext(), 120);
                this.f167943v.setLayoutParams(layoutParams5);
                if (this.f167923g.G.size() > 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "show refactor new info node list", null);
                    qi4 qi4Var3 = (qi4) this.f167923g.G.get(0);
                    this.f167945w.setBackgroundResource(R.drawable.b_r);
                    this.f167945w.setVisibility(0);
                    this.f167945w.setOnClickListener(new r0(this, qi4Var3));
                    this.f167947x.setUrl(qi4Var3.f408301m);
                    this.f167950y.setText(qi4Var3.f408295d);
                    JSONObject jSONObjectR62 = R6();
                    z95 z95Var2 = qi4Var3.f408302n;
                    if (z95Var2 == null || jSONObjectR62 == null) {
                        P6(this.f167945w);
                    } else {
                        b7(jSONObjectR62, z95Var2, qi4Var3, this.f167945w);
                    }
                    if (!this.f167938s1) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(29559, "3", Long.valueOf(System.currentTimeMillis()));
                        this.f167938s1 = true;
                    }
                }
            } else {
                this.f167939t.removeAllViews();
                this.f167939t.addView(this.f167941u);
                this.f167939t.addView(this.f167943v);
                LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams7.setMargins(0, is4.a.b(getContext(), 40), 0, 0);
                layoutParams7.gravity = 1;
                this.f167939t.setOrientation(1);
                this.f167939t.setLayoutParams(layoutParams7);
                LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams8.width = is4.a.b(getContext(), 184);
                this.f167941u.setLayoutParams(layoutParams8);
                LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams9.setMargins(0, is4.a.b(getContext(), 16), 0, 0);
                layoutParams9.width = is4.a.b(getContext(), 184);
                this.f167943v.setLayoutParams(layoutParams9);
                this.f167945w.setVisibility(8);
            }
            boolean z17 = !x8.K0(this.f167923g.Q);
            pb0 pb0Var2 = this.f167923g.f414914s;
            boolean z18 = (pb0Var2 == null || x8.K0(pb0Var2.f407255d)) ? false : true;
            x30 x30Var = this.f167923g.f414903l1;
            boolean z19 = (x30Var == null || x8.K0(x30Var.f413968e)) ? false : true;
            if (z17) {
                this.W.setText(this.f167923g.Q);
                oj.o0(this.W.getPaint(), 0.8f);
                com.tencent.mm.wallet_core.ui.r1.k(this.W, 50);
                this.V.setOnClickListener(new s0(this));
                this.V.setVisibility(0);
            } else {
                this.V.setVisibility(8);
            }
            if (z18) {
                this.C.setText(this.f167923g.f414914s.f407255d);
                oj.o0(this.C.getPaint(), 0.8f);
                this.B.setOnClickListener(new t0(this));
                this.B.setVisibility(0);
            } else {
                this.B.setVisibility(8);
            }
            if (z19) {
                this.F.setText(this.f167923g.f414903l1.f413968e);
                oj.o0(this.F.getPaint(), 0.8f);
                this.E.setOnClickListener(new u0(this));
                this.E.setVisibility(0);
            } else {
                this.E.setVisibility(8);
            }
            View view = this.G;
            je0.a aVar2 = new je0.a();
            je0.c.d(8, aVar2);
            ie0.a.d(view, aVar2.b(), "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI", "setViewData", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) aVar2.a(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI", "setViewData", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            pb0 pb0Var3 = this.f167923g.f414918u;
            if (pb0Var3 == null || x8.K0(pb0Var3.f407255d)) {
                this.C1.sendAccessibilityEvent(128);
            } else {
                View view2 = this.G;
                je0.a aVar3 = new je0.a();
                je0.c.d(0, aVar3);
                ie0.a.d(view2, aVar3.b(), "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI", "setViewData", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) aVar3.a(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI", "setViewData", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.H.setText(this.f167923g.f414918u.f407255d);
                this.G.sendAccessibilityEvent(128);
                if (!x8.K0(this.f167923g.f414918u.f407257f)) {
                    this.G.setOnClickListener(new w0(this));
                }
            }
            a7();
            View view3 = this.M;
            je0.a aVar4 = new je0.a();
            je0.c.d(8, aVar4);
            ie0.a.d(view3, aVar4.b(), "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI", "setViewData", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) aVar4.a(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI", "setViewData", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = this.L;
            je0.a aVar5 = new je0.a();
            je0.c.d(8, aVar5);
            ie0.a.d(view4, aVar5.b(), "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI", "setViewData", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) aVar5.a(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI", "setViewData", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            tb4 tb4Var = this.f167923g.f414920v;
            if (tb4Var != null && !x8.K0(tb4Var.f410660g)) {
                this.N.setUrl(this.f167923g.f414920v.f410657d);
                this.P.setText(this.f167923g.f414920v.f410658e);
                this.Q.setText(this.f167923g.f414920v.f410659f);
                this.M.setOnClickListener(new x0(this));
                View view5 = this.L;
                je0.a aVar6 = new je0.a();
                je0.c.d(0, aVar6);
                ie0.a.d(view5, aVar6.b(), "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI", "setViewData", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) aVar6.a(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI", "setViewData", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view6 = this.M;
                je0.a aVar7 = new je0.a();
                je0.c.d(0, aVar7);
                ie0.a.d(view6, aVar7.b(), "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI", "setViewData", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view6.setVisibility(((Integer) aVar7.a(0)).intValue());
                ie0.a.f(view6, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI", "setViewData", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (x8.K0(this.f167923g.K)) {
                int i36 = this.f167923g.C;
                if (i36 == 1) {
                    this.D.setText(R.string.kp1);
                } else if (i36 == 2) {
                    this.D.setText(R.string.kp2);
                }
            } else {
                this.D.setText(this.f167923g.K);
            }
            qi4 qi4Var4 = this.f167923g.L;
            if (qi4Var4 == null || x8.K0(qi4Var4.f408295d)) {
                this.R.setVisibility(8);
            } else {
                this.R.setVisibility(0);
                this.S.setText(this.f167923g.L.f408295d);
                oj.o0(this.S.getPaint(), 0.8f);
                this.R.setOnClickListener(new y0(this));
            }
            this.f167941u.setOnClickListener(new z0(this));
            this.f167943v.setOnClickListener(new a1(this));
            y45 y45Var = this.f167923g;
            if (y45Var.S && (hy4Var = y45Var.T) != null) {
                com.tencent.mm.plugin.wallet.balance.model.lqt.d3.b(this, hy4Var);
            }
        }
        removeAllOptionMenu();
        y45 y45Var2 = this.f167923g;
        if (y45Var2 != null) {
            LinkedList linkedList4 = y45Var2.U;
            if (linkedList4 != null && linkedList4.size() == 1 && this.f167923g.B) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "show text menu", null);
                qi4 qi4Var5 = (qi4) this.f167923g.U.get(0);
                addTextOptionMenu(0, qi4Var5.f408295d, new o1(this, qi4Var5));
            } else {
                addIconOptionMenu(0, R.raw.icons_outlined_more, new t1(this));
            }
        }
        r2 r2Var = (r2) component(r2.class);
        if (this.f167923g == null) {
            r2Var.getClass();
            return;
        }
        Button button = (Button) r2Var.findViewById(R.id.ivs);
        Button button2 = (Button) r2Var.findViewById(R.id.iv8);
        if (button2 != null && button2.isEnabled()) {
            r2Var.E3(tm4.n.f365915g, "lqt_fetch_btn");
        }
        if (button == null || !button.isEnabled()) {
            return;
        }
        r2Var.E3(tm4.n.f365915g, "lqt_save_btn");
    }

    public final void X6(yv3 yv3Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "showLctOperationView2", null);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(29559, "11", Long.valueOf(System.currentTimeMillis()));
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.A.getLayoutParams();
        layoutParams.setMargins(0, is4.a.b(getContext(), 24), 0, 0);
        this.A.setLayoutParams(layoutParams);
        if (yv3Var.f415564f.f395138d != null) {
            if (!this.f167932p1) {
                g0Var.c(21309, 1, 1);
                this.f167932p1 = true;
            }
            qi4 qi4Var = yv3Var.f415564f.f395138d;
            ViewGroup viewGroup = (ViewGroup) getLayoutInflater().inflate(R.layout.btj, (ViewGroup) this.A, false);
            CdnImageView cdnImageView = (CdnImageView) viewGroup.findViewById(R.id.iwy);
            TextView textView = (TextView) viewGroup.findViewById(R.id.ix8);
            if (x8.K0(qi4Var.f408301m)) {
                cdnImageView.setVisibility(8);
            } else {
                cdnImageView.setUrl(qi4Var.f408301m);
                cdnImageView.setVisibility(0);
            }
            textView.setText(qi4Var.f408295d);
            viewGroup.setOnClickListener(new e2(this, qi4Var, yv3Var));
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
            int iB = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 8);
            marginLayoutParams.leftMargin = iB;
            marginLayoutParams.rightMargin = iB;
            this.A.addView(viewGroup, marginLayoutParams);
        }
    }

    public final void Y6() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "showLctOperationView3", null);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(29559, "11", Long.valueOf(System.currentTimeMillis()));
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.A.getLayoutParams();
        layoutParams.setMargins(0, is4.a.b(getContext(), 24), 0, 0);
        this.A.setLayoutParams(layoutParams);
        if (this.f167923g.Y.f415564f.f395138d != null) {
            if (!this.f167934q1) {
                g0Var.c(21309, 2, 1);
                this.f167934q1 = true;
            }
            aw3 aw3Var = this.f167923g.Y.f415564f;
            qi4 qi4Var = aw3Var.f395138d;
            zv3 zv3Var = (zv3) aw3Var.f395139e.get(0);
            ViewGroup viewGroup = (ViewGroup) getLayoutInflater().inflate(R.layout.btk, (ViewGroup) this.A, false);
            CdnImageView cdnImageView = (CdnImageView) viewGroup.findViewById(R.id.iwy);
            TextView textView = (TextView) viewGroup.findViewById(R.id.ix8);
            if (x8.K0(qi4Var.f408301m)) {
                cdnImageView.setVisibility(8);
            } else {
                cdnImageView.setUrl(qi4Var.f408301m);
                cdnImageView.setVisibility(0);
            }
            textView.setText(qi4Var.f408295d);
            viewGroup.setOnClickListener(new g2(this, qi4Var, zv3Var));
            TextView textView2 = (TextView) viewGroup.findViewById(R.id.ix2);
            TextView textView3 = (TextView) viewGroup.findViewById(R.id.ix0);
            TextView textView4 = (TextView) viewGroup.findViewById(R.id.ix4);
            TextView textView5 = (TextView) viewGroup.findViewById(R.id.ix3);
            ViewGroup viewGroup2 = (ViewGroup) viewGroup.findViewById(R.id.ix1);
            textView2.setText(zv3Var.f416400d);
            textView3.setText(zv3Var.f416401e);
            textView4.setText(zv3Var.f416402f);
            textView5.setText(zv3Var.f416403g);
            viewGroup2.setOnClickListener(new h2(this, zv3Var));
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
            int iB = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 8);
            marginLayoutParams.leftMargin = iB;
            marginLayoutParams.rightMargin = iB;
            this.A.addView(viewGroup, marginLayoutParams);
        }
    }

    public final void Z6(LinkedList linkedList) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "show lct refactor operation view", null);
        int i16 = 29559;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(29559, "12", Long.valueOf(System.currentTimeMillis()));
        if (linkedList.size() == 0) {
            return;
        }
        this.A.removeAllViews();
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.A.getLayoutParams();
        layoutParams.setMargins(0, 0, 0, 0);
        this.A.setLayoutParams(layoutParams);
        TextView textView = new TextView(getContext());
        textView.setText(getString(R.string.kp3));
        textView.setTextColor(getResources().getColor(R.color.BW_F_Alpha_0_8));
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        marginLayoutParams.setMargins(is4.a.b(getContext(), 8), is4.a.b(getContext(), 16), 0, 0);
        this.A.addView(textView, marginLayoutParams);
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            yv3 yv3Var = (yv3) it.next();
            aw3 aw3Var = yv3Var.f415564f;
            qi4 qi4Var = aw3Var.f395138d;
            if (aw3Var.f395139e.size() > 0) {
                if (yv3Var.f415565g == 1) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(i16, "9", Long.valueOf(System.currentTimeMillis()));
                }
                zv3 zv3Var = (zv3) yv3Var.f415564f.f395139e.get(0);
                ViewGroup viewGroup = (ViewGroup) getLayoutInflater().inflate(R.layout.btt, (ViewGroup) this.A, false);
                CdnImageView cdnImageView = (CdnImageView) viewGroup.findViewById(R.id.iwy);
                TextView textView2 = (TextView) viewGroup.findViewById(R.id.ix8);
                if (x8.K0(qi4Var.f408301m)) {
                    cdnImageView.setVisibility(8);
                } else {
                    cdnImageView.setUrl(qi4Var.f408301m);
                    cdnImageView.setVisibility(0);
                }
                textView2.setText(qi4Var.f408295d);
                TextView textView3 = (TextView) viewGroup.findViewById(R.id.ix2);
                TextView textView4 = (TextView) viewGroup.findViewById(R.id.ix0);
                TextView textView5 = (TextView) viewGroup.findViewById(R.id.ix4);
                TextView textView6 = (TextView) viewGroup.findViewById(R.id.ix3);
                ViewGroup viewGroup2 = (ViewGroup) viewGroup.findViewById(R.id.ix1);
                textView3.setText(zv3Var.f416400d);
                textView4.setText(zv3Var.f416401e);
                textView5.setText(zv3Var.f416402f);
                textView6.setText(zv3Var.f416403g);
                if (yv3Var.f415565g == 2) {
                    viewGroup.setOnClickListener(new i2(this, qi4Var, yv3Var, zv3Var));
                } else {
                    viewGroup.setOnClickListener(new j2(this, qi4Var, yv3Var, zv3Var));
                    viewGroup2.setOnClickListener(new k2(this, zv3Var, yv3Var));
                }
                ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(-1, -2);
                int iB = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 8);
                marginLayoutParams2.leftMargin = iB;
                marginLayoutParams2.rightMargin = iB;
                marginLayoutParams2.topMargin = iB;
                this.A.addView(viewGroup, marginLayoutParams2);
            } else if (yv3Var.f415564f.f395139e.size() == 0 && yv3Var.f415564f.f395138d != null) {
                if (!this.f167932p1) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(21309, 1, 1);
                    this.f167932p1 = true;
                }
                ViewGroup viewGroup3 = (ViewGroup) getLayoutInflater().inflate(R.layout.btu, (ViewGroup) this.A, false);
                CdnImageView cdnImageView2 = (CdnImageView) viewGroup3.findViewById(R.id.iwy);
                TextView textView7 = (TextView) viewGroup3.findViewById(R.id.ix8);
                if (x8.K0(qi4Var.f408301m)) {
                    cdnImageView2.setVisibility(8);
                } else {
                    cdnImageView2.setUrl(qi4Var.f408301m);
                    cdnImageView2.setVisibility(0);
                }
                textView7.setText(qi4Var.f408295d);
                viewGroup3.setOnClickListener(new l2(this, qi4Var, yv3Var));
                ViewGroup.MarginLayoutParams marginLayoutParams3 = new ViewGroup.MarginLayoutParams(-1, -2);
                int iB2 = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 8);
                marginLayoutParams3.leftMargin = iB2;
                marginLayoutParams3.rightMargin = iB2;
                marginLayoutParams3.topMargin = iB2;
                this.A.addView(viewGroup3, marginLayoutParams3);
            }
            i16 = 29559;
        }
    }

    public final void a7() {
        qi4 qi4Var = this.f167923g.f414908p0;
        if (qi4Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "svr not return middle banner, hide middle banner", null);
            View view = this.I;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI", "showLqtMiddleBanner", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI", "showLqtMiddleBanner", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (x8.K0(qi4Var.f408295d)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "middle banner title is nil, hide middle banner", null);
            View view2 = this.I;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI", "showLqtMiddleBanner", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI", "showLqtMiddleBanner", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view3 = this.I;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI", "showLqtMiddleBanner", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI", "showLqtMiddleBanner", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.I.setImportantForAccessibility(1);
        this.f167921J.setText(qi4Var.f408295d);
        if (x8.K0(qi4Var.f408297f) && x8.K0(qi4Var.f408300i)) {
            this.f167921J.setVisibility(0);
            this.K.setVisibility(8);
        } else {
            this.K.setVisibility(0);
            this.f167921J.post(new y1(this));
            this.I.setOnClickListener(new z1(this));
            this.f167921J.setContentDescription(((Object) this.f167921J.getText()) + getString(R.string.ba5));
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.I.getLayoutParams();
        if (this.f167923g.Z != null) {
            if (layoutParams != null) {
                layoutParams.topMargin = is4.a.b(getContext(), 16);
                this.I.setLayoutParams(layoutParams);
            }
        } else if (layoutParams != null) {
            layoutParams.topMargin = is4.a.b(getContext(), 24);
            this.I.setLayoutParams(layoutParams);
        }
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f167940t1.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.topMargin = is4.a.b(getContext(), 8);
            this.f167940t1.setLayoutParams(layoutParams2);
        }
    }

    public final void b7(JSONObject jSONObject, z95 z95Var, qi4 qi4Var, ViewGroup viewGroup) {
        boolean z16 = jSONObject.optInt(z95Var.f415859e, 0) == 1;
        long jOptLong = jSONObject.optLong(String.format("%s_expiretime", z95Var.f415859e), 0L);
        boolean z17 = (jOptLong <= 0 || System.currentTimeMillis() <= jOptLong) ? z16 : false;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "show red dot: %s, red dot id: %s, red dot expired: %s, red dot type: %s", Boolean.valueOf(z17), z95Var.f415859e, Long.valueOf(jOptLong), Integer.valueOf(z95Var.f415858d));
        if (z16 && !z17) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22735, z95Var.f415859e, 2, "");
        }
        P6(viewGroup);
        if (z17) {
            ImageView imageView = (ImageView) viewGroup.findViewById(R.id.k2n);
            ImageView imageView2 = (ImageView) viewGroup.findViewById(R.id.k2o);
            TextView textView = (TextView) viewGroup.findViewById(R.id.k2k);
            TextView textView2 = (TextView) viewGroup.findViewById(R.id.k2l);
            TextView textView3 = (TextView) viewGroup.findViewById(R.id.iux);
            int i16 = z95Var.f415858d;
            if (i16 != 1) {
                if (i16 != 2) {
                    if (i16 != 3) {
                        if (i16 != 4) {
                            z17 = false;
                        } else {
                            if (imageView2 != null) {
                                imageView2.setVisibility(0);
                            }
                            if (textView3 != null) {
                                com.tencent.mm.plugin.wallet_core.utils.y1.j(textView3, z95Var.f415860f);
                            }
                        }
                    } else {
                        if (textView2 == null) {
                            return;
                        }
                        textView2.setText(com.tencent.mm.plugin.wallet_core.utils.y1.e(getContext(), z95Var.f415860f, null).toString());
                        textView2.setVisibility(0);
                    }
                } else if (textView == null) {
                    return;
                } else {
                    textView.setVisibility(0);
                }
            } else if (!x8.K0(qi4Var.f408296e)) {
                if (textView3 != null) {
                    textView3.setText(qi4Var.f408296e);
                }
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                }
            } else if (imageView == null) {
                return;
            } else {
                imageView.setVisibility(0);
            }
            if (z17) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22735, z95Var.f415859e, 1, "");
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22735, z95Var.f415859e, 0, "Red Dot Type returned by server is invalid.");
            }
        }
    }

    @Override // com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtBasePresenterUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d72;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public Class getReportUIC() {
        return r2.class;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 123 && i17 == -1) {
            this.f167931p0 = false;
            String stringExtra = intent.getStringExtra("lqt_enc_pwd");
            Dialog dialog = this.Z;
            if (dialog == null) {
                this.Z = com.tencent.mm.wallet_core.ui.b2.e(this, false, false, null);
            } else {
                dialog.show();
            }
            com.tencent.mm.plugin.wallet.balance.model.lqt.t0 t0Var = this.f167922f.f167730c;
            int i18 = this.f167923g.C;
            t0Var.getClass();
            ((e65.q) ((e65.q) e65.u.f(stringExtra, Integer.valueOf(i18))).u(t0Var).s(new x1(this))).p(new v1(this));
        }
    }

    @Override // com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtBasePresenterUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        fixStatusbar(true);
        super.onCreate(bundle);
        setNavigationbarColor(getResources().getColor(R.color.aa0));
        setActionbarColor(getResources().getColor(R.color.aa0));
        setActionbarElementColor(getResources().getColor(R.color.an));
        hideActionbarLine();
        setMMTitle("");
        this.B1 = new d(this);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "inputAccountType: %s", Integer.valueOf(getIntent().getIntExtra("key_account_type", 1)));
        if (getIntent().getIntExtra("key_auto_jump_transfer", 0) == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "auto jump to balance transfer", null);
            Intent intent = new Intent(getContext(), (Class<?>) WalletLqtBalanceAutoTransferUI.class);
            intent.putExtra("show_open_toast", getIntent().getIntExtra("show_open_toast", 0));
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI", "onCreate", "(Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI", "onCreate", "(Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        this.f167924h = (ScrollView) findViewById(R.id.ivu);
        this.f167925i = (ViewGroup) findViewById(R.id.cw0);
        oj.o0(((TextView) findViewById(R.id.iw3)).getPaint(), 0.8f);
        TextView textView = (TextView) findViewById(R.id.iwv);
        this.f167927m = textView;
        oj.n0(textView.getPaint());
        this.f167928n = (ViewGroup) findViewById(R.id.cvx);
        this.f167929o = (TextView) findViewById(R.id.iuo);
        this.f167930p = (TextView) findViewById(R.id.iup);
        this.f167933q = (ViewGroup) findViewById(R.id.cw3);
        this.f167935r = (TextView) findViewById(R.id.ive);
        this.f167937s = (WalletTextView) findViewById(R.id.ivf);
        this.f167939t = (LinearLayout) findViewById(R.id.ivt);
        Button button = (Button) findViewById(R.id.ivs);
        this.f167941u = button;
        oj.o0(button.getPaint(), 0.8f);
        Button button2 = (Button) findViewById(R.id.iv8);
        this.f167943v = button2;
        oj.o0(button2.getPaint(), 0.8f);
        this.f167945w = (LinearLayout) findViewById(R.id.ivo);
        this.f167947x = (CdnImageView) findViewById(R.id.ivp);
        this.f167950y = (TextView) findViewById(R.id.ivq);
        this.f167953z = (LinearLayout) findViewById(R.id.iuy);
        this.A = (LinearLayout) findViewById(R.id.iwz);
        this.B = (LinearLayout) findViewById(R.id.iv6);
        this.C = (TextView) findViewById(R.id.iv7);
        this.E = (LinearLayout) findViewById(R.id.iva);
        this.F = (TextView) findViewById(R.id.ivb);
        this.G = findViewById(R.id.iuu);
        this.H = (TextView) findViewById(R.id.iuv);
        this.I = findViewById(R.id.ivl);
        this.f167921J = (TextView) findViewById(R.id.ivm);
        this.K = (WeImageView) findViewById(R.id.ivk);
        this.M = findViewById(R.id.iw1);
        this.N = (CdnImageView) findViewById(R.id.o9r);
        this.P = (TextView) findViewById(R.id.o9s);
        this.Q = (TextView) findViewById(R.id.o9q);
        this.L = findViewById(R.id.iw0);
        this.D = (TextView) findViewById(R.id.iv0);
        this.R = (LinearLayout) findViewById(R.id.iw4);
        this.S = (TextView) findViewById(R.id.iw5);
        this.T = (TextView) findViewById(R.id.ivc);
        this.U = (TextView) findViewById(R.id.iw6);
        this.V = (LinearLayout) findViewById(R.id.iv9);
        this.W = (TextView) findViewById(R.id.iv_);
        this.X = (WcPayMoneyLoadingView) findViewById(R.id.ius);
        this.Y = (ProgressBar) findViewById(R.id.pcr);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.ivw);
        this.f167942u1 = linearLayout;
        linearLayout.setImportantForAccessibility(1);
        this.f167944v1 = (CdnImageView) findViewById(R.id.ivx);
        this.f167946w1 = (TextView) findViewById(R.id.ivz);
        this.f167949x1 = (ImageView) findViewById(R.id.ivy);
        this.f167952y1 = (WeImageView) findViewById(R.id.ivv);
        this.f167940t1 = (LinearLayout) findViewById(R.id.ivj);
        this.C1 = (LinearLayout) findViewById(R.id.iw2);
        this.D1 = (LinearLayout) findViewById(R.id.ium);
        this.C1.setImportantForAccessibility(1);
        this.D1.setImportantForAccessibility(1);
        this.X.setLoadingPb(this.Y);
        getLifecycle().a(this.X);
        this.X.setPrefixSymbol(getString(R.string.kyi));
        this.B.setVisibility(4);
        this.E.setVisibility(4);
        this.J1.alive();
    }

    @Override // com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtBasePresenterUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f167922f = null;
        this.J1.dead();
        ITransmitKvData.create().putString("notifyType", "walletusecaserefresh");
        ((mq4.p) bv4.n0.c(mq4.p.class)).notifyWalletPageRefresh();
    }

    @Override // com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtBasePresenterUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.K1.dead();
        this.X.f170721g = null;
    }

    @Override // com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtBasePresenterUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.K1.alive();
        if (this.f167931p0) {
            try {
                String str = (String) ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().i(com.tencent.mm.storage.y2.USERINFO_LQT_DETAIL_STRING_SYNC, "");
                if (!x8.K0(str)) {
                    this.f167923g = (y45) new y45().parseFrom(str.getBytes(wm5.a.f393986a));
                }
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WalletLqtDetailUI", e16, "", new Object[0]);
            }
            W6(true);
            Q6(0, false);
        } else {
            rg0.j1.i();
            if (((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_PAY_LQT_SECURITY_REDDOT_TIME_INT_SYNC, 0)).intValue() == -1 && this.f167949x1.getVisibility() == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "remove lqt security reddot", null);
                this.f167949x1.setVisibility(8);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f167952y1.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.leftMargin = is4.a.b(getContext(), 4);
                    this.f167952y1.setLayoutParams(layoutParams);
                }
            }
        }
        this.f167931p0 = true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(fe4.e.class);
    }
}
