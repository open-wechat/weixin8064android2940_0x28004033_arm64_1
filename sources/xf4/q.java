package xf4;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import pb0.a3;

/* loaded from: classes10.dex */
public abstract class q {

    /* renamed from: a */
    public static final String f423118a = "http://" + w9.a(R.string.fyh) + "/zh_CN/htmledition/images/mmpaybanklogo/wallet_bankcard_bule_bg.9_v2.png";

    /* renamed from: b */
    public static final String f423119b = "https://" + w9.a(R.string.fyh) + "/zh_CN/htmledition/images/mmpaybanklogo/wallet_bankcard_bule_bg.9_v2.png";

    /* renamed from: c */
    public static final String f423120c = "http://" + w9.a(R.string.fyh) + "/zh_CN/htmledition/images/mmpaybanklogo/wallet_bankcard_red_bg.9_v2.png";

    /* renamed from: d */
    public static final String f423121d = "https://" + w9.a(R.string.fyh) + "/zh_CN/htmledition/images/mmpaybanklogo/wallet_bankcard_red_bg.9_v2.png";

    /* renamed from: e */
    public static final String f423122e = "http://" + w9.a(R.string.fyh) + "/zh_CN/htmledition/images/mmpaybanklogo/wallet_bankcard_yellow_bg.9_v2.png";

    /* renamed from: f */
    public static final String f423123f = "https://" + w9.a(R.string.fyh) + "/zh_CN/htmledition/images/mmpaybanklogo/wallet_bankcard_yellow_bg.9_v2.png";

    /* renamed from: g */
    public static final String f423124g = "http://" + w9.a(R.string.fyh) + "/zh_CN/htmledition/images/mmpaybanklogo/wallet_bankcard_hbule_bg.9_v2.png";

    /* renamed from: h */
    public static final String f423125h = "https://" + w9.a(R.string.fyh) + "/zh_CN/htmledition/images/mmpaybanklogo/wallet_bankcard_hbule_bg.9_v2.png";

    /* renamed from: i */
    public static final String f423126i = "http://" + w9.a(R.string.fyh) + "/zh_CN/htmledition/images/mmpaybanklogo/wallet_bankcard_green_bg.9_v2.png";

    /* renamed from: j */
    public static final String f423127j = "https://" + w9.a(R.string.fyh) + "/zh_CN/htmledition/images/mmpaybanklogo/wallet_bankcard_green_bg.9_v2.png";

    /* renamed from: k */
    public static final String f423128k = "http://" + w9.a(R.string.fyh) + "/zh_CN/htmledition/images/mmpaybanklogo/wallet_bankcard_purple_bg.9_v2.png";

    /* renamed from: l */
    public static final String f423129l = "https://" + w9.a(R.string.fyh) + "/zh_CN/htmledition/images/mmpaybanklogo/wallet_bankcard_purple_bg.9_v2.png";

    public static View a(Context context, View view, Bankcard bankcard, int i16, com.tencent.mm.plugin.wallet_core.utils.m mVar, boolean z16, int i17) {
        View view2;
        p pVar;
        TextView textView;
        if (view == null || view.getTag() == null) {
            View viewInflate = View.inflate(context, i16, null);
            p pVar2 = new p();
            pVar2.f423110i = (ImageView) viewInflate.findViewById(R.id.ad_);
            pVar2.f423106e = (TextView) viewInflate.findViewById(R.id.adf);
            pVar2.f423107f = (TextView) viewInflate.findViewById(R.id.aex);
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.aee);
            pVar2.f423105d = textView2;
            textView2.setTextSize(1, 32.0f);
            pVar2.f423111m = (TextView) viewInflate.findViewById(R.id.aed);
            pVar2.f423108g = (ViewGroup) viewInflate.findViewById(R.id.pap);
            pVar2.f423109h = (ImageView) viewInflate.findViewById(R.id.aen);
            pVar2.f423112n = (TextView) viewInflate.findViewById(R.id.ae9);
            pVar2.f423113o = (ViewGroup) viewInflate.findViewById(R.id.aea);
            pVar2.f423114p = (TextView) viewInflate.findViewById(R.id.adw);
            pVar2.f423115q = (TextView) viewInflate.findViewById(R.id.aet);
            viewInflate.setTag(pVar2);
            view2 = viewInflate;
            pVar = pVar2;
        } else {
            view2 = view;
            pVar = (p) view.getTag();
        }
        if (bankcard.field_bankcardState == 1) {
            pVar.f423111m.setVisibility(0);
        } else {
            pVar.f423111m.setVisibility(8);
        }
        if (z16) {
            pVar.f423115q.setText(context.getString(R.string.kgg));
            pVar.f423115q.setVisibility(0);
        } else if (x8.K0(bankcard.field_card_state_name)) {
            pVar.f423115q.setVisibility(8);
        } else {
            pVar.f423115q.setText(bankcard.field_card_state_name);
            pVar.f423115q.setVisibility(0);
        }
        pVar.f423106e.setVisibility(0);
        pVar.f423106e.setText(bankcard.field_bankName);
        if (nt0.w1.J()) {
            pVar.f423107f.setVisibility(8);
        } else if (!x8.K0(bankcard.field_bankcardTypeName)) {
            pVar.f423107f.setText(bankcard.field_bankcardTypeName);
        } else if (bankcard.L0()) {
            pVar.f423107f.setText(R.string.l27);
        } else if (bankcard.F0()) {
            pVar.f423107f.setText(R.string.kki);
        } else {
            pVar.f423107f.setText(R.string.kl8);
        }
        TextView textView3 = pVar.f423105d;
        if (textView3 != null) {
            textView3.setText(bankcard.field_bankcardTail);
        }
        if (x8.K0(bankcard.field_card_bottom_wording) || (textView = pVar.f423114p) == null) {
            pVar.f423113o.setVisibility(8);
        } else {
            textView.setText(bankcard.field_card_bottom_wording);
            pVar.f423113o.setVisibility(0);
        }
        mVar.d(context, bankcard, pVar.f423110i, pVar.f423108g, pVar.f423109h, pVar.f423115q);
        if (pVar.f423112n != null) {
            ((a3) bv4.n0.c(a3.class)).Ma().getClass();
            pVar.f423112n.setVisibility(8);
        }
        return view2;
    }
}
