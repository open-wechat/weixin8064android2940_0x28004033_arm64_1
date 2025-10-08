package ra2;

import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.o;
import oh5.n;
import r92.g;
import sa2.k;
import va2.f0;
import va2.y;
import va2.z;
import wa2.i;
import wa2.m0;
import wa2.o0;

/* loaded from: classes14.dex */
public class e extends r92.e {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context, m0 pluginAbility, o0 service) {
        super(context, pluginAbility, service);
        o.g(context, "context");
        o.g(pluginAbility, "pluginAbility");
        o.g(service, "service");
    }

    @Override // r92.d
    public g b() {
        oh5.g gVar = k.f354246b;
        g gVar2 = (g) ((n) k.f354246b).getValue();
        o.e(gVar2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.mic.custom.IMicLayout<Layout of com.tencent.mm.plugin.finder.live.mic.voiceroom.adapter.FinderLiveSingleVoiceRoomAdapter.getMicLayout>");
        return gVar2;
    }

    @Override // r92.d
    public void c(int i16, View view) {
        o.g(view, "view");
        if (view instanceof i) {
            ((i) view).l(be2.a.f14712s, e(i16));
        }
    }

    @Override // r92.e
    public View d(l92.a data, int i16) {
        o.g(data, "data");
        o0 o0Var = this.f343555d;
        m0 m0Var = this.f343554c;
        Context context = this.f343553b;
        return i16 != 1 ? i16 != 2 ? i16 != 3 ? new View(context) : new f0(context, m0Var, o0Var) : new z(context, m0Var, o0Var) : new y(context, m0Var, o0Var);
    }

    @Override // r92.e
    public String g() {
        return "SingleVoiceRoomAdapter";
    }
}
