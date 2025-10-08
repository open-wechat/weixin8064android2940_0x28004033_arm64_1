package b03;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import dz0.w6;
import java.util.HashMap;
import org.json.JSONException;
import pp2.f5;
import pp2.m4;

/* loaded from: classes.dex */
public final class l implements m4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f10571a;

    public l(m mVar) {
        this.f10571a = mVar;
    }

    @Override // pp2.m4
    public void a(Object obj) throws JSONException {
        Integer num = (Integer) obj;
        HashMap map = new HashMap();
        if (num != null && num.intValue() == 1) {
            map.put(StateEvent.Name.MESSAGE, "\u521b\u5efa\u6210\u529f");
            f5 f5Var = (f5) n0.c(f5.class);
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            ((w6) f5Var).getClass();
            map.put("finderUsername", np2.c.e(context));
            map.put("code", 100);
            map.put("err_msg", "OpenFinderCreateContactHalfVC:ok");
        } else if (num != null && num.intValue() == 2) {
            map.put(StateEvent.Name.MESSAGE, "\u7528\u6237\u53d6\u6d88");
            map.put("code", 200);
            map.put("err_msg", "OpenFinderCreateContactHalfVC:cancel");
        } else if (num != null && num.intValue() == 3) {
            map.put(StateEvent.Name.MESSAGE, "\u53c2\u6570\u4e3a\u7a7a");
            map.put("code", 300);
            map.put("err_msg", "OpenFinderCreateContactHalfVC:fail");
        } else if (num != null && num.intValue() == 4) {
            map.put(StateEvent.Name.MESSAGE, "\u8d26\u53f7\u5df2\u5b58\u5728");
            map.put("code", 301);
            f5 f5Var2 = (f5) n0.c(f5.class);
            Context context2 = a3.f181960a;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            ((w6) f5Var2).getClass();
            map.put("finderUsername", np2.c.e(context2));
            map.put("err_msg", "OpenFinderCreateContactHalfVC:fail");
        }
        this.f10571a.f134947f.c(map);
    }
}
