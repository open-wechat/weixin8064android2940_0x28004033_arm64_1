package aa2;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.wxmm.v2helper;
import java.util.ArrayList;
import java.util.Collections;
import kotlinx.coroutines.h2;
import md2.n4;
import qb2.dd;
import qb2.e4;
import rg0.j1;
import tw4.u7;
import wq4.l35;
import wq4.na4;
import x52.nl;
import zd2.d4;

/* loaded from: classes3.dex */
public final class n extends com.tencent.mm.plugin.finder.live.widget.d0 implements View.OnClickListener {
    public final tb2.e H;
    public final com.tencent.mm.plugin.finder.live.plugin.i I;

    /* renamed from: J */
    public final di5.a f2037J;
    public z92.a K;
    public final oh5.g L;
    public CheckBox M;
    public TextView N;
    public View P;
    public l35 Q;
    public v72.r0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Context context, tb2.e buContext, com.tencent.mm.plugin.finder.live.plugin.i basePlugin, di5.a back) {
        super(context, false, null, 0.0f, 12, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        kotlin.jvm.internal.o.g(back, "back");
        this.H = buContext;
        this.I = basePlugin;
        this.f2037J = back;
        this.L = oh5.h.a(new l(context, this));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        int i16 = R.id.rc6;
        TextView textView = (TextView) q5.b.a(rootView, R.id.rc6);
        if (textView != null) {
            i16 = R.id.rg0;
            LinearLayout linearLayout = (LinearLayout) q5.b.a(rootView, R.id.rg0);
            if (linearLayout != null) {
                i16 = R.id.rg1;
                TextView textView2 = (TextView) q5.b.a(rootView, R.id.rg1);
                if (textView2 != null) {
                    i16 = R.id.c8g;
                    TextView textView3 = (TextView) q5.b.a(rootView, R.id.c8g);
                    if (textView3 != null) {
                        i16 = R.id.ca1;
                        TextView textView4 = (TextView) q5.b.a(rootView, R.id.ca1);
                        if (textView4 != null) {
                            i16 = R.id.ci6;
                            RelativeLayout relativeLayout = (RelativeLayout) q5.b.a(rootView, R.id.ci6);
                            if (relativeLayout != null) {
                                i16 = R.id.rjw;
                                Button button = (Button) q5.b.a(rootView, R.id.rjw);
                                if (button != null) {
                                    i16 = R.id.enc;
                                    CheckBox checkBox = (CheckBox) q5.b.a(rootView, R.id.enc);
                                    if (checkBox != null) {
                                        LinearLayout linearLayout2 = (LinearLayout) q5.b.a(rootView, R.id.ene);
                                        if (linearLayout2 != null) {
                                            TextView textView5 = (TextView) q5.b.a(rootView, R.id.enf);
                                            if (textView5 != null) {
                                                int i17 = R.id.gyq;
                                                RelativeLayout relativeLayout2 = (RelativeLayout) q5.b.a(rootView, R.id.gyq);
                                                if (relativeLayout2 != null) {
                                                    i17 = R.id.gz9;
                                                    TextView textView6 = (TextView) q5.b.a(rootView, R.id.gz9);
                                                    if (textView6 != null) {
                                                        i17 = R.id.i05;
                                                        WeImageView weImageView = (WeImageView) q5.b.a(rootView, R.id.i05);
                                                        if (weImageView != null) {
                                                            i17 = R.id.imn;
                                                            ProgressBar progressBar = (ProgressBar) q5.b.a(rootView, R.id.imn);
                                                            if (progressBar != null) {
                                                                i17 = R.id.s2_;
                                                                Button button2 = (Button) q5.b.a(rootView, R.id.s2_);
                                                                if (button2 != null) {
                                                                    i17 = R.id.s2l;
                                                                    LinearLayout linearLayout3 = (LinearLayout) q5.b.a(rootView, R.id.s2l);
                                                                    if (linearLayout3 != null) {
                                                                        i17 = R.id.pkg;
                                                                        LinearLayout linearLayout4 = (LinearLayout) q5.b.a(rootView, R.id.pkg);
                                                                        if (linearLayout4 != null) {
                                                                            this.R = new v72.r0((FrameLayout) rootView, textView, linearLayout, textView2, textView3, textView4, relativeLayout, button, checkBox, linearLayout2, textView5, relativeLayout2, textView6, weImageView, progressBar, button2, linearLayout3, linearLayout4);
                                                                            button.setOnClickListener(this);
                                                                            v72.r0 r0Var = this.R;
                                                                            if (r0Var == null) {
                                                                                kotlin.jvm.internal.o.o("uiBinding");
                                                                                throw null;
                                                                            }
                                                                            r0Var.f379942k.setOnClickListener(this);
                                                                            v72.r0 r0Var2 = this.R;
                                                                            if (r0Var2 == null) {
                                                                                kotlin.jvm.internal.o.o("uiBinding");
                                                                                throw null;
                                                                            }
                                                                            r0Var2.f379943l.setOnClickListener(this);
                                                                            v72.r0 r0Var3 = this.R;
                                                                            if (r0Var3 == null) {
                                                                                kotlin.jvm.internal.o.o("uiBinding");
                                                                                throw null;
                                                                            }
                                                                            r0Var3.f379940i.setOnClickListener(this);
                                                                            v72.r0 r0Var4 = this.R;
                                                                            if (r0Var4 == null) {
                                                                                kotlin.jvm.internal.o.o("uiBinding");
                                                                                throw null;
                                                                            }
                                                                            r0Var4.f379936e.setOnClickListener(this);
                                                                            v72.r0 r0Var5 = this.R;
                                                                            if (r0Var5 == null) {
                                                                                kotlin.jvm.internal.o.o("uiBinding");
                                                                                throw null;
                                                                            }
                                                                            r0Var5.f379935d.setOnClickListener(this);
                                                                            v72.r0 r0Var6 = this.R;
                                                                            if (r0Var6 == null) {
                                                                                kotlin.jvm.internal.o.o("uiBinding");
                                                                                throw null;
                                                                            }
                                                                            TextView applyPrice = r0Var6.f379933b;
                                                                            kotlin.jvm.internal.o.f(applyPrice, "applyPrice");
                                                                            sj.a(applyPrice);
                                                                            View viewFindViewById = rootView.findViewById(R.id.enc);
                                                                            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
                                                                            this.M = (CheckBox) viewFindViewById;
                                                                            View viewFindViewById2 = rootView.findViewById(R.id.enf);
                                                                            kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
                                                                            this.N = (TextView) viewFindViewById2;
                                                                            View viewFindViewById3 = rootView.findViewById(R.id.ene);
                                                                            kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
                                                                            this.P = viewFindViewById3;
                                                                            TextView textView7 = this.N;
                                                                            if (textView7 == null) {
                                                                                kotlin.jvm.internal.o.o("lisenceTv");
                                                                                throw null;
                                                                            }
                                                                            sj.a(textView7);
                                                                            View view = this.P;
                                                                            if (view == null) {
                                                                                kotlin.jvm.internal.o.o("lisenceContainer");
                                                                                throw null;
                                                                            }
                                                                            view.setOnClickListener(new d(this));
                                                                            CheckBox checkBox2 = this.M;
                                                                            if (checkBox2 != null) {
                                                                                checkBox2.setOnCheckedChangeListener(new e(this));
                                                                                return;
                                                                            } else {
                                                                                kotlin.jvm.internal.o.o("lisenceCheck");
                                                                                throw null;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                i16 = i17;
                                            } else {
                                                i16 = R.id.enf;
                                            }
                                        } else {
                                            i16 = R.id.ene;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i16)));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void I(com.tencent.mm.plugin.finder.live.widget.d0 d0Var, boolean z16, int i16) throws Resources.NotFoundException {
        super.I(d0Var, z16, i16);
        v72.r0 r0Var = this.R;
        if (r0Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        r0Var.f379937f.setVisibility(8);
        v72.r0 r0Var2 = this.R;
        if (r0Var2 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        r0Var2.f379941j.setVisibility(0);
        dd ddVarV0 = this.I.V0();
        if (ddVarV0 != null) {
            ((e4) ddVarV0).P(System.currentTimeMillis(), new h(this));
        }
        nl nlVar = nl.f420402a;
        boolean z17 = j1.u().d().r(y2.USERINFO_LIVE_KNOW_LICENSE_PAY_VISITOR_MIC_INT_SYNC, 0) != 1;
        Context context = this.f111497e;
        if (!z17) {
            v72.r0 r0Var3 = this.R;
            if (r0Var3 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams = r0Var3.f379932a.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = is4.a.b(context, 364);
            }
            v72.r0 r0Var4 = this.R;
            if (r0Var4 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            r0Var4.f379938g.setEnabled(true);
            View view = this.P;
            if (view == null) {
                kotlin.jvm.internal.o.o("lisenceContainer");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/pay/panel/FinderLiveMicPayExchangePanel", "openPanel", "(Lcom/tencent/mm/plugin/finder/live/widget/BaseBottomPanelSheetPage;ZI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/pay/panel/FinderLiveMicPayExchangePanel", "openPanel", "(Lcom/tencent/mm/plugin/finder/live/widget/BaseBottomPanelSheetPage;ZI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = this.P;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("lisenceContainer");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/pay/panel/FinderLiveMicPayExchangePanel", "openPanel", "(Lcom/tencent/mm/plugin/finder/live/widget/BaseBottomPanelSheetPage;ZI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/pay/panel/FinderLiveMicPayExchangePanel", "openPanel", "(Lcom/tencent/mm/plugin/finder/live/widget/BaseBottomPanelSheetPage;ZI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        CheckBox checkBox = this.M;
        if (checkBox == null) {
            kotlin.jvm.internal.o.o("lisenceCheck");
            throw null;
        }
        checkBox.setChecked(false);
        v72.r0 r0Var5 = this.R;
        if (r0Var5 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        r0Var5.f379938g.setEnabled(false);
        String string = context.getResources().getString(R.string.mkm);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String string2 = context.getResources().getString(R.string.mkn, string);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        SpannableString spannableString = new SpannableString(string2);
        spannableString.setSpan(new m(this), string2.length() - string.length(), string2.length(), 33);
        TextView textView = this.N;
        if (textView == null) {
            kotlin.jvm.internal.o.o("lisenceTv");
            throw null;
        }
        textView.setHighlightColor(textView.getContext().getResources().getColor(android.R.color.transparent));
        TextView textView2 = this.N;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("lisenceTv");
            throw null;
        }
        textView2.setMovementMethod(LinkMovementMethod.getInstance());
        TextView textView3 = this.N;
        if (textView3 == null) {
            kotlin.jvm.internal.o.o("lisenceTv");
            throw null;
        }
        textView3.setText(spannableString);
        v72.r0 r0Var6 = this.R;
        if (r0Var6 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams2 = r0Var6.f379932a.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.height = is4.a.b(context, v2helper.EMethodEhanceHeadsetEC);
        }
    }

    public final void Q() {
        af4.k kVarH;
        dd ddVarV0 = this.I.V0();
        if (ddVarV0 != null) {
            Context context = this.f111497e;
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            kVarH = dd.h(ddVarV0, (FragmentActivity) context, 1, 0, new i(this), 4, null);
        } else {
            kVarH = null;
        }
        if (kVarH != null) {
            ((ef4.s) kVarH).f221090m = new j(this);
        }
    }

    public final void R() {
        l35 l35Var;
        na4 na4Var = ((d4) this.H.a(d4.class)).T;
        if (na4Var == null || (l35Var = na4Var.f405538g) == null) {
            return;
        }
        this.Q = l35Var;
        v72.r0 r0Var = this.R;
        if (r0Var != null) {
            r0Var.f379933b.setText(String.valueOf(l35Var.f403720f));
        } else {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.drw;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/pay/panel/FinderLiveMicPayExchangePanel", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        v72.r0 r0Var = this.R;
        if (r0Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        int id6 = r0Var.f379936e.getId();
        if (numValueOf != null && numValueOf.intValue() == id6) {
            com.tencent.mm.plugin.finder.live.widget.d0.h(this, false, 1, null);
            com.tencent.mm.plugin.finder.live.widget.d0.J((p) ((oh5.n) this.L).getValue(), null, false, 0, 7, null);
        } else {
            v72.r0 r0Var2 = this.R;
            if (r0Var2 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            int id7 = r0Var2.f379935d.getId();
            if (numValueOf != null && numValueOf.intValue() == id7) {
                Intent intent = new Intent();
                intent.putExtra("rawUrl", "https://kf.qq.com/touch/product/wechatwallet_app.html?scene_id=kf4");
                oq4.l.j(this.f111497e, "webview", ".ui.tools.WebViewUI", intent, null);
            } else {
                v72.r0 r0Var3 = this.R;
                if (r0Var3 == null) {
                    kotlin.jvm.internal.o.o("uiBinding");
                    throw null;
                }
                int id8 = r0Var3.f379938g.getId();
                if (numValueOf != null && numValueOf.intValue() == id8) {
                    l35 l35Var = this.Q;
                    tb2.e eVar = this.H;
                    na4 na4Var = ((d4) eVar.a(d4.class)).T;
                    l35 l35Var2 = na4Var != null ? na4Var.f405538g : null;
                    if (l35Var != null && l35Var2 != null && ((d4) eVar.a(d4.class)).n4(l35Var, l35Var2)) {
                        Context context = a3.f181960a;
                        u7.makeText(context, context.getResources().getString(R.string.mki), 0).show();
                        com.tencent.mm.plugin.finder.live.widget.d0.h(this, false, 1, null);
                        this.f2037J.invoke();
                        R();
                        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/pay/panel/FinderLiveMicPayExchangePanel", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                        return;
                    }
                    f fVar = new f(this);
                    View view2 = this.P;
                    if (view2 == null) {
                        kotlin.jvm.internal.o.o("lisenceContainer");
                        throw null;
                    }
                    if (view2.getVisibility() == 8) {
                        fVar.invoke();
                    } else {
                        kotlinx.coroutines.l.d(h2.f293122d, null, null, new c(this, fVar, null), 3, null);
                    }
                } else {
                    v72.r0 r0Var4 = this.R;
                    if (r0Var4 == null) {
                        kotlin.jvm.internal.o.o("uiBinding");
                        throw null;
                    }
                    int id9 = r0Var4.f379942k.getId();
                    if (numValueOf != null && numValueOf.intValue() == id9) {
                        com.tencent.mm.plugin.finder.live.widget.d0.h(this, false, 1, null);
                        Q();
                    } else {
                        v72.r0 r0Var5 = this.R;
                        if (r0Var5 == null) {
                            kotlin.jvm.internal.o.o("uiBinding");
                            throw null;
                        }
                        int id10 = r0Var5.f379943l.getId();
                        if (numValueOf != null && numValueOf.intValue() == id10) {
                            com.tencent.mm.plugin.finder.live.widget.d0.h(this, false, 1, null);
                            Q();
                        } else {
                            v72.r0 r0Var6 = this.R;
                            if (r0Var6 == null) {
                                kotlin.jvm.internal.o.o("uiBinding");
                                throw null;
                            }
                            int id11 = r0Var6.f379940i.getId();
                            if (numValueOf != null && numValueOf.intValue() == id11) {
                                com.tencent.mm.plugin.finder.live.widget.d0.h(this, false, 1, null);
                            }
                        }
                    }
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/pay/panel/FinderLiveMicPayExchangePanel", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int q() {
        return 8;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public View r(n4 uiMode) {
        kotlin.jvm.internal.o.g(uiMode, "uiMode");
        return LayoutInflater.from(this.f111497e).inflate(R.layout.drw, (ViewGroup) m(), false);
    }
}
