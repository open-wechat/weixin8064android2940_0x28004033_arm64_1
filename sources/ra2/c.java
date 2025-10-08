package ra2;

import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.o;
import oh5.n;
import qb2.h4;
import r92.g;
import sa2.f;
import sa2.i;
import va2.f0;
import va2.k0;
import va2.t;
import wa2.m0;
import wa2.n0;
import wa2.o0;

/* loaded from: classes14.dex */
public class c extends r92.e {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, m0 pluginAbility, o0 service) {
        super(context, pluginAbility, service);
        o.g(context, "context");
        o.g(pluginAbility, "pluginAbility");
        o.g(service, "service");
    }

    @Override // r92.d
    public g b() {
        m0 m0Var = this.f343554c;
        if (m0Var.K() == n0.f390170d) {
            h4 h4VarG = m0Var.Y().G();
            if (h4VarG != null) {
                if (h4VarG.f334440g == 1) {
                    oh5.g gVar = f.f354242c;
                    g gVar2 = (g) ((n) f.f354242c).getValue();
                    o.e(gVar2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.mic.custom.IMicLayout<Layout of com.tencent.mm.plugin.finder.live.mic.voiceroom.adapter.FinderLiveMultiVoiceRoomAdapter.getMicLayout$lambda$1>");
                    return gVar2;
                }
                oh5.g gVar3 = i.f354244b;
                g gVar4 = (g) ((n) i.f354244b).getValue();
                o.e(gVar4, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.mic.custom.IMicLayout<Layout of com.tencent.mm.plugin.finder.live.mic.voiceroom.adapter.FinderLiveMultiVoiceRoomAdapter.getMicLayout$lambda$1>");
                return gVar4;
            }
        } else {
            int iA = m0Var.Y().a();
            if (iA == 4) {
                oh5.g gVar5 = f.f354242c;
                g gVar6 = (g) ((n) f.f354242c).getValue();
                o.e(gVar6, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.mic.custom.IMicLayout<Layout of com.tencent.mm.plugin.finder.live.mic.voiceroom.adapter.FinderLiveMultiVoiceRoomAdapter.getMicLayout>");
                return gVar6;
            }
            if (iA == 5) {
                oh5.g gVar7 = i.f354244b;
                g gVar8 = (g) ((n) i.f354244b).getValue();
                o.e(gVar8, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.mic.custom.IMicLayout<Layout of com.tencent.mm.plugin.finder.live.mic.voiceroom.adapter.FinderLiveMultiVoiceRoomAdapter.getMicLayout>");
                return gVar8;
            }
        }
        g gVar9 = (g) ((n) sa2.c.f354240b).getValue();
        o.e(gVar9, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.mic.custom.IMicLayout<Layout of com.tencent.mm.plugin.finder.live.mic.voiceroom.adapter.FinderLiveMultiVoiceRoomAdapter.getMicLayout>");
        return gVar9;
    }

    @Override // r92.d
    public void c(int i16, View view) {
        o.g(view, "view");
        if (view instanceof wa2.i) {
            ((wa2.i) view).l(be2.a.f14711r, e(i16));
        }
    }

    @Override // r92.e
    public View d(l92.a data, int i16) {
        o.g(data, "data");
        o0 o0Var = this.f343555d;
        m0 m0Var = this.f343554c;
        Context context = this.f343553b;
        return i16 != 1 ? i16 != 2 ? i16 != 3 ? new View(context) : new f0(context, m0Var, o0Var) : new k0(context, m0Var, o0Var) : new t(context, m0Var, o0Var);
    }

    @Override // r92.e
    public String g() {
        return "MultiVoiceRoomAdapter";
    }
}
