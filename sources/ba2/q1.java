package ba2;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import com.tencent.mm.ui.widget.RoundCornerConstraintLayout;
import com.tencent.mm.ui.widget.RoundCornerLinearLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.LinkedList;
import oe2.p3;
import oe2.r4;
import oe2.z3;
import pp2.f5;
import qb2.w6;
import qb2.yc;
import wq4.eg1;
import wq4.ns1;
import wq4.oa4;
import zd2.p2;

/* loaded from: classes3.dex */
public final class q1 extends com.tencent.mm.plugin.finder.live.widget.f implements View.OnClickListener {

    /* renamed from: h, reason: collision with root package name */
    public final tb2.e f13839h;

    /* renamed from: i, reason: collision with root package name */
    public final da2.b f13840i;

    /* renamed from: m, reason: collision with root package name */
    public v72.a1 f13841m;

    /* renamed from: n, reason: collision with root package name */
    public int f13842n;

    /* renamed from: o, reason: collision with root package name */
    public int f13843o;

    /* renamed from: p, reason: collision with root package name */
    public z52.h f13844p;

    /* renamed from: q, reason: collision with root package name */
    public oa4 f13845q;

    /* renamed from: r, reason: collision with root package name */
    public final LinkedList f13846r;

    /* renamed from: s, reason: collision with root package name */
    public int f13847s;

    /* renamed from: t, reason: collision with root package name */
    public ns1 f13848t;

    /* renamed from: u, reason: collision with root package name */
    public final oh5.g f13849u;

