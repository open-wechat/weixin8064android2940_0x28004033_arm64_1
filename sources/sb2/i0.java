package sb2;

import android.content.Context;
import android.text.TextPaint;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.tencent.mm.ui.widget.MMNeat7extView;
import dz0.pa;
import qb2.b7;
import qb2.fd;
import wq4.vc1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class i0 extends r62.h {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(r62.a commentItemDependency) {
        super(commentItemDependency);
        kotlin.jvm.internal.o.g(commentItemDependency, "commentItemDependency");
    }

    @Override // r62.h
    public void c(Context context, od2.b2 holder, fd msg, int i16) throws Exception {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(msg, "msg");
        super.c(context, holder, msg, i16);
        bv4.m mVarC = bv4.n0.c(pa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pa paVar = (pa) mVarC;
        MMNeat7extView mMNeat7extView = holder.f318002e;
        TextPaint paint = mMNeat7extView.getPaint();
        kotlin.jvm.internal.o.f(paint, "getPaint(...)");
        String strI = msg.i();
        if (strI == null) {
            strI = "";
        }
        String string = pa.Ub(paVar, context, paint, strI, 0, 8, null).toString();
        b7 b7Var = msg instanceof b7 ? (b7) msg : null;
        Object objB = b7Var != null ? b7Var.B() : null;
        vc1 vc1Var = objB instanceof vc1 ? (vc1) objB : null;
        if (vc1Var != null) {
            mMNeat7extView.b(string + ' ' + vc1Var.getString(1));
            ViewParent parent = mMNeat7extView.getParent();
            kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.widget.RelativeLayout");
            RelativeLayout relativeLayout = (RelativeLayout) parent;
            relativeLayout.setPadding(l(), relativeLayout.getPaddingTop(), relativeLayout.getPaddingRight(), relativeLayout.getPaddingBottom());
        }
    }

    @Override // r62.h
    public fd d(xa1 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        return new b7(msg);
    }

    @Override // r62.h
    public int m() {
        return 20078;
    }
}
