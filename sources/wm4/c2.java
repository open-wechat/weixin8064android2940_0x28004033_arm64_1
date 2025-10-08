package wm4;

import com.tencent.mm.xeffect.IWeJsonMessageCallback;

/* loaded from: classes3.dex */
public final class c2 implements IWeJsonMessageCallback {

    /* renamed from: a */
    public final /* synthetic */ d2 f393712a;

    public c2(d2 d2Var) {
        this.f393712a = d2Var;
    }

    @Override // com.tencent.mm.xeffect.IWeJsonMessageCallback
    public int a(int i16, String message, qa5.g type) {
        kotlin.jvm.internal.o.g(message, "message");
        kotlin.jvm.internal.o.g(type, "type");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePkGiftEffect", "#jsoncb type=" + type + " sourceId=" + i16 + " message=" + message, null);
        if (type != qa5.g.JSON_LUA_GENERIC) {
            return 0;
        }
        d2 d2Var = this.f393712a;
        d2Var.e(0L, new b2(d2Var, i16, message));
        return 0;
    }
}
