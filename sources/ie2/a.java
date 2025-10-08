package ie2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import qb2.fd;
import qb2.z4;
import wq4.xc1;

/* loaded from: classes.dex */
public final class a implements c {

    /* renamed from: a, reason: collision with root package name */
    public View f269493a;

    /* renamed from: b, reason: collision with root package name */
    public TextView f269494b;

    @Override // ie2.c
    public Integer b() {
        return Integer.valueOf(R.id.b1u);
    }

    @Override // ie2.c
    public View c(View rootView, fd liveMsg, he2.o0 widget) {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(rootView, "rootView");
        kotlin.jvm.internal.o.g(liveMsg, "liveMsg");
        kotlin.jvm.internal.o.g(widget, "widget");
        Context context = rootView.getContext();
        View viewFindViewById = rootView.findViewById(R.id.f41135er2);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f269493a = viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.b1u);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f269494b = (TextView) viewFindViewById2;
        z4 z4Var = liveMsg instanceof z4 ? (z4) liveMsg : null;
        if (z4Var != null) {
            View view = this.f269493a;
            if (view == null) {
                kotlin.jvm.internal.o.o("bulletContent");
                throw null;
            }
            view.setBackground(a3.f181960a.getResources().getDrawable(R.drawable.a1k));
            TextView textView = this.f269494b;
            if (textView == null) {
                kotlin.jvm.internal.o.o("bulletContentTv");
                throw null;
            }
            textView.setTextColor(context.getResources().getColor(R.color.f36366ab0));
            TextView textView2 = this.f269494b;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("bulletContentTv");
                throw null;
            }
            xc1 xc1Var = z4Var.f335186b;
            String string = xc1Var.getString(1);
            if (string == null) {
                string = "";
            }
            textView2.setText(string);
            if (xc1Var.getInteger(0) == 2) {
                TextView textView3 = this.f269494b;
                if (textView3 == null) {
                    kotlin.jvm.internal.o.o("bulletContentTv");
                    throw null;
                }
                textView3.setMaxLines(3);
                ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
                layoutParams.height = -2;
                rootView.setMinimumHeight((int) rootView.getContext().getResources().getDimension(R.dimen.f36530db));
                rootView.setLayoutParams(layoutParams);
                View view2 = this.f269493a;
                if (view2 == null) {
                    kotlin.jvm.internal.o.o("bulletContent");
                    throw null;
                }
                int iB = is4.a.b(context, 3);
                view2.setPadding(view2.getPaddingLeft(), iB, view2.getPaddingRight(), iB);
            }
            String string2 = xc1Var.getString(1);
            m2.j("CommentTopAreaBulletItem", "show FinderLiveEnterRoomBulletAppMsg, tips:".concat(string2 != null ? string2 : ""), null);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e("CommentTopAreaBulletItem", "invalid livemsg:" + liveMsg, null);
        }
        return rootView;
    }

    @Override // ie2.c
    public int getLayoutId() {
        return R.layout.f44953dj3;
    }
}
