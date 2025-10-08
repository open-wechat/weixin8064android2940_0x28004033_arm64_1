package com.tencent.mm.plugin.wallet_ecard.ui;

import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_core.ui.d7;
import com.tencent.mm.pluginsdk.ui.span.w0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.model.x0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.jq;
import wq4.m45;
import wq4.ya6;

/* loaded from: classes2.dex */
public class m implements x0 {

    /* renamed from: a */
    public final /* synthetic */ ag4.k f171014a;

    /* renamed from: b */
    public final /* synthetic */ WalletECardLogoutUI f171015b;

    public m(WalletECardLogoutUI walletECardLogoutUI, ag4.k kVar) {
        this.f171015b = walletECardLogoutUI;
        this.f171014a = kVar;
    }

    @Override // com.tencent.mm.wallet_core.model.x0
    public void a(int i16, int i17, String str, n1 n1Var) {
        m45 m45Var = this.f171014a.f3204s;
        String str2 = m45Var.f404658n;
        WalletECardLogoutUI walletECardLogoutUI = this.f171015b;
        walletECardLogoutUI.f170997n = str2;
        walletECardLogoutUI.f170998o = m45Var.f404659o;
        walletECardLogoutUI.getClass();
        if (!x8.K0(m45Var.f404653f)) {
            walletECardLogoutUI.setMMTitle(m45Var.f404653f);
        }
        if (!x8.K0(m45Var.f404655h)) {
            walletECardLogoutUI.f170991e.setText(m45Var.f404655h);
        }
        if (!x8.K0(m45Var.f404654g)) {
            walletECardLogoutUI.f170996m.setUrl(m45Var.f404654g);
        }
        jq jqVar = m45Var.f404656i;
        if (jqVar != null) {
            if (!x8.K0(jqVar.f402616d)) {
                walletECardLogoutUI.f170992f.setText(jqVar.f402616d);
            }
            LinkedList linkedList = jqVar.f402617e;
            if (linkedList != null) {
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    String str3 = (String) it.next();
                    LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(walletECardLogoutUI).inflate(R.layout.a50, (ViewGroup) walletECardLogoutUI.f170994h, false);
                    ((TextView) linearLayout.findViewById(R.id.d_9)).setText(str3);
                    walletECardLogoutUI.f170994h.addView(linearLayout);
                }
            }
        }
        if (m45Var.f404661q != null) {
            m2.j("MicroMsg.WalletECardLogoutUI", "show trade detail", null);
            ya6 ya6Var = m45Var.f404661q;
            if (!x8.K0(ya6Var.f415068d)) {
                d7 d7Var = new d7(2, new n(walletECardLogoutUI, ya6Var));
                SpannableString spannableString = new SpannableString(ya6Var.f415068d);
                spannableString.setSpan(d7Var, 0, spannableString.length(), 18);
                walletECardLogoutUI.f170993g.setClickable(true);
                walletECardLogoutUI.f170993g.setOnTouchListener(new w0(walletECardLogoutUI));
                walletECardLogoutUI.f170993g.setText(spannableString);
                walletECardLogoutUI.f170993g.setOnClickListener(new o(walletECardLogoutUI));
                walletECardLogoutUI.f170993g.setVisibility(0);
            }
        }
        View view = walletECardLogoutUI.f170995i;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/wallet_ecard/ui/WalletECardLogoutUI", "updateView", "(Lcom/tencent/mm/protocal/protobuf/QryCancelECardDescRes;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/wallet_ecard/ui/WalletECardLogoutUI", "updateView", "(Lcom/tencent/mm/protocal/protobuf/QryCancelECardDescRes;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
