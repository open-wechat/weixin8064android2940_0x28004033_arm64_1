package ie2;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.gk;
import dz0.d2;
import dz0.pa;
import dz0.w6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import kotlinx.coroutines.q2;
import oe2.o1;
import oe2.p1;
import pp2.f5;
import pp2.v5;
import pp2.w5;
import qb2.fd;
import qb2.nc;
import wq4.ak1;
import wq4.w75;
import y62.nk;
import yc2.q3;
import zd2.v0;

/* loaded from: classes3.dex */
public final class k implements c {

    /* renamed from: a, reason: collision with root package name */
    public View f269537a;

    /* renamed from: b, reason: collision with root package name */
    public TextView f269538b;

    /* renamed from: c, reason: collision with root package name */
    public di5.l f269539c;

    /* renamed from: d, reason: collision with root package name */
    public he2.k f269540d;

    /* renamed from: e, reason: collision with root package name */
    public q2 f269541e;

    @Override // ie2.c
    public void a(he2.k curConfig, di5.l continueAnim) {
        kotlin.jvm.internal.o.g(curConfig, "curConfig");
        kotlin.jvm.internal.o.g(continueAnim, "continueAnim");
        this.f269539c = continueAnim;
        this.f269540d = curConfig;
    }

    @Override // ie2.c
    public Integer b() {
        return Integer.valueOf(R.id.b1u);
    }

