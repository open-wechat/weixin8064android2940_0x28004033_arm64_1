package com.tencent.mm.plugin.wallet_core.ui.cashier;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.l0;
import androidx.lifecycle.x;
import bv4.n0;
import com.tencent.kinda.gen.TraitsType;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.model.FavorPayInfo;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.plugin.wallet_core.ui.h0;
import com.tencent.mm.plugin.wallet_core.ui.m4;
import com.tencent.mm.plugin.wallet_core.utils.m;
import com.tencent.mm.plugin.wallet_core.utils.y1;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.h2;
import com.tencent.mm.wallet_core.model.a2;
import com.tencent.mm.wallet_core.ui.WalletTextView;
import com.tencent.mm.wallet_core.ui.formview.EditHintPasswdView;
import com.tencent.mm.wallet_core.ui.r1;
import com.tenpay.android.wechat.MyKeyboardWindow;
import is4.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import je0.c;
import me4.d;
import me4.j0;
import me4.v0;
import me4.w0;
import nt0.w1;
import r53.i3;
import rf4.l1;
import rg0.j1;
import uf4.b;
import vf4.b0;
import vf4.c0;
import vf4.d0;
import vf4.e0;
import vf4.f;
import vf4.f0;
import vf4.g;
import vf4.g0;
import vf4.i;
import vf4.k;
import vf4.l;
import vf4.o;
import vf4.s;
import vf4.w;
import vf4.y;
import vf4.z;
import w90.e;
import wq4.g86;
import wq4.q66;
import z95.p;

/* loaded from: classes10.dex */
public class WcPayCashierDialog extends h2 implements x {
    public WcPayCashierDetailItemLayout A;
    public WcPayCashierDetailItemLayout B;
    public WcPayCashierDetailItemLayout C;
    public WcPayCashierDetailItemLayout D;
    public WcPayCashierFingerprintDialog E;
    public i F;
    public m4 G;
    public final Context H;
    public int I;

    /* renamed from: J */
    public int f170167J;
    public int K;
    public PayInfo L;
    public Orders M;
    public FavorPayInfo N;
    public Bankcard P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public m T;
    public boolean U;
    public String V;
    public String W;
    public String X;
    public boolean Y;
    public boolean Z;

    /* renamed from: d */
    public ViewGroup f170168d;

    /* renamed from: e */
    public ImageView f170169e;

    /* renamed from: f */
    public TextView f170170f;

    /* renamed from: g */
    public TextView f170171g;

    /* renamed from: h */
    public TextView f170172h;

    /* renamed from: i */
    public ViewGroup f170173i;

    /* renamed from: m */
    public WalletTextView f170174m;

    /* renamed from: n */
    public ViewGroup f170175n;

    /* renamed from: o */
    public EditHintPasswdView f170176o;

    /* renamed from: p */
    public ViewGroup f170177p;

    /* renamed from: p0 */
    public g0 f170178p0;

    /* renamed from: q */
    public Button f170179q;

    /* renamed from: r */
    public TextView f170180r;

    /* renamed from: s */
    public ViewGroup f170181s;

    /* renamed from: t */
    public CdnImageView f170182t;

    /* renamed from: u */
    public TextView f170183u;

    /* renamed from: v */
    public TextView f170184v;

    /* renamed from: w */
    public Button f170185w;

    /* renamed from: x */
    public MyKeyboardWindow f170186x;

    /* renamed from: x0 */
    public final List f170187x0;

    /* renamed from: y */
    public ViewGroup f170188y;

    /* renamed from: z */
    public View f170189z;

    /* renamed from: y0 */
    public static final int f170166y0 = a.b(a3.f181960a, 30);

    /* renamed from: l1 */
    public static final int f170163l1 = a.b(a3.f181960a, 40);

    /* renamed from: p1 */
    public static final int f170164p1 = a.b(a3.f181960a, 40);

    /* renamed from: q1 */
    public static final int f170165q1 = a.b(a3.f181960a, 24);

    public WcPayCashierDialog(Context context) throws Resources.NotFoundException {
        super(context, R.style.wd);
        this.I = 0;
        this.f170167J = 0;
        this.K = 0;
        this.L = new PayInfo();
        this.M = new Orders();
        this.Q = false;
        this.S = true;
        this.f170187x0 = new ArrayList();
        this.H = context;
        l();
    }

