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
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.gk;
import dz0.d2;
import dz0.pa;
import java.util.ArrayList;
import java.util.Collections;
import kotlinx.coroutines.q2;
import md2.j4;
import pp2.v5;
import pp2.w5;
import qb2.fd;
import qb2.nc;
import wq4.od1;
import yc2.q3;
import zd2.v0;

/* loaded from: classes3.dex */
public final class b0 implements c {

    /* renamed from: a, reason: collision with root package name */
    public View f269500a;

    /* renamed from: b, reason: collision with root package name */
    public TextView f269501b;

    /* renamed from: c, reason: collision with root package name */
    public di5.l f269502c;

    /* renamed from: d, reason: collision with root package name */
    public he2.k f269503d;

    /* renamed from: e, reason: collision with root package name */
    public q2 f269504e;

    @Override // ie2.c
    public void a(he2.k curConfig, di5.l continueAnim) {
        kotlin.jvm.internal.o.g(curConfig, "curConfig");
        kotlin.jvm.internal.o.g(continueAnim, "continueAnim");
        this.f269502c = continueAnim;
        this.f269503d = curConfig;
    }

    @Override // ie2.c
    public Integer b() {
        return Integer.valueOf(R.id.b1u);
    }

    @Override // ie2.c
    public View c(View rootView, fd liveMsg, he2.o0 widget) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        kotlin.jvm.internal.o.g(liveMsg, "liveMsg");
        kotlin.jvm.internal.o.g(widget, "widget");
        View viewFindViewById = rootView.findViewById(R.id.f41135er2);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f269500a = viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.b1u);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f269501b = (TextView) viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R.id.f40211b23);
        ImageView imageView = (ImageView) rootView.findViewById(R.id.r5f);
        e(1, 1);
        TextView textView = this.f269501b;
        if (textView == null) {
            kotlin.jvm.internal.o.o("bulletContentTv");
            throw null;
        }
        textView.setTextColor(rootView.getContext().getResources().getColor(R.color.f36366ab0));
        View view = this.f269500a;
        if (view == null) {
            kotlin.jvm.internal.o.o("bulletContent");
            throw null;
        }
        view.setBackground(a3.f181960a.getResources().getDrawable(R.drawable.a1k));
        ImageView imageView2 = (ImageView) rootView.findViewById(R.id.f40208b20);
        Object objB = liveMsg.B();
        od1 od1Var = objB instanceof od1 ? (od1) objB : null;
        if (od1Var != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            od1 od1Var2 = od1Var;
            ie0.a.d(viewFindViewById3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/bulletcommet/item/LiveLikeRealTimeBulletItem", "getView", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;Lcom/tencent/mm/plugin/finder/live/widget/bulletcommet/FinderLiveBulletCommentWidgetNew;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/live/widget/bulletcommet/item/LiveLikeRealTimeBulletItem", "getView", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;Lcom/tencent/mm/plugin/finder/live/widget/bulletcommet/FinderLiveBulletCommentWidgetNew;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            imageView2.setVisibility(0);
            imageView.setVisibility(0);
            x05.a.a(imageView2, od1Var2.getString(0));
            kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
            h0Var.f292782d = j4.f304079a.p(od1Var2.getString(0), null, false);
            bv4.m mVarC = bv4.n0.c(pa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pa paVar = (pa) mVarC;
            Context context = rootView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            TextView textView2 = this.f269501b;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("bulletContentTv");
                throw null;
            }
            TextPaint paint = textView2.getPaint();
            kotlin.jvm.internal.o.f(paint, "getPaint(...)");
            String string = pa.Ub(paVar, context, paint, (CharSequence) h0Var.f292782d, 0, 8, null).toString();
            h0Var.f292782d = string;
            TextView textView3 = this.f269501b;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("bulletContentTv");
                throw null;
            }
            textView3.setText(string);
            Context context2 = rootView.getContext();
            Activity activity = context2 instanceof Activity ? (Activity) context2 : null;
            if (activity != null) {
                Object objHc = ((d2) ((pa) bv4.n0.c(pa.class))).hc(activity, new a0(widget, this, rootView));
                View view2 = this.f269500a;
                if (view2 == null) {
                    kotlin.jvm.internal.o.o("bulletContent");
                    throw null;
                }
                view2.setOnClickListener(new y(this, objHc, od1Var2, h0Var));
            }
            TextView textView4 = this.f269501b;
            if (textView4 == null) {
                kotlin.jvm.internal.o.o("bulletContentTv");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams = textView4.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                int i16 = he2.c0.f260768b;
                marginLayoutParams.setMargins(he2.c0.f260769c, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            }
            View view3 = this.f269500a;
            if (view3 == null) {
                kotlin.jvm.internal.o.o("bulletContent");
                throw null;
            }
            if (view3 == null) {
                kotlin.jvm.internal.o.o("bulletContent");
                throw null;
            }
            view3.setBackgroundDrawable(view3.getContext().getDrawable(R.drawable.cs8));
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
