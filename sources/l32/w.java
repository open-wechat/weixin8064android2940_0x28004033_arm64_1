package l32;

import android.app.Activity;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import b32.g1;
import b32.s1;
import bv4.n0;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.h8;
import com.tencent.mm.plugin.finder.assist.w2;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.view.rj;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.nk;
import j42.a1;
import j42.o0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import nt0.kc;
import oe2.o1;
import oe2.p1;
import oe2.z3;
import ph5.b1;
import pp2.f5;
import pp2.la;
import qo4.w1;
import wq4.al2;
import wq4.om2;
import wq4.ss0;

/* loaded from: classes2.dex */
public final class w extends UIComponent {
    public String A;
    public int B;
    public long C;
    public final ViewOutlineProvider D;
    public final w1 E;
    public final u F;

    /* renamed from: d, reason: collision with root package name */
    public ss0 f295591d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f295592e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f295593f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f295594g;

    /* renamed from: h, reason: collision with root package name */
    public View f295595h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f295596i;

    /* renamed from: m, reason: collision with root package name */
    public AppBarLayout f295597m;

    /* renamed from: n, reason: collision with root package name */
    public FrameLayout f295598n;

    /* renamed from: o, reason: collision with root package name */
    public View f295599o;

    /* renamed from: p, reason: collision with root package name */
    public View f295600p;

    /* renamed from: q, reason: collision with root package name */
    public View f295601q;

    /* renamed from: r, reason: collision with root package name */
    public View f295602r;

    /* renamed from: s, reason: collision with root package name */
    public View f295603s;

    /* renamed from: t, reason: collision with root package name */
    public View f295604t;

    /* renamed from: u, reason: collision with root package name */
    public View f295605u;

    /* renamed from: v, reason: collision with root package name */
    public TextView f295606v;

    /* renamed from: w, reason: collision with root package name */
    public String f295607w;

    /* renamed from: x, reason: collision with root package name */
    public ImageView f295608x;

    /* renamed from: y, reason: collision with root package name */
    public String f295609y;

