package com.tencent.mm.pluginsdk.ui.chat;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class u9 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ w9 f180269d;

    /* renamed from: e */
    public final /* synthetic */ Context f180270e;

    public u9(w9 w9Var, Context context) {
        this.f180269d = w9Var;
        this.f180270e = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/chat/WetypeGuideHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WetypeGuideHolder", "VoiceInputWetypeGuideHolder onClick", null);
        w9 w9Var = this.f180269d;
        boolean zD = w9Var.d();
        lf0.g gVar = new lf0.g();
        try {
            gVar.o(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, w9Var.f180296f);
            Pair pairC = jc3.i.ga().c(new nc3.c(48));
            if (pairC.first == com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_REDPOINT && pairC.second != null) {
                gVar.o("redDot", 1);
            }
            lf0.g gVar2 = new lf0.g();
            gVar2.h("wetype", gVar);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WetypeGuideHolder", "query:%s", gVar2.toString());
            i90.x0 x0Var = (i90.x0) bv4.n0.c(i90.x0.class);
            Context context = this.f180270e;
            String string = gVar2.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            ((h90.h1) x0Var).Fa(context, string);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WetypeGuideHolder", e16, "", new Object[0]);
        }
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        jc3.i.ga().a(w9Var.a());
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        jc3.i.ga().a(48);
        if (w9Var.f180296f == 4) {
            com.tencent.mm.sdk.platformtools.r4.H("mmkv_wetype").putBoolean("mmkv_key_full_text_config_has_click", true);
        }
        w9Var.f180295e.a(zD);
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/chat/WetypeGuideHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