    @Override // ie2.c
    public View c(View rootView, fd liveMsg, he2.o0 widget) throws Resources.NotFoundException {
        String strMa;
        nk nkVar;
        kotlin.jvm.internal.o.g(rootView, "rootView");
        kotlin.jvm.internal.o.g(liveMsg, "liveMsg");
        kotlin.jvm.internal.o.g(widget, "widget");
        View viewFindViewById = rootView.findViewById(R.id.f41135er2);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f269537a = viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.b1u);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f269538b = (TextView) viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R.id.f40211b23);
        ImageView imageView = (ImageView) rootView.findViewById(R.id.r5f);
        LiveRoomControllerStore liveRoomControllerStore = nc.F;
        if (liveRoomControllerStore != null && (nkVar = (nk) liveRoomControllerStore.controller(nk.class)) != null) {
            nkVar.f4(7, null);
        }
        TextView textView = this.f269538b;
        if (textView == null) {
            kotlin.jvm.internal.o.o("bulletContentTv");
            throw null;
        }
        textView.setTextColor(rootView.getContext().getResources().getColor(R.color.f36366ab0));
        View view = this.f269537a;
        if (view == null) {
            kotlin.jvm.internal.o.o("bulletContent");
            throw null;
        }
        view.setBackground(a3.f181960a.getResources().getDrawable(R.drawable.a1k));
        oh5.g gVarA = oh5.h.a(new j(rootView));
        Object objB = liveMsg.B();
        ak1 ak1Var = objB instanceof ak1 ? (ak1) objB : null;
        if (ak1Var != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ak1 ak1Var2 = ak1Var;
            ie0.a.d(viewFindViewById3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/bulletcommet/item/LikeRecommendBulletItem", "getView", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;Lcom/tencent/mm/plugin/finder/live/widget/bulletcommet/FinderLiveBulletCommentWidgetNew;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/live/widget/bulletcommet/item/LikeRecommendBulletItem", "getView", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;Lcom/tencent/mm/plugin/finder/live/widget/bulletcommet/FinderLiveBulletCommentWidgetNew;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            oh5.n nVar = (oh5.n) gVarA;
            for (ImageView imageView2 : (ImageView[]) nVar.getValue()) {
                imageView2.setVisibility(8);
            }
            LinkedList list = ak1Var2.getList(0);
            kotlin.jvm.internal.o.f(list, "getFriend_list(...)");
            Collections.reverse(list);
            Context context = rootView.getContext();
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null) {
                Object objHc = ((d2) ((pa) bv4.n0.c(pa.class))).hc(activity, new i(widget, this, ak1Var2, rootView));
                View view2 = this.f269537a;
                if (view2 == null) {
                    kotlin.jvm.internal.o.o("bulletContent");
                    throw null;
                }
                view2.setOnClickListener(new g(this, ak1Var2, objHc));
            }
            LinkedList list2 = ak1Var2.getList(0);
            kotlin.jvm.internal.o.f(list2, "getFriend_list(...)");
            List listJ0 = ph5.n0.J0(list2, 3);
            int i16 = 0;
            for (Object obj : listJ0) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                w75 w75Var = (w75) obj;
                ImageView imageView3 = ((ImageView[]) nVar.getValue())[i16];
                imageView3.setVisibility(0);
                String string = w75Var.getString(0);
                if (string == null || string.length() == 0) {
                    x05.a.a(imageView3, w75Var.getString(1));
                } else {
                    p1 p1Var = p1.f319052a;
                    p1Var.l().c(new oe2.w(w75Var.getString(0), f40.X), imageView3, p1Var.h(o1.f319033o));
                }
                i16 = i17;
            }
            w75 w75Var2 = (w75) ph5.n0.i0(listJ0);
            if (w75Var2 != null) {
                f5 f5Var = (f5) bv4.n0.c(f5.class);
                String string2 = w75Var2.getString(1);
                String string3 = w75Var2.getString(2);
                ((w6) f5Var).getClass();
                strMa = ((d2) ((pa) bv4.n0.c(pa.class))).ma(string2, string3, false);
            } else {
                strMa = "";
            }
            String str = strMa;
            bv4.m mVarC = bv4.n0.c(pa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pa paVar = (pa) mVarC;
            Context context2 = rootView.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            TextView textView2 = this.f269538b;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("bulletContentTv");
                throw null;
            }
            TextPaint paint = textView2.getPaint();
            kotlin.jvm.internal.o.f(paint, "getPaint(...)");
            String string4 = pa.Ub(paVar, context2, paint, str, 0, 8, null).toString();
            String string5 = ak1Var2.getString(1);
            if (!(string5 == null || string5.length() == 0) || ak1Var2.getList(0).size() > 1) {
                String string6 = ak1Var2.getString(1);
                if (!(!(string6 == null || string6.length() == 0))) {
                    string6 = null;
                }
                if (string6 == null) {
                    View view3 = this.f269537a;
                    if (view3 == null) {
                        kotlin.jvm.internal.o.o("bulletContent");
                        throw null;
                    }
                    string6 = view3.getContext().getString(R.string.njp, Integer.valueOf(ak1Var2.getList(0).size()));
                }
                kotlin.jvm.internal.o.d(string6);
                TextView textView3 = this.f269538b;
                if (textView3 == null) {
                    kotlin.jvm.internal.o.o("bulletContentTv");
                    throw null;
                }
                textView3.setText(string4 + ' ' + string6);
            } else {
                TextView textView4 = this.f269538b;
                if (textView4 == null) {
                    kotlin.jvm.internal.o.o("bulletContentTv");
                    throw null;
                }
                textView4.setText(String.valueOf(string4));
            }
            e(1, ak1Var2.getList(0).size());
            TextView textView5 = this.f269538b;
            if (textView5 == null) {
                kotlin.jvm.internal.o.o("bulletContentTv");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams = textView5.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMargins(he2.c0.f260769c, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            }
            View view4 = this.f269537a;
            if (view4 == null) {
                kotlin.jvm.internal.o.o("bulletContent");
                throw null;
            }
            view4.setBackgroundDrawable(view4.getContext().getDrawable(R.drawable.cs8));
            imageView.setVisibility(0);
            v0 v0Var = (v0) nc.f334681a.i(v0.class);
            FinderObject finderObject = v0Var != null ? v0Var.f444180m : null;
            w5 w5Var = (w5) bv4.n0.c(w5.class);
            v5 v5Var = new v5();
            v5Var.f329607h = finderObject;
            Drawable drawableE = gk.e(imageView.getContext(), R.raw.finder_live_heart, is4.a.d(imageView.getContext(), R.color.f35393an));
            kotlin.jvm.internal.o.f(drawableE, "getColorDrawable(...)");
            ((jk2.m0) w5Var).ob(imageView, v5Var, drawableE);
        }
        return rootView;
    }

    public final void e(int i16, int i17) {
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC;
        q3 q3Var = q3.F2;
        lf0.g gVar = new lf0.g();
        gVar.o("type", i16);
        gVar.o("friend_like_cnt", i17);
        yc2.p0.Ma(p0Var, q3Var, gVar.toString(), 0L, null, null, null, null, null, 252, null);
    }

    @Override // ie2.c
    public int getLayoutId() {
        return R.layout.f44952ba5;
    }
}
