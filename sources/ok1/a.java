package ok1;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Arrays;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import nt0.x1;
import p53.u0;
import w90.e;
import x90.x;

/* loaded from: classes3.dex */
public final class a {
    public a(i iVar) {
    }

    public final String a(Context context, int i16, String userName, String title) {
        o.g(context, "context");
        o.g(userName, "userName");
        o.g(title, "title");
        m2.j("BizTimeLineMultiTaskCoverCreator", "createPageTitle, type = " + i16, null);
        if (i16 != 8) {
            if (i16 != 10) {
                return title;
            }
            ((e) ((x) n0.c(x.class))).getClass();
            String strE = a0.e(title);
            o.d(strE);
            return strE;
        }
        ((o53.a) ((u0) n0.c(u0.class))).getClass();
        String strC = x1.c(userName);
        String string = context.getString(R.string.amn);
        o.f(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{strC}, 1));
        o.f(str, "format(...)");
        return str;
    }
}
