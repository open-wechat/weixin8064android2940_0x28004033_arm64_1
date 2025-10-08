package lq;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.CustomEmojiWetypeAdStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import gq.h1;
import java.util.ArrayList;
import java.util.Collections;
import rg0.j1;
import wq4.f96;

/* loaded from: classes9.dex */
public final class z implements com.tencent.mm.plugin.newtips.model.a {

    /* renamed from: d, reason: collision with root package name */
    public final View f299233d;

    /* renamed from: e, reason: collision with root package name */
    public final y f299234e;

    /* renamed from: f, reason: collision with root package name */
    public final int f299235f;

    /* renamed from: g, reason: collision with root package name */
    public final String f299236g;

    /* renamed from: h, reason: collision with root package name */
    public final LinearLayout f299237h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f299238i;

    /* renamed from: m, reason: collision with root package name */
    public final View f299239m;

    public z(Context context, View rootView, y callback, int i16, String guideStr) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(rootView, "rootView");
        kotlin.jvm.internal.o.g(callback, "callback");
        kotlin.jvm.internal.o.g(guideStr, "guideStr");
        this.f299233d = rootView;
        this.f299234e = callback;
        this.f299235f = i16;
        this.f299236g = guideStr;
        View viewFindViewById = rootView.findViewById(R.id.plm);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById;
        this.f299237h = linearLayout;
        View viewFindViewById2 = rootView.findViewById(R.id.plo);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f299238i = (TextView) viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R.id.pln);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f299239m = viewFindViewById3;
        ((i60.m) ((j60.p) n0.c(j60.p.class))).getClass();
        com.tencent.mm.plugin.newtips.model.p pVarGa = jc3.i.ga();
        linearLayout.setOnClickListener(new w(this, pVarGa, context));
        pVarGa.k(this);
        linearLayout.addOnAttachStateChangeListener(new x(this, pVarGa));
    }

    public final int a() {
        int i16 = this.f299235f;
        if (i16 != 3) {
            return i16 != 6 ? 49 : 54;
        }
        return 47;
    }

    public final boolean b() {
        ((i60.m) ((j60.p) n0.c(j60.p.class))).getClass();
        Pair pairC = jc3.i.ga().c(new nc3.c(a()));
        return pairC.first == com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_REDPOINT && pairC.second != null;
    }

    public final void c(boolean z16) {
        m2.j("MicroMsg.WetypeGuideHolder", "refresh %s", Boolean.valueOf(z16));
        LinearLayout linearLayout = this.f299237h;
        if (!z16) {
            if (linearLayout.getVisibility() == 0) {
                linearLayout.setVisibility(8);
                return;
            }
            return;
        }
        ((i60.m) ((j60.p) n0.c(j60.p.class))).getClass();
        jc3.i.ga().n(a());
        linearLayout.setVisibility(0);
        this.f299238i.setText(this.f299236g);
        boolean zB = b();
        h1 h1Var = (h1) this.f299234e;
        h1Var.getClass();
        oh5.g gVar = c.f299200a;
        a config = h1Var.f255205a;
        kotlin.jvm.internal.o.g(config, "config");
        m2.j("MicroMsg.CustomEmojiWetypeHelper", "onShown", null);
        CustomEmojiWetypeAdStruct customEmojiWetypeAdStruct = new CustomEmojiWetypeAdStruct();
        customEmojiWetypeAdStruct.f53031d = 8L;
        customEmojiWetypeAdStruct.f53033f = zB ? 1L : 0L;
        customEmojiWetypeAdStruct.f53032e = customEmojiWetypeAdStruct.b("tips", config.f299194a, true);
        customEmojiWetypeAdStruct.f53034g = zB ? 2L : 0L;
        customEmojiWetypeAdStruct.k();
        r2 r2VarD = j1.u().d();
        r2VarD.x(y2.USERINFO_EMOJI_WETYPE_AD_SHOW_TIME_LONG_SYNC, Long.valueOf(System.currentTimeMillis()));
        y2 y2Var = y2.USERINFO_EMOJI_WETYPE_AD_SHOW_COUNT_INT_SYNC;
        r2VarD.x(y2Var, Integer.valueOf(r2VarD.r(y2Var, 0) + 1));
        y2 y2Var2 = y2.USERINFO_EMOJI_WETYPE_AD_FIRST_SHOW_TIME_LONG_SYNC;
        if (r2VarD.t(y2Var2, -1L) == -1) {
            r2VarD.x(y2Var2, Long.valueOf(System.currentTimeMillis()));
        }
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public String getPath() {
        int i16 = this.f299235f;
        return i16 != 3 ? i16 != 6 ? "fulltext_input_wxkeyboard" : "custom_emoji_wetype" : "attach_voiceinput_wxkeyboard";
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public View h() {
        return this.f299233d;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean i(boolean z16) {
        m2.j("MicroMsg.WetypeGuideHolder", "showRedPoint: " + z16, null);
        if (z16) {
            View view = this.f299239m;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/emoji/util/WetypeGuideHolder", "showRedPoint", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/emoji/util/WetypeGuideHolder", "showRedPoint", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return true;
        }
        View view2 = this.f299239m;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/emoji/util/WetypeGuideHolder", "showRedPoint", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/emoji/util/WetypeGuideHolder", "showRedPoint", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return true;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean j(boolean z16) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean k(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public void l(boolean z16, com.tencent.mm.plugin.newtips.model.q qVar) {
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean m(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean n(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean o(boolean z16) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public void p(com.tencent.mm.plugin.newtips.model.q qVar, boolean z16) {
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean q(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean r() {
        return false;
    }
}
