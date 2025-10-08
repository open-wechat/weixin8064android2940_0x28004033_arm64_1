package wm4;

import com.tencent.mm.xeffect.IWeJsonMessageCallback;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class h0 implements IWeJsonMessageCallback {

    /* renamed from: a */
    public final /* synthetic */ i0 f393771a;

    public h0(i0 i0Var) {
        this.f393771a = i0Var;
    }

    @Override // com.tencent.mm.xeffect.IWeJsonMessageCallback
    public int a(int i16, String message, qa5.g type) {
        Object next;
        i0 i0Var = this.f393771a;
        kotlin.jvm.internal.o.g(message, "message");
        kotlin.jvm.internal.o.g(type, "type");
        if (type != qa5.g.JSON_LUA_GENERIC) {
            return 0;
        }
        try {
            Iterator it = i0Var.f393786f.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((d0) next).f393717a == ((long) i16)) {
                    break;
                }
            }
            if (((d0) next) != null) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLive.FallingGiftEffect", "#jsoncb type=" + type + " sourceId=" + i16 + " message=" + message, null);
                if (new JSONObject(message).optInt("animEnd") == 2) {
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLive.FallingGiftEffect", "#weVisionJsonCallback ptr=" + i16 + " end.", null);
                    n0 n0Var = i0Var.f393787g;
                    if (n0Var != null) {
                        ((y62.k1) n0Var).a();
                    }
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLive.FallingGiftEffect", e16.toString(), null);
        }
        return 0;
    }
}
