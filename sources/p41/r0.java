package p41;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class r0 implements v {

    /* renamed from: a */
    public final /* synthetic */ q0 f324186a;

    public r0(q0 q0Var) {
        this.f324186a = q0Var;
    }

    public void a(String str, int i16, int i17, int i18) {
        boolean zK0 = x8.K0(str);
        q0 q0Var = this.f324186a;
        if (zK0) {
            HashMap map = new HashMap();
            map.put("bufferId", Integer.valueOf(i16));
            map.put("width", Integer.valueOf(i17));
            map.put("height", Integer.valueOf(i18));
            q0Var.f324180e.a(q0Var.f324181f, q0Var.f324182g.r("ok", map));
            return;
        }
        q0Var.f324180e.a(q0Var.f324181f, q0Var.f324182g.o("fail:" + str));
    }
}
