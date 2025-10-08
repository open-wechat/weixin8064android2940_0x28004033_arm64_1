package sb2;

import android.content.Context;
import android.text.TextPaint;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.w2;
import com.tencent.mm.protocal.protobuf.FinderContact;
import dz0.pa;
import md2.k4;
import qb2.fd;
import wq4.th1;

/* loaded from: classes3.dex */
public final class x1 {
    public x1(kotlin.jvm.internal.i iVar) {
    }

    public final String a(fd msg, boolean z16) {
        kotlin.jvm.internal.o.g(msg, "msg");
        th1 th1VarP = msg.p();
        boolean z17 = false;
        if (th1VarP != null && th1VarP.getInteger(7) == 3) {
            z17 = true;
        }
        return (!z17 || z16) ? "" : "\u2005";
    }

    public final oh5.l b(Context context, fd msg, boolean z16, TextPaint paint) {
        FinderContact finderContact;
        FinderContact finderContact2;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(paint, "paint");
        k4 k4Var = k4.f304092a;
        String strG0 = k4.G0(k4Var, msg.a(), msg.i(), false, 4, null);
        if (z16) {
            th1 th1VarP = msg.p();
            strG0 = w2.s((th1VarP == null || (finderContact2 = (FinderContact) th1VarP.getCustom(0)) == null) ? null : finderContact2.getUsername(), strG0);
            kotlin.jvm.internal.o.f(strG0, "makeAnonymousNameIfIsMySelf(...)");
        }
        String str = strG0;
        bv4.m mVarC = bv4.n0.c(pa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        CharSequence charSequenceUb = pa.Ub((pa) mVarC, context, paint, str, 0, 8, null);
        String str2 = ((Object) charSequenceUb) + a(msg, z16);
        bv4.m mVarC2 = bv4.n0.c(pa.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        pa paVar = (pa) mVarC2;
        th1 th1VarA = msg.A();
        String string = context.getString(R.string.efj, str2, pa.Ub(paVar, context, paint, k4.G0(k4Var, (th1VarA == null || (finderContact = (FinderContact) th1VarA.getCustom(0)) == null) ? null : finderContact.getUsername(), k4Var.Y(msg), false, 4, null), 0, 8, null));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return new oh5.l(charSequenceUb, string);
    }
}
