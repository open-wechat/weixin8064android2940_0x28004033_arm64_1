package aa2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import com.tencent.mm.ui.widget.button.WeButton;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.ui.widget.picker.CustomOptionPickNew;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;
import pp2.qa;
import v72.j1;
import wq4.by1;
import wq4.k35;
import wq4.l35;
import wq4.na4;
import y42.t2;
import yc2.a1;
import yc2.i4;
import zd2.c5;
import zd2.d4;

/* loaded from: classes3.dex */
public final class q0 extends com.tencent.mm.plugin.finder.live.widget.d0 implements View.OnClickListener {
    public final tb2.e H;
    public final n92.c I;

    /* renamed from: J, reason: collision with root package name */
    public final di5.p f2045J;
    public final LinkedList K;
    public int L;
    public final oh5.g M;
    public k35 N;
    public final LinkedList P;
    public final oh5.g Q;
    public final LinkedList R;
    public int S;
    public final oh5.g T;
    public final LinkedList U;
    public int V;
    public final oh5.g W;
    public j1 X;
    public boolean Y;
    public String Z;

    /* renamed from: p0, reason: collision with root package name */
    public final oh5.g f2046p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(Context context, tb2.e liveData, n92.c pluginAbility, di5.p settingInvoke) {
        super(context, false, null, 0.6666667f, 4, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(liveData, "liveData");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        kotlin.jvm.internal.o.g(settingInvoke, "settingInvoke");
        this.H = liveData;
        this.I = pluginAbility;
        this.f2045J = settingInvoke;
        this.K = new LinkedList();
        this.M = oh5.h.a(new l0(context, this));
        this.N = new k35();
        LinkedList linkedList = new LinkedList();
        linkedList.add(this.N);
        linkedList.add(new k35());
        this.P = linkedList;
        this.Q = oh5.h.a(new j0(context, this));
        this.R = new LinkedList();
        this.T = oh5.h.a(new p0(context, this));
        this.U = new LinkedList();
        this.W = oh5.h.a(new n0(context, this));
        this.Z = "";
        this.f2046p0 = oh5.h.a(new h0(context, this));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        int i16 = R.id.f39076bp;
        WeButton weButton = (WeButton) q5.b.a(rootView, R.id.f39076bp);
        if (weButton != null) {
            i16 = R.id.f39448r32;
            View viewA = q5.b.a(rootView, R.id.f39448r32);
            if (viewA != null) {
                i16 = R.id.che;
                NestedScrollView nestedScrollView = (NestedScrollView) q5.b.a(rootView, R.id.che);
                if (nestedScrollView != null) {
                    i16 = R.id.rjj;
                    TextView textView = (TextView) q5.b.a(rootView, R.id.rjj);
                    if (textView != null) {
                        i16 = R.id.rjn;
                        MMSwitchBtn mMSwitchBtn = (MMSwitchBtn) q5.b.a(rootView, R.id.rjn);
                        if (mMSwitchBtn != null) {
                            i16 = R.id.rjv;
                            FrameLayout frameLayout = (FrameLayout) q5.b.a(rootView, R.id.rjv);
                            if (frameLayout != null) {
                                i16 = R.id.gz9;
                                TextView textView2 = (TextView) q5.b.a(rootView, R.id.gz9);
                                if (textView2 != null) {
                                    i16 = R.id.rx6;
                                    TextView textView3 = (TextView) q5.b.a(rootView, R.id.rx6);
                                    if (textView3 != null) {
                                        i16 = R.id.rx7;
                                        TextView textView4 = (TextView) q5.b.a(rootView, R.id.rx7);
                                        if (textView4 != null) {
                                            i16 = R.id.rx9;
                                            ConstraintLayout constraintLayout = (ConstraintLayout) q5.b.a(rootView, R.id.rx9);
                                            if (constraintLayout != null) {
                                                i16 = R.id.rx_;
                                                TextView textView5 = (TextView) q5.b.a(rootView, R.id.rx_);
                                                if (textView5 != null) {
                                                    i16 = R.id.rxa;
                                                    TextView textView6 = (TextView) q5.b.a(rootView, R.id.rxa);
                                                    if (textView6 != null) {
                                                        i16 = R.id.rxb;
                                                        WeImageView weImageView = (WeImageView) q5.b.a(rootView, R.id.rxb);
                                                        if (weImageView != null) {
                                                            i16 = R.id.rxc;
                                                            View viewA2 = q5.b.a(rootView, R.id.rxc);
                                                            if (viewA2 != null) {
                                                                i16 = R.id.rxd;
                                                                ConstraintLayout constraintLayout2 = (ConstraintLayout) q5.b.a(rootView, R.id.rxd);
                                                                if (constraintLayout2 != null) {
                                                                    i16 = R.id.rxe;
                                                                    TextView textView7 = (TextView) q5.b.a(rootView, R.id.rxe);
                                                                    if (textView7 != null) {
                                                                        i16 = R.id.rxf;
                                                                        TextView textView8 = (TextView) q5.b.a(rootView, R.id.rxf);
                                                                        if (textView8 != null) {
                                                                            i16 = R.id.rxg;
                                                                            WeImageView weImageView2 = (WeImageView) q5.b.a(rootView, R.id.rxg);
                                                                            if (weImageView2 != null) {
                                                                                i16 = R.id.rxh;
                                                                                View viewA3 = q5.b.a(rootView, R.id.rxh);
                                                                                if (viewA3 != null) {
                                                                                    i16 = R.id.rxi;
                                                                                    View viewA4 = q5.b.a(rootView, R.id.rxi);
                                                                                    if (viewA4 != null) {
                                                                                        i16 = R.id.rxj;
                                                                                        ConstraintLayout constraintLayout3 = (ConstraintLayout) q5.b.a(rootView, R.id.rxj);
                                                                                        if (constraintLayout3 != null) {
                                                                                            i16 = R.id.rxk;
                                                                                            TextView textView9 = (TextView) q5.b.a(rootView, R.id.rxk);
                                                                                            if (textView9 != null) {
                                                                                                i16 = R.id.rxl;
                                                                                                TextView textView10 = (TextView) q5.b.a(rootView, R.id.rxl);
                                                                                                if (textView10 != null) {
                                                                                                    i16 = R.id.rxm;
                                                                                                    WeImageView weImageView3 = (WeImageView) q5.b.a(rootView, R.id.rxm);
                                                                                                    if (weImageView3 != null) {
                                                                                                        i16 = R.id.rxw;
                                                                                                        WeImageView weImageView4 = (WeImageView) q5.b.a(rootView, R.id.rxw);
                                                                                                        if (weImageView4 != null) {
                                                                                                            i16 = R.id.rxx;
                                                                                                            ConstraintLayout constraintLayout4 = (ConstraintLayout) q5.b.a(rootView, R.id.rxx);
                                                                                                            if (constraintLayout4 != null) {
                                                                                                                i16 = R.id.rxy;
                                                                                                                TextView textView11 = (TextView) q5.b.a(rootView, R.id.rxy);
                                                                                                                if (textView11 != null) {
                                                                                                                    i16 = R.id.rxz;
                                                                                                                    TextView textView12 = (TextView) q5.b.a(rootView, R.id.rxz);
                                                                                                                    if (textView12 != null) {
                                                                                                                        i16 = R.id.f42298ry0;
                                                                                                                        WeImageView weImageView5 = (WeImageView) q5.b.a(rootView, R.id.f42298ry0);
                                                                                                                        if (weImageView5 != null) {
                                                                                                                            i16 = R.id.f42307ry2;
                                                                                                                            WeImageView weImageView6 = (WeImageView) q5.b.a(rootView, R.id.f42307ry2);
                                                                                                                            if (weImageView6 != null) {
                                                                                                                                i16 = R.id.f42308ry3;
                                                                                                                                ConstraintLayout constraintLayout5 = (ConstraintLayout) q5.b.a(rootView, R.id.f42308ry3);
                                                                                                                                if (constraintLayout5 != null) {
                                                                                                                                    i16 = R.id.f42309ry4;
                                                                                                                                    TextView textView13 = (TextView) q5.b.a(rootView, R.id.f42309ry4);
                                                                                                                                    if (textView13 != null) {
                                                                                                                                        i16 = R.id.ry5;
                                                                                                                                        TextView textView14 = (TextView) q5.b.a(rootView, R.id.ry5);
                                                                                                                                        if (textView14 != null) {
                                                                                                                                            i16 = R.id.ry6;
                                                                                                                                            TextView textView15 = (TextView) q5.b.a(rootView, R.id.ry6);
                                                                                                                                            if (textView15 != null) {
                                                                                                                                                i16 = R.id.ry7;
                                                                                                                                                WeImageView weImageView7 = (WeImageView) q5.b.a(rootView, R.id.ry7);
                                                                                                                                                if (weImageView7 != null) {
                                                                                                                                                    i16 = R.id.s3l;
                                                                                                                                                    LinearLayout linearLayout = (LinearLayout) q5.b.a(rootView, R.id.s3l);
                                                                                                                                                    if (linearLayout != null) {
                                                                                                                                                        i16 = R.id.s3m;
                                                                                                                                                        TextView textView16 = (TextView) q5.b.a(rootView, R.id.s3m);
                                                                                                                                                        if (textView16 != null) {
                                                                                                                                                            i16 = R.id.s5f;
                                                                                                                                                            TextView textView17 = (TextView) q5.b.a(rootView, R.id.s5f);
                                                                                                                                                            if (textView17 != null) {
                                                                                                                                                                i16 = R.id.s5h;
                                                                                                                                                                ConstraintLayout constraintLayout6 = (ConstraintLayout) q5.b.a(rootView, R.id.s5h);
                                                                                                                                                                if (constraintLayout6 != null) {
                                                                                                                                                                    this.X = new j1((ConstraintLayout) rootView, weButton, viewA, nestedScrollView, textView, mMSwitchBtn, frameLayout, textView2, textView3, textView4, constraintLayout, textView5, textView6, weImageView, viewA2, constraintLayout2, textView7, textView8, weImageView2, viewA3, viewA4, constraintLayout3, textView9, textView10, weImageView3, weImageView4, constraintLayout4, textView11, textView12, weImageView5, weImageView6, constraintLayout5, textView13, textView14, textView15, weImageView7, linearLayout, textView16, textView17, constraintLayout6);
                                                                                                                                                                    constraintLayout2.setOnClickListener(this);
                                                                                                                                                                    j1 j1Var = this.X;
                                                                                                                                                                    if (j1Var == null) {
                                                                                                                                                                        kotlin.jvm.internal.o.o("uiBinding");
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
                                                                                                                                                                    j1Var.f379782g.setOnClickListener(this);
                                                                                                                                                                    j1 j1Var2 = this.X;
                                                                                                                                                                    if (j1Var2 == null) {
                                                                                                                                                                        kotlin.jvm.internal.o.o("uiBinding");
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
                                                                                                                                                                    j1Var2.f379791p.setOnClickListener(this);
                                                                                                                                                                    j1 j1Var3 = this.X;
                                                                                                                                                                    if (j1Var3 == null) {
                                                                                                                                                                        kotlin.jvm.internal.o.o("uiBinding");
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
                                                                                                                                                                    j1Var3.f379789n.setOnClickListener(this);
                                                                                                                                                                    j1 j1Var4 = this.X;
                                                                                                                                                                    if (j1Var4 == null) {
                                                                                                                                                                        kotlin.jvm.internal.o.o("uiBinding");
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
                                                                                                                                                                    j1Var4.f379793r.setOnClickListener(this);
                                                                                                                                                                    j1 j1Var5 = this.X;
                                                                                                                                                                    if (j1Var5 == null) {
                                                                                                                                                                        kotlin.jvm.internal.o.o("uiBinding");
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
                                                                                                                                                                    j1Var5.f379777b.setOnClickListener(this);
                                                                                                                                                                    j1 j1Var6 = this.X;
                                                                                                                                                                    if (j1Var6 == null) {
                                                                                                                                                                        kotlin.jvm.internal.o.o("uiBinding");
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
                                                                                                                                                                    j1Var6.f379781f.setOnClickListener(this);
                                                                                                                                                                    j1 j1Var7 = this.X;
                                                                                                                                                                    if (j1Var7 == null) {
                                                                                                                                                                        kotlin.jvm.internal.o.o("uiBinding");
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
                                                                                                                                                                    j1Var7.f379780e.setSwitchListener(new f0(this));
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
    public void H() {
        super.H();
        FinderJumpInfo finderJumpInfo = ((c5) this.H.a(c5.class)).f443641h;
        if (finderJumpInfo != null) {
            ((f5) bv4.n0.c(f5.class)).getClass();
            Context context = this.f111497e;
            kotlin.jvm.internal.o.g(context, "context");
            t2 t2Var = t2.f429717a;
            y42.l0 l0Var = new y42.l0(finderJumpInfo);
            l0Var.f429624n = 0;
            t2.g(t2Var, context, l0Var, 0, null, 8, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void I(com.tencent.mm.plugin.finder.live.widget.d0 d0Var, boolean z16, int i16) throws Resources.NotFoundException {
        super.I(d0Var, z16, i16);
        Q();
    }

    public final void Q() {
        j1 j1Var = this.X;
        if (j1Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        boolean z16 = false;
        if (this.L != 0 && this.N.getInteger(0) != 0 && this.S != 0) {
            z16 = true;
        }
        j1Var.f379777b.setEnabled(z16);
    }

    public final void R(boolean z16, String str) throws Resources.NotFoundException {
        this.Y = z16;
        this.Z = str;
        if (!z16) {
            j1 j1Var = this.X;
            if (j1Var != null) {
                j1Var.f379790o.setText("");
                return;
            } else {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
        }
        j1 j1Var2 = this.X;
        if (j1Var2 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        j1Var2.f379790o.setText(this.f111497e.getResources().getString(R.string.mle));
    }

    public final void S(k35 k35Var, String str) {
        this.N = k35Var;
        j1 j1Var = this.X;
        if (j1Var != null) {
            j1Var.f379783h.setText(str);
        } else {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
    }

    public final void T(int i16, String str) {
        this.S = i16;
        j1 j1Var = this.X;
        if (j1Var != null) {
            j1Var.f379792q.setText(str);
        } else {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
    }

    public final void U(int i16, String str) {
        this.V = i16;
        j1 j1Var = this.X;
        if (j1Var != null) {
            j1Var.f379794s.setText(str);
        } else {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
    }

    public final void V(int i16, String str) {
        this.L = i16;
        j1 j1Var = this.X;
        if (j1Var != null) {
            j1Var.f379786k.setText(str);
        } else {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public View j() {
        TextView textView = new TextView(this.f111497e);
        textView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        textView.setText(textView.getContext().getString(R.string.dkb));
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(textView.getContext().getResources().getColor(R.color.f36137vo));
        sj.a(textView);
        textView.setText(textView.getContext().getResources().getString(R.string.ejp));
        return textView;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.ds5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException, Resources.NotFoundException {
        FinderJumpInfo finderJumpInfo;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/pay/panel/FinderLivePayMicSettingPanel", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        j1 j1Var = this.X;
        if (j1Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        int id6 = j1Var.f379785j.getId();
        tb2.e eVar = this.H;
        if (numValueOf != null && numValueOf.intValue() == id6) {
            by1 by1Var = ((c5) eVar.a(c5.class)).f443640g;
            LinkedList payDurationList = by1Var != null ? by1Var.getList(0) : null;
            if (payDurationList == null) {
                payDurationList = this.K;
            }
            com.tencent.mm.plugin.finder.live.widget.d0.h(this, false, 1, null);
            z zVar = (z) ((oh5.n) this.M).getValue();
            int i16 = this.L;
            zVar.getClass();
            kotlin.jvm.internal.o.g(payDurationList, "payDurationList");
            com.tencent.mm.plugin.finder.live.widget.d0.J(zVar, null, false, 0, 7, null);
            int iIndexOf = payDurationList.indexOf(Integer.valueOf(i16));
            zVar.M = iIndexOf;
            if (iIndexOf == -1) {
                zVar.M = 0;
                Object first = payDurationList.getFirst();
                kotlin.jvm.internal.o.f(first, "getFirst(...)");
                ((Number) first).intValue();
            }
            LinkedList linkedList = zVar.L;
            linkedList.clear();
            linkedList.addAll(payDurationList);
            CustomOptionPickNew customOptionPickNew = zVar.I;
            if (customOptionPickNew == null) {
                kotlin.jvm.internal.o.o("pickView");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(payDurationList, 10));
            Iterator it = payDurationList.iterator();
            while (it.hasNext()) {
                arrayList2.add(zVar.f111497e.getResources().getString(R.string.lzf, Integer.valueOf(((Number) it.next()).intValue())));
            }
            customOptionPickNew.setOptionsArray((String[]) arrayList2.toArray(new String[0]));
            CustomOptionPickNew customOptionPickNew2 = zVar.I;
            if (customOptionPickNew2 == null) {
                kotlin.jvm.internal.o.o("pickView");
                throw null;
            }
            customOptionPickNew2.setValue(zVar.M);
            CustomOptionPickNew customOptionPickNew3 = zVar.I;
            if (customOptionPickNew3 == null) {
                kotlin.jvm.internal.o.o("pickView");
                throw null;
            }
            customOptionPickNew3.c(zVar.M);
        } else {
            j1 j1Var2 = this.X;
            if (j1Var2 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            int id7 = j1Var2.f379782g.getId();
            if (numValueOf != null && numValueOf.intValue() == id7) {
                by1 by1Var2 = ((c5) eVar.a(c5.class)).f443640g;
                LinkedList breakList = by1Var2 != null ? by1Var2.getList(1) : null;
                if (breakList == null) {
                    breakList = this.P;
                }
                com.tencent.mm.plugin.finder.live.widget.d0.h(this, false, 1, null);
                x xVar = (x) ((oh5.n) this.Q).getValue();
                k35 defaultBreak = this.N;
                xVar.getClass();
                kotlin.jvm.internal.o.g(breakList, "breakList");
                kotlin.jvm.internal.o.g(defaultBreak, "defaultBreak");
                com.tencent.mm.plugin.finder.live.widget.d0.J(xVar, null, false, 0, 7, null);
                Iterator it5 = breakList.iterator();
                int i17 = 0;
                while (true) {
                    if (!it5.hasNext()) {
                        i17 = -1;
                        break;
                    } else {
                        if ((((k35) it5.next()).getInteger(0) == defaultBreak.getInteger(0)) == true) {
                            break;
                        } else {
                            i17++;
                        }
                    }
                }
                xVar.M = i17;
                if (i17 == -1) {
                    xVar.M = 0;
                }
                LinkedList linkedList2 = xVar.L;
                linkedList2.clear();
                linkedList2.addAll(breakList);
                CustomOptionPickNew customOptionPickNew4 = xVar.I;
                if (customOptionPickNew4 == null) {
                    kotlin.jvm.internal.o.o("pickView");
                    throw null;
                }
                ArrayList arrayList3 = new ArrayList(ph5.d0.q(breakList, 10));
                Iterator it6 = breakList.iterator();
                while (it6.hasNext()) {
                    String string = ((k35) it6.next()).getString(1);
                    if (string == null) {
                        string = "";
                    }
                    arrayList3.add(string);
                }
                customOptionPickNew4.setOptionsArray((String[]) arrayList3.toArray(new String[0]));
                CustomOptionPickNew customOptionPickNew5 = xVar.I;
                if (customOptionPickNew5 == null) {
                    kotlin.jvm.internal.o.o("pickView");
                    throw null;
                }
                customOptionPickNew5.setValue(xVar.M);
                CustomOptionPickNew customOptionPickNew6 = xVar.I;
                if (customOptionPickNew6 == null) {
                    kotlin.jvm.internal.o.o("pickView");
                    throw null;
                }
                customOptionPickNew6.c(xVar.M);
            } else {
                j1 j1Var3 = this.X;
                if (j1Var3 == null) {
                    kotlin.jvm.internal.o.o("uiBinding");
                    throw null;
                }
                int id8 = j1Var3.f379791p.getId();
                if (numValueOf != null && numValueOf.intValue() == id8) {
                    by1 by1Var3 = ((c5) eVar.a(c5.class)).f443640g;
                    LinkedList priceList = by1Var3 != null ? by1Var3.getList(2) : null;
                    if (priceList == null) {
                        priceList = this.R;
                    }
                    com.tencent.mm.plugin.finder.live.widget.d0.h(this, false, 1, null);
                    e0 e0Var = (e0) ((oh5.n) this.T).getValue();
                    int i18 = this.S;
                    e0Var.getClass();
                    kotlin.jvm.internal.o.g(priceList, "priceList");
                    com.tencent.mm.plugin.finder.live.widget.d0.J(e0Var, null, false, 0, 7, null);
                    int iIndexOf2 = priceList.indexOf(Integer.valueOf(i18));
                    e0Var.M = iIndexOf2;
                    if (iIndexOf2 == -1) {
                        e0Var.M = 0;
                        Object first2 = priceList.getFirst();
                        kotlin.jvm.internal.o.f(first2, "getFirst(...)");
                        ((Number) first2).intValue();
                    }
                    LinkedList linkedList3 = e0Var.L;
                    linkedList3.clear();
                    linkedList3.addAll(priceList);
                    CustomOptionPickNew customOptionPickNew7 = e0Var.I;
                    if (customOptionPickNew7 == null) {
                        kotlin.jvm.internal.o.o("pickView");
                        throw null;
                    }
                    ArrayList arrayList4 = new ArrayList(ph5.d0.q(priceList, 10));
                    Iterator it7 = priceList.iterator();
                    while (it7.hasNext()) {
                        arrayList4.add(String.valueOf(((Number) it7.next()).intValue()));
                    }
                    customOptionPickNew7.setOptionsArray((String[]) arrayList4.toArray(new String[0]));
                    CustomOptionPickNew customOptionPickNew8 = e0Var.I;
                    if (customOptionPickNew8 == null) {
                        kotlin.jvm.internal.o.o("pickView");
                        throw null;
                    }
                    customOptionPickNew8.setValue(e0Var.M);
                    CustomOptionPickNew customOptionPickNew9 = e0Var.I;
                    if (customOptionPickNew9 == null) {
                        kotlin.jvm.internal.o.o("pickView");
                        throw null;
                    }
                    customOptionPickNew9.c(e0Var.M);
                } else {
                    j1 j1Var4 = this.X;
                    if (j1Var4 == null) {
                        kotlin.jvm.internal.o.o("uiBinding");
                        throw null;
                    }
                    int id9 = j1Var4.f379789n.getId();
                    if (numValueOf != null && numValueOf.intValue() == id9) {
                        b0 b0Var = (b0) ((oh5.n) this.f2046p0).getValue();
                        boolean z16 = this.Y;
                        String focusId = this.Z;
                        b0Var.getClass();
                        kotlin.jvm.internal.o.g(focusId, "focusId");
                        com.tencent.mm.plugin.finder.live.widget.d0.J(b0Var, null, false, 0, 7, null);
                        n92.c cVar = b0Var.H;
                        l92.c cVar2 = (l92.c) ((d4) cVar.m().a(d4.class)).B.getValue();
                        if (cVar2 == null) {
                            LinkedList linkedList4 = new LinkedList();
                            linkedList4.add(new l92.a(((d4) cVar.m().a(d4.class)).M3(), new l92.h(0.0f, 0.0f, 1.0f, 1.0f, 0, 0, 0, false, 0, 0, 0L, 2032, null)));
                            cVar2 = new l92.c(linkedList4, new Rect(), 0, 0, 0, 0, 0.5625f, new LinkedList());
                        }
                        l92.c cVarA = cVar2.a();
                        if (z16) {
                            cVarA.f296819c = 1;
                        } else {
                            cVarA.f296819c = 0;
                        }
                        na4 na4Var = ((d4) cVar.m().a(d4.class)).T;
                        if (na4Var != null) {
                            c0 c0Var = b0Var.f2007J;
                            if (c0Var == null) {
                                kotlin.jvm.internal.o.o("micModeWidget");
                                throw null;
                            }
                            LinkedList linkedList5 = cVarA.f296817a;
                            Rect rect = cVarA.f296818b;
                            int i19 = cVarA.f296819c;
                            c0Var.j(na4Var, new l92.c(linkedList5, rect, (i19 == 1 || i19 == 3) ? 1 : 0, cVarA.f296820d, cVarA.f296821e, cVarA.f296822f, cVarA.f296823g, cVarA.f296824h), (int) ((d4) cVar.m().a(d4.class)).T.f405535d);
                        }
                    } else {
                        j1 j1Var5 = this.X;
                        if (j1Var5 == null) {
                            kotlin.jvm.internal.o.o("uiBinding");
                            throw null;
                        }
                        int id10 = j1Var5.f379793r.getId();
                        if (numValueOf != null && numValueOf.intValue() == id10) {
                            by1 by1Var4 = ((c5) eVar.a(c5.class)).f443640g;
                            LinkedList addPriceList = by1Var4 != null ? by1Var4.getList(3) : null;
                            if (addPriceList == null) {
                                addPriceList = this.U;
                            }
                            com.tencent.mm.plugin.finder.live.widget.d0.h(this, false, 1, null);
                            v vVar = (v) ((oh5.n) this.W).getValue();
                            int i26 = this.V;
                            vVar.getClass();
                            kotlin.jvm.internal.o.g(addPriceList, "addPriceList");
                            com.tencent.mm.plugin.finder.live.widget.d0.J(vVar, null, false, 0, 7, null);
                            int iIndexOf3 = addPriceList.indexOf(Integer.valueOf(i26));
                            vVar.M = iIndexOf3;
                            if (iIndexOf3 == -1) {
                                vVar.M = 0;
                                Object first3 = addPriceList.getFirst();
                                kotlin.jvm.internal.o.f(first3, "getFirst(...)");
                                ((Number) first3).intValue();
                            }
                            LinkedList linkedList6 = vVar.L;
                            linkedList6.clear();
                            linkedList6.addAll(addPriceList);
                            CustomOptionPickNew customOptionPickNew10 = vVar.I;
                            if (customOptionPickNew10 == null) {
                                kotlin.jvm.internal.o.o("pickView");
                                throw null;
                            }
                            ArrayList arrayList5 = new ArrayList(ph5.d0.q(addPriceList, 10));
                            Iterator it8 = addPriceList.iterator();
                            while (it8.hasNext()) {
                                arrayList5.add(String.valueOf(((Number) it8.next()).intValue()));
                            }
                            customOptionPickNew10.setOptionsArray((String[]) arrayList5.toArray(new String[0]));
                            CustomOptionPickNew customOptionPickNew11 = vVar.I;
                            if (customOptionPickNew11 == null) {
                                kotlin.jvm.internal.o.o("pickView");
                                throw null;
                            }
                            customOptionPickNew11.setValue(vVar.M);
                            CustomOptionPickNew customOptionPickNew12 = vVar.I;
                            if (customOptionPickNew12 == null) {
                                kotlin.jvm.internal.o.o("pickView");
                                throw null;
                            }
                            customOptionPickNew12.c(vVar.M);
                        } else {
                            j1 j1Var6 = this.X;
                            if (j1Var6 == null) {
                                kotlin.jvm.internal.o.o("uiBinding");
                                throw null;
                            }
                            int id11 = j1Var6.f379777b.getId();
                            if (numValueOf != null && numValueOf.intValue() == id11) {
                                com.tencent.mm.plugin.finder.live.widget.d0.h(this, false, 1, null);
                                l35 l35Var = new l35();
                                l35Var.f403718d = this.L;
                                l35Var.f403719e = this.N.getInteger(0);
                                l35Var.f403720f = this.S;
                                j1 j1Var7 = this.X;
                                if (j1Var7 == null) {
                                    kotlin.jvm.internal.o.o("uiBinding");
                                    throw null;
                                }
                                l35Var.f403721g = j1Var7.f379780e.f197967x;
                                l35Var.f403722h = this.V;
                                l35Var.f403724m = this.Y;
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("element", ((zd2.v0) eVar.a(zd2.v0.class)).W4() ? 12 : 9);
                                jSONObject.put("sub_element", 2);
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("lianmai_mode", 2);
                                jSONObject2.put("pay_lianmai_duration", l35Var.f403718d);
                                jSONObject2.put("pay_lianmai_close_type", l35Var.f403719e);
                                jSONObject2.put("pay_lianmai_price", l35Var.f403720f);
                                jSONObject2.put("pay_lianmai_is_allow_markup", l35Var.f403721g ? 1 : 0);
                                jSONObject2.put("pay_lianmai_markup_price", l35Var.f403722h);
                                jSONObject2.put("pay_lianmai_is_prominent", l35Var.f403724m ? 1 : 0);
                                jSONObject.put("extra", jSONObject2.toString());
                                if (((zd2.v0) eVar.a(zd2.v0.class)).W4()) {
                                    bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                                    qa.L6((qa) mVarC, i4.f434030x1, jSONObject.toString(), null, 4, null);
                                } else {
                                    bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
                                    kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                                    qa qaVar = (qa) mVarC2;
                                    a1 a1Var = a1.f433727e;
                                    qa.wf(qaVar, 37L, jSONObject.toString(), null, 4, null);
                                }
                                this.f2045J.invoke(l35Var, this.Z);
                            } else {
                                j1 j1Var8 = this.X;
                                if (j1Var8 == null) {
                                    kotlin.jvm.internal.o.o("uiBinding");
                                    throw null;
                                }
                                int id12 = j1Var8.f379781f.getId();
                                if (numValueOf != null && numValueOf.intValue() == id12 && (finderJumpInfo = ((c5) eVar.a(c5.class)).f443642i) != null) {
                                    ((f5) bv4.n0.c(f5.class)).getClass();
                                    Context context = this.f111497e;
                                    kotlin.jvm.internal.o.g(context, "context");
                                    t2 t2Var = t2.f429717a;
                                    y42.l0 l0Var = new y42.l0(finderJumpInfo);
                                    l0Var.f429624n = 0;
                                    t2.g(t2Var, context, l0Var, 0, null, 8, null);
                                }
                            }
                        }
                    }
                }
            }
        }
        Q();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/pay/panel/FinderLivePayMicSettingPanel", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
