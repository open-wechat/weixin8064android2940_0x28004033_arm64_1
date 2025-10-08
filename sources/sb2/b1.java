package sb2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.MMNeat7extView;
import java.util.ArrayList;
import java.util.Collections;
import qb2.fd;
import qb2.i8;
import wq4.a72;
import wq4.ku1;

/* loaded from: classes3.dex */
public final class b1 extends r62.h {

    /* renamed from: i, reason: collision with root package name */
    public final String f354433i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(r62.a commentItemDependency) {
        super(commentItemDependency);
        kotlin.jvm.internal.o.g(commentItemDependency, "commentItemDependency");
        this.f354433i = "CommentItemLocalLocation";
    }

    @Override // r62.h
    public void c(Context context, od2.b2 holder, fd fdVar, int i16) throws Exception {
        oh5.f0 f0Var;
        fd msg = fdVar;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(msg, "msg");
        if (!(msg instanceof i8)) {
            msg = null;
        }
        if (msg != null) {
            i8 i8Var = (i8) msg;
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            String str = context.getString(R.string.doj) + ' ' + i8Var.j();
            ((w90.e) xVar).getClass();
            com.tencent.mm.pluginsdk.ui.span.d0 d0Var = new com.tencent.mm.pluginsdk.ui.span.d0(com.tencent.mm.pluginsdk.ui.span.a0.i(context, str));
            Drawable drawableA = ud2.u.a(ud2.v.f372356f, p(), 0.0f, 0.0f, 6, null);
            String strP = p();
            float f16 = ud2.w.f372362k;
            d0Var.b(new ud2.v(drawableA, new ud2.w(strP, f16, f16, a3.f181960a.getResources().getColor(R.color.BW_100_Alpha_0_8), ud2.w.f372360i, a3.f181960a.getResources().getColor(R.color.UN_BW_0_Alpha_0_9), ud2.w.f372361j, 0.0f, 128, null)), 0, p().length() + 0, 33);
            MMNeat7extView mMNeat7extView = holder.f318002e;
            mMNeat7extView.b(d0Var);
            mMNeat7extView.setTextSize(this.f342832h);
            mMNeat7extView.setVisibility(0);
            holder.f318003f.setBackground(context.getResources().getDrawable(R.drawable.a1k));
            View view = holder.f318004g;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemLocalLocation", "onBinderLocationMsg", "(Landroid/content/Context;Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$LiveCommentItemHolder;Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemLocalLocation", "onBinderLocationMsg", "(Landroid/content/Context;Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$LiveCommentItemHolder;Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ViewParent parent = mMNeat7extView.getParent();
            kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.widget.RelativeLayout");
            RelativeLayout relativeLayout = (RelativeLayout) parent;
            relativeLayout.setPadding(0, relativeLayout.getPaddingTop(), relativeLayout.getPaddingRight(), relativeLayout.getPaddingBottom());
            mMNeat7extView.setMaxLines(1);
            mMNeat7extView.setEllipsize(TextUtils.TruncateAt.END);
            mMNeat7extView.setTag(R.id.e68, context.getString(R.string.doj));
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).Oe(1, i8Var);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f354433i, "[onBinderLocationMsg]  msg is not location", null);
        }
    }

    @Override // r62.h
    public fd e(ku1 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        a72 a72VarI = this.f342825a.i();
        if (a72VarI != null) {
            return new i8(msg, a72VarI);
        }
        return null;
    }

    @Override // r62.h
    public int m() {
        return 10018;
    }

    public final String p() throws Resources.NotFoundException {
        String string = a3.f181960a.getResources().getString(R.string.doj);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
