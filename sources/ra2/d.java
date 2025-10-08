package ra2;

import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.o;
import va2.a0;
import va2.d0;
import va2.y;
import wa2.m0;
import wa2.o0;

/* loaded from: classes14.dex */
public final class d extends e {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, m0 pluginAbility, o0 service) {
        super(context, pluginAbility, service);
        o.g(context, "context");
        o.g(pluginAbility, "pluginAbility");
        o.g(service, "service");
    }

    @Override // ra2.e, r92.e
    public View d(l92.a data, int i16) {
        o.g(data, "data");
        o0 o0Var = this.f343555d;
        m0 m0Var = this.f343554c;
        Context context = this.f343553b;
        return i16 != 1 ? i16 != 2 ? i16 != 3 ? new View(context) : new a0(context, m0Var, o0Var) : new d0(context, m0Var, o0Var) : new y(context, m0Var, o0Var);
    }

    @Override // ra2.e, r92.e
    public String g() {
        return "MultiFloatVoiceRoomAdapter";
    }
}
