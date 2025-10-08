package com.tencent.mm.pluginsdk.ui.chat;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import wq4.f96;

/* loaded from: classes9.dex */
public final class w9 implements com.tencent.mm.plugin.newtips.model.a {

    /* renamed from: d, reason: collision with root package name */
    public final View f180294d;

    /* renamed from: e, reason: collision with root package name */
    public final v9 f180295e;

    /* renamed from: f, reason: collision with root package name */
    public final int f180296f;

    /* renamed from: g, reason: collision with root package name */
    public final LinearLayout f180297g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f180298h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f180299i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f180300m;

    public w9(Context context, View rootView, v9 callback, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(rootView, "rootView");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f180294d = rootView;
        this.f180295e = callback;
        this.f180296f = i16;
        View viewFindViewById = rootView.findViewById(R.id.plm);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById;
        this.f180297g = linearLayout;
        View viewFindViewById2 = rootView.findViewById(R.id.plo);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f180298h = (TextView) viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R.id.pln);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f180299i = (TextView) viewFindViewById3;
        linearLayout.setOnClickListener(new u9(this, context));
        if (!com.tencent.mm.sdk.platformtools.x8.K0(c())) {
            this.f180300m = true;
        }
        jc3.i.ga().k(this);
    }

    public final int a() {
        int i16 = this.f180296f;
        if (i16 == 3) {
            return 47;
        }
        return i16 == 6 ? 54 : 49;
    }

    public final String b() {
        return this.f180298h.getText().toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0100 A[Catch: Exception -> 0x0114, TryCatch #0 {Exception -> 0x0114, blocks: (B:18:0x0068, B:20:0x0082, B:21:0x00b5, B:32:0x00f6, B:34:0x0100, B:36:0x0106, B:24:0x00e0, B:27:0x00ea), top: B:47:0x0068 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0112  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String c() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 309
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.ui.chat.w9.c():java.lang.String");
    }

    public final boolean d() {
        Pair pairC = jc3.i.ga().c(new nc3.c(a()));
        return pairC.first == com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_REDPOINT && pairC.second != null;
    }

    public final void e(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WetypeGuideHolder", "refresh %s", Boolean.valueOf(z16));
        LinearLayout linearLayout = this.f180297g;
        if (!z16) {
            if (linearLayout.getVisibility() == 0) {
                linearLayout.setVisibility(4);
                return;
            }
            return;
        }
        String strC = c();
        if (com.tencent.mm.sdk.platformtools.x8.K0(strC)) {
            this.f180300m = false;
            linearLayout.setVisibility(8);
            return;
        }
        if (!this.f180300m) {
            ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
            jc3.i.ga().n(a());
        }
        linearLayout.setVisibility(0);
        this.f180298h.setText(strC);
        this.f180295e.b(d());
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public String getPath() {
        int i16 = this.f180296f;
        return i16 == 3 ? "attach_voiceinput_wxkeyboard" : i16 == 6 ? "custom_emoji_wetype" : "fulltext_input_wxkeyboard";
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public View h() {
        return this.f180294d;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean i(boolean z16) {
        TextView textView = this.f180299i;
        if (z16) {
            textView.setVisibility(0);
            return true;
        }
        textView.setVisibility(8);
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
