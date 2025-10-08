package f72;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class y implements com.tencent.mm.plugin.lite.r {

    /* renamed from: a */
    public final /* synthetic */ a0 f226340a;

    public y(a0 a0Var) {
        this.f226340a = a0Var;
    }

    @Override // com.tencent.mm.plugin.lite.r
    public final boolean onDispatch(long j16, String str, Object obj, int i16) {
        Object next;
        a0 a0Var = this.f226340a;
        m2.j(a0Var.f226218h, "dispatch actionName:" + str + ", data:" + obj, null);
        try {
            Iterator it = ((ArrayList) ((oh5.n) a0Var.f226219i).getValue()).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (wk5.i0.n(((x) next).e(), str, true)) {
                    break;
                }
            }
            x xVar = (x) next;
            if (xVar != null) {
                return xVar.d(j16, str, obj, i16);
            }
            m2.j(a0Var.f226218h, "no match", null);
            return false;
        } catch (JSONException e16) {
            m2.n(a0Var.f226218h, e16, "JSONException", new Object[0]);
            return false;
        }
    }
}