    /* renamed from: v, reason: collision with root package name */
    public final oh5.g f13850v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(tb2.e liveData, Context context, da2.b callback) {
        super(context, false, null, false, 14, null);
        kotlin.jvm.internal.o.g(liveData, "liveData");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f13839h = liveData;
        this.f13840i = callback;
        this.f13842n = 1;
        this.f13846r = new LinkedList();
        this.f13849u = oh5.h.a(new n1(context, this));
        this.f13850v = oh5.h.a(new l1(context, this));
        this.f111735g.c(context.getResources().getDrawable(R.drawable.a0m));
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void A() {
        /*
            r6 = this;
            tb2.e r0 = r6.f13839h
            java.lang.Class<zd2.p2> r1 = zd2.p2.class
            androidx.lifecycle.c1 r0 = r0.a(r1)
            zd2.p2 r0 = (zd2.p2) r0
            qb2.yc r0 = r0.f443989s
            r1 = 0
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L55
            int r4 = r6.f13842n
            int r5 = r0.f335168a
            if (r5 != r4) goto L55
            int r4 = r6.f13843o
            int r5 = r0.f335169b
            if (r5 != r4) goto L55
            z52.h r4 = r6.f13844p
            if (r4 == 0) goto L24
            java.lang.String r4 = r4.field_rewardProductId
            goto L25
        L24:
            r4 = r3
        L25:
            if (r4 != 0) goto L29
            java.lang.String r4 = ""
        L29:
            java.lang.String r5 = r0.f335170c
            boolean r4 = kotlin.jvm.internal.o.b(r5, r4)
            if (r4 == 0) goto L55
            int r4 = r6.f13847s
            int r5 = r0.f335171d
            if (r5 != r4) goto L55
            int r4 = r6.f13842n
            if (r4 != r2) goto L4d
            v72.a1 r4 = r6.f13841m
            if (r4 == 0) goto L47
            com.tencent.mm.ui.widget.MMSwitchBtn r4 = r4.f379621c
            boolean r4 = r4.f197967x
            if (r4 == 0) goto L4d
            r4 = r2
            goto L4e
        L47:
            java.lang.String r0 = "uiBinding"
            kotlin.jvm.internal.o.o(r0)
            throw r3
        L4d:
            r4 = 2
        L4e:
            int r0 = r0.f335172e
            if (r0 == r4) goto L53
            goto L55
        L53:
            r0 = r1
            goto L56
        L55:
            r0 = r2
        L56:
            android.view.View r4 = r6.f111734f
            if (r0 != 0) goto L79
            boolean r0 = r4 instanceof android.widget.TextView
            if (r0 == 0) goto L61
            r3 = r4
            android.widget.TextView r3 = (android.widget.TextView) r3
        L61:
            if (r3 == 0) goto L97
            r3.setEnabled(r1)
            android.content.Context r0 = r3.getContext()
            android.content.res.Resources r0 = r0.getResources()
            r1 = 2131099680(0x7f060020, float:1.781172E38)
            int r0 = r0.getColor(r1)
            r3.setTextColor(r0)
            goto L97
        L79:
            boolean r0 = r4 instanceof android.widget.TextView
            if (r0 == 0) goto L80
            r3 = r4
            android.widget.TextView r3 = (android.widget.TextView) r3
        L80:
            if (r3 == 0) goto L97
            r3.setEnabled(r2)
            android.content.Context r0 = r3.getContext()
            android.content.res.Resources r0 = r0.getResources()
            r1 = 2131102589(0x7f060b7d, float:1.781762E38)
            int r0 = r0.getColor(r1)
            r3.setTextColor(r0)
        L97:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ba2.q1.A():void");
    }

    public final void B(z52.h hVar) {
        this.f13844p = hVar;
        m2.j("FinderLiveVisitorPkSettingPanelWidget", "notifyGiftSelect giftId: " + hVar.field_rewardProductId + " selectGiftInfo: " + this.f13844p, null);
        z52.h hVar2 = this.f13844p;
        if (hVar2 != null) {
            gj0.c cVarA = new oe2.m1((ij0.e) ((oh5.n) ((p3) ((r4) d05.u.f207372a.e(f5.class).c(r4.class))).H).getValue()).a(new z3(hVar2.field_thumbnailFileUrl, f40.f119622f));
            v72.a1 a1Var = this.f13841m;
            if (a1Var == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            ImageView selectGiftIcon = a1Var.f379630l;
            kotlin.jvm.internal.o.f(selectGiftIcon, "selectGiftIcon");
            cVarA.c(selectGiftIcon);
        }
    }

    public final void C() {
        v72.a1 a1Var = this.f13841m;
        if (a1Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        a1Var.f379640v.setVisibility(8);
        v72.a1 a1Var2 = this.f13841m;
        if (a1Var2 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        a1Var2.f379639u.setVisibility(8);
        v72.a1 a1Var3 = this.f13841m;
        if (a1Var3 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        a1Var3.f379620b.setVisibility(8);
        v72.a1 a1Var4 = this.f13841m;
        if (a1Var4 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        a1Var4.f379621c.setCheck(true);
        this.f13844p = null;
    }

    public final void D(ns1 ns1Var, boolean z16) {
        oh5.f0 f0Var;
        eg1 eg1Var;
        eg1 eg1Var2;
        LinkedList list;
        u();
        this.f13848t = ns1Var;
        this.f13845q = ns1Var != null ? (oa4) ns1Var.getCustom(11) : null;
        if (ns1Var != null && (eg1Var2 = (eg1) ns1Var.getCustom(15)) != null && (list = eg1Var2.getList(0)) != null) {
            LinkedList linkedList = this.f13846r;
            linkedList.clear();
            linkedList.addAll(list);
        }
        oa4 oa4Var = this.f13845q;
        v72.a1 a1Var = this.f13841m;
        if (a1Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        String string = oa4Var != null ? oa4Var.getString(7) : null;
        boolean z17 = string == null || string.length() == 0;
        Context context = this.f111732d;
        a1Var.f379636r.setText(!z17 ? oa4Var != null ? oa4Var.getString(7) : null : context.getResources().getString(R.string.lzw));
        v72.a1 a1Var2 = this.f13841m;
        if (a1Var2 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        String string2 = oa4Var != null ? oa4Var.getString(8) : null;
        a1Var2.f379638t.setText(!(string2 == null || string2.length() == 0) ? oa4Var != null ? oa4Var.getString(8) : null : context.getResources().getString(R.string.lzy));
        v72.a1 a1Var3 = this.f13841m;
        if (a1Var3 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        String string3 = oa4Var != null ? oa4Var.getString(5) : null;
        a1Var3.f379625g.setText(!(string3 == null || string3.length() == 0) ? oa4Var != null ? oa4Var.getString(5) : null : context.getResources().getString(R.string.ljh));
        v72.a1 a1Var4 = this.f13841m;
        if (a1Var4 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        String string4 = oa4Var != null ? oa4Var.getString(6) : null;
        a1Var4.f379623e.setText(!(string4 == null || string4.length() == 0) ? oa4Var != null ? oa4Var.getString(6) : null : context.getResources().getString(R.string.ljf));
        tb2.e eVar = this.f13839h;
        if (z16) {
            yc ycVar = ((p2) eVar.a(p2.class)).f443989s;
            if (ycVar != null) {
                int i16 = ycVar.f335168a;
                if (i16 == 1) {
                    w();
                } else if (i16 == 2) {
                    x();
                }
                int i17 = ycVar.f335169b;
                if (i17 == 0) {
                    y();
                } else if (i17 == 1) {
                    z();
                    z52.h hVarE = w6.f335063a.e(ycVar.f335170c);
                    if (hVarE != null) {
                        B(hVarE);
                    }
                }
                this.f13847s = ycVar.f335171d;
                v72.a1 a1Var5 = this.f13841m;
                if (a1Var5 == null) {
                    kotlin.jvm.internal.o.o("uiBinding");
                    throw null;
                }
                a1Var5.f379621c.setCheck(ycVar.f335172e == 1);
                v72.a1 a1Var6 = this.f13841m;
                if (a1Var6 == null) {
                    kotlin.jvm.internal.o.o("uiBinding");
                    throw null;
                }
                a1Var6.f379627i.setText(context.getResources().getString(R.string.lzf, Integer.valueOf(this.f13847s / 60)));
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                w();
                y();
                v72.a1 a1Var7 = this.f13841m;
                if (a1Var7 == null) {
                    kotlin.jvm.internal.o.o("uiBinding");
                    throw null;
                }
                a1Var7.f379621c.setCheck(true);
                ns1 ns1Var2 = this.f13848t;
                this.f13847s = (ns1Var2 == null || (eg1Var = (eg1) ns1Var2.getCustom(15)) == null) ? 300 : eg1Var.getInteger(1);
                v72.a1 a1Var8 = this.f13841m;
                if (a1Var8 == null) {
                    kotlin.jvm.internal.o.o("uiBinding");
                    throw null;
                }
                a1Var8.f379627i.setText(context.getResources().getString(R.string.lzf, Integer.valueOf(this.f13847s / 60)));
            }
        }
        v72.a1 a1Var9 = this.f13841m;
        if (a1Var9 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        a1Var9.f379627i.setText(context.getResources().getString(R.string.lzf, Integer.valueOf(this.f13847s / 60)));
        A();
        if (((zd2.x0) eVar.a(zd2.x0.class)).S3()) {
            C();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public View b() {
        return f();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public View c() {
        TextView textViewE = e();
        textViewE.setEnabled(true);
        textViewE.setTextColor(textViewE.getContext().getColor(R.color.aaz));
        textViewE.setText(textViewE.getContext().getResources().getString(R.string.d6t));
        return textViewE;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.dkt;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public String l() throws Resources.NotFoundException {
        String string = this.f111732d.getResources().getString(R.string.dvn);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        int i16 = R.id.h7q;
        ConstraintLayout constraintLayout = (ConstraintLayout) q5.b.a(rootView, R.id.h7q);
        if (constraintLayout != null) {
            i16 = R.id.h8q;
            MMSwitchBtn mMSwitchBtn = (MMSwitchBtn) q5.b.a(rootView, R.id.h8q);
            if (mMSwitchBtn != null) {
                i16 = R.id.h8r;
                TextView textView = (TextView) q5.b.a(rootView, R.id.h8r);
                if (textView != null) {
                    i16 = R.id.lly;
                    WeImageView weImageView = (WeImageView) q5.b.a(rootView, R.id.lly);
                    if (weImageView != null) {
                        i16 = R.id.q6g;
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) q5.b.a(rootView, R.id.q6g);
                        if (constraintLayout2 != null) {
                            i16 = R.id.q6h;
                            TextView textView2 = (TextView) q5.b.a(rootView, R.id.q6h);
                            if (textView2 != null) {
                                i16 = R.id.q6i;
                                TextView textView3 = (TextView) q5.b.a(rootView, R.id.q6i);
                                if (textView3 != null) {
                                    i16 = R.id.f41646q72;
                                    WeImageView weImageView2 = (WeImageView) q5.b.a(rootView, R.id.f41646q72);
                                    if (weImageView2 != null) {
                                        i16 = R.id.q7e;
                                        ConstraintLayout constraintLayout3 = (ConstraintLayout) q5.b.a(rootView, R.id.q7e);
                                        if (constraintLayout3 != null) {
                                            i16 = R.id.q7f;
                                            TextView textView4 = (TextView) q5.b.a(rootView, R.id.q7f);
                                            if (textView4 != null) {
                                                i16 = R.id.q7g;
                                                TextView textView5 = (TextView) q5.b.a(rootView, R.id.q7g);
                                                if (textView5 != null) {
                                                    i16 = R.id.qv8;
                                                    RoundCornerConstraintLayout roundCornerConstraintLayout = (RoundCornerConstraintLayout) q5.b.a(rootView, R.id.qv8);
                                                    if (roundCornerConstraintLayout != null) {
                                                        i16 = R.id.qv9;
                                                        TextView textView6 = (TextView) q5.b.a(rootView, R.id.qv9);
                                                        if (textView6 != null) {
                                                            i16 = R.id.qv_;
                                                            TextView textView7 = (TextView) q5.b.a(rootView, R.id.qv_);
                                                            if (textView7 != null) {
                                                                i16 = R.id.q9q;
                                                                RoundCornerLinearLayout roundCornerLinearLayout = (RoundCornerLinearLayout) q5.b.a(rootView, R.id.q9q);
                                                                if (roundCornerLinearLayout != null) {
                                                                    i16 = R.id.q9r;
                                                                    TextView textView8 = (TextView) q5.b.a(rootView, R.id.q9r);
                                                                    if (textView8 != null) {
                                                                        i16 = R.id.q_r;
                                                                        WeImageView weImageView3 = (WeImageView) q5.b.a(rootView, R.id.q_r);
                                                                        if (weImageView3 != null) {
                                                                            i16 = R.id.q_s;
                                                                            View viewA = q5.b.a(rootView, R.id.q_s);
                                                                            if (viewA != null) {
                                                                                i16 = R.id.q_t;
                                                                                ImageView imageView = (ImageView) q5.b.a(rootView, R.id.q_t);
                                                                                if (imageView != null) {
                                                                                    i16 = R.id.q_u;
                                                                                    ConstraintLayout constraintLayout4 = (ConstraintLayout) q5.b.a(rootView, R.id.q_u);
                                                                                    if (constraintLayout4 != null) {
                                                                                        i16 = R.id.q_v;
                                                                                        TextView textView9 = (TextView) q5.b.a(rootView, R.id.q_v);
                                                                                        if (textView9 != null) {
                                                                                            i16 = R.id.q_w;
                                                                                            WeImageView weImageView4 = (WeImageView) q5.b.a(rootView, R.id.q_w);
                                                                                            if (weImageView4 != null) {
                                                                                                i16 = R.id.q_y;
                                                                                                WeImageView weImageView5 = (WeImageView) q5.b.a(rootView, R.id.q_y);
                                                                                                if (weImageView5 != null) {
                                                                                                    i16 = R.id.q_z;
                                                                                                    WeImageView weImageView6 = (WeImageView) q5.b.a(rootView, R.id.q_z);
                                                                                                    if (weImageView6 != null) {
                                                                                                        i16 = R.id.mz6;
                                                                                                        ConstraintLayout constraintLayout5 = (ConstraintLayout) q5.b.a(rootView, R.id.mz6);
                                                                                                        if (constraintLayout5 != null) {
                                                                                                            i16 = R.id.mz7;
                                                                                                            TextView textView10 = (TextView) q5.b.a(rootView, R.id.mz7);
                                                                                                            if (textView10 != null) {
                                                                                                                i16 = R.id.mz8;
                                                                                                                TextView textView11 = (TextView) q5.b.a(rootView, R.id.mz8);
                                                                                                                if (textView11 != null) {
                                                                                                                    i16 = R.id.nz5;
                                                                                                                    ConstraintLayout constraintLayout6 = (ConstraintLayout) q5.b.a(rootView, R.id.nz5);
                                                                                                                    if (constraintLayout6 != null) {
                                                                                                                        i16 = R.id.nz6;
                                                                                                                        TextView textView12 = (TextView) q5.b.a(rootView, R.id.nz6);
                                                                                                                        if (textView12 != null) {
                                                                                                                            i16 = R.id.nz7;
                                                                                                                            TextView textView13 = (TextView) q5.b.a(rootView, R.id.nz7);
                                                                                                                            if (textView13 != null) {
                                                                                                                                i16 = R.id.qcb;
                                                                                                                                RoundCornerLinearLayout roundCornerLinearLayout2 = (RoundCornerLinearLayout) q5.b.a(rootView, R.id.qcb);
                                                                                                                                if (roundCornerLinearLayout2 != null) {
                                                                                                                                    i16 = R.id.qcc;
                                                                                                                                    TextView textView14 = (TextView) q5.b.a(rootView, R.id.qcc);
                                                                                                                                    if (textView14 != null) {
                                                                                                                                        this.f13841m = new v72.a1((NestedScrollView) rootView, constraintLayout, mMSwitchBtn, textView, weImageView, constraintLayout2, textView2, textView3, weImageView2, constraintLayout3, textView4, textView5, roundCornerConstraintLayout, textView6, textView7, roundCornerLinearLayout, textView8, weImageView3, viewA, imageView, constraintLayout4, textView9, weImageView4, weImageView5, weImageView6, constraintLayout5, textView10, textView11, constraintLayout6, textView12, textView13, roundCornerLinearLayout2, textView14);
                                                                                                                                        constraintLayout5.setOnClickListener(this);
                                                                                                                                        v72.a1 a1Var = this.f13841m;
                                                                                                                                        if (a1Var == null) {
                                                                                                                                            kotlin.jvm.internal.o.o("uiBinding");
                                                                                                                                            throw null;
                                                                                                                                        }
                                                                                                                                        a1Var.f379637s.setOnClickListener(this);
                                                                                                                                        v72.a1 a1Var2 = this.f13841m;
                                                                                                                                        if (a1Var2 == null) {
                                                                                                                                            kotlin.jvm.internal.o.o("uiBinding");
                                                                                                                                            throw null;
                                                                                                                                        }
                                                                                                                                        a1Var2.f379622d.setOnClickListener(this);
                                                                                                                                        v72.a1 a1Var3 = this.f13841m;
                                                                                                                                        if (a1Var3 == null) {
                                                                                                                                            kotlin.jvm.internal.o.o("uiBinding");
                                                                                                                                            throw null;
                                                                                                                                        }
                                                                                                                                        a1Var3.f379624f.setOnClickListener(this);
                                                                                                                                        v72.a1 a1Var4 = this.f13841m;
                                                                                                                                        if (a1Var4 == null) {
                                                                                                                                            kotlin.jvm.internal.o.o("uiBinding");
                                                                                                                                            throw null;
                                                                                                                                        }
                                                                                                                                        a1Var4.f379631m.setOnClickListener(this);
                                                                                                                                        v72.a1 a1Var5 = this.f13841m;
                                                                                                                                        if (a1Var5 == null) {
                                                                                                                                            kotlin.jvm.internal.o.o("uiBinding");
                                                                                                                                            throw null;
                                                                                                                                        }
                                                                                                                                        a1Var5.f379626h.setOnClickListener(this);
                                                                                                                                        v72.a1 a1Var6 = this.f13841m;
                                                                                                                                        if (a1Var6 == null) {
                                                                                                                                            kotlin.jvm.internal.o.o("uiBinding");
                                                                                                                                            throw null;
                                                                                                                                        }
                                                                                                                                        a1Var6.f379621c.setCheck(true);
                                                                                                                                        v72.a1 a1Var7 = this.f13841m;
                                                                                                                                        if (a1Var7 == null) {
                                                                                                                                            kotlin.jvm.internal.o.o("uiBinding");
                                                                                                                                            throw null;
                                                                                                                                        }
                                                                                                                                        a1Var7.f379621c.setSwitchListener(new o1(this));
                                                                                                                                        w();
                                                                                                                                        y();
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
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i16)));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/pk/FinderLiveVisitorPkSettingPanelWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        v72.a1 a1Var = this.f13841m;
        if (a1Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        int id6 = a1Var.f379635q.getId();
        if (numValueOf != null && numValueOf.intValue() == id6) {
            w();
        } else {
            v72.a1 a1Var2 = this.f13841m;
            if (a1Var2 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            int id7 = a1Var2.f379637s.getId();
            if (numValueOf != null && numValueOf.intValue() == id7) {
                x();
            } else {
                v72.a1 a1Var3 = this.f13841m;
                if (a1Var3 == null) {
                    kotlin.jvm.internal.o.o("uiBinding");
                    throw null;
                }
                int id8 = a1Var3.f379624f.getId();
                if (numValueOf != null && numValueOf.intValue() == id8) {
                    y();
                } else {
                    v72.a1 a1Var4 = this.f13841m;
                    if (a1Var4 == null) {
                        kotlin.jvm.internal.o.o("uiBinding");
                        throw null;
                    }
                    int id9 = a1Var4.f379622d.getId();
                    oh5.g gVar = this.f13849u;
                    if (numValueOf == null || numValueOf.intValue() != id9) {
                        v72.a1 a1Var5 = this.f13841m;
                        if (a1Var5 == null) {
                            kotlin.jvm.internal.o.o("uiBinding");
                            throw null;
                        }
                        int id10 = a1Var5.f379631m.getId();
                        if (numValueOf != null && numValueOf.intValue() == id10) {
                            a();
                            w0 w0Var = (w0) ((oh5.n) gVar).getValue();
                            ld2.u.n(w0Var.f13881h.a(), kotlinx.coroutines.p1.f293216c, null, new v0(w0Var, 1, null), 2, null);
                            w0Var.u();
                        } else {
                            v72.a1 a1Var6 = this.f13841m;
                            if (a1Var6 == null) {
                                kotlin.jvm.internal.o.o("uiBinding");
                                throw null;
                            }
                            int id11 = a1Var6.f379626h.getId();
                            if (numValueOf != null && numValueOf.intValue() == id11) {
                                ((m0) ((oh5.n) this.f13850v).getValue()).w(this.f13846r, this.f13847s);
                                a();
                            }
                        }
                    } else if (this.f13844p == null) {
                        a();
                        w0 w0Var2 = (w0) ((oh5.n) gVar).getValue();
                        ld2.u.n(w0Var2.f13881h.a(), kotlinx.coroutines.p1.f293216c, null, new v0(w0Var2, 1, null), 2, null);
                        w0Var2.u();
                    } else {
                        z();
                    }
                }
            }
        }
        if (((zd2.x0) this.f13839h.a(zd2.x0.class)).S3()) {
            C();
        }
        A();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/pk/FinderLiveVisitorPkSettingPanelWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void s() {
        a();
        this.f13840i.onCancel();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002a  */
    @Override // com.tencent.mm.plugin.finder.live.widget.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void t() {
        /*
            r8 = this;
            qb2.yc r6 = new qb2.yc
            int r1 = r8.f13842n
            int r2 = r8.f13843o
            z52.h r0 = r8.f13844p
            r3 = 0
            if (r0 == 0) goto Le
            java.lang.String r0 = r0.field_rewardProductId
            goto Lf
        Le:
            r0 = r3
        Lf:
            if (r0 != 0) goto L13
            java.lang.String r0 = ""
        L13:
            r4 = r0
            int r5 = r8.f13847s
            r0 = 1
            if (r1 != r0) goto L2a
            v72.a1 r7 = r8.f13841m
            if (r7 == 0) goto L24
            com.tencent.mm.ui.widget.MMSwitchBtn r3 = r7.f379621c
            boolean r3 = r3.f197967x
            if (r3 == 0) goto L2a
            goto L2b
        L24:
            java.lang.String r0 = "uiBinding"
            kotlin.jvm.internal.o.o(r0)
            throw r3
        L2a:
            r0 = 2
        L2b:
            r7 = r0
            r0 = r6
            r3 = r4
            r4 = r5
            r5 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            ba2.p1 r0 = new ba2.p1
            r0.<init>(r8)
            da2.b r1 = r8.f13840i
            r1.d(r6, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ba2.q1.t():void");
    }

    public final void w() {
        this.f13842n = 1;
        v72.a1 a1Var = this.f13841m;
        if (a1Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        a1Var.f379633o.setVisibility(0);
        v72.a1 a1Var2 = this.f13841m;
        if (a1Var2 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        a1Var2.f379620b.setVisibility(0);
        v72.a1 a1Var3 = this.f13841m;
        if (a1Var3 != null) {
            a1Var3.f379634p.setVisibility(8);
        } else {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
    }

    public final void x() {
        this.f13842n = 2;
        v72.a1 a1Var = this.f13841m;
        if (a1Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        a1Var.f379633o.setVisibility(8);
        v72.a1 a1Var2 = this.f13841m;
        if (a1Var2 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        a1Var2.f379634p.setVisibility(0);
        v72.a1 a1Var3 = this.f13841m;
        if (a1Var3 != null) {
            a1Var3.f379620b.setVisibility(8);
        } else {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
    }

    public final void y() {
        this.f13843o = 0;
        v72.a1 a1Var = this.f13841m;
        if (a1Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        a1Var.f379632n.setVisibility(0);
        v72.a1 a1Var2 = this.f13841m;
        if (a1Var2 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        a1Var2.f379628j.setVisibility(8);
        v72.a1 a1Var3 = this.f13841m;
        if (a1Var3 != null) {
            a1Var3.f379631m.setVisibility(8);
        } else {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
    }

    public final void z() {
        this.f13843o = 1;
        v72.a1 a1Var = this.f13841m;
        if (a1Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        a1Var.f379632n.setVisibility(8);
        v72.a1 a1Var2 = this.f13841m;
        if (a1Var2 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        a1Var2.f379628j.setVisibility(0);
        v72.a1 a1Var3 = this.f13841m;
        if (a1Var3 != null) {
            a1Var3.f379631m.setVisibility(this.f13844p != null ? 0 : 8);
        } else {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
    }
}
