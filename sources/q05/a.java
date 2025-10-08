package q05;

import android.content.Context;
import bu0.z;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.storage.p3;
import kotlin.jvm.internal.o;
import yt.u2;

/* loaded from: classes7.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f332121a = new a();

    public final String a(Context context, p3 conv) {
        o.g(context, "context");
        o.g(conv, "conv");
        if (conv.y0() % 4096 > 0) {
            String string = context.getString(R.string.f48289gq2);
            o.d(string);
            return string;
        }
        u2 u2Var = (u2) n0.c(u2.class);
        String strL1 = conv.l1();
        ((xt.o) u2Var).getClass();
        if (z.f(strL1) || conv.y0() >= 16777216) {
            String string2 = context.getString(R.string.f48288gq1);
            o.d(string2);
            return string2;
        }
        String string3 = context.getString(R.string.f48291gq4);
        o.d(string3);
        return string3;
    }
}
