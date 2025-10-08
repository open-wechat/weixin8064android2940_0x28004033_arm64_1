package com.tencent.mm.plugin.aa.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import com.tenpay.android.wechat.TenpaySecureEditText;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public class v2 extends BaseAdapter {

    /* renamed from: d */
    public final List f68630d;

    /* renamed from: e */
    public final /* synthetic */ LaunchAAByPersonAmountSelectUI f68631e;

    public v2(LaunchAAByPersonAmountSelectUI launchAAByPersonAmountSelectUI, List list, Map map, List list2) {
        this.f68631e = launchAAByPersonAmountSelectUI;
        this.f68630d = null;
        this.f68630d = new ArrayList();
        int i16 = LaunchAAByPersonAmountSelectUI.D;
        if (!launchAAByPersonAmountSelectUI.Z6() || list2 == null || list2.size() <= 0 || list.size() != list2.size()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                w2 w2Var = new w2(launchAAByPersonAmountSelectUI, null);
                w2Var.f68646a = str;
                if (map == null || !map.containsKey(str)) {
                    w2Var.f68647b = "";
                } else {
                    w2Var.f68647b = launchAAByPersonAmountSelectUI.getString(R.string.p, map.get(str));
                }
                this.f68630d.add(w2Var);
            }
            return;
        }
        for (int i17 = 0; i17 <= list.size() - 1; i17++) {
            String str2 = (String) list.get(i17);
            String str3 = (String) list2.get(i17);
            w2 w2Var2 = new w2(launchAAByPersonAmountSelectUI, null);
            w2Var2.f68646a = str2;
            w2Var2.f68648c = str3;
            if (map == null || !map.containsKey(str2)) {
                w2Var2.f68647b = "";
            } else {
                w2Var2.f68647b = launchAAByPersonAmountSelectUI.getString(R.string.p, map.get(str2));
            }
            this.f68630d.add(w2Var2);
        }
    }

    public void a(Map map) {
        List list = this.f68630d;
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            ((w2) it.next()).f68647b = "";
        }
        if (map == null || map.size() <= 0) {
            return;
        }
        Iterator it5 = ((ArrayList) list).iterator();
        while (it5.hasNext()) {
            w2 w2Var = (w2) it5.next();
            if (map.containsKey(w2Var.f68646a)) {
                w2Var.f68647b = (String) map.get(w2Var.f68646a);
            }
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return ((ArrayList) this.f68630d).size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (w2) ((ArrayList) this.f68630d).get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        View viewInflate;
        List list = this.f68630d;
        w2 w2Var = (w2) ((ArrayList) list).get(i16);
        if (w2Var == null || x8.K0(w2Var.f68646a)) {
            return view;
        }
        LaunchAAByPersonAmountSelectUI launchAAByPersonAmountSelectUI = this.f68631e;
        if (view == null) {
            viewInflate = ad.b(launchAAByPersonAmountSelectUI).inflate(R.layout.bnh, viewGroup, false);
            u2 u2Var = new u2(this, null);
            u2Var.f68604a = (LinearLayout) viewInflate.findViewById(R.id.m7g);
            u2Var.f68605b = (LinearLayout) viewInflate.findViewById(R.id.cgc);
            u2Var.f68607d = (ImageView) viewInflate.findViewById(R.id.a9m);
            u2Var.f68608e = (TextView) viewInflate.findViewById(R.id.ove);
            u2Var.f68609f = (TextView) viewInflate.findViewById(R.id.nr2);
            u2Var.f68610g = (TextView) viewInflate.findViewById(R.id.ovd);
            u2Var.f68606c = (LinearLayout) viewInflate.findViewById(R.id.jq2);
            u2Var.f68612i = (WalletFormView) viewInflate.findViewById(R.id.jq1);
            u2Var.f68611h = (TextView) viewInflate.findViewById(R.id.hti);
            String str = w2Var.f68646a;
            WalletFormView walletFormView = u2Var.f68612i;
            x2 x2Var = new x2(launchAAByPersonAmountSelectUI, str, walletFormView);
            u2Var.f68613j = x2Var;
            walletFormView.b(x2Var);
            u2Var.f68612i.setAccessibilityDelegate(new r2(this, u2Var));
            u2Var.f68612i.getContentEt().setImportantForAccessibility(2);
            viewInflate.setTag(u2Var);
            launchAAByPersonAmountSelectUI.setEditFocusListener(u2Var.f68612i, 2, false, true);
        } else {
            viewInflate = view;
        }
        u2 u2Var2 = (u2) viewInflate.getTag();
        s2 s2Var = new s2(this, w2Var, u2Var2);
        u2Var2.f68604a.setOnTouchListener(s2Var);
        u2Var2.f68607d.setOnTouchListener(s2Var);
        if (!x8.K0(w2Var.f68646a)) {
            u2Var2.f68613j.f68657d = w2Var.f68646a;
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(u2Var2.f68607d, w2Var.f68646a);
            TextView textView = u2Var2.f68608e;
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            AppCompatActivity context = launchAAByPersonAmountSelectUI.getContext();
            p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
            String str2 = w2Var.f68646a;
            String str3 = launchAAByPersonAmountSelectUI.A;
            ((o53.a) u0Var).getClass();
            String strD = nt0.x1.d(str2, str3);
            float textSize = u2Var2.f68608e.getTextSize();
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, strD, textSize));
            if (nt0.w1.s().equals(w2Var.f68646a)) {
                u2Var2.f68608e.setText(((Object) u2Var2.f68608e.getText()) + launchAAByPersonAmountSelectUI.getString(R.string.ao));
            }
        }
        if (w2Var.f68647b != null && u2Var2.f68612i.getText() != null && !w2Var.f68647b.equals(u2Var2.f68612i.getText().toLowerCase())) {
            WalletFormView walletFormView2 = u2Var2.f68612i;
            x2 x2Var2 = u2Var2.f68613j;
            TenpaySecureEditText tenpaySecureEditText = walletFormView2.f200804h;
            if (tenpaySecureEditText != null) {
                tenpaySecureEditText.removeTextChangedListener(x2Var2);
            }
            u2Var2.f68612i.setText(w2Var.f68647b);
            u2Var2.f68612i.b(u2Var2.f68613j);
        }
        if (x8.K0(w2Var.f68648c)) {
            u2Var2.f68610g.setVisibility(8);
            u2Var2.f68605b.setGravity(16);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) u2Var2.f68606c.getLayoutParams();
            layoutParams.gravity = 21;
            u2Var2.f68606c.setLayoutParams(layoutParams);
        } else {
            u2Var2.f68610g.setText(iz0.o.j(60, w2Var.f68648c));
            u2Var2.f68610g.setVisibility(0);
            u2Var2.f68610g.post(new t2(this, u2Var2));
            u2Var2.f68605b.setGravity(48);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) u2Var2.f68606c.getLayoutParams();
            layoutParams2.gravity = 53;
            u2Var2.f68606c.setLayoutParams(layoutParams2);
        }
        WalletFormView walletFormView3 = u2Var2.f68612i;
        if (walletFormView3 == null || walletFormView3.getText() == null || com.tencent.mm.wallet_core.ui.r1.j0(u2Var2.f68612i.getText(), "100", 2, RoundingMode.HALF_UP).doubleValue() <= launchAAByPersonAmountSelectUI.f68311v) {
            u2Var2.f68612i.setContentTextColorRes(R.color.a0c);
        } else {
            u2Var2.f68612i.setContentTextColorRes(R.color.ac);
        }
        if (i16 == 0) {
            u2Var2.f68604a.setBackgroundResource(R.drawable.aip);
        } else if (i16 == ((ArrayList) list).size() - 1) {
            u2Var2.f68604a.setBackgroundResource(R.drawable.aiq);
        } else {
            u2Var2.f68604a.setBackgroundResource(R.drawable.aio);
        }
        if (!LaunchAAByPersonAmountSelectUI.W6(launchAAByPersonAmountSelectUI, w2Var)) {
            u2Var2.f68607d.setAlpha(1.0f);
            u2Var2.f68608e.setAlpha(1.0f);
            u2Var2.f68611h.setAlpha(1.0f);
            u2Var2.f68611h.setVisibility(0);
            u2Var2.f68612i.setAlpha(1.0f);
            u2Var2.f68612i.setVisibility(0);
            u2Var2.f68610g.setAlpha(1.0f);
            u2Var2.f68607d.setAlpha(1.0f);
            u2Var2.f68608e.setAlpha(1.0f);
            u2Var2.f68611h.setAlpha(1.0f);
            u2Var2.f68612i.setAlpha(1.0f);
            u2Var2.f68612i.findViewById(R.id.pbn).setFocusable(true);
            u2Var2.f68612i.findViewById(R.id.pbn).setFocusableInTouchMode(true);
            u2Var2.f68612i.findViewById(R.id.pbn).setClickable(true);
            u2Var2.f68609f.setVisibility(4);
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            AppCompatActivity context2 = launchAAByPersonAmountSelectUI.getContext();
            p53.u0 u0Var2 = (p53.u0) bv4.n0.c(p53.u0.class);
            String str4 = w2Var.f68646a;
            String str5 = launchAAByPersonAmountSelectUI.A;
            ((o53.a) u0Var2).getClass();
            String strD2 = nt0.x1.d(str4, str5);
            float textSize2 = u2Var2.f68608e.getTextSize();
            ((w90.e) xVar2).getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LaunchAAByPersonAmountSelectUI", "username\uff1a%s\uff0cdata.username\uff1a%s", com.tencent.mm.pluginsdk.ui.span.a0.j(context2, strD2, textSize2).toString(), w2Var.f68646a);
            return viewInflate;
        }
        u2Var2.f68607d.setAlpha(0.3f);
        u2Var2.f68608e.setAlpha(0.3f);
        u2Var2.f68611h.setAlpha(0.3f);
        u2Var2.f68612i.setAlpha(0.15f);
        u2Var2.f68607d.setAlpha(0.3f);
        u2Var2.f68608e.setAlpha(0.3f);
        u2Var2.f68610g.setAlpha(0.3f);
        u2Var2.f68611h.setAlpha(0.3f);
        u2Var2.f68611h.setVisibility(8);
        u2Var2.f68612i.setAlpha(0.15f);
        u2Var2.f68612i.setVisibility(8);
        u2Var2.f68612i.findViewById(R.id.pbn).setFocusable(false);
        u2Var2.f68612i.findViewById(R.id.pbn).setFocusableInTouchMode(false);
        u2Var2.f68612i.findViewById(R.id.pbn).setClickable(false);
        String strA = vx0.g.a(((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(w2Var.f68646a, true));
        u2Var2.f68609f.setVisibility(0);
        u2Var2.f68609f.setText(strA);
        u2Var2.f68609f.setAlpha(0.3f);
        x90.x xVar3 = (x90.x) bv4.n0.c(x90.x.class);
        AppCompatActivity context3 = launchAAByPersonAmountSelectUI.getContext();
        p53.u0 u0Var3 = (p53.u0) bv4.n0.c(p53.u0.class);
        String str6 = w2Var.f68646a;
        String str7 = launchAAByPersonAmountSelectUI.A;
        ((o53.a) u0Var3).getClass();
        String strD3 = nt0.x1.d(str6, str7);
        float textSize3 = u2Var2.f68608e.getTextSize();
        ((w90.e) xVar3).getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LaunchAAByPersonAmountSelectUI", "username\uff1a%s\uff0cdata.username\uff1a%s,subName:%s", com.tencent.mm.pluginsdk.ui.span.a0.j(context3, strD3, textSize3).toString(), w2Var.f68646a, strA);
        return viewInflate;
    }
}
