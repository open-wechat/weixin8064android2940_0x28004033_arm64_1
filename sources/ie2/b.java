package ie2;

import android.content.Context;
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
import qb2.fd;
import wq4.hc1;
import wq4.th1;

/* loaded from: classes3.dex */
public final class b implements c {

    /* renamed from: a, reason: collision with root package name */
    public View f269498a;

    /* renamed from: b, reason: collision with root package name */
    public TextView f269499b;

    @Override // ie2.c
    public Integer b() {
        return Integer.valueOf(R.id.b1u);
    }

    @Override // ie2.c
    public View c(View rootView, fd liveMsg, he2.o0 widget) {
        String nickname;
        FinderContact finderContact;
        kotlin.jvm.internal.o.g(rootView, "rootView");
        kotlin.jvm.internal.o.g(liveMsg, "liveMsg");
        kotlin.jvm.internal.o.g(widget, "widget");
        View viewFindViewById = rootView.findViewById(R.id.f41135er2);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f269498a = viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.b1u);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f269499b = (TextView) viewFindViewById2;
        bv4.m mVarC = bv4.n0.c(pa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pa paVar = (pa) mVarC;
        TextView textView = this.f269499b;
        if (textView == null) {
            kotlin.jvm.internal.o.o("bulletContentTv");
            throw null;
        }
        Context context = textView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        TextView textView2 = this.f269499b;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("bulletContentTv");
            throw null;
        }
        TextPaint paint = textView2.getPaint();
        kotlin.jvm.internal.o.f(paint, "getPaint(...)");
        th1 th1VarA = liveMsg.A();
        if (th1VarA == null || (finderContact = (FinderContact) th1VarA.getCustom(0)) == null || (nickname = finderContact.getNickname()) == null) {
            nickname = "";
        }
        CharSequence charSequenceUb = pa.Ub(paVar, context, paint, new SpannableString(nickname), 0, 8, null);
        StringBuilder sb6 = new StringBuilder("show FinderLiveAppMsgGameLivePurchaseTeamUpInfo ");
        Object objB = liveMsg.B();
        sb6.append(ah0.b0.g(objB != null ? objB : ""));
        m2.j("Finder.LiveCommentPlugin_BulletNew_View", sb6.toString(), null);
        Object objB2 = liveMsg.B();
        hc1 hc1Var = objB2 instanceof hc1 ? (hc1) objB2 : null;
        if (hc1Var != null) {
            View view = this.f269498a;
            if (view == null) {
                kotlin.jvm.internal.o.o("bulletContent");
                throw null;
            }
            String string = view.getContext().getString(hc1Var.getInteger(0) == 1 ? R.string.mqe : R.string.mqd, charSequenceUb);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            TextView textView3 = this.f269499b;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("bulletContentTv");
                throw null;
            }
            ViewParent parent = textView3.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                int i16 = he2.c0.f260768b;
                viewGroup.setPadding(he2.c0.f260769c, viewGroup.getPaddingTop(), viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
            }
            TextView textView4 = this.f269499b;
            if (textView4 == null) {
                kotlin.jvm.internal.o.o("bulletContentTv");
                throw null;
            }
            textView4.setText(string);
        }
        TextView textView5 = this.f269499b;
        if (textView5 == null) {
            kotlin.jvm.internal.o.o("bulletContentTv");
            throw null;
        }
        textView5.setTextColor(rootView.getContext().getResources().getColor(R.color.f36366ab0));
        View view2 = this.f269498a;
        if (view2 != null) {
            view2.setBackground(a3.f181960a.getResources().getDrawable(R.drawable.a1k));
            return rootView;
        }
        kotlin.jvm.internal.o.o("bulletContent");
        throw null;
    }

    @Override // ie2.c
    public int getLayoutId() {
        return R.layout.f44953dj3;
    }
}
