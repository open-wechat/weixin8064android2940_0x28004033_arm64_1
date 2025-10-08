package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import java.util.ArrayList;
import wq4.cz3;

/* loaded from: classes.dex */
public final class a5 extends f implements View.OnClickListener {

    /* renamed from: h, reason: collision with root package name */
    public final int f111218h;

    /* renamed from: i, reason: collision with root package name */
    public final di5.l f111219i;

    /* renamed from: m, reason: collision with root package name */
    public v72.a f111220m;

    /* renamed from: n, reason: collision with root package name */
    public final cz3 f111221n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a5(Context context, int i16, cz3 cz3Var, di5.l onSetAnchorLiveReplayCallBack) {
        super(context, false, null, false, 14, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(onSetAnchorLiveReplayCallBack, "onSetAnchorLiveReplayCallBack");
        this.f111218h = i16;
        this.f111219i = onSetAnchorLiveReplayCallBack;
        cz3 cz3Var2 = new cz3();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorLiveReplaySettingWidget", "Initializing with old settings: " + cz3Var, null);
        if (cz3Var != null) {
            cz3Var2.set(0, Boolean.valueOf(cz3Var.getBoolean(0)));
            cz3Var2.set(2, Boolean.valueOf(cz3Var.getBoolean(2)));
            cz3Var2.set(3, Boolean.valueOf(cz3Var.getBoolean(3)));
            if (cz3Var2.getBoolean(3)) {
                cz3Var2.set(1, Boolean.valueOf(cz3Var.getBoolean(1)));
            } else {
                cz3Var2.set(1, Boolean.FALSE);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorLiveReplaySettingWidget", "No old settings, using defaults", null);
        }
        this.f111221n = cz3Var2;
    }

    public static final void w(a5 a5Var) {
        v72.a aVar = a5Var.f111220m;
        if (aVar == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        cz3 cz3Var = a5Var.f111221n;
        aVar.f379591g.setVisibility((cz3Var.getBoolean(0) && cz3Var.getBoolean(3)) ? 0 : 8);
        v72.a aVar2 = a5Var.f111220m;
        if (aVar2 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        aVar2.f379590f.setVisibility(cz3Var.getBoolean(0) ? 0 : 8);
        v72.a aVar3 = a5Var.f111220m;
        if (aVar3 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        aVar3.f379592h.setCheck(cz3Var.getBoolean(0));
        v72.a aVar4 = a5Var.f111220m;
        if (aVar4 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        aVar4.f379593i.setCheck(cz3Var.getBoolean(2));
        v72.a aVar5 = a5Var.f111220m;
        if (aVar5 != null) {
            aVar5.f379594j.setCheck(cz3Var.getBoolean(1));
        } else {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.e3v;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int i() {
        return 8;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) throws Exception {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        int i16 = R.id.scl;
        View viewA = q5.b.a(rootView, R.id.scl);
        if (viewA != null) {
            i16 = R.id.scm;
            LinearLayout linearLayout = (LinearLayout) q5.b.a(rootView, R.id.scm);
            if (linearLayout != null) {
                i16 = R.id.scn;
                MMNeat7extView mMNeat7extView = (MMNeat7extView) q5.b.a(rootView, R.id.scn);
                if (mMNeat7extView != null) {
                    i16 = R.id.sco;
                    ConstraintLayout constraintLayout = (ConstraintLayout) q5.b.a(rootView, R.id.sco);
                    if (constraintLayout != null) {
                        i16 = R.id.scp;
                        LinearLayout linearLayout2 = (LinearLayout) q5.b.a(rootView, R.id.scp);
                        if (linearLayout2 != null) {
                            i16 = R.id.scq;
                            TextView textView = (TextView) q5.b.a(rootView, R.id.scq);
                            if (textView != null) {
                                i16 = R.id.sej;
                                TextView textView2 = (TextView) q5.b.a(rootView, R.id.sej);
                                if (textView2 != null) {
                                    i16 = R.id.sem;
                                    TextView textView3 = (TextView) q5.b.a(rootView, R.id.sem);
                                    if (textView3 != null) {
                                        i16 = R.id.ssg;
                                        TextView textView4 = (TextView) q5.b.a(rootView, R.id.ssg);
                                        if (textView4 != null) {
                                            i16 = R.id.t_k;
                                            TextView textView5 = (TextView) q5.b.a(rootView, R.id.t_k);
                                            if (textView5 != null) {
                                                i16 = R.id.tbo;
                                                ConstraintLayout constraintLayout2 = (ConstraintLayout) q5.b.a(rootView, R.id.tbo);
                                                if (constraintLayout2 != null) {
                                                    i16 = R.id.tbr;
                                                    ConstraintLayout constraintLayout3 = (ConstraintLayout) q5.b.a(rootView, R.id.tbr);
                                                    if (constraintLayout3 != null) {
                                                        i16 = R.id.tby;
                                                        ConstraintLayout constraintLayout4 = (ConstraintLayout) q5.b.a(rootView, R.id.tby);
                                                        if (constraintLayout4 != null) {
                                                            i16 = R.id.tyu;
                                                            MMSwitchBtn mMSwitchBtn = (MMSwitchBtn) q5.b.a(rootView, R.id.tyu);
                                                            if (mMSwitchBtn != null) {
                                                                i16 = R.id.tyv;
                                                                MMSwitchBtn mMSwitchBtn2 = (MMSwitchBtn) q5.b.a(rootView, R.id.tyv);
                                                                if (mMSwitchBtn2 != null) {
                                                                    i16 = R.id.tyw;
                                                                    MMSwitchBtn mMSwitchBtn3 = (MMSwitchBtn) q5.b.a(rootView, R.id.tyw);
                                                                    if (mMSwitchBtn3 != null) {
                                                                        this.f111220m = new v72.a((ConstraintLayout) rootView, viewA, linearLayout, mMNeat7extView, constraintLayout, linearLayout2, textView, textView2, textView3, textView4, textView5, constraintLayout2, constraintLayout3, constraintLayout4, mMSwitchBtn, mMSwitchBtn2, mMSwitchBtn3);
                                                                        viewA.setOnClickListener(this);
                                                                        v72.a aVar = this.f111220m;
                                                                        if (aVar == null) {
                                                                            kotlin.jvm.internal.o.o("uiBinding");
                                                                            throw null;
                                                                        }
                                                                        MMNeat7extView anchorLiveReplaySettingGenTipsText = aVar.f379588d;
                                                                        kotlin.jvm.internal.o.f(anchorLiveReplaySettingGenTipsText, "anchorLiveReplaySettingGenTipsText");
                                                                        CharSequence charSequenceA = anchorLiveReplaySettingGenTipsText.a();
                                                                        if (charSequenceA == null) {
                                                                            charSequenceA = "";
                                                                        }
                                                                        ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
                                                                        com.tencent.mm.pluginsdk.ui.span.d0 d0Var = new com.tencent.mm.pluginsdk.ui.span.d0(com.tencent.mm.pluginsdk.ui.span.a0.i(this.f111732d, charSequenceA));
                                                                        d0Var.b(new z4(this), Math.max(0, charSequenceA.length() - 4), charSequenceA.length(), 33);
                                                                        anchorLiveReplaySettingGenTipsText.b(d0Var);
                                                                        return;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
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

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorLiveReplaySettingWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("onClick: ");
        sb6.append(view != null ? Integer.valueOf(view.getId()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorLiveReplaySettingWidget", sb6.toString(), null);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        v72.a aVar = this.f111220m;
        if (aVar == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        int id6 = aVar.f379586b.getId();
        if (numValueOf != null && numValueOf.intValue() == id6) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorLiveReplaySettingWidget", "click back btn", null);
            a();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorLiveReplaySettingWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void r() {
        StringBuilder sb6 = new StringBuilder("onDismiss, final setting:[");
        cz3 cz3Var = this.f111221n;
        sb6.append(cz3Var.getBoolean(0));
        sb6.append(',');
        sb6.append(cz3Var.getBoolean(1));
        sb6.append(',');
        sb6.append(cz3Var.getBoolean(2));
        sb6.append(',');
        sb6.append(cz3Var.getBoolean(3));
        sb6.append(']');
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorLiveReplaySettingWidget", sb6.toString(), null);
        this.f111219i.invoke(cz3Var);
        super.r();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void u() {
        super.u();
        v72.a aVar = this.f111220m;
        if (aVar != null) {
            aVar.f379589e.getViewTreeObserver().addOnGlobalLayoutListener(new y4(this));
        } else {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
    }
}
