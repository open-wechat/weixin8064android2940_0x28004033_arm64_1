package ey2;

import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayCardLayout;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayMainUI;
import com.tencent.mm.plugin.wallet_core.ui.d7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WcPayBannerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.aw4;
import wq4.fl4;
import wq4.gn3;
import wq4.in3;
import wq4.jn3;

/* loaded from: classes4.dex */
public class u0 implements com.tencent.mm.wallet_core.model.x0 {

    /* renamed from: a */
    public final /* synthetic */ ay2.f f224594a;

    /* renamed from: b */
    public final /* synthetic */ HoneyPayMainUI f224595b;

    public u0(HoneyPayMainUI honeyPayMainUI, ay2.f fVar) {
        this.f224595b = honeyPayMainUI;
        this.f224594a = fVar;
    }

    @Override // com.tencent.mm.wallet_core.model.x0
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        HoneyPayMainUI honeyPayMainUI = this.f224595b;
        ArrayList arrayList = honeyPayMainUI.f133876s;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            honeyPayMainUI.f133871n.removeView((HoneyPayCardLayout) it.next());
        }
        arrayList.clear();
        this.f224595b.removeAllOptionMenu();
        if (this.f224594a.f10317r.f401752o) {
            this.f224595b.f133878u = true;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(24522, 1, 1);
        } else {
            this.f224595b.f133878u = false;
        }
        LinkedList linkedList = this.f224594a.f10317r.f401746f;
        if (linkedList == null || linkedList.isEmpty()) {
            m2.j(this.f224595b.f133794e, "empty card", null);
            HoneyPayMainUI honeyPayMainUI2 = this.f224595b;
            aw4 aw4Var = this.f224594a.f10317r.f401747g;
            honeyPayMainUI2.f133869i.setVisibility(0);
            y0 y0Var = (y0) honeyPayMainUI2.component(y0.class);
            y0Var.getClass();
            rd5.u0 u0Var = rd5.t0.f344539d;
            x0 x0Var = new x0(y0Var);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(x0Var, 300L, false);
            if (aw4Var == null || x8.K0(aw4Var.f395141d)) {
                m2.s(honeyPayMainUI2.f133794e, "empty help word!", null);
                honeyPayMainUI2.f133872o.setVisibility(8);
            } else {
                com.tencent.mm.wallet_core.ui.r1.d(honeyPayMainUI2.f133872o);
                honeyPayMainUI2.f133872o.setClickable(true);
                honeyPayMainUI2.f133872o.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0(honeyPayMainUI2));
                d7 d7Var = new d7(7, new p0(honeyPayMainUI2, aw4Var));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(aw4Var.f395141d);
                spannableStringBuilder.setSpan(d7Var, 0, spannableStringBuilder.length(), 18);
                honeyPayMainUI2.f133872o.setText(spannableStringBuilder);
            }
            HoneyPayMainUI honeyPayMainUI3 = this.f224595b;
            in3 in3Var = this.f224594a.f10317r;
            honeyPayMainUI3.getClass();
            if (in3Var.f401752o) {
                honeyPayMainUI3.f133874q.setVisibility(0);
                honeyPayMainUI3.f133872o.setVisibility(8);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) honeyPayMainUI3.f133870m.getLayoutParams();
                layoutParams.bottomMargin = is4.a.b(honeyPayMainUI3, 96);
                honeyPayMainUI3.f133870m.setLayoutParams(layoutParams);
                if (!x8.K0(in3Var.f401753p.f400094d)) {
                    gn3 gn3Var = in3Var.f401753p;
                    honeyPayMainUI3.f133877t = gn3Var.f400095e;
                    StringBuilder sb6 = new StringBuilder(gn3Var.f400094d);
                    int length = sb6.length();
                    sb6.append(in3Var.f401753p.f400095e);
                    honeyPayMainUI3.f133873p.setText(sb6.toString());
                    if (!x8.K0(in3Var.f401753p.f400095e)) {
                        com.tencent.mm.wallet_core.ui.r1.y0(honeyPayMainUI3.f133873p, sb6.toString(), length, sb6.length(), new com.tencent.mm.wallet_core.ui.a0((com.tencent.mm.wallet_core.ui.z) new q0(honeyPayMainUI3, in3Var), true), honeyPayMainUI3);
                    }
                }
            } else {
                honeyPayMainUI3.f133874q.setVisibility(8);
                honeyPayMainUI3.f133872o.setVisibility(0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) honeyPayMainUI3.f133870m.getLayoutParams();
                layoutParams2.bottomMargin = is4.a.b(honeyPayMainUI3, 64);
                honeyPayMainUI3.f133870m.setLayoutParams(layoutParams2);
            }
            this.f224595b.f133867g.setVisibility(8);
            HoneyPayMainUI honeyPayMainUI4 = this.f224595b;
            honeyPayMainUI4.f133795f = R.color.aaw;
            honeyPayMainUI4.setMMTitle("");
        } else {
            this.f224595b.f133869i.setVisibility(8);
            HoneyPayMainUI honeyPayMainUI5 = this.f224595b;
            LinkedList<jn3> linkedList2 = this.f224594a.f10317r.f401746f;
            honeyPayMainUI5.getClass();
            int i18 = 1;
            for (jn3 jn3Var : linkedList2) {
                HoneyPayCardLayout honeyPayCardLayout = new HoneyPayCardLayout(honeyPayMainUI5);
                honeyPayCardLayout.setCardRecord(jn3Var);
                honeyPayCardLayout.setOnClickListener(new r0(honeyPayMainUI5, jn3Var));
                honeyPayMainUI5.f133871n.addView(honeyPayCardLayout, i18);
                honeyPayMainUI5.f133876s.add(honeyPayCardLayout);
                if (i18 == 1) {
                    honeyPayCardLayout.sendAccessibilityEvent(8);
                }
                i18++;
            }
            m2.j(this.f224595b.f133794e, "show open card: %s", Boolean.valueOf(this.f224594a.f10317r.f401749i));
            if (this.f224594a.f10317r.f401749i) {
                this.f224595b.f133867g.setVisibility(0);
            } else {
                this.f224595b.f133867g.setVisibility(8);
            }
            HoneyPayMainUI honeyPayMainUI6 = this.f224595b;
            honeyPayMainUI6.f133795f = R.color.tm;
            honeyPayMainUI6.setMMTitle(R.string.fx5);
        }
        HoneyPayMainUI honeyPayMainUI7 = this.f224595b;
        fl4 fl4Var = this.f224594a.f10317r.f401751n;
        if (fl4Var != null) {
            WcPayBannerView wcPayBannerView = (WcPayBannerView) honeyPayMainUI7.findViewById(R.id.pga);
            wcPayBannerView.setBannerData(fl4Var);
            wcPayBannerView.setBgColor(honeyPayMainUI7.getResources().getColor(R.color.a7));
            wcPayBannerView.setTextColor(honeyPayMainUI7.getResources().getColor(R.color.an));
        } else {
            honeyPayMainUI7.getClass();
        }
        this.f224595b.L6();
        this.f224595b.findViewById(R.id.h4k).setBackgroundResource(this.f224595b.f133795f);
        dy2.h.h(this.f224595b, this.f224594a.f10317r.f401748h, null, 0, null);
        View viewFindViewById = this.f224595b.findViewById(R.id.h4_);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/honey_pay/ui/HoneyPayMainUI$5", "onCallback", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/honey_pay/ui/HoneyPayMainUI$5", "onCallback", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(875L, 0L, 1L);
    }
}
