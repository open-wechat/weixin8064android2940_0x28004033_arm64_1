package aa2;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.button.WeButton;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import i72.b3;
import i72.m3;
import java.util.ArrayList;
import md2.n4;
import v72.i1;
import wq4.l35;
import wq4.na4;
import zd2.d4;

/* loaded from: classes.dex */
public final class t extends com.tencent.mm.plugin.finder.live.widget.d0 implements View.OnClickListener {
    public final m3 H;
    public final di5.l I;

    /* renamed from: J */
    public i1 f2053J;
    public int K;
    public int L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(Context context, m3 controller, di5.l back) {
        super(context, false, null, 0.0f, 14, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(controller, "controller");
        kotlin.jvm.internal.o.g(back, "back");
        this.H = controller;
        this.I = back;
        this.K = 10;
        this.L = 10;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        int i16 = R.id.mhh;
        FrameLayout frameLayout = (FrameLayout) q5.b.a(rootView, R.id.mhh);
        if (frameLayout != null) {
            i16 = R.id.r2_;
            WeButton weButton = (WeButton) q5.b.a(rootView, R.id.r2_);
            if (weButton != null) {
                i16 = R.id.r34;
                TextView textView = (TextView) q5.b.a(rootView, R.id.r34);
                if (textView != null) {
                    i16 = R.id.s28;
                    FrameLayout frameLayout2 = (FrameLayout) q5.b.a(rootView, R.id.s28);
                    if (frameLayout2 != null) {
                        i16 = R.id.sa1;
                        WeImageView weImageView = (WeImageView) q5.b.a(rootView, R.id.sa1);
                        if (weImageView != null) {
                            this.f2053J = new i1((ConstraintLayout) rootView, frameLayout, weButton, textView, frameLayout2, weImageView);
                            frameLayout2.setOnClickListener(this);
                            i1 i1Var = this.f2053J;
                            if (i1Var == null) {
                                kotlin.jvm.internal.o.o("uiBinding");
                                throw null;
                            }
                            i1Var.f379766b.setOnClickListener(this);
                            i1 i1Var2 = this.f2053J;
                            if (i1Var2 == null) {
                                kotlin.jvm.internal.o.o("uiBinding");
                                throw null;
                            }
                            TextView addPriceText = i1Var2.f379768d;
                            kotlin.jvm.internal.o.f(addPriceText, "addPriceText");
                            sj.a(addPriceText);
                            i1 i1Var3 = this.f2053J;
                            if (i1Var3 == null) {
                                kotlin.jvm.internal.o.o("uiBinding");
                                throw null;
                            }
                            TextView addPriceText2 = i1Var3.f379768d;
                            kotlin.jvm.internal.o.f(addPriceText2, "addPriceText");
                            j42.n.b(addPriceText2, false);
                            i1 i1Var4 = this.f2053J;
                            if (i1Var4 != null) {
                                i1Var4.f379767c.setOnClickListener(this);
                                return;
                            } else {
                                kotlin.jvm.internal.o.o("uiBinding");
                                throw null;
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i16)));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void G() {
        super.G();
        di5.l lVar = this.I;
        if (lVar != null) {
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void I(com.tencent.mm.plugin.finder.live.widget.d0 d0Var, boolean z16, int i16) throws Resources.NotFoundException {
        l35 l35Var;
        l35 l35Var2;
        super.I(d0Var, z16, i16);
        m3 m3Var = this.H;
        na4 na4Var = ((d4) m3Var.business(d4.class)).T;
        this.K = (na4Var == null || (l35Var2 = na4Var.f405538g) == null) ? 10 : l35Var2.f403723i;
        na4 na4Var2 = ((d4) m3Var.business(d4.class)).T;
        this.L = (na4Var2 == null || (l35Var = na4Var2.f405538g) == null) ? 0 : l35Var.f403722h;
        Q();
        R();
        i1 i1Var = this.f2053J;
        if (i1Var != null) {
            i1Var.f379767c.setEnabled(this.L > 0);
        } else {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
    }

    public final void Q() {
        l35 l35Var;
        na4 na4Var = ((d4) this.H.business(d4.class)).T;
        int i16 = (na4Var == null || (l35Var = na4Var.f405538g) == null) ? 0 : l35Var.f403722h;
        if (this.L > i16) {
            i1 i1Var = this.f2053J;
            if (i1Var == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            i1Var.f379769e.setAlpha(1.0f);
            i1 i1Var2 = this.f2053J;
            if (i1Var2 != null) {
                i1Var2.f379769e.setEnabled(true);
                return;
            } else {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
        }
        this.L = i16;
        i1 i1Var3 = this.f2053J;
        if (i1Var3 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        i1Var3.f379769e.setAlpha(0.5f);
        i1 i1Var4 = this.f2053J;
        if (i1Var4 != null) {
            i1Var4.f379769e.setEnabled(false);
        } else {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
    }

    public final void R() {
        i1 i1Var = this.f2053J;
        if (i1Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        i1Var.f379768d.setText(String.valueOf(this.L));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public View i() {
        WeImageView weImageView = new WeImageView(this.f111497e);
        weImageView.setImageResource(R.raw.icons_outlined_arrow);
        weImageView.setRotation(180.0f);
        weImageView.setIconColor(weImageView.getContext().getResources().getColor(R.color.FG_0));
        weImageView.setLayoutParams(new ViewGroup.LayoutParams(is4.a.b(weImageView.getContext(), 12), is4.a.b(weImageView.getContext(), 24)));
        return weImageView;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.ds4;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/pay/panel/FinderLivePayMicAddPricePanel", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        i1 i1Var = this.f2053J;
        if (i1Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        int id6 = i1Var.f379769e.getId();
        if (numValueOf != null && numValueOf.intValue() == id6) {
            this.L -= this.K;
            Q();
            R();
        } else {
            i1 i1Var2 = this.f2053J;
            if (i1Var2 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            int id7 = i1Var2.f379766b.getId();
            if (numValueOf != null && numValueOf.intValue() == id7) {
                this.L += this.K;
                R();
                Q();
            } else {
                i1 i1Var3 = this.f2053J;
                if (i1Var3 == null) {
                    kotlin.jvm.internal.o.o("uiBinding");
                    throw null;
                }
                int id8 = i1Var3.f379767c.getId();
                if (numValueOf != null && numValueOf.intValue() == id8) {
                    int i16 = this.L;
                    s sVar = new s(this);
                    m3 m3Var = this.H;
                    m3Var.getClass();
                    ld2.u.d(m3Var, null, null, new b3(m3Var, i16, sVar, null), 3, null);
                }
            }
        }
        i1 i1Var4 = this.f2053J;
        if (i1Var4 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        i1Var4.f379767c.setEnabled(this.L > 0);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/pay/panel/FinderLivePayMicAddPricePanel", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public View r(n4 uiMode) {
        kotlin.jvm.internal.o.g(uiMode, "uiMode");
        return LayoutInflater.from(this.f111497e).inflate(R.layout.ds4, (ViewGroup) m(), false);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public String y() throws Resources.NotFoundException {
        String string = this.f111497e.getResources().getString(R.string.mlo);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
