package lq;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.CustomEmojiWetypeAdStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import h90.h1;
import i90.x0;
import java.util.ArrayList;
import org.json.JSONException;
import rg0.j1;

/* loaded from: classes9.dex */
public final class w implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ z f299228d;

    /* renamed from: e */
    public final /* synthetic */ j60.n f299229e;

    /* renamed from: f */
    public final /* synthetic */ Context f299230f;

    public w(z zVar, j60.n nVar, Context context) {
        this.f299228d = zVar;
        this.f299229e = nVar;
        this.f299230f = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/emoji/util/WetypeGuideHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.WetypeGuideHolder", "VoiceInputWetypeGuideHolder onClick", null);
        z zVar = this.f299228d;
        boolean zB = zVar.b();
        lf0.g gVar = new lf0.g();
        try {
            gVar.o(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, zVar.f299235f);
            Pair pairC = ((com.tencent.mm.plugin.newtips.model.p) this.f299229e).c(new nc3.c(48));
            if (pairC.first == com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_REDPOINT && pairC.second != null) {
                gVar.o("redDot", 1);
            }
            lf0.g gVar2 = new lf0.g();
            gVar2.h("wetype", gVar);
            m2.j("MicroMsg.WetypeGuideHolder", "query:%s", gVar2.toString());
            x0 x0Var = (x0) n0.c(x0.class);
            Context context = this.f299230f;
            String string = gVar2.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            ((h1) x0Var).Fa(context, string);
        } catch (JSONException e16) {
            m2.n("MicroMsg.WetypeGuideHolder", e16, "", new Object[0]);
        }
        ((i60.m) ((j60.p) n0.c(j60.p.class))).getClass();
        jc3.i.ga().a(zVar.a());
        ((i60.m) ((j60.p) n0.c(j60.p.class))).getClass();
        jc3.i.ga().a(48);
        gq.h1 h1Var = (gq.h1) zVar.f299234e;
        h1Var.getClass();
        a aVar = h1Var.f255205a;
        if (aVar.f299198e) {
            zVar.c(false);
        }
        oh5.g gVar3 = c.f299200a;
        m2.j("MicroMsg.CustomEmojiWetypeHelper", "onClicked", null);
        CustomEmojiWetypeAdStruct customEmojiWetypeAdStruct = new CustomEmojiWetypeAdStruct();
        customEmojiWetypeAdStruct.f53031d = 9L;
        customEmojiWetypeAdStruct.f53033f = zB ? 1L : 0L;
        customEmojiWetypeAdStruct.f53032e = customEmojiWetypeAdStruct.b("tips", aVar.f299194a, true);
        customEmojiWetypeAdStruct.f53034g = zB ? 2L : 0L;
        customEmojiWetypeAdStruct.k();
        j1.u().d().x(y2.USERINFO_EMOJI_WETYPE_AD_CLICKED_BOOLEAN_SYNC, Boolean.TRUE);
        ie0.a.h(this, "com/tencent/mm/emoji/util/WetypeGuideHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
