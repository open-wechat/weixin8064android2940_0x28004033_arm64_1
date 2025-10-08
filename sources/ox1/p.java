package ox1;

import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import wk5.i0;
import wk5.n0;
import wq4.pm6;
import wq4.qm6;

/* loaded from: classes14.dex */
public final class p {
    public p(kotlin.jvm.internal.i iVar) {
    }

    public final String a(int i16) {
        String strValueOf = String.valueOf(i16);
        if (fx1.b.q(strValueOf)) {
            String strT = fx1.b.t(i16);
            kotlin.jvm.internal.o.f(strT, "toHexString(...)");
            return strT;
        }
        try {
            String strT2 = fx1.b.t(i16);
            kotlin.jvm.internal.o.f(strT2, "toHexString(...)");
            return strT2;
        } catch (Exception unused) {
            return strValueOf;
        }
    }

    public final String b(View view) throws Resources.NotFoundException {
        if (view == null) {
            return null;
        }
        if (-1 == view.getId()) {
            return "-1";
        }
        try {
            String resourceName = view.getResources().getResourceName(view.getId());
            if (resourceName == null) {
                return a(view.getId());
            }
            List listB0 = n0.b0(i0.r(resourceName, "/", ":", false), new String[]{":"}, false, 0, 6, null);
            return "R:" + ((String) listB0.get(1)) + ':' + ((String) listB0.get(2));
        } catch (Resources.NotFoundException unused) {
            return a(view.getId());
        }
    }

    public final String c(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(fx1.b.h(view.getClass().getName()));
        for (Object parent = view.getParent(); parent != null && (parent instanceof View); parent = ((View) parent).getParent()) {
            sb6.append("|");
            sb6.append(fx1.b.h(parent.getClass().getName()));
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final boolean d(String str, String str2) {
        String strH;
        String strH2;
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str) || (strH = fx1.b.h(str2)) == null || (strH2 = fx1.b.h(str)) == null) {
            return true;
        }
        m2.j("HABBYGE-MALI.ViewUtil", "isViewCallerOk: " + strH + ", " + strH2, null);
        if (i0.l(strH, "$", false)) {
            if (!i0.w(strH2, strH, false)) {
                return false;
            }
        } else if (!kotlin.jvm.internal.o.b(strH, strH2)) {
            return false;
        }
        return true;
    }

    public final boolean e(pm6 viewNode, qm6 viewOp) {
        kotlin.jvm.internal.o.g(viewNode, "viewNode");
        kotlin.jvm.internal.o.g(viewOp, "viewOp");
        m2.j("HABBYGE-MALI.ViewUtil", "viewEqual: " + viewNode.f407502d + ", " + viewOp.f408395d + ", " + viewNode.f407503e + ", " + viewOp.f408400i, null);
        if (kotlin.jvm.internal.o.b(viewNode.f407502d, viewOp.f408395d) || kotlin.jvm.internal.o.b(viewNode.f407503e, viewOp.f408400i)) {
            return d(viewNode.f407506h, viewOp.f408401m);
        }
        return false;
    }
}
