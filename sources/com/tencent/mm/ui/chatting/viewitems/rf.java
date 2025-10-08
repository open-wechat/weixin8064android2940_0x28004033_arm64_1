package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;
import org.json.JSONException;

/* loaded from: classes7.dex */
public class rf implements tw4.n4 {

    /* renamed from: a */
    public final /* synthetic */ Context f192290a;

    /* renamed from: b */
    public final /* synthetic */ hf f192291b;

    /* renamed from: c */
    public final /* synthetic */ boolean f192292c;

    /* renamed from: d */
    public final /* synthetic */ boolean f192293d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.storage.i8 f192294e;

    /* renamed from: f */
    public final /* synthetic */ tf f192295f;

    public rf(tf tfVar, Context context, hf hfVar, boolean z16, boolean z17, com.tencent.mm.storage.i8 i8Var) {
        this.f192295f = tfVar;
        this.f192290a = context;
        this.f192291b = hfVar;
        this.f192292c = z16;
        this.f192293d = z17;
        this.f192294e = i8Var;
    }

    @Override // tw4.n4
    public void a(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo) throws JSONException {
        g4Var.clear();
        Context context = this.f192290a;
        g4Var.c(0, 0, 0, context.getResources().getString(R.string.sr), R.raw.icons_filled_copy);
        hf hfVar = this.f192291b;
        CharSequence charSequenceA = hfVar.f191398b.a();
        gt gtVar = (gt) hfVar.f191398b.getTag();
        int i16 = gtVar != null ? nt0.s9.i(gtVar.f180291a) : 0;
        if (i16 == 0) {
            i16 = charSequenceA.length();
        }
        if (i16 <= 0 || i16 >= charSequenceA.length()) {
            g4Var.c(0, 1, 0, context.getResources().getString(R.string.gv1), R.raw.icons_filled_allselect);
        }
        g4Var.c(0, 2, 0, context.getResources().getString(R.string.guy), R.raw.icons_filled_share);
        g4Var.c(0, 3, 0, context.getResources().getString(R.string.c__), R.raw.icons_filled_favorites);
        if (!this.f192292c) {
            g4Var.c(0, 4, 0, context.getResources().getString(R.string.b44), R.raw.icons_filled_search_logo);
        }
        if (this.f192293d) {
            g4Var.c(0, 136, 0, view.getContext().getString(R.string.b3v), R.raw.icons_filled_quote);
        }
        kj1.x xVar = (kj1.x) bv4.n0.c(kj1.x.class);
        tf tfVar = this.f192295f;
        String strDa = ((kj1.y) xVar).da(tfVar.f192711t.toString());
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strDa)) {
            hfVar.f191402f.X = new b0(tfVar, tfVar.f192710s, strDa);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(strDa)) {
            hfVar.f191402f.X = null;
        }
        tfVar.z(tfVar.f192710s, this.f192294e, 1, !com.tencent.mm.sdk.platformtools.x8.K0(strDa), tfVar.f192711t.toString(), true, "65_" + nt0.kc.c(), 3);
    }
}
