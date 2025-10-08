package wm4;

import com.tencent.mm.xeffect.IWeJsonMessageCallback;
import java.util.Iterator;
import org.json.JSONObject;
import y62.i8;

/* loaded from: classes3.dex */
public final class c1 implements IWeJsonMessageCallback {

    /* renamed from: a */
    public final /* synthetic */ d1 f393711a;

    public c1(d1 d1Var) {
        this.f393711a = d1Var;
    }

    @Override // com.tencent.mm.xeffect.IWeJsonMessageCallback
    public int a(int i16, String message, qa5.g type) {
        Object next;
        d1 d1Var = this.f393711a;
        kotlin.jvm.internal.o.g(message, "message");
        kotlin.jvm.internal.o.g(type, "type");
        if (type != qa5.g.JSON_LUA_GENERIC) {
            return 0;
        }
        try {
            Iterator it = d1Var.f393723e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((a1) next).f393679a == ((long) i16)) {
                    break;
                }
            }
            if (((a1) next) != null) {
                com.tencent.mm.sdk.platformtools.m2.j("InteractiveGiftEffect", "#jsoncb type=" + type + " sourceId=" + i16 + " message=" + message, null);
                int iOptInt = new JSONObject(message).optInt("animStatus");
                if (iOptInt == 1 || iOptInt == 3) {
                    com.tencent.mm.sdk.platformtools.m2.j("InteractiveGiftEffect", "#weVisionJsonCallback ptr=" + i16 + " end.", null);
                    r0 r0Var = d1Var.f393724f;
                    if (r0Var != null) {
                        ((i8) r0Var).a();
                    }
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("InteractiveGiftEffect", e16.toString(), null);
        }
        return 0;
    }
}