    /* renamed from: z, reason: collision with root package name */
    public String f295610z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.D = new b();
        ((com.tencent.mm.pluginsdk.forward.m) ((w1) n0.c(w1.class))).getClass();
        this.E = new com.tencent.mm.pluginsdk.forward.m();
        this.F = new u(this, getActivity());
    }

    public static final om2 B3(w wVar) {
        ss0 ss0Var = wVar.f295591d;
        if (ss0Var == null) {
            return null;
        }
        int a16 = 0;
        int intExtra = wVar.getIntent().getIntExtra("collection_ref_comment_scene", 0);
        om2 om2Var = new om2();
        om2Var.set(0, Long.valueOf(ss0Var.getLong(0)));
        om2Var.set(1, ss0Var.getString(1));
        om2Var.set(2, ss0Var.getString(2));
        om2Var.set(3, ss0Var.getString(3));
        om2Var.set(4, Integer.valueOf(ss0Var.getInteger(4)));
        om2Var.set(5, Integer.valueOf(ss0Var.getInteger(21)));
        String str = wVar.f295607w;
        if (str == null) {
            kotlin.jvm.internal.o.o("authorUsername");
            throw null;
        }
        om2Var.set(8, str);
        String str2 = wVar.f295609y;
        if (str2 == null) {
            kotlin.jvm.internal.o.o("nickname");
            throw null;
        }
        om2Var.set(9, str2);
        String str3 = wVar.f295610z;
        if (str3 == null) {
            kotlin.jvm.internal.o.o("avatarUrl");
            throw null;
        }
        om2Var.set(10, str3);
        String str4 = wVar.A;
        if (str4 == null) {
            kotlin.jvm.internal.o.o("authIconUrl");
            throw null;
        }
        om2Var.set(11, str4);
        om2Var.set(12, Integer.valueOf(wVar.B));
        if (intExtra >= 0) {
            a16 = intExtra;
        } else {
            Activity context = wVar.getContext();
            MMFinderUI mMFinderUI = context instanceof MMFinderUI ? (MMFinderUI) context : null;
            if (mMFinderUI != null) {
                a16 = mMFinderUI.getA();
            }
        }
        om2Var.set(13, Integer.valueOf(a16));
        return om2Var;
    }

    public static /* synthetic */ Map D3(w wVar, String str, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = null;
        }
        return wVar.C3(str);
    }

    public final Map C3(String str) {
        int intExtra = getIntent().getIntExtra("collection_ref_comment_scene", 0);
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        if (jzVar == null) {
            return null;
        }
        al2 al2VarJ3 = jzVar.J3();
        qh5.m mVar = new qh5.m();
        mVar.put("finder_tab_context_id", al2VarJ3.getString(2));
        mVar.put("finder_context_id", al2VarJ3.getString(1));
        mVar.put("comment_scene", Integer.valueOf(al2VarJ3.getInteger(5)));
        ss0 ss0Var = this.f295591d;
        mVar.put("collection_id", ah0.v.t(ss0Var != null ? ss0Var.getLong(0) : 0L));
        ss0 ss0Var2 = this.f295591d;
        mVar.put("collection_feed_num", ss0Var2 != null ? Integer.valueOf(ss0Var2.getInteger(4)) : null);
        String str2 = this.f295607w;
        if (str2 == null) {
            kotlin.jvm.internal.o.o("authorUsername");
            throw null;
        }
        mVar.put("author_finder_username", str2);
        mVar.put("is_intelligent_collection", Integer.valueOf(j42.p.b(this.f295591d) ? 1 : 0));
        mVar.put("stay_time", Long.valueOf(System.currentTimeMillis() - this.C));
        mVar.put("ref_commentscene", Integer.valueOf(intExtra));
        if (str != null) {
            mVar.put("avatar_finder_username", str);
        }
        return b1.b(mVar);
    }

    public final void E3() {
        ss0 ss0Var = this.f295591d;
        if (ss0Var != null) {
            ImageView imageView = this.f295592e;
            if (imageView == null) {
                kotlin.jvm.internal.o.o("coverIv");
                throw null;
            }
            imageView.setOutlineProvider(this.D);
            ImageView imageView2 = this.f295592e;
            if (imageView2 == null) {
                kotlin.jvm.internal.o.o("coverIv");
                throw null;
            }
            imageView2.setClipToOutline(true);
            String string = ss0Var.getString(3);
            if (string == null || string.length() == 0) {
                ImageView imageView3 = this.f295592e;
                if (imageView3 == null) {
                    kotlin.jvm.internal.o.o("coverIv");
                    throw null;
                }
                imageView3.setImageResource(R.color.BW_0_Alpha_0_1);
            } else {
                p1 p1Var = p1.f319052a;
                fj0.d dVarE = p1Var.e();
                z3 z3Var = new z3(ss0Var.getString(3), f40.f119622f);
                ImageView imageView4 = this.f295592e;
                if (imageView4 == null) {
                    kotlin.jvm.internal.o.o("coverIv");
                    throw null;
                }
                dVarE.c(z3Var, imageView4, p1Var.h(o1.f319035q));
            }
            TextView textView = this.f295596i;
            if (textView == null) {
                kotlin.jvm.internal.o.o("collectionBarTitle");
                throw null;
            }
            textView.setText(ss0Var.getString(1));
            TextView textView2 = this.f295593f;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("titleTv");
                throw null;
            }
            textView2.setText(ss0Var.getString(1));
            long jF = kc.f(ss0Var.getInteger(7));
            String strM = w2.m(getContext(), ss0Var.getInteger(7) * 1000, Boolean.TRUE);
            String string2 = getContext().getString(R.string.ets);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            if (jF < 31536000) {
                strM = strM + string2;
            }
            String string3 = getContext().getString(R.string.etl, Integer.valueOf(ss0Var.getInteger(4)));
            kotlin.jvm.internal.o.f(string3, "getString(...)");
            String string4 = getContext().getString(R.string.etm, strM);
            kotlin.jvm.internal.o.f(string4, "getString(...)");
            kotlin.jvm.internal.o.d(strM);
            if (strM.length() > 0) {
                String str = string3 + ' ' + string4;
                int dimension = nk.b(getContext()).x - ((int) getContext().getResources().getDimension(R.dimen.am7));
                int length = str.length();
                TextView textView3 = this.f295594g;
                if (textView3 == null) {
                    kotlin.jvm.internal.o.o("feedCountTv");
                    throw null;
                }
                StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(str, 0, length, textView3.getPaint(), dimension).setIncludePad(false).build();
                kotlin.jvm.internal.o.f(staticLayoutBuild, "build(...)");
                if (staticLayoutBuild.getLineCount() <= 1) {
                    TextView textView4 = this.f295594g;
                    if (textView4 == null) {
                        kotlin.jvm.internal.o.o("feedCountTv");
                        throw null;
                    }
                    textView4.setText(str);
                } else {
                    TextView textView5 = this.f295594g;
                    if (textView5 == null) {
                        kotlin.jvm.internal.o.o("feedCountTv");
                        throw null;
                    }
                    String strK = a1.k(textView5, getContext(), dimension, string3, 1);
                    TextView textView6 = this.f295594g;
                    if (textView6 == null) {
                        kotlin.jvm.internal.o.o("feedCountTv");
                        throw null;
                    }
                    String str2 = strK + '\n' + a1.k(textView6, getContext(), dimension, strM, 1);
                    TextView textView7 = this.f295594g;
                    if (textView7 == null) {
                        kotlin.jvm.internal.o.o("feedCountTv");
                        throw null;
                    }
                    textView7.setText(str2);
                }
            } else {
                TextView textView8 = this.f295594g;
                if (textView8 == null) {
                    kotlin.jvm.internal.o.o("feedCountTv");
                    throw null;
                }
                textView8.setText(string3);
            }
            if (ss0Var.getInteger(21) == 23 || ss0Var.getInteger(21) == 24) {
                View view = this.f295604t;
                if (view == null) {
                    kotlin.jvm.internal.o.o("smartDescContainer");
                    throw null;
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/collection/FinderCollectionHeaderUIC", "updateViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/collection/FinderCollectionHeaderUIC", "updateViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            View view2 = this.f295604t;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("smartDescContainer");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/collection/FinderCollectionHeaderUIC", "updateViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/collection/FinderCollectionHeaderUIC", "updateViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        String stringExtra;
        String stringExtra2;
        String stringExtra3;
        FinderAuthInfo finderAuthInfo;
        FinderAuthInfo finderAuthInfo2;
        this.C = System.currentTimeMillis();
        try {
            com.tencent.mm.protobuf.f from = new ss0().parseFrom(getContext().getIntent().getByteArrayExtra("collection_info"));
            this.f295591d = from instanceof ss0 ? (ss0) from : null;
        } catch (IOException e16) {
            m2.e("Finder.FinderCollectionHeaderUIC", "parse error with exception:" + e16, null);
        }
        Object[] objArr = new Object[1];
        ss0 ss0Var = this.f295591d;
        objArr[0] = ah0.v.t(ss0Var != null ? ss0Var.getLong(0) : 0L);
        m2.j("Finder.FinderCollectionHeaderUIC", "collectionTopicId %s", objArr);
        String stringExtra4 = getContext().getIntent().getStringExtra("collection_author_username");
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        this.f295607w = stringExtra4;
        b32.g gVar = b32.h.f11556a;
        s1 s1VarB = gVar.b(stringExtra4);
        if (s1VarB != null) {
            stringExtra = s1VarB.G0();
        } else {
            stringExtra = getIntent().getStringExtra("collection_nickname");
            if (stringExtra == null) {
                stringExtra = "";
            }
        }
        this.f295609y = stringExtra;
        if (s1VarB != null) {
            stringExtra2 = s1VarB.getAvatarUrl();
        } else {
            stringExtra2 = getIntent().getStringExtra("collection_avatar_url");
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
        }
        this.f295610z = stringExtra2;
        if (s1VarB == null || (finderAuthInfo2 = s1VarB.field_authInfo) == null || (stringExtra3 = finderAuthInfo2.getAuthIconUrl()) == null) {
            stringExtra3 = getIntent().getStringExtra("collection_authicon_url");
        }
        this.A = stringExtra3 != null ? stringExtra3 : "";
        this.B = (s1VarB == null || (finderAuthInfo = s1VarB.field_authInfo) == null) ? getIntent().getIntExtra("collection_authicon_type", 0) : finderAuthInfo.getAuthIconType();
        View viewFindViewById = getRootView().findViewById(R.id.f39287hd);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f295596i = (TextView) viewFindViewById;
        View viewFindViewById2 = getRootView().findViewById(R.id.smg);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f295595h = viewFindViewById2;
        View viewFindViewById3 = getRootView().findViewById(R.id.f39970a25);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f295597m = (AppBarLayout) viewFindViewById3;
        View viewFindViewById4 = getActivity().findViewById(R.id.f40471sm0);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f295598n = (FrameLayout) viewFindViewById4;
        View viewFindViewById5 = getActivity().findViewById(R.id.smf);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f295599o = viewFindViewById5;
        View viewFindViewById6 = getActivity().findViewById(R.id.sm8);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f295600p = viewFindViewById6;
        View viewFindViewById7 = getActivity().findViewById(R.id.sls);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f295601q = viewFindViewById7;
        View viewFindViewById8 = getRootView().findViewById(R.id.sma);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f295602r = viewFindViewById8;
        View viewFindViewById9 = getRootView().findViewById(R.id.slw);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f295603s = viewFindViewById9;
        View view = this.f295601q;
        if (view == null) {
            kotlin.jvm.internal.o.o("backBtn");
            throw null;
        }
        view.setOnClickListener(new e(this));
        AppCompatActivity activity = getActivity();
        MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
        if (mMActivity != null) {
            j42.h.d(mMActivity, false);
        }
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity2 = (MMActivity) activity2;
        View view2 = this.f295599o;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("titleContainer");
            throw null;
        }
        FrameLayout frameLayout = this.f295598n;
        if (frameLayout == null) {
            kotlin.jvm.internal.o.o("headerBgLayout");
            throw null;
        }
        j42.s.b(mMActivity2, view2, frameLayout);
        View viewFindViewById10 = getRootView().findViewById(R.id.slv);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        this.f295592e = (ImageView) viewFindViewById10;
        View viewFindViewById11 = getRootView().findViewById(R.id.sme);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        this.f295593f = (TextView) viewFindViewById11;
        View viewFindViewById12 = getRootView().findViewById(R.id.slq);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        this.f295605u = viewFindViewById12;
        View viewFindViewById13 = getRootView().findViewById(R.id.slr);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        this.f295606v = (TextView) viewFindViewById13;
        View viewFindViewById14 = getRootView().findViewById(R.id.slx);
        kotlin.jvm.internal.o.f(viewFindViewById14, "findViewById(...)");
        this.f295594g = (TextView) viewFindViewById14;
        View viewFindViewById15 = getRootView().findViewById(R.id.smd);
        kotlin.jvm.internal.o.f(viewFindViewById15, "findViewById(...)");
        this.f295604t = viewFindViewById15;
        View viewFindViewById16 = getRootView().findViewById(R.id.slp);
        kotlin.jvm.internal.o.f(viewFindViewById16, "findViewById(...)");
        this.f295608x = (ImageView) viewFindViewById16;
        View view3 = this.f295599o;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("titleContainer");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view3, arrayList.toArray(), "com/tencent/mm/plugin/finder/collection/FinderCollectionHeaderUIC", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/collection/FinderCollectionHeaderUIC", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        FrameLayout frameLayout2 = this.f295598n;
        if (frameLayout2 == null) {
            kotlin.jvm.internal.o.o("headerBgLayout");
            throw null;
        }
        frameLayout2.setVisibility(0);
        AppBarLayout appBarLayout = this.f295597m;
        if (appBarLayout == null) {
            kotlin.jvm.internal.o.o("appBarLayout");
            throw null;
        }
        a aVar = new a(this);
        AppBarLayout appBarLayout2 = this.f295597m;
        if (appBarLayout2 == null) {
            kotlin.jvm.internal.o.o("appBarLayout");
            throw null;
        }
        aVar.a(appBarLayout2, 0);
        appBarLayout.a(aVar);
        if (this.f295591d != null) {
            E3();
        }
        View view4 = this.f295600p;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("moreBtn");
            throw null;
        }
        view4.setOnClickListener(new f(this));
        h12.f fVar = h12.f.f257991a;
        View view5 = this.f295602r;
        if (view5 == null) {
            kotlin.jvm.internal.o.o("shareBtn");
            throw null;
        }
        h12.f.i(fVar, view5, true, false, 2, null);
        View view6 = this.f295602r;
        if (view6 == null) {
            kotlin.jvm.internal.o.o("shareBtn");
            throw null;
        }
        view6.setOnClickListener(new g(this));
        View view7 = this.f295603s;
        if (view7 == null) {
            kotlin.jvm.internal.o.o("favBtn");
            throw null;
        }
        h12.f.i(fVar, view7, true, false, 2, null);
        View view8 = this.f295603s;
        if (view8 == null) {
            kotlin.jvm.internal.o.o("favBtn");
            throw null;
        }
        view8.setOnClickListener(new h(this));
        View view9 = this.f295600p;
        if (view9 == null) {
            kotlin.jvm.internal.o.o("moreBtn");
            throw null;
        }
        o0.e(view9, "collection_list_menu_button", 0, 0, false, false, null, new i(this), 62, null);
        View view10 = this.f295602r;
        if (view10 == null) {
            kotlin.jvm.internal.o.o("shareBtn");
            throw null;
        }
        o0.e(view10, "collection_list_share", 0, 0, false, false, null, new j(this), 62, null);
        View view11 = this.f295603s;
        if (view11 == null) {
            kotlin.jvm.internal.o.o("favBtn");
            throw null;
        }
        o0.e(view11, "collection_list_fav", 0, 0, false, false, null, new k(this), 62, null);
        View view12 = this.f295604t;
        if (view12 == null) {
            kotlin.jvm.internal.o.o("smartDescContainer");
            throw null;
        }
        view12.setOnClickListener(new c(this));
        String str = this.f295607w;
        if (str == null) {
            kotlin.jvm.internal.o.o("authorUsername");
            throw null;
        }
        if (str.length() > 0) {
            View view13 = this.f295605u;
            if (view13 == null) {
                kotlin.jvm.internal.o.o("authorContainer");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view13, arrayList2.toArray(), "com/tencent/mm/plugin/finder/collection/FinderCollectionHeaderUIC", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view13.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view13, "com/tencent/mm/plugin/finder/collection/FinderCollectionHeaderUIC", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            String str2 = this.f295607w;
            if (str2 == null) {
                kotlin.jvm.internal.o.o("authorUsername");
                throw null;
            }
            s1 s1VarB2 = gVar.b(str2);
            String str3 = this.f295609y;
            if (str3 == null) {
                kotlin.jvm.internal.o.o("nickname");
                throw null;
            }
            SpannableString spannableString = new SpannableString(str3);
            String str4 = this.f295609y;
            if (str4 == null) {
                kotlin.jvm.internal.o.o("nickname");
                throw null;
            }
            rj rjVar = new rj(str4, getContext().getResources().getColor(R.color.f35365a5), getContext().getResources().getColor(R.color.Link_Alpha_0_6), false, false, new d(this), 16, null);
            String str5 = this.f295609y;
            if (str5 == null) {
                kotlin.jvm.internal.o.o("nickname");
                throw null;
            }
            spannableString.setSpan(rjVar, 0, str5.length(), 17);
            TextView textView = this.f295606v;
            if (textView == null) {
                kotlin.jvm.internal.o.o("authorTv");
                throw null;
            }
            textView.setText(spannableString);
            TextView textView2 = this.f295606v;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("authorTv");
                throw null;
            }
            textView2.setOnTouchListener(new h8(spannableString, textView2));
            ((f5) n0.c(f5.class)).getClass();
            g1 g1Var = g1.f11555a;
            ImageView imageView = this.f295608x;
            if (imageView == null) {
                kotlin.jvm.internal.o.o("authIcon");
                throw null;
            }
            la.a(g1Var, imageView, s1VarB2 != null ? s1VarB2.field_authInfo : null, 0, 4, null);
        } else {
            View view14 = this.f295605u;
            if (view14 == null) {
                kotlin.jvm.internal.o.o("authorContainer");
                throw null;
            }
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view14, arrayList3.toArray(), "com/tencent/mm/plugin/finder/collection/FinderCollectionHeaderUIC", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view14.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view14, "com/tencent/mm/plugin/finder/collection/FinderCollectionHeaderUIC", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.E.getClass();
        this.F.n();
        kq1.a aVar2 = (kq1.a) ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).Ld(getActivity(), qq1.c.FinderCollectionUI);
        aVar2.sd(getActivity(), qq1.a.Finder);
        aVar2.xd(getActivity(), 44, 1, false);
        aVar2.Xd(getActivity(), C3(null));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        this.F.getClass();
        this.E.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.D = new b();
        ((com.tencent.mm.pluginsdk.forward.m) ((w1) n0.c(w1.class))).getClass();
        this.E = new com.tencent.mm.pluginsdk.forward.m();
        this.F = new u(this, getActivity());
    }
}
