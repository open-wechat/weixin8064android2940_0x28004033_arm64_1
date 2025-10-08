package ie2;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.pa;
import md2.k4;
import qb2.fd;
import qb2.nc;
import wq4.th1;

/* loaded from: classes3.dex */
public final class h0 implements c {

    /* renamed from: a, reason: collision with root package name */
    public View f269528a;

    /* renamed from: b, reason: collision with root package name */
    public TextView f269529b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f269530c = oh5.h.a(new g0(this));

    @Override // ie2.c
    public Integer b() {
        return Integer.valueOf(R.id.b1u);
    }

    @Override // ie2.c
    public View c(View rootView, fd liveMsg, he2.o0 widget) {
        String nickname;
        int width;
        FinderContact finderContact;
        kotlin.jvm.internal.o.g(rootView, "rootView");
        kotlin.jvm.internal.o.g(liveMsg, "liveMsg");
        kotlin.jvm.internal.o.g(widget, "widget");
        View viewFindViewById = rootView.findViewById(R.id.f41135er2);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f269528a = viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.b1u);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f269529b = (TextView) viewFindViewById2;
        bv4.m mVarC = bv4.n0.c(pa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pa paVar = (pa) mVarC;
        TextView textView = this.f269529b;
        if (textView == null) {
            kotlin.jvm.internal.o.o("bulletContentTv");
            throw null;
        }
        Context context = textView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        TextView textView2 = this.f269529b;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("bulletContentTv");
            throw null;
        }
        TextPaint paint = textView2.getPaint();
        kotlin.jvm.internal.o.f(paint, "getPaint(...)");
        th1 th1VarP = liveMsg.p();
        if (th1VarP == null || (finderContact = (FinderContact) th1VarP.getCustom(0)) == null || (nickname = finderContact.getNickname()) == null) {
            nickname = "";
        }
        CharSequence charSequenceUb = pa.Ub(paVar, context, paint, new SpannableString(nickname), 0, 8, null);
        StringBuilder sb6 = new StringBuilder(" ");
        View view = this.f269528a;
        if (view == null) {
            kotlin.jvm.internal.o.o("bulletContent");
            throw null;
        }
        sb6.append(view.getContext().getString(R.string.ehh, charSequenceUb));
        String string = sb6.toString();
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        View view2 = this.f269528a;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("bulletContent");
            throw null;
        }
        Context context2 = view2.getContext();
        ((w90.e) xVar).getClass();
        com.tencent.mm.pluginsdk.ui.span.d0 d0Var = new com.tencent.mm.pluginsdk.ui.span.d0(com.tencent.mm.pluginsdk.ui.span.a0.i(context2, string));
        TextView textView3 = this.f269529b;
        if (textView3 == null) {
            kotlin.jvm.internal.o.o("bulletContentTv");
            throw null;
        }
        nc ncVar = nc.f334681a;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
        if (k0Var != null) {
            k0Var.getViewScope();
        }
        Bitmap bitmap = (Bitmap) nc.f334710v.get("16_white");
        if (bitmap != null) {
            Context context3 = textView3.getContext();
            kotlin.jvm.internal.o.f(context3, "getContext(...)");
            int iE = e();
            BitmapDrawable bitmapDrawable = new BitmapDrawable(context3.getResources(), bitmap);
            try {
                width = (int) ((iE * bitmap.getWidth()) / bitmap.getHeight());
            } catch (Exception e16) {
                m2.e("ShoppingUtil", "buildImageSpan " + e16.getMessage(), null);
                width = iE * 2;
            }
            bitmapDrawable.setBounds(0, 0, width, iE);
            d0Var.b(new y45.n(bitmapDrawable, 1), 0, 1, 33);
        } else {
            d0Var.b((y45.n) ((oh5.n) this.f269530c).getValue(), 0, 1, 33);
        }
        TextView textView4 = this.f269529b;
        if (textView4 == null) {
            kotlin.jvm.internal.o.o("bulletContentTv");
            throw null;
        }
        ViewParent parent = textView4.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            int i16 = he2.c0.f260768b;
            viewGroup.setPadding(he2.c0.f260769c, viewGroup.getPaddingTop(), viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
        }
        TextView textView5 = this.f269529b;
        if (textView5 == null) {
            kotlin.jvm.internal.o.o("bulletContentTv");
            throw null;
        }
        textView5.setText(d0Var);
        TextView textView6 = this.f269529b;
        if (textView6 == null) {
            kotlin.jvm.internal.o.o("bulletContentTv");
            throw null;
        }
        textView6.setTextColor(rootView.getContext().getResources().getColor(R.color.f36366ab0));
        View view3 = this.f269528a;
        if (view3 != null) {
            view3.setBackground(a3.f181960a.getResources().getDrawable(R.drawable.f38568j9));
            return rootView;
        }
        kotlin.jvm.internal.o.o("bulletContent");
        throw null;
    }

    public final int e() {
        if (k4.f304092a.A1()) {
            int i16 = he2.c0.f260768b;
            return he2.c0.f260772f;
        }
        int i17 = he2.c0.f260768b;
        return he2.c0.f260771e;
    }

    @Override // ie2.c
    public int getLayoutId() {
        return R.layout.f44953dj3;
    }
}
