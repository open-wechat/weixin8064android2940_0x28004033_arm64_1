package com.tencent.mm.plugin.finder.feed.ui.fragment;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.assist.w7;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.component.UIComponentFragment;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import d05.z;
import dz0.w6;
import f12.o2;
import fk2.k2;
import i52.l0;
import i52.w;
import i52.x;
import java.util.HashMap;
import java.util.Set;
import jb0.v;
import js0.m0;
import js0.m7;
import k12.a;
import k12.b;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.l;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import np2.c;
import pp2.f5;
import rg0.j1;
import rj2.p;
import vi2.p4;
import vj2.u;
import w00.e;
import wq4.ic2;
import xp2.d;
import y32.a0;
import zj0.h0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/fragment/FinderProfileCardFragment;", "Lcom/tencent/mm/ui/component/UIComponentFragment;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderProfileCardFragment extends UIComponentFragment {

    /* renamed from: t, reason: collision with root package name */
    public static int f104295t;

    /* renamed from: n, reason: collision with root package name */
    public final x0 f104296n = y0.a(((b3) r3.a(null, 1, null)).plus(p1.f293216c));

    /* renamed from: o, reason: collision with root package name */
    public ic2 f104297o;

    /* renamed from: p, reason: collision with root package name */
    public String f104298p;

    /* renamed from: q, reason: collision with root package name */
    public a0 f104299q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f104300r;

    /* renamed from: s, reason: collision with root package name */
    public final HashMap f104301s;

    static {
        b bVar = b.f285577e;
        q12.b bVarT = a.T(bVar, bVar.m0(), false, 2, null);
        f104295t = bVarT != null ? bVarT.D0().getInteger(6) : 0;
    }

    public FinderProfileCardFragment() {
        y0.a(((b3) r3.a(null, 1, null)).plus(b0.f293133a));
        this.f104298p = "";
        this.f104301s = new HashMap();
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public Set O() {
        return null;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public void T() {
        ie0.a.a("com/tencent/mm/plugin/finder/feed/ui/fragment/FinderProfileCardFragment", "com/tencent/mm/ui/component/UIComponentFragment", "onUserVisibleFocused", "()V", this);
        super.T();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/fragment/FinderProfileCardFragment", "com/tencent/mm/ui/component/UIComponentFragment", "onUserVisibleFocused", "()V");
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public void U() {
        ie0.a.a("com/tencent/mm/plugin/finder/feed/ui/fragment/FinderProfileCardFragment", "com/tencent/mm/ui/component/UIComponentFragment", "onUserVisibleUnFocused", "()V", this);
        super.U();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/fragment/FinderProfileCardFragment", "com/tencent/mm/ui/component/UIComponentFragment", "onUserVisibleUnFocused", "()V");
    }

    public final void W(Context context) {
        o.g(context, "context");
        if (d.f425846a.a("post")) {
            return;
        }
        String str = j1.b().j() + '_' + System.currentTimeMillis();
        k2 k2Var = k2.f230402a;
        k2Var.V(k2Var.i(context, 105, false));
        k2Var.Q(str);
        jz jzVar = context instanceof MMFragmentActivity ? (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        int integer = jzVar != null ? jzVar.J3().getInteger(8) : 0;
        FinderFeedReportObject finderFeedReportObject = k2.f230403b;
        if (finderFeedReportObject != null) {
            finderFeedReportObject.setParentEnterScene(integer);
        }
        k2Var.C(context, false, 105);
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (((p4) zVar.a((AppCompatActivity) context).a(p4.class)).D3(new w(this, context), new x(context))) {
            k2Var.S(str, null);
            if (!((m0) ((h0) n0.c(h0.class))).Ba()) {
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    String str2 = this.f104298p;
                    i1 i1VarIa = ((p) ((e) n0.c(e.class))).Ia(activity, str2, 105);
                    i1VarIa.f198461i = new l0(activity, str2, this);
                    i1VarIa.f198469q = new i52.m0(this, activity, str, str2);
                    i1VarIa.f198453d = i52.n0.f267096d;
                    i1VarIa.u();
                    return;
                }
                return;
            }
            ((o2) ((v) n0.c(v.class))).getClass();
            u.n(105, false);
            ((m7) ((zj0.l0) n0.c(zj0.l0.class))).ya("FinderPersonalProfilePagePostingButton", 105, 0, str, true);
            Intent intent = new Intent();
            intent.putExtra("key_finder_post_router", 2);
            intent.putExtra("key_finder_post_from", 1);
            intent.putExtra("key_finder_post_id", str);
            intent.putExtra("KEY_FINDER_USERNAME_SELF", this.f104298p);
            ((w6) ((f5) n0.c(f5.class))).Me(context, intent, 132, 10);
            intent.putExtra("KEY_FINDER_MJ_PUBLISHER_SHOW_MOVIE_COMPOSING_ENTRANCE", true);
            ((j0) n0.c(j0.class)).ae(context, intent);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x02f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void X() {
        /*
            Method dump skipped, instructions count: 2031
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ui.fragment.FinderProfileCardFragment.X():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Y(boolean r18) {
        /*
            Method dump skipped, instructions count: 408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ui.fragment.FinderProfileCardFragment.Y(boolean):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public int getLayoutId() {
        return R.layout.e6s;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 31121) {
            l.d(this.f104296n, null, null, new i52.a0(this, null), 3, null);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        X();
        if (this.f104297o == null) {
            l.d(this.f104296n, null, null, new i52.a0(this, null), 3, null);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String strE;
        o.g(view, "view");
        super.onViewCreated(view, bundle);
        int i16 = R.id.f40027a85;
        ImageView imageView = (ImageView) q5.b.a(view, R.id.f40027a85);
        if (imageView != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            i16 = R.id.suq;
            RelativeLayout relativeLayout = (RelativeLayout) q5.b.a(view, R.id.suq);
            if (relativeLayout != null) {
                i16 = R.id.sur;
                WeImageView weImageView = (WeImageView) q5.b.a(view, R.id.sur);
                if (weImageView != null) {
                    i16 = R.id.sus;
                    TextView textView = (TextView) q5.b.a(view, R.id.sus);
                    if (textView != null) {
                        i16 = R.id.e7m;
                        LinearLayout linearLayout2 = (LinearLayout) q5.b.a(view, R.id.e7m);
                        if (linearLayout2 != null) {
                            i16 = R.id.e_f;
                            ImageView imageView2 = (ImageView) q5.b.a(view, R.id.e_f);
                            if (imageView2 != null) {
                                i16 = R.id.egm;
                                TextView textView2 = (TextView) q5.b.a(view, R.id.egm);
                                if (textView2 != null) {
                                    i16 = R.id.fuu;
                                    TextView textView3 = (TextView) q5.b.a(view, R.id.fuu);
                                    if (textView3 != null) {
                                        i16 = R.id.t46;
                                        RoundedCornerFrameLayout roundedCornerFrameLayout = (RoundedCornerFrameLayout) q5.b.a(view, R.id.t46);
                                        if (roundedCornerFrameLayout != null) {
                                            i16 = R.id.g28;
                                            WeImageView weImageView2 = (WeImageView) q5.b.a(view, R.id.g28);
                                            if (weImageView2 != null) {
                                                i16 = R.id.g29;
                                                TextView textView4 = (TextView) q5.b.a(view, R.id.g29);
                                                if (textView4 != null) {
                                                    i16 = R.id.g3e;
                                                    TextView textView5 = (TextView) q5.b.a(view, R.id.g3e);
                                                    if (textView5 != null) {
                                                        i16 = R.id.f41685gx2;
                                                        LinearLayout linearLayout3 = (LinearLayout) q5.b.a(view, R.id.f41685gx2);
                                                        if (linearLayout3 != null) {
                                                            i16 = R.id.tdy;
                                                            RelativeLayout relativeLayout2 = (RelativeLayout) q5.b.a(view, R.id.tdy);
                                                            if (relativeLayout2 != null) {
                                                                i16 = R.id.f42030te5;
                                                                WeImageView weImageView3 = (WeImageView) q5.b.a(view, R.id.f42030te5);
                                                                if (weImageView3 != null) {
                                                                    i16 = R.id.ted;
                                                                    TextView textView6 = (TextView) q5.b.a(view, R.id.ted);
                                                                    if (textView6 != null) {
                                                                        i16 = R.id.f42491kc1;
                                                                        TextView textView7 = (TextView) q5.b.a(view, R.id.f42491kc1);
                                                                        if (textView7 != null) {
                                                                            i16 = R.id.tn6;
                                                                            LinearLayout linearLayout4 = (LinearLayout) q5.b.a(view, R.id.tn6);
                                                                            if (linearLayout4 != null) {
                                                                                i16 = R.id.tna;
                                                                                View viewA = q5.b.a(view, R.id.tna);
                                                                                if (viewA != null) {
                                                                                    i16 = R.id.tyy;
                                                                                    RelativeLayout relativeLayout3 = (RelativeLayout) q5.b.a(view, R.id.tyy);
                                                                                    if (relativeLayout3 != null) {
                                                                                        i16 = R.id.tyz;
                                                                                        WeImageView weImageView4 = (WeImageView) q5.b.a(view, R.id.tyz);
                                                                                        if (weImageView4 != null) {
                                                                                            i16 = R.id.f43398tz1;
                                                                                            ImageView imageView3 = (ImageView) q5.b.a(view, R.id.f43398tz1);
                                                                                            if (imageView3 != null) {
                                                                                                i16 = R.id.f43399tz2;
                                                                                                TextView textView8 = (TextView) q5.b.a(view, R.id.f43399tz2);
                                                                                                if (textView8 != null) {
                                                                                                    this.f104299q = new a0(linearLayout, imageView, linearLayout, relativeLayout, weImageView, textView, linearLayout2, imageView2, textView2, textView3, roundedCornerFrameLayout, weImageView2, textView4, textView5, linearLayout3, relativeLayout2, weImageView3, textView6, textView7, linearLayout4, viewA, relativeLayout3, weImageView4, imageView3, textView8);
                                                                                                    oj.o0(textView3.getPaint(), 0.8f);
                                                                                                    a0 a0Var = this.f104299q;
                                                                                                    if (a0Var == null) {
                                                                                                        o.o("binding");
                                                                                                        throw null;
                                                                                                    }
                                                                                                    oj.o0(a0Var.f429077e.getPaint(), 0.8f);
                                                                                                    a0 a0Var2 = this.f104299q;
                                                                                                    if (a0Var2 == null) {
                                                                                                        o.o("binding");
                                                                                                        throw null;
                                                                                                    }
                                                                                                    oj.o0(a0Var2.f429088p.getPaint(), 0.8f);
                                                                                                    Context context = getContext();
                                                                                                    if (context == null || (strE = c.e(context)) == null) {
                                                                                                        strE = "";
                                                                                                    }
                                                                                                    this.f104298p = strE;
                                                                                                    ((f5) n0.c(f5.class)).getClass();
                                                                                                    if (w7.f97164a.b(getContext())) {
                                                                                                        a0 a0Var3 = this.f104299q;
                                                                                                        if (a0Var3 != null) {
                                                                                                            a0Var3.f429075c.setVisibility(0);
                                                                                                            return;
                                                                                                        } else {
                                                                                                            o.o("binding");
                                                                                                            throw null;
                                                                                                        }
                                                                                                    }
                                                                                                    a0 a0Var4 = this.f104299q;
                                                                                                    if (a0Var4 != null) {
                                                                                                        a0Var4.f429075c.setVisibility(8);
                                                                                                        return;
                                                                                                    } else {
                                                                                                        o.o("binding");
                                                                                                        throw null;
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
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i16)));
    }
}
