package p62;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.ey1;
import wq4.rv1;
import wq4.uv1;
import wq4.ym2;
import wq4.z35;

/* loaded from: classes3.dex */
public final class gb extends UIComponent implements com.tencent.mm.modelbase.u0 {
    public final oh5.g A;
    public final oh5.g B;
    public final oh5.g C;
    public uv1 D;
    public String E;
    public int F;
    public String G;
    public b32.s1 H;
    public rv1 I;

    /* renamed from: J, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f324776J;
    public boolean K;
    public String L;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f324777d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f324778e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f324779f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f324780g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f324781h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f324782i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f324783m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f324784n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f324785o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f324786p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f324787q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f324788r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f324789s;

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f324790t;

    /* renamed from: u, reason: collision with root package name */
    public final oh5.g f324791u;

    /* renamed from: v, reason: collision with root package name */
    public final oh5.g f324792v;

    /* renamed from: w, reason: collision with root package name */
    public final oh5.g f324793w;

    /* renamed from: x, reason: collision with root package name */
    public final oh5.g f324794x;

    /* renamed from: y, reason: collision with root package name */
    public final oh5.g f324795y;

    /* renamed from: z, reason: collision with root package name */
    public final oh5.g f324796z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f324777d = oh5.h.a(new ra(activity));
        this.f324778e = oh5.h.a(new da(activity));
        this.f324779f = oh5.h.a(new la(activity));
        this.f324780g = oh5.h.a(new fa(activity));
        this.f324781h = oh5.h.a(new na(activity));
        this.f324782i = oh5.h.a(new oa(activity));
        this.f324783m = oh5.h.a(new wa(activity));
        this.f324784n = oh5.h.a(new ca(activity));
        this.f324785o = oh5.h.a(new ka(activity));
        this.f324786p = oh5.h.a(new ja(activity));
        this.f324787q = oh5.h.a(new sa(activity));
        this.f324788r = oh5.h.a(new qa(activity));
        this.f324789s = oh5.h.a(new pa(activity));
        this.f324790t = oh5.h.a(new ia(activity));
        this.f324791u = oh5.h.a(new ea(activity));
        this.f324792v = oh5.h.a(new ta(activity));
        this.f324793w = oh5.h.a(new ua(activity));
        this.f324794x = oh5.h.a(new ha(activity));
        this.f324795y = oh5.h.a(new ga(activity));
        this.f324796z = oh5.h.a(new cb(activity));
        this.A = oh5.h.a(new f9(activity));
        this.B = oh5.h.a(new bb(activity));
        this.C = oh5.h.a(new ma(activity));
        this.E = "";
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object B3(p62.gb r4, kotlin.coroutines.Continuation r5) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            r4.getClass()
            boolean r0 = r5 instanceof p62.t9
            if (r0 == 0) goto L16
            r0 = r5
            p62.t9 r0 = (p62.t9) r0
            int r1 = r0.f325150g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f325150g = r1
            goto L1b
        L16:
            p62.t9 r0 = new p62.t9
            r0.<init>(r4, r5)
        L1b:
            java.lang.Object r5 = r0.f325148e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f325150g
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.f325147d
            p62.gb r4 = (p62.gb) r4
            kotlin.ResultKt.throwOnFailure(r5)
            goto L50
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L36:
            kotlin.ResultKt.throwOnFailure(r5)
            com.tencent.mm.ui.widget.RoundCornerRelativeLayout r5 = r4.E3()
            if (r5 == 0) goto L43
            r2 = 0
            r5.setRadius(r2)
        L43:
            r0.f325147d = r4
            r0.f325150g = r3
            r2 = 100
            java.lang.Object r5 = kotlinx.coroutines.j1.b(r2, r0)
            if (r5 != r1) goto L50
            goto L6f
        L50:
            com.tencent.mm.ui.widget.RoundCornerRelativeLayout r5 = r4.E3()
            android.graphics.Bitmap r1 = com.tencent.mm.sdk.platformtools.x.W(r5)
            com.tencent.mm.ui.widget.RoundCornerRelativeLayout r5 = r4.E3()
            if (r5 == 0) goto L6c
            android.app.Activity r4 = r4.getContext()
            r0 = 20
            int r4 = com.tencent.mm.plugin.appbrand.ui.t5.a(r4, r0)
            float r4 = (float) r4
            r5.setRadius(r4)
        L6c:
            kotlin.jvm.internal.o.d(r1)
        L6f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p62.gb.B3(p62.gb, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final TextView C3() {
        return (TextView) ((oh5.n) this.f324795y).getValue();
    }

    public final TextView D3() {
        return (TextView) ((oh5.n) this.f324785o).getValue();
    }

    public final RoundCornerRelativeLayout E3() {
        return (RoundCornerRelativeLayout) ((oh5.n) this.f324789s).getValue();
    }

    public final void F3(rv1 rv1Var) {
        String string;
        TextView textView;
        ym2 ym2VarA = md2.o.a(rv1Var);
        oh5.g gVar = this.f324794x;
        oh5.f0 f0Var = null;
        if (ym2VarA != null) {
            if (!com.tencent.mm.plugin.finder.assist.s7.a(ym2VarA)) {
                ym2VarA = null;
            }
            if (ym2VarA != null) {
                TextView textView2 = (TextView) ((oh5.n) gVar).getValue();
                if (textView2 != null) {
                    textView2.setText(getActivity().getResources().getString(R.string.ljm, ym2VarA.getString(20)));
                }
                TextView textView3 = (TextView) ((oh5.n) gVar).getValue();
                if (textView3 != null) {
                    textView3.setVisibility(0);
                }
                f0Var = oh5.f0.f319900a;
            }
        }
        if (f0Var == null && (textView = (TextView) ((oh5.n) gVar).getValue()) != null) {
            textView.setVisibility(8);
        }
        TextView textViewC3 = C3();
        if (textViewC3 != null) {
            textViewC3.setVisibility(8);
        }
        TextView textViewC32 = C3();
        if (textViewC32 != null) {
            textViewC32.setOnClickListener(xa.f325229d);
        }
        ym2 ym2VarA2 = md2.o.a(rv1Var);
        if (ym2VarA2 != null && com.tencent.mm.plugin.finder.assist.s7.a(ym2VarA2)) {
            if (!md2.o.c(rv1Var)) {
                wq4.l1 l1Var = (wq4.l1) ym2VarA2.getCustom(19);
                if (!(l1Var != null && com.tencent.mm.plugin.finder.assist.a.a(l1Var))) {
                    return;
                }
            }
            wq4.l1 l1Var2 = (wq4.l1) ym2VarA2.getCustom(19);
            if (l1Var2 != null) {
                TextView textViewC33 = C3();
                if (textViewC33 != null) {
                    textViewC33.setVisibility(0);
                }
                if (com.tencent.mm.plugin.finder.assist.a.a(l1Var2)) {
                    C3().setTextColor(getContext().getResources().getColor(R.color.BW_0_Alpha_0_5));
                    C3().setText(getContext().getResources().getString(R.string.ljk, ym2VarA2.getString(20)));
                    return;
                }
                C3().setTextColor(getContext().getResources().getColor(R.color.f36137vo));
                C3().setText(getContext().getResources().getString(R.string.ljj, ym2VarA2.getString(20)));
                C3().setOnClickListener(new za(ym2VarA2, this, rv1Var));
                md2.f fVar = md2.f.f304023a;
                String string2 = ym2VarA2.getString(1);
                String str = "";
                if (string2 == null) {
                    string2 = "";
                }
                rv1 rv1Var2 = this.I;
                if (rv1Var2 != null && (string = rv1Var2.getString(4)) != null) {
                    str = string;
                }
                fVar.c(string2, str, 3);
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.b19;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0227  */
    @Override // com.tencent.mm.ui.component.UIComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r50) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1129
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p62.gb.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        rg0.j1.d().s(6276, this);
        rg0.j1.d().s(4214, this);
        rg0.j1.d().s(6653, this);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        rv1 rv1Var;
        String string;
        String string2;
        int i18;
        String string3;
        int i19;
        oe2.p1 p1Var;
        boolean z16;
        Bitmap bitmapFa;
        com.tencent.mm.protobuf.g byteString;
        com.tencent.mm.protobuf.g byteString2;
        LinkedList<z35> list;
        String string4;
        oh5.f0 f0Var = null;
        ah0.v.V(new fb(false, this, null));
        String str2 = "";
        if (!(n1Var instanceof g32.u6)) {
            if (!(n1Var instanceof g32.t4)) {
                if ((n1Var instanceof g32.s4) && i16 == 0 && i17 == 0 && (rv1Var = this.I) != null) {
                    F3(rv1Var);
                    return;
                }
                return;
            }
            if (i16 != 0 || i17 != 0) {
                if (i17 != -200211) {
                    tw4.u7.g(getContext(), getActivity().getResources().getString(R.string.f47600e05));
                    return;
                }
                String string5 = str == null || str.length() == 0 ? getActivity().getResources().getString(R.string.f47599e04) : str;
                kotlin.jvm.internal.o.d(string5);
                tw4.u7.g(getContext(), string5);
                return;
            }
            dz0.qa qaVar = (dz0.qa) bv4.n0.c(dz0.qa.class);
            rv1 rv1Var2 = this.I;
            if (rv1Var2 == null || (string = rv1Var2.getString(4)) == null) {
                string = "";
            }
            ((f12.a1) qaVar).cb(string);
            Intent intent = new Intent();
            rv1 rv1Var3 = this.I;
            if (rv1Var3 != null && (string2 = rv1Var3.getString(4)) != null) {
                str2 = string2;
            }
            intent.putExtra("ACTIVITY_RESULT_REMOVE_NOTICE_KEY", str2);
            getActivity().setResult(1000, intent);
            getActivity().finish();
            tw4.u7.h(getContext(), getActivity().getResources().getString(R.string.e06));
            return;
        }
        if (i16 == 0 && i17 == 0) {
            uv1 uv1VarO = ((g32.u6) n1Var).O();
            this.D = uv1VarO;
            boolean zB = kotlin.jvm.internal.o.b(this.G, uv1VarO.getString(4));
            oe2.p1 p1Var2 = oe2.p1.f319052a;
            if (zB) {
                i19 = 8;
                p1Var = p1Var2;
                i18 = 3;
            } else {
                uv1 uv1Var = this.D;
                String string6 = uv1Var != null ? uv1Var.getString(4) : null;
                this.G = string6;
                boolean z17 = string6 == null || string6.length() == 0;
                oh5.g gVar = this.f324781h;
                oh5.g gVar2 = this.f324790t;
                if (z17) {
                    ImageView imageView = (ImageView) ((oh5.n) gVar2).getValue();
                    if (imageView != null) {
                        imageView.setVisibility(8);
                    }
                    ((LinearLayout) ((oh5.n) gVar).getValue()).setPadding(com.tencent.mm.plugin.appbrand.ui.t5.a(getContext(), 32), com.tencent.mm.plugin.appbrand.ui.t5.a(getContext(), 80), com.tencent.mm.plugin.appbrand.ui.t5.a(getContext(), 32), com.tencent.mm.plugin.appbrand.ui.t5.a(getContext(), 40));
                    ViewGroup.LayoutParams layoutParams = D3().getLayoutParams();
                    if (layoutParams != null && (layoutParams instanceof LinearLayout.LayoutParams)) {
                        ((LinearLayout.LayoutParams) layoutParams).topMargin = com.tencent.mm.plugin.appbrand.ui.t5.a(getContext(), 48);
                        D3().setLayoutParams(layoutParams);
                    }
                } else {
                    fj0.d dVarE = p1Var2.e();
                    oe2.z3 z3Var = new oe2.z3(this.G, f40.f119622f);
                    ImageView imageView2 = (ImageView) ((oh5.n) gVar2).getValue();
                    kotlin.jvm.internal.o.f(imageView2, "<get-mCoverImageView>(...)");
                    dVarE.c(z3Var, imageView2, p1Var2.h(oe2.o1.f319037s));
                    ImageView imageView3 = (ImageView) ((oh5.n) gVar2).getValue();
                    if (imageView3 != null) {
                        imageView3.setVisibility(0);
                    }
                    ((LinearLayout) ((oh5.n) gVar).getValue()).setPadding(com.tencent.mm.plugin.appbrand.ui.t5.a(getContext(), 32), com.tencent.mm.plugin.appbrand.ui.t5.a(getContext(), 40), com.tencent.mm.plugin.appbrand.ui.t5.a(getContext(), 32), com.tencent.mm.plugin.appbrand.ui.t5.a(getContext(), 40));
                    ViewGroup.LayoutParams layoutParams2 = D3().getLayoutParams();
                    if (layoutParams2 != null && (layoutParams2 instanceof LinearLayout.LayoutParams)) {
                        ((LinearLayout.LayoutParams) layoutParams2).topMargin = com.tencent.mm.plugin.appbrand.ui.t5.a(getContext(), 40);
                        D3().setLayoutParams(layoutParams2);
                    }
                }
                D3().setVisibility(4);
                i19 = 8;
                p1Var = p1Var2;
                i18 = 3;
                d05.e.launchUI$default(this, null, null, new s9(this, null), 3, null);
            }
            StringBuilder sb6 = new StringBuilder("qrcode url ");
            uv1 uv1Var2 = this.D;
            sb6.append(uv1Var2 != null ? uv1Var2.getString(i18) : null);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveNoticeQRCodeUIC", sb6.toString(), null);
            uv1 uv1Var3 = this.D;
            String string7 = uv1Var3 != null ? uv1Var3.getString(i18) : null;
            if (string7 == null) {
                string7 = "";
            }
            this.E = string7;
            pb pbVar = pb.f325059a;
            uv1 uv1Var4 = this.D;
            ey1 ey1VarB = pbVar.b(uv1Var4 != null ? uv1Var4.getInteger(i19) : 0);
            if (ey1VarB != null) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveNoticeQRCodeUIC", "#setStyleToUI bg_type=" + ey1VarB.getInteger(1) + " bg_sub_type=" + ey1VarB.getString(2) + " fg_color=" + ey1VarB.getString(i18) + " finder_logo_color=" + ey1VarB.getString(4) + " auth_icon_url=" + ey1VarB.getString(5), null);
                this.F = ey1VarB.getInteger(0);
                int integer = ey1VarB.getInteger(1);
                oh5.g gVar3 = this.f324780g;
                if (integer == 0) {
                    String string8 = ey1VarB.getString(2);
                    if (string8 != null) {
                        if (!(string8.length() > 0)) {
                            string8 = null;
                        }
                        if (string8 != null) {
                            try {
                                ((ImageView) ((oh5.n) gVar3).getValue()).setImageBitmap(null);
                                ((ImageView) ((oh5.n) gVar3).getValue()).setBackgroundColor(Color.parseColor(string8));
                            } catch (Exception e16) {
                                com.tencent.mm.sdk.platformtools.m2.e("FinderLiveNoticeQRCodeUIC", e16.toString(), null);
                            }
                        }
                    }
                } else if (integer == 1) {
                    b32.s1 s1Var = this.H;
                    if (s1Var != null) {
                        if (!(s1Var.O0().length() > 0)) {
                            s1Var = null;
                        }
                        if (s1Var != null) {
                            bv4.m mVarC = bv4.n0.c(v52.d5.class);
                            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                            v52.d5.U7((v52.d5) mVarC, s1Var.getAvatarUrl(), (ImageView) ((oh5.n) gVar3).getValue(), null, 4, null);
                        }
                    }
                } else if (integer == 2 && (string4 = ey1VarB.getString(2)) != null) {
                    if (!(string4.length() > 0)) {
                        string4 = null;
                    }
                    if (string4 != null) {
                        fj0.d dVarE2 = p1Var.e();
                        oe2.z3 z3Var2 = new oe2.z3(string4, f40.f119622f);
                        ImageView imageView4 = (ImageView) ((oh5.n) gVar3).getValue();
                        kotlin.jvm.internal.o.f(imageView4, "<get-mContentStyleBg>(...)");
                        dVarE2.c(z3Var2, imageView4, p1Var.h(oe2.o1.f319037s));
                    }
                }
                String string9 = ey1VarB.getString(i18);
                if (string9 != null) {
                    if (!(string9.length() > 0)) {
                        string9 = null;
                    }
                    if (string9 != null) {
                        try {
                            int color = Color.parseColor(string9);
                            ((TextView) ((oh5.n) this.f324782i).getValue()).setTextColor(color);
                            ((TextView) ((oh5.n) this.f324783m).getValue()).setTextColor(color);
                            D3().setTextColor(color);
                            ((TextView) ((oh5.n) this.f324786p).getValue()).setTextColor(color);
                            ((TextView) ((oh5.n) this.f324787q).getValue()).setTextColor(color);
                            ((TextView) ((oh5.n) this.f324792v).getValue()).setTextColor(color);
                            ((TextView) ((oh5.n) this.f324793w).getValue()).setTextColor(color);
                        } catch (Exception e17) {
                            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveNoticeQRCodeUIC", e17.toString(), null);
                        }
                    }
                }
                String string10 = ey1VarB.getString(4);
                if (string10 != null) {
                    if (!(string10.length() > 0)) {
                        string10 = null;
                    }
                    if (string10 != null) {
                        try {
                            ((WeImageView) ((oh5.n) this.f324779f).getValue()).setIconColor(Color.parseColor(string10));
                        } catch (Exception e18) {
                            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveNoticeQRCodeUIC", e18.toString(), null);
                        }
                    }
                }
                String string11 = ey1VarB.getString(5);
                if (string11 != null) {
                    if (!(string11.length() > 0)) {
                        string11 = null;
                    }
                    if (string11 != null) {
                        fj0.d dVarE3 = p1Var.e();
                        oe2.z3 z3Var3 = new oe2.z3(string11, f40.f119622f);
                        ImageView imageView5 = (ImageView) ((oh5.n) this.f324784n).getValue();
                        kotlin.jvm.internal.o.f(imageView5, "<get-mAuthView>(...)");
                        dVarE3.c(z3Var3, imageView5, p1Var.h(oe2.o1.f319037s));
                    }
                }
            }
            uv1 uv1Var5 = this.D;
            if (uv1Var5 == null || (list = uv1Var5.getList(6)) == null) {
                z16 = true;
                bitmapFa = null;
            } else {
                bitmapFa = null;
                for (z35 z35Var : list) {
                    if (z35Var.getList(1).contains(Integer.valueOf(this.F))) {
                        com.tencent.mm.protobuf.g byteString3 = z35Var.getByteString(0);
                        bitmapFa = com.tencent.mm.sdk.platformtools.x.C(byteString3 != null ? byteString3.f181696a : null);
                    }
                }
                z16 = true;
            }
            if (bitmapFa == null) {
                uv1 uv1Var6 = this.D;
                if (!((uv1Var6 == null || (byteString2 = uv1Var6.getByteString(2)) == null || byteString2.f181696a.length != 0) ? false : z16)) {
                    uv1 uv1Var7 = this.D;
                    bitmapFa = com.tencent.mm.sdk.platformtools.x.C((uv1Var7 == null || (byteString = uv1Var7.getByteString(2)) == null) ? null : byteString.g());
                }
            }
            if (bitmapFa == null) {
                uv1 uv1Var8 = this.D;
                if (!com.tencent.mm.sdk.platformtools.x8.K0(uv1Var8 != null ? uv1Var8.getString(i18) : null)) {
                    uv1 uv1Var9 = this.D;
                    String string12 = uv1Var9 != null ? uv1Var9.getString(i18) : null;
                    bitmapFa = string12 == null ? null : ((v80.w1) ((w80.b2) bv4.n0.c(w80.b2.class))).fa(getActivity(), string12, 12, 0);
                }
            }
            if (bitmapFa != null) {
                ((ImageView) ((oh5.n) this.f324788r).getValue()).setImageBitmap(bitmapFa);
                View view = (View) ((oh5.n) this.B).getValue();
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveVisitorNoticeQRCodeUIC", "setQrCodeStyle", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/component/FinderLiveVisitorNoticeQRCodeUIC", "setQrCodeStyle", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                f0Var = oh5.f0.f319900a;
            }
            if (f0Var == null) {
                tw4.u7.i(getActivity(), getActivity().getResources().getString(R.string.e1g), R.raw.icons_filled_close);
            }
        } else {
            i18 = 3;
            tw4.u7.i(getActivity(), getActivity().getResources().getString(R.string.e1g), R.raw.icons_filled_close);
        }
        bv4.m mVarC2 = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        pp2.qa qaVar2 = (pp2.qa) mVarC2;
        yc2.t2 t2Var = yc2.t2.f434543r;
        rv1 rv1Var4 = this.I;
        pp2.qa.fb(qaVar2, t2Var, "", (rv1Var4 == null || (string3 = rv1Var4.getString(i18)) == null) ? "" : string3, null, 8, null);
    }
}