    public static void d(WcPayCashierDialog wcPayCashierDialog) throws Resources.NotFoundException {
        m2.j("MicroMsg.WcPayCashierDialog", "trigger switch mVerifyWay: %s", Integer.valueOf(wcPayCashierDialog.I));
        int i16 = wcPayCashierDialog.I;
        if (i16 == 0) {
            int i17 = wcPayCashierDialog.f170167J;
            if (i17 == 1) {
                PayInfo payInfo = wcPayCashierDialog.L;
                a2.a(payInfo != null ? payInfo.f181649e : 0, payInfo == null ? "" : payInfo.f181654m, 21, "");
                wcPayCashierDialog.B();
                return;
            } else {
                if (i17 == 2) {
                    wcPayCashierDialog.A();
                    return;
                }
                return;
            }
        }
        if (i16 == 1) {
            wcPayCashierDialog.C(false);
            wcPayCashierDialog.f170171g.setText(R.string.klv);
            r1.s0(29, 1);
            PayInfo payInfo2 = wcPayCashierDialog.L;
            a2.a(payInfo2 != null ? payInfo2.f181649e : 0, payInfo2 == null ? "" : payInfo2.f181654m, 19, "");
            return;
        }
        if (i16 == 2) {
            wcPayCashierDialog.C(false);
            wcPayCashierDialog.f170171g.setText(R.string.kln);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15817, 4);
        }
    }

    public static void e(WcPayCashierDialog wcPayCashierDialog, String str, PayInfo payInfo, FavorPayInfo favorPayInfo) {
        g0 g0Var;
        if (!wcPayCashierDialog.Y && wcPayCashierDialog.R && wcPayCashierDialog.P == null) {
            co.a.makeText(wcPayCashierDialog.getContext(), R.string.l3v, 1).show();
            return;
        }
        if (!wcPayCashierDialog.Z && (g0Var = wcPayCashierDialog.f170178p0) != null) {
            g0Var.b(str, payInfo, favorPayInfo, wcPayCashierDialog.P);
        }
        wcPayCashierDialog.dismiss();
    }

    public final void A() throws Resources.NotFoundException {
        this.I = 2;
        this.L.f181665x = 1;
        this.f170177p.setVisibility(8);
        this.f170179q.setVisibility(0);
        this.f170176o.a();
        k();
        this.f170170f.setVisibility(8);
        this.f170171g.setText(R.string.kwy);
    }

    public final void B() throws Resources.NotFoundException {
        this.I = 1;
        this.L.f181665x = 1;
        this.f170177p.setVisibility(8);
        this.f170179q.setVisibility(0);
        this.f170176o.a();
        k();
        this.f170170f.setVisibility(8);
        this.f170171g.setText(R.string.kwy);
    }

    public final void C(boolean z16) throws Resources.NotFoundException {
        m2.j("MicroMsg.WcPayCashierDialog", "switch to pwd: %s", Boolean.valueOf(z16));
        this.I = 0;
        this.L.f181665x = 0;
        this.f170177p.setVisibility(0);
        this.f170179q.setVisibility(8);
        this.f170176o.a();
        z();
        this.f170170f.setVisibility(0);
        if (z16) {
            this.f170171g.setVisibility(8);
        } else {
            this.f170171g.setVisibility(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void D() {
        /*
            Method dump skipped, instructions count: 458
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierDialog.D():void");
    }

    public final void g() {
        if (this.f170175n.getChildCount() == 0 && this.B.getVisibility() == 8) {
            View view = this.f170189z;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/cashier/WcPayCashierDialog", "adjustDetailDivider", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/wallet_core/ui/cashier/WcPayCashierDialog", "adjustDetailDivider", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = this.f170189z;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/wallet_core/ui/cashier/WcPayCashierDialog", "adjustDetailDivider", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/wallet_core/ui/cashier/WcPayCashierDialog", "adjustDetailDivider", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(android.widget.TextView r10) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierDialog.h(android.widget.TextView):void");
    }

    public final void j(boolean z16, int i16, boolean z17, FavorPayInfo favorPayInfo) throws Throwable {
        String string;
        List list;
        j0 j0Var;
        me4.a aVar;
        v0 v0Var;
        String string2;
        j0 j0Var2;
        me4.a aVar2;
        Object obj = null;
        m2.j("MicroMsg.WcPayCashierDialog", "go to bankcard dialog", null);
        i iVar = this.F;
        if (iVar != null) {
            iVar.dismiss();
        }
        hide();
        this.f170176o.a();
        PayInfo payInfo = this.L;
        a2.a(payInfo == null ? 0 : payInfo.f181649e, payInfo == null ? "" : payInfo.f181654m, 11, "");
        i iVar2 = new i(this.H);
        this.F = iVar2;
        PayInfo payInfo2 = this.L;
        Orders orders = this.M;
        Bankcard bankcard = this.P;
        Object[] objArr = new Object[3];
        objArr[0] = bankcard == null ? "" : bankcard.field_desc;
        objArr[1] = Boolean.valueOf(z16);
        objArr[2] = Integer.valueOf(i16);
        m2.j("MicroMsg.WcPayCashierBankcardDialog", "set view data: %s, %s, %s", objArr);
        iVar2.f381424m = payInfo2;
        iVar2.f381425n = orders;
        iVar2.f381426o = favorPayInfo;
        iVar2.f381427p = bankcard;
        iVar2.f381428q = orders.f169647i;
        iVar2.f381429r = z16;
        iVar2.f381430s = i16;
        if (z16) {
            iVar2.f381431t = false;
        }
        ArrayList<Bankcard> arrayListA = payInfo2.f181649e == 8 ? l1.a(true) : l1.a(false);
        FavorPayInfo favorPayInfo2 = iVar2.f381426o;
        if (favorPayInfo2 != null) {
            if ((favorPayInfo2.f169636e != 0) && iVar2.f381429r) {
                String str = favorPayInfo2.f169637f;
                ArrayList arrayList = new ArrayList();
                for (int i17 = 0; i17 < arrayListA.size(); i17++) {
                    Bankcard bankcard2 = (Bankcard) arrayListA.get(i17);
                    if (x8.K0(str)) {
                        if (!bankcard2.field_bankcardType.equalsIgnoreCase("CFT")) {
                            arrayList.add(bankcard2);
                        }
                    } else if (bankcard2.field_bankcardType.equals(str)) {
                        arrayList.add(bankcard2);
                    }
                }
                arrayListA = arrayList;
            }
        }
        for (Bankcard bankcard3 : arrayListA) {
            WcPayCashierBankcardItemLayout wcPayCashierBankcardItemLayout = new WcPayCashierBankcardItemLayout(iVar2.getContext());
            ((ArrayList) iVar2.f381422h).add(wcPayCashierBankcardItemLayout);
            iVar2.f381420f.addView(wcPayCashierBankcardItemLayout);
            if (bankcard3.E0()) {
                m mVar = iVar2.f381432u;
                CdnImageView cdnImageView = wcPayCashierBankcardItemLayout.f170151d;
                mVar.getClass();
                if (cdnImageView != null) {
                    cdnImageView.setTag(R.id.pbo, obj);
                    cdnImageView.setImageResource(R.drawable.ch9);
                }
            } else if (bankcard3.K0()) {
                iVar2.f381432u.f(bankcard3, wcPayCashierBankcardItemLayout.f170151d);
            } else if (bankcard3.J0()) {
                wcPayCashierBankcardItemLayout.f170151d.setImageDrawable(fv4.a.e(iVar2.getContext().getResources(), R.raw.honey_pay_bank_logo, 0.0f));
                if (!x8.K0(bankcard3.f169545b3)) {
                    wcPayCashierBankcardItemLayout.f170151d.setUseSdcardCache(true);
                    wcPayCashierBankcardItemLayout.f170151d.setImgSavedPath(b.f372634a);
                    wcPayCashierBankcardItemLayout.f170151d.b(bankcard3.f169545b3, 0, 0, R.raw.honey_pay_bank_logo);
                }
            } else {
                iVar2.f381432u.e(iVar2.getContext(), bankcard3, wcPayCashierBankcardItemLayout.f170151d);
            }
            if (bankcard3.E0()) {
                Bankcard bankcard4 = ((pb0.a3) n0.c(pb0.a3.class)).Ma().f345170h;
                if (!x8.K0(bankcard4.I2)) {
                    wcPayCashierBankcardItemLayout.f170152e.setText(bankcard4.I2);
                } else if (bankcard4.H2 >= 0.0d) {
                    TextView textView = wcPayCashierBankcardItemLayout.f170152e;
                    Context context = iVar2.getContext();
                    iVar2.getContext();
                    textView.setText(context.getString(w1.J() ? R.string.kjr : R.string.kjq, r1.m(bankcard4.H2)));
                } else {
                    wcPayCashierBankcardItemLayout.f170152e.setText("");
                }
            } else if (bankcard3.K0()) {
                Bankcard bankcard5 = ((pb0.a3) n0.c(pb0.a3.class)).Ma().f345175m;
                if (!x8.K0(bankcard5.I2)) {
                    wcPayCashierBankcardItemLayout.f170152e.setText(bankcard5.I2);
                } else if (bankcard5.H2 >= 0.0d) {
                    wcPayCashierBankcardItemLayout.f170152e.setText(iVar2.getContext().getString(R.string.kow, r1.m(bankcard5.H2)));
                } else {
                    wcPayCashierBankcardItemLayout.f170152e.setText("");
                }
            } else if (bankcard3.J0()) {
                TextView textView2 = wcPayCashierBankcardItemLayout.f170152e;
                x90.x xVar = (x90.x) n0.c(x90.x.class);
                Context context2 = iVar2.getContext();
                String str2 = bankcard3.field_desc;
                float textSize = wcPayCashierBankcardItemLayout.f170152e.getTextSize();
                ((e) xVar).getClass();
                textView2.setText(a0.j(context2, str2, textSize));
            } else {
                wcPayCashierBankcardItemLayout.f170152e.setText(bankcard3.field_desc);
            }
            switch (bankcard3.y0(iVar2.f381428q, iVar2.f381425n)) {
                case 1:
                    string2 = iVar2.getContext().getString(R.string.kv4);
                    break;
                case 2:
                    string2 = iVar2.getContext().getString(R.string.kv_);
                    break;
                case 3:
                    string2 = iVar2.getContext().getString(R.string.kve);
                    break;
                case 4:
                    string2 = iVar2.getContext().getString(R.string.kv6);
                    break;
                case 5:
                    string2 = iVar2.getContext().getString(R.string.kv2);
                    break;
                case 6:
                    string2 = iVar2.getContext().getString(R.string.kv8);
                    break;
                case 7:
                    string2 = iVar2.getContext().getString(R.string.kvc);
                    break;
                case 8:
                    string2 = bankcard3.field_forbidWord;
                    break;
                default:
                    if (x8.K0(bankcard3.field_tips)) {
                        string2 = "";
                        break;
                    } else {
                        string2 = bankcard3.field_tips;
                        break;
                    }
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string2);
            if (!x8.K0(bankcard3.field_forbid_title) && !x8.K0(bankcard3.field_forbid_url)) {
                spannableStringBuilder.append((CharSequence) "  ");
                spannableStringBuilder.append((CharSequence) bankcard3.field_forbid_title);
                spannableStringBuilder.setSpan(new ForegroundColorSpan(iVar2.getContext().getResources().getColor(R.color.a_t)), string2.length() + 2, spannableStringBuilder.length(), 34);
                wcPayCashierBankcardItemLayout.f170153f.setOnClickListener(new vf4.e(iVar2, bankcard3));
            }
            if (!x8.J0(spannableStringBuilder)) {
                wcPayCashierBankcardItemLayout.f170153f.setVisibility(0);
                wcPayCashierBankcardItemLayout.f170153f.setText(spannableStringBuilder);
            }
            if (iVar2.f381431t && x8.J0(spannableStringBuilder)) {
                LinkedList<String> linkedList = new LinkedList<>();
                Orders orders2 = iVar2.f381425n;
                if (orders2 != null && (j0Var2 = orders2.N) != null && (aVar2 = j0Var2.f304563u) != null) {
                    Iterator it = aVar2.f304469d.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            me4.c cVar = (me4.c) it.next();
                            if (cVar.f304501d.equals(bankcard3.field_bindSerial)) {
                                Iterator it5 = cVar.f304502e.iterator();
                                while (it5.hasNext()) {
                                    linkedList.add(((d) it5.next()).f304503d);
                                }
                            }
                        }
                    }
                }
                if (linkedList.size() > 0) {
                    wcPayCashierBankcardItemLayout.f170155h.setVisibility(0);
                    wcPayCashierBankcardItemLayout.f170153f.setVisibility(8);
                    wcPayCashierBankcardItemLayout.f170155h.setWording(linkedList);
                }
            }
            Bankcard bankcard6 = iVar2.f381427p;
            if (bankcard6 != null && bankcard3.field_bindSerial.equals(bankcard6.field_bindSerial)) {
                wcPayCashierBankcardItemLayout.f170154g.setChecked(true);
            }
            if (bankcard3.y0(iVar2.f381428q, iVar2.f381425n) != 0) {
                wcPayCashierBankcardItemLayout.f170154g.setChecked(false);
                wcPayCashierBankcardItemLayout.f170152e.setTextColor(iVar2.getContext().getResources().getColor(R.color.t_));
                wcPayCashierBankcardItemLayout.setEnabled(false);
            } else {
                wcPayCashierBankcardItemLayout.f170152e.setTextColor(iVar2.getContext().getResources().getColor(R.color.a0c));
                wcPayCashierBankcardItemLayout.setEnabled(true);
            }
            wcPayCashierBankcardItemLayout.setOnClickListener(new f(iVar2, bankcard3));
            obj = null;
        }
        WcPayCashierBankcardItemLayout wcPayCashierBankcardItemLayout2 = new WcPayCashierBankcardItemLayout(iVar2.getContext());
        wcPayCashierBankcardItemLayout2.f170151d.setVisibility(4);
        wcPayCashierBankcardItemLayout2.f170152e.setText(R.string.kv1);
        wcPayCashierBankcardItemLayout2.f170152e.setTextColor(iVar2.getContext().getResources().getColor(R.color.vo));
        wcPayCashierBankcardItemLayout2.f170154g.setVisibility(8);
        LinkedList<String> linkedList2 = new LinkedList<>();
        Orders orders3 = iVar2.f381425n;
        if (orders3 != null && (j0Var = orders3.N) != null && (aVar = j0Var.f304563u) != null && (v0Var = aVar.f304470e) != null) {
            Iterator it6 = v0Var.f304604d.iterator();
            while (it6.hasNext()) {
                linkedList2.add(((w0) it6.next()).f304605d);
            }
        }
        if (iVar2.f381431t && linkedList2.size() > 0) {
            wcPayCashierBankcardItemLayout2.f170155h.setVisibility(0);
            wcPayCashierBankcardItemLayout2.f170153f.setVisibility(8);
            wcPayCashierBankcardItemLayout2.f170155h.setWording(linkedList2);
        }
        wcPayCashierBankcardItemLayout2.setOnClickListener(new g(iVar2));
        iVar2.f381420f.addView(wcPayCashierBankcardItemLayout2);
        Orders orders4 = iVar2.f381425n;
        if (orders4 == null || (list = orders4.M) == null || ((ArrayList) list).size() <= 0) {
            string = "";
        } else {
            Context context3 = iVar2.getContext();
            Orders orders5 = iVar2.f381425n;
            string = context3.getString(R.string.kjs, r1.n(orders5.f169646h, orders5.f169649m), ((Orders.Commodity) ((ArrayList) iVar2.f381425n.M).get(0)).f169677h);
        }
        FavorPayInfo favorPayInfo3 = iVar2.f381426o;
        if (favorPayInfo3 != null && !x8.K0(favorPayInfo3.f169639h)) {
            iVar2.f381421g.setVisibility(0);
            iVar2.f381421g.setText(iVar2.f381426o.f169639h);
            iVar2.f381426o.f169639h = "";
        } else if (iVar2.f381430s != 0) {
            iVar2.f381421g.setVisibility(0);
            iVar2.f381421g.setText(string);
        } else {
            iVar2.f381421g.setVisibility(8);
        }
        ((ArrayList) this.f170187x0).add(this.F.f381434w);
        i iVar3 = this.F;
        iVar3.f381433v = new w(this, favorPayInfo, z17);
        iVar3.show();
    }

    public final void k() throws Resources.NotFoundException {
        if (this.f170188y.isShown()) {
            this.f170188y.setVisibility(8);
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.e1);
            animationLoadAnimation.setInterpolator(new DecelerateInterpolator());
            animationLoadAnimation.setDuration(180L);
            this.f170188y.startAnimation(animationLoadAnimation);
        }
    }

    public final void l() throws Resources.NotFoundException {
        ViewGroup viewGroup = (ViewGroup) View.inflate(getContext(), R.layout.d91, null);
        this.f170168d = viewGroup;
        this.f170169e = (ImageView) viewGroup.findViewById(R.id.pov);
        this.f170170f = (TextView) this.f170168d.findViewById(R.id.poz);
        this.f170171g = (TextView) this.f170168d.findViewById(R.id.pp_);
        this.f170172h = (TextView) this.f170168d.findViewById(R.id.pp4);
        this.f170173i = (ViewGroup) this.f170168d.findViewById(R.id.pp6);
        this.f170184v = (TextView) this.f170168d.findViewById(R.id.pou);
        this.f170174m = (WalletTextView) this.f170168d.findViewById(R.id.pp5);
        this.f170175n = (ViewGroup) this.f170168d.findViewById(R.id.poy);
        this.f170176o = (EditHintPasswdView) this.f170168d.findViewById(R.id.pp8);
        this.f170177p = (ViewGroup) this.f170168d.findViewById(R.id.pp9);
        this.B = (WcPayCashierDetailItemLayout) this.f170168d.findViewById(R.id.pp7);
        this.f170179q = (Button) this.f170168d.findViewById(R.id.pow);
        this.f170180r = (TextView) this.f170168d.findViewById(R.id.pp0);
        this.f170181s = (ViewGroup) this.f170168d.findViewById(R.id.pot);
        this.f170182t = (CdnImageView) this.f170168d.findViewById(R.id.pp3);
        this.f170183u = (TextView) this.f170168d.findViewById(R.id.pp2);
        this.f170185w = (Button) this.f170168d.findViewById(R.id.pp1);
        this.f170186x = (MyKeyboardWindow) this.f170168d.findViewById(R.id.tenpay_num_keyboard);
        this.f170188y = (ViewGroup) this.f170168d.findViewById(R.id.o1v);
        this.f170189z = this.f170168d.findViewById(R.id.pox);
        oj.o0(this.f170170f.getPaint(), 0.8f);
        oj.o0(this.f170171g.getPaint(), 0.8f);
        ImageView imageView = this.f170169e;
        int i16 = f170166y0;
        x8.q(imageView, i16, i16, i16, i16);
        this.f170169e.setImageDrawable(gk.e(getContext(), R.raw.actionbar_icon_dark_close, getContext().getResources().getColor(R.color.f9)));
        this.f170169e.setOnClickListener(new z(this));
        p.b(this.f170176o);
        this.f170176o.setOnInputValidListener(new vf4.a0(this));
        EditText editText = (EditText) this.f170168d.findViewById(R.id.pbn);
        r1.x0(editText);
        this.f170186x.setInputEditText(editText);
        com.tencent.mm.wallet_core.e eVar = new com.tencent.mm.wallet_core.e(true);
        this.f170186x.setSecureAccessibility(eVar);
        editText.setAccessibilityDelegate(eVar);
        r1.Q(this.f170176o, this.f170186x);
        editText.setOnClickListener(new b0(this));
        this.f170168d.findViewById(R.id.tenpay_push_down).setOnClickListener(new c0(this));
        this.f170179q.setOnClickListener(new d0(this));
        this.f170171g.setOnClickListener(new e0(this));
        com.tencent.mm.wallet_core.e eVar2 = new com.tencent.mm.wallet_core.e();
        eVar2.setViewType(TraitsType.BUTTON);
        this.f170171g.setAccessibilityDelegate(eVar2);
        this.f170169e.setAccessibilityDelegate(eVar2);
        this.f170176o.setImportantForAccessibility(1);
        EditHintPasswdView editHintPasswdView = this.f170176o;
        Context context = this.H;
        editHintPasswdView.setContentDescription(context.getString(R.string.l3p, "0"));
        this.f170176o.getEditText().setImportantForAccessibility(2);
        setCancelable(true);
        setCanceledOnTouchOutside(false);
        setOnCancelListener(new vf4.x(this));
        setOnDismissListener(new y(this));
        ((MMActivity) context).getLifecycle().a(this);
        this.T = new m();
    }

    public final void o() {
        if (x8.K0(this.V)) {
            this.f170184v.setVisibility(8);
        } else {
            this.f170184v.setText(this.V);
            this.f170184v.setVisibility(0);
        }
    }

    @l0(androidx.lifecycle.m.ON_PAUSE)
    public void onActivityPause() {
        m2.j("MicroMsg.WcPayCashierDialog", "activity paused, release and dismiss", null);
        this.f170176o.a();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(this.f170168d);
        Window window = getWindow();
        window.getDecorView().setPadding(0, 0, 0, 0);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        window.setAttributes(attributes);
        window.addFlags(67108864);
        if (r1.S()) {
            window.addFlags(8192);
        }
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        if (this.I == 0) {
            TextView textView = this.f170170f;
            if (textView != null) {
                textView.post(new f0(this));
                return;
            }
            return;
        }
        Button button = this.f170179q;
        if (button != null) {
            button.post(new l(this));
        }
    }

    public final void p() {
        Bankcard bankcard;
        me4.l0 l0Var;
        me4.l0 l0Var2;
        com.tencent.mm.plugin.wallet_core.ui.g0 g0VarA = h0.INSTANCE.a(this.M);
        if (g0VarA != null) {
            if (this.N == null || (bankcard = this.P) == null) {
                j0 j0Var = this.M.N;
                if (j0Var != null) {
                    this.N = g0VarA.g(g0VarA.a(j0Var.f304552g));
                    return;
                }
                return;
            }
            boolean zEqualsIgnoreCase = bankcard.field_bankcardType.equalsIgnoreCase("CFT");
            m2.j("MicroMsg.WcPayCashierDialog", "selectedFavorCompId %s isFilterNotSupportCft %s", this.N.f169635d, Boolean.valueOf(zEqualsIgnoreCase));
            String strC = g0VarA.c(this.N.f169635d, zEqualsIgnoreCase);
            m2.j("MicroMsg.WcPayCashierDialog", "nonBankSelectedFaovrCompId %s", strC);
            Map mapD = g0VarA.d(strC, true);
            Map mapB = g0VarA.b(strC, true);
            com.tencent.mm.plugin.wallet_core.ui.f0 f0Var = (com.tencent.mm.plugin.wallet_core.ui.f0) ((HashMap) mapD).get(this.P.field_bindSerial);
            com.tencent.mm.plugin.wallet_core.ui.f0 f0Var2 = (com.tencent.mm.plugin.wallet_core.ui.f0) ((HashMap) mapB).get(this.P.field_bankcardType);
            me4.l0 l0VarE = g0VarA.e(strC, zEqualsIgnoreCase);
            Object[] objArr = new Object[3];
            objArr[0] = l0VarE == null ? "" : l0VarE.f304569d;
            objArr[1] = f0Var == null ? "" : f0Var.toString();
            objArr[2] = f0Var2 != null ? f0Var2.toString() : "";
            m2.j("MicroMsg.WcPayCashierDialog", "defaultComposeInfo %s wrapperSerial %s wrapper %s", objArr);
            if (f0Var != null && (l0Var2 = f0Var.f170227a) != null && !x8.K0(l0Var2.f304569d)) {
                this.N.f169635d = f0Var.f170227a.f304569d;
                return;
            }
            if (f0Var2 != null && (l0Var = f0Var2.f170227a) != null && !x8.K0(l0Var.f304569d)) {
                this.N.f169635d = f0Var2.f170227a.f304569d;
            } else if (l0VarE != null) {
                this.N.f169635d = l0VarE.f304569d;
            } else {
                this.N.f169635d = strC;
            }
        }
    }

    public final void q() {
        String string;
        Orders orders;
        List list;
        int i16;
        String strZ1;
        String string2;
        if (this.Y) {
            string = this.W;
        } else {
            Bundle bundle = this.L.f181662u;
            String string3 = "";
            string = bundle == null ? "" : bundle.getString("extinfo_key_19", "");
            if (x8.K0(string)) {
                PayInfo payInfo = this.L;
                int i17 = payInfo.f181649e;
                if (i17 == 32 || i17 == 33) {
                    String string4 = payInfo.f181662u.getString("extinfo_key_5", "");
                    String string5 = this.L.f181662u.getString("extinfo_key_1", "");
                    String string6 = getContext().getString(R.string.kwu);
                    if (x8.K0(string4)) {
                        string4 = string6;
                        strZ1 = "";
                    } else {
                        strZ1 = string4;
                    }
                    if (x8.K0(string5)) {
                        m2.e("MicroMsg.WcPayCashierDialog", "userName is null ,scene is MMPAY_PAY_SCENE_TRANSFER", null);
                    } else {
                        d3 d3VarQ = ((u1) ((i3) j1.s(i3.class))).fa().q(string5);
                        if (d3VarQ != null) {
                            String strL2 = d3VarQ.l2();
                            Object[] objArr = new Object[1];
                            StringBuilder sb6 = new StringBuilder();
                            sb6.append(r1.J(strL2));
                            if (!x8.K0(this.L.Q)) {
                                string3 = "(" + this.L.Q + ")";
                            }
                            sb6.append(string3);
                            objArr[0] = sb6.toString();
                            strZ1 = x8.z1(string4, objArr);
                        } else {
                            m2.e("MicroMsg.WcPayCashierDialog", "can not found contact for user::" + string5 + "", null);
                        }
                    }
                    string = strZ1;
                } else if (i17 == 31) {
                    String string7 = payInfo.f181662u.getString("extinfo_key_1", "");
                    if (x8.K0(string7)) {
                        m2.e("MicroMsg.WcPayCashierDialog", "userName is null ,scene is MMPAY_PAY_SCENE_TRANSFER", null);
                    } else {
                        d3 d3VarQ2 = ((u1) ((i3) j1.s(i3.class))).fa().q(string7);
                        if (d3VarQ2 != null) {
                            String strK2 = d3VarQ2.k2();
                            Context context = getContext();
                            Object[] objArr2 = new Object[1];
                            StringBuilder sb7 = new StringBuilder();
                            sb7.append(strK2);
                            if (!x8.K0(this.L.Q)) {
                                string3 = "(" + this.L.Q + ")";
                            }
                            sb7.append(string3);
                            objArr2[0] = sb7.toString();
                            string2 = context.getString(R.string.kwu, objArr2);
                            string3 = string2;
                        } else {
                            m2.e("MicroMsg.WcPayCashierDialog", "can not found contact for user::" + string7 + "", null);
                        }
                    }
                    string = string3;
                } else if (i17 == 42) {
                    String string8 = payInfo.f181662u.getString("extinfo_key_1", "");
                    if (x8.K0(string8)) {
                        m2.e("MicroMsg.WcPayCashierDialog", "userName is null ,scene is MMPAY_PAY_SCENE_TRANSFER", null);
                    } else {
                        j1.i();
                        d3 d3VarQ3 = ((u1) ((i3) j1.s(i3.class))).fa().q(string8);
                        if (d3VarQ3 != null) {
                            String strK22 = d3VarQ3.k2();
                            Context context2 = getContext();
                            Object[] objArr3 = new Object[1];
                            StringBuilder sb8 = new StringBuilder();
                            sb8.append(strK22);
                            if (!x8.K0(this.L.Q)) {
                                string3 = "(" + this.L.Q + ")";
                            }
                            sb8.append(string3);
                            objArr3[0] = sb8.toString();
                            string2 = context2.getString(R.string.kwo, objArr3);
                            string3 = string2;
                        } else {
                            m2.e("MicroMsg.WcPayCashierDialog", "can not found contact for user::" + string8 + "", null);
                        }
                    }
                    string = string3;
                } else if (i17 == 48) {
                    string = getContext().getString(R.string.hox);
                } else {
                    if (i17 == 49) {
                        String string9 = payInfo.f181662u.getString("extinfo_key_1", "");
                        if (x8.K0(string9)) {
                            m2.e("MicroMsg.WcPayCashierDialog", "userName is null, scene is %s", Integer.valueOf(this.L.f181649e));
                        } else {
                            string3 = getContext().getString(R.string.kwu, string9);
                        }
                    } else if (i17 == 56) {
                        string2 = payInfo.f181662u.getString("extinfo_key_12", "");
                        if (x8.K0(string2)) {
                            m2.e("MicroMsg.WcPayCashierDialog", "title is null, scene is %s", Integer.valueOf(this.L.f181649e));
                        } else {
                            string3 = string2;
                        }
                    } else if (i17 == 45 || i17 == 52) {
                        string = getContext().getString(R.string.kr1);
                    } else if (i17 == 11) {
                        string = getContext().getString(R.string.kfp);
                    }
                    string = string3;
                }
            }
            if (!x8.K0(string) || (orders = this.M) == null || (list = orders.M) == null) {
                StringBuilder sb9 = new StringBuilder("orders null?:");
                sb9.append(this.M == null);
                m2.s("MicroMsg.WcPayCashierDialog", sb9.toString(), null);
            } else {
                Orders.Commodity commodity = (Orders.Commodity) ((ArrayList) list).get(0);
                if (commodity != null) {
                    string = commodity.f169676g;
                    PayInfo payInfo2 = this.L;
                    if (payInfo2 == null || ((i16 = payInfo2.f181649e) != 31 && i16 != 32 && i16 != 33)) {
                        z = false;
                    }
                    if (z) {
                        if (!x8.K0(string)) {
                            string = string + "\n";
                        }
                        string = string + commodity.f169677h;
                    }
                    if (x8.K0(string)) {
                        string = commodity.f169677h;
                    }
                }
            }
        }
        this.f170172h.setText(string);
        s();
        this.f170173i.setContentDescription(this.f170172h.getText().toString() + "," + this.f170174m.a().toString());
    }

    public final void s() {
        String strN;
        if (this.Y) {
            strN = this.X;
        } else {
            com.tencent.mm.plugin.wallet_core.ui.g0 g0VarA = h0.INSTANCE.a(this.M);
            Orders orders = this.M;
            String strN2 = r1.n(orders.f169646h, orders.f169649m);
            this.U = false;
            if (g0VarA != null) {
                me4.l0 l0VarF = g0VarA.f(this.N.f169635d);
                List listI = g0VarA.i();
                if (l0VarF != null && l0VarF.f304575m > 0.0d) {
                    this.U = true;
                    strN = r1.n(l0VarF.f304574i, this.M.f169649m);
                } else if (l0VarF == null || ((LinkedList) listI).size() <= 0) {
                    Orders orders2 = this.M;
                    strN = r1.n(orders2.f169646h, orders2.f169649m);
                } else {
                    strN = r1.n(l0VarF.f304574i, this.M.f169649m);
                }
            } else {
                strN = strN2;
            }
        }
        this.f170174m.setText(strN);
    }

    @Override // com.tencent.mm.ui.widget.dialog.h2, android.app.Dialog
    public void show() {
        super.show();
    }

    public final void t() throws Resources.NotFoundException {
        D();
        m2.j("MicroMsg.WcPayCashierDialog", "use touch pay: %s", Integer.valueOf(this.M.I));
        int i16 = this.I;
        boolean z16 = true;
        if (i16 != 0) {
            if (i16 == 1) {
                B();
                return;
            } else {
                if (i16 == 2) {
                    A();
                    return;
                }
                return;
            }
        }
        if (this.f170167J > 0) {
            z16 = false;
        } else {
            int i17 = this.K;
            if (i17 == 1) {
                this.f170180r.setVisibility(8);
            } else if (i17 == 3) {
                this.f170180r.setText(R.string.klu);
                this.f170180r.setVisibility(0);
            } else {
                if (this.L.E == 100102) {
                    j1.u().d().x(y2.USERINFO_FINGER_PRINT_LAST_IS_SEVERE_ERROR_BOOLEAN_SYNC, Boolean.TRUE);
                    cq2.a aVar = (cq2.a) ((fq2.a) j1.s(fq2.a.class));
                    aVar.e(false);
                    aVar.d(false);
                    j1.u().d().x(y2.USERINFO_FINGER_PRINT_SHOW_OPEN_GUIDE_IN_TRANSPARENT_NEW_BOOLEAN_SYNC, Boolean.FALSE);
                    this.f170180r.setText(R.string.klx);
                } else {
                    this.f170180r.setText(R.string.klu);
                }
                this.f170180r.setTextColor(getContext().getResources().getColor(R.color.aa5));
                this.f170180r.setVisibility(0);
            }
        }
        C(z16);
    }

    public final void u(List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            q66 q66Var = (q66) it.next();
            WcPayCashierDetailItemLayout wcPayCashierDetailItemLayout = new WcPayCashierDetailItemLayout(getContext());
            wcPayCashierDetailItemLayout.f170160e.setVisibility(8);
            LinkedList linkedList = q66Var.f408070e;
            if (linkedList != null && linkedList.size() > 0) {
                y1.j(wcPayCashierDetailItemLayout.f170159d, (g86) q66Var.f408070e.get(0));
            }
            LinkedList linkedList2 = q66Var.f408071f;
            if (linkedList2 == null || linkedList2.size() <= 0) {
                wcPayCashierDetailItemLayout.f170161f.setVisibility(8);
                wcPayCashierDetailItemLayout.f170159d.setMaxWidth(Integer.MAX_VALUE);
            } else {
                y1.j(wcPayCashierDetailItemLayout.f170161f, (g86) linkedList2.get(0));
            }
            if (q66Var.f408072g != null) {
                y1.g(wcPayCashierDetailItemLayout.f170162g, q66Var.f408072g, R.raw.arrow_right, a.b(a3.f181960a, 8), a.b(a3.f181960a, 16), true, 1.0f);
                wcPayCashierDetailItemLayout.f170162g.setVisibility(0);
            } else {
                wcPayCashierDetailItemLayout.f170162g.setVisibility(8);
            }
            wcPayCashierDetailItemLayout.a();
            if (q66Var.f408076n != null) {
                wcPayCashierDetailItemLayout.setOnClickListener(new o(this, q66Var));
            }
            this.f170175n.addView(wcPayCashierDetailItemLayout);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x001e, code lost:
    
        if ((r0 != null && ((java.util.HashMap) r0).size() > 0) == false) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void v() {
        /*
            r3 = this;
            com.tencent.mm.plugin.wallet_core.ui.h0 r0 = com.tencent.mm.plugin.wallet_core.ui.h0.INSTANCE
            com.tencent.mm.plugin.wallet_core.model.Orders r1 = r3.M
            com.tencent.mm.plugin.wallet_core.ui.g0 r0 = r0.a(r1)
            com.tencent.mm.plugin.wallet_core.model.FavorPayInfo r1 = r3.N
            if (r1 == 0) goto L7c
            r1 = 0
            if (r0 == 0) goto L21
            java.util.Map r0 = r0.f170248b
            if (r0 == 0) goto L1d
            java.util.HashMap r0 = (java.util.HashMap) r0
            int r0 = r0.size()
            if (r0 <= 0) goto L1d
            r0 = 1
            goto L1e
        L1d:
            r0 = r1
        L1e:
            if (r0 != 0) goto L21
            goto L7c
        L21:
            com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierDetailItemLayout r0 = r3.C
            if (r0 != 0) goto L74
            com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierDetailItemLayout r0 = new com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierDetailItemLayout
            android.content.Context r2 = r3.getContext()
            r0.<init>(r2)
            r3.C = r0
            android.view.ViewGroup r2 = r3.f170175n
            r2.addView(r0)
            com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierDetailItemLayout r0 = r3.C
            android.widget.TextView r0 = r0.f170159d
            r2 = 2131780380(0x7f10631c, float:1.9192344E38)
            r0.setText(r2)
            com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierDetailItemLayout r0 = r3.C
            com.tencent.mm.pluginsdk.ui.applet.CdnImageView r0 = r0.f170160e
            r2 = 8
            r0.setVisibility(r2)
            com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierDetailItemLayout r0 = r3.C
            com.tencent.mm.pluginsdk.ui.applet.CdnImageView r0 = r0.f170162g
            r0.setVisibility(r1)
            com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierDetailItemLayout r0 = r3.C
            android.widget.TextView r0 = r0.f170161f
            android.content.Context r1 = r3.getContext()
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131100027(0x7f06017b, float:1.7812424E38)
            int r1 = r1.getColor(r2)
            r0.setTextColor(r1)
            com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierDetailItemLayout r0 = r3.C
            r0.a()
            com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierDetailItemLayout r0 = r3.C
            vf4.r r1 = new vf4.r
            r1.<init>(r3)
            r0.setOnClickListener(r1)
        L74:
            com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierDetailItemLayout r0 = r3.C
            android.widget.TextView r0 = r0.f170161f
            r3.h(r0)
            return
        L7c:
            android.view.ViewGroup r0 = r3.f170175n
            com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierDetailItemLayout r1 = r3.C
            r0.removeView(r1)
            r0 = 0
            r3.C = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierDialog.v():void");
    }

    public final void w() {
        String str;
        if (!this.U) {
            WcPayCashierDetailItemLayout wcPayCashierDetailItemLayout = this.A;
            if (wcPayCashierDetailItemLayout != null) {
                this.f170175n.removeView(wcPayCashierDetailItemLayout);
                this.A = null;
                return;
            }
            return;
        }
        if (this.A == null) {
            WcPayCashierDetailItemLayout wcPayCashierDetailItemLayout2 = new WcPayCashierDetailItemLayout(getContext());
            this.A = wcPayCashierDetailItemLayout2;
            this.f170175n.addView(wcPayCashierDetailItemLayout2, 0);
            this.A.f170159d.setText(R.string.l3w);
            this.A.f170160e.setVisibility(8);
            this.A.f170162g.setVisibility(8);
            this.A.a();
            try {
                this.A.f170161f.setTypeface(Typeface.createFromAsset(getContext().getAssets(), r1.G(7)));
            } catch (Exception e16) {
                m2.e("MicroMsg.WcPayCashierDialog", "setTypeface() Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
            }
            this.A.f170161f.getPaint().setFlags(16);
        }
        if (x8.K0(this.M.f169670y0) || x8.K0(this.M.f169654p1)) {
            str = "";
        } else {
            Orders orders = this.M;
            str = String.format("%s%s", orders.f169654p1, orders.f169670y0);
        }
        Orders orders2 = this.M;
        String strN = r1.n(orders2.f169646h, orders2.f169649m);
        if (!x8.K0(str)) {
            strN = String.format("%s(%s)", strN, str);
        }
        this.A.f170161f.setText(strN);
    }

    public final void x() throws Throwable {
        if (!this.R) {
            m2.j("MicroMsg.WcPayCashierDialog", "can not change pay way", null);
            this.B.setVisibility(8);
            return;
        }
        this.B.setVisibility(0);
        this.B.f170159d.setText(R.string.l3x);
        this.B.f170160e.setVisibility(0);
        this.B.f170162g.setVisibility(0);
        this.B.a();
        this.B.setOnClickListener(new s(this));
        this.B.f170160e.setImageBitmap(null);
        Bankcard bankcard = this.P;
        CdnImageView cdnImageView = this.B.f170160e;
        if (bankcard == null) {
            m2.e("MicroMsg.WcPayCashierDialog", "setBankcardText bankcard == null", null);
        } else if (bankcard.E0()) {
            cdnImageView.setImageResource(R.drawable.ch9);
        } else if (bankcard.K0()) {
            this.T.f(bankcard, cdnImageView);
        } else if (bankcard.J0()) {
            cdnImageView.setImageDrawable(fv4.a.e(getContext().getResources(), R.raw.honey_pay_bank_logo, 0.0f));
            if (!x8.K0(bankcard.f169545b3)) {
                cdnImageView.setUseSdcardCache(true);
                cdnImageView.setImgSavedPath(b.f372634a);
                cdnImageView.b(bankcard.f169545b3, 0, 0, R.raw.honey_pay_bank_logo);
            }
        } else {
            this.T.e(getContext(), bankcard, cdnImageView);
        }
        Bankcard bankcard2 = this.P;
        CharSequence charSequenceI = bankcard2 == null ? "" : bankcard2.field_desc;
        if (bankcard2 != null && bankcard2.J0()) {
            ((e) ((x90.x) n0.c(x90.x.class))).getClass();
            charSequenceI = a0.i(this.H, charSequenceI);
        }
        WcPayCashierDetailItemLayout wcPayCashierDetailItemLayout = this.B;
        wcPayCashierDetailItemLayout.f170161f.setText(charSequenceI);
        wcPayCashierDetailItemLayout.post(new k(wcPayCashierDetailItemLayout));
    }

    public final void y(int i16) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f170177p.getLayoutParams();
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f170179q.getLayoutParams();
        if (i16 == 0) {
            int i17 = f170165q1;
            layoutParams.topMargin = i17;
            layoutParams2.topMargin = i17;
        } else {
            layoutParams.topMargin = f170163l1;
            layoutParams2.topMargin = f170164p1;
        }
        this.f170177p.setLayoutParams(layoutParams);
        this.f170179q.setLayoutParams(layoutParams2);
        this.f170181s.setVisibility(i16);
    }

    public final void z() throws Resources.NotFoundException {
        if (this.f170188y.isShown()) {
            return;
        }
        this.f170188y.setVisibility(0);
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.e0);
        animationLoadAnimation.setInterpolator(new DecelerateInterpolator());
        animationLoadAnimation.setDuration(180L);
        this.f170188y.startAnimation(animationLoadAnimation);
    }

    public WcPayCashierDialog(Context context, int i16) throws Resources.NotFoundException {
        super(context, R.style.wd);
        this.I = 0;
        this.f170167J = 0;
        this.K = 0;
        this.L = new PayInfo();
        this.M = new Orders();
        this.Q = false;
        this.S = true;
        this.f170187x0 = new ArrayList();
        this.H = context;
        l();
    }
}
