package tf2;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.bb2;

/* loaded from: classes2.dex */
public abstract class a0 {
    public static final String a(bb2 bb2Var) {
        String string;
        kotlin.jvm.internal.o.g(bb2Var, "<this>");
        boolean z16 = true;
        if (bb2Var.getInteger(11) == 1) {
            String string2 = bb2Var.getString(0);
            if (string2 != null && string2.length() != 0) {
                z16 = false;
            }
            if (z16) {
                string = null;
            } else {
                string = "Listen_" + bb2Var.getString(0);
            }
        } else if (bb2Var.getInteger(11) >= 2) {
            string = bb2Var.getInteger(11) + '_' + bb2Var.getString(0);
        } else {
            string = bb2Var.getString(0);
        }
        m2.j("FinderMusicExt", "doc_type:" + bb2Var.getInteger(11) + " docId:" + bb2Var.getString(0) + " groupId:" + string, null);
        return string;
    }
}
