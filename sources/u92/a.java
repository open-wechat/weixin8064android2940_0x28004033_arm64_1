package u92;

import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.o;
import oh5.n;
import r92.e;
import r92.g;
import w92.h;
import wa2.i;
import wa2.m0;
import wa2.o0;

/* loaded from: classes14.dex */
public final class a extends e {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, m0 pluginAbility, o0 service) {
        super(context, pluginAbility, service);
        o.g(context, "context");
        o.g(pluginAbility, "pluginAbility");
        o.g(service, "service");
    }

    @Override // r92.d
    public g b() {
        oh5.g gVar = v92.e.f380348b;
        g gVar2 = (g) ((n) v92.e.f380348b).getValue();
        o.e(gVar2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.mic.custom.IMicLayout<Layout of com.tencent.mm.plugin.finder.live.mic.ktv.adapter.FinderLiveKTVRoomCoverAdapter.getMicLayout>");
        return gVar2;
    }

    @Override // r92.d
    public void c(int i16, View view) {
        o.g(view, "view");
        if (view instanceof i) {
            ((i) view).l(be2.a.f14713t, e(i16));
        }
    }

    @Override // r92.e
    public View d(l92.a data, int i16) {
        o.g(data, "data");
        o0 o0Var = this.f343555d;
        m0 m0Var = this.f343554c;
        Context context = this.f343553b;
        return i16 != 1 ? i16 != 2 ? i16 != 3 ? new View(context) : new h(context, m0Var, o0Var) : new w92.o(context, m0Var, o0Var) : new w92.g(context, m0Var, o0Var);
    }

    @Override // r92.e
    public String g() {
        return "MultiVoiceRoomAdapter";
    }
}
