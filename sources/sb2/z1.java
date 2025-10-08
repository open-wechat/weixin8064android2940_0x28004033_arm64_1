package sb2;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.MMNeat7extView;
import dz0.pa;
import md2.k4;
import qb2.ca;
import qb2.fd;
import wq4.ud1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class z1 extends r62.h {

    /* renamed from: i, reason: collision with root package name */
    public final String f354624i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(r62.a liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f354624i = "CommentItemRewardRankingNotice";
    }

    @Override // r62.h
    public void c(Context context, od2.b2 holder, fd msg, int i16) throws Exception {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(msg, "msg");
        Object objB = msg.B();
        boolean z16 = objB instanceof ud1;
        String str = this.f354624i;
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.e(str, "onBindRewardRankNoticeMsg payloadContent isn't FinderLiveAppMsgRewardRankingNoticeInfo", null);
            return;
        }
        int integer = ((ud1) objB).getInteger(0);
        com.tencent.mm.sdk.platformtools.m2.e(str, "onBindRewardRankNoticeMsg ranking_position " + integer, null);
        if (integer < 1) {
            return;
        }
        bv4.m mVarC = bv4.n0.c(pa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        MMNeat7extView mMNeat7extView = holder.f318002e;
        TextPaint paint = mMNeat7extView.getPaint();
        kotlin.jvm.internal.o.f(paint, "getPaint(...)");
        CharSequence charSequenceUb = pa.Ub((pa) mVarC, context, paint, k4.G0(k4.f304092a, msg.a(), msg.i(), false, 4, null), 0, 8, null);
        String string = context.getString(R.string.dyu, Integer.valueOf(integer));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        String string2 = context.getString(R.string.d5t, ((Object) charSequenceUb) + ' ' + string);
        ((w90.e) xVar).getClass();
        com.tencent.mm.pluginsdk.ui.span.d0 d0Var = new com.tencent.mm.pluginsdk.ui.span.d0(com.tencent.mm.pluginsdk.ui.span.a0.i(context, string2));
        Drawable drawableA = ud2.u.a(ud2.v.f372356f, f(), 0.0f, 0.0f, 6, null);
        String strF = f();
        float f16 = ud2.w.f372362k;
        d0Var.b(new ud2.v(drawableA, new ud2.w(strF, f16, f16, a3.f181960a.getResources().getColor(R.color.BW_100_Alpha_0_3), ud2.w.f372360i, a3.f181960a.getResources().getColor(R.color.f36366ab0), ud2.w.f372361j, 0.0f, 128, null)), 0, f().length() + 0, 33);
        ViewParent parent = mMNeat7extView.getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.widget.RelativeLayout");
        RelativeLayout relativeLayout = (RelativeLayout) parent;
        relativeLayout.setPadding(0, relativeLayout.getPaddingTop(), relativeLayout.getPaddingRight(), relativeLayout.getPaddingBottom());
        mMNeat7extView.b(d0Var);
        mMNeat7extView.setTextSize(this.f342832h);
        holder.f318003f.setBackground(context.getResources().getDrawable(R.drawable.a1k));
    }

    @Override // r62.h
    public fd d(xa1 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        return new ca(msg);
    }

    @Override // r62.h
    public int m() {
        return 20014;
    }
}
