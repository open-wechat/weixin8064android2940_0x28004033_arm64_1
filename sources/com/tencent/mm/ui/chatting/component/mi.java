package com.tencent.mm.ui.chatting.component;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class mi extends a implements ym.e {

    /* renamed from: e, reason: collision with root package name */
    public View f187790e;

    /* renamed from: f, reason: collision with root package name */
    public ViewGroup f187791f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f187792g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f187793h;

    /* renamed from: i, reason: collision with root package name */
    public final com.tencent.mm.pluginsdk.ui.chat.k4 f187794i = new li(this);

    public final void i0(Boolean bool, Boolean bool2) {
        View view = this.f187790e;
        if (view != null) {
            view.clearAnimation();
            View view2 = this.f187790e;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/ui/chatting/component/TipsBubbleComponent", "removeTipsBubble", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/ui/chatting/component/TipsBubbleComponent", "removeTipsBubble", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (bool2.booleanValue()) {
                if (bool.booleanValue()) {
                    nt0.n8.b().q().w(340228, Boolean.TRUE);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(232L, 1L, 1L, false);
                    return;
                }
                return;
            }
            if (bool.booleanValue()) {
                nt0.n8.b().q().w(340229, Boolean.TRUE);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(232L, 2L, 1L, false);
            }
        }
    }

    public final void j0(Boolean bool) {
        FrameLayout.LayoutParams layoutParams;
        View view;
        this.f187791f = (ViewGroup) this.f186947d.c(R.id.bki);
        View viewInflate = View.inflate(this.f186947d.g(), R.layout.c7t, null);
        this.f187790e = viewInflate;
        TextView textView = (TextView) viewInflate.findViewById(R.id.k_7);
        if (bool.booleanValue()) {
            textView.setText(this.f186947d.g().getString(R.string.iib));
            this.f187790e.setBackgroundResource(R.drawable.ccf);
            layoutParams = new FrameLayout.LayoutParams(-2, -2, 85);
        } else {
            textView.setText(this.f186947d.g().getString(R.string.iig));
            this.f187790e.setBackgroundResource(R.drawable.cce);
            layoutParams = new FrameLayout.LayoutParams(-2, -2, 83);
        }
        ViewGroup viewGroup = this.f187791f;
        if (viewGroup == null || (view = this.f187790e) == null) {
            return;
        }
        viewGroup.addView(view, layoutParams);
        this.f187790e.startAnimation(AnimationUtils.loadAnimation(this.f186947d.g(), R.anim.f34721dy));
        this.f187790e.setOnClickListener(new ki(this, bool));
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
        if (nt0.w1.I().booleanValue()) {
            if (!this.f186947d.s().o2()) {
                boolean zN1 = com.tencent.mm.sdk.platformtools.x8.n1((Boolean) nt0.n8.b().q().l(340228, null));
                this.f187792g = zN1;
                if (!zN1 && !((g2) ((hx4.n) this.f186947d.f315255c.a(hx4.n.class))).q0() && !((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) this.f186947d.f315255c.a(hx4.g.class))).M) {
                    j0(Boolean.TRUE);
                }
                this.f187793h = com.tencent.mm.sdk.platformtools.x8.n1((Boolean) nt0.n8.b().q().l(340229, null));
                long jCurrentTimeMillis = System.currentTimeMillis() - com.tencent.mm.sdk.platformtools.x8.k1((Long) nt0.n8.b().q().l(340240, null), 0L);
                if (this.f187792g && !this.f187793h && jCurrentTimeMillis >= 259200000) {
                    j0(Boolean.FALSE);
                }
            }
            if (((n8) ((hx4.k0) this.f186947d.f315255c.a(hx4.k0.class))).f187816e != null) {
                ((n8) ((hx4.k0) this.f186947d.f315255c.a(hx4.k0.class))).f187816e.setTipsShowCallback(this.f187794i);
            }
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
        if (this.f186947d.s().o2() || !nt0.w1.I().booleanValue()) {
            return;
        }
        Boolean bool = Boolean.FALSE;
        i0(bool, bool);
    }
}
