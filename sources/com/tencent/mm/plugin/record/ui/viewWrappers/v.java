package com.tencent.mm.plugin.record.ui.viewWrappers;

import android.content.res.Resources;
import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import pz4.g0;
import tw4.g4;
import tw4.n4;

/* loaded from: classes7.dex */
public class v implements n4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Resources f146362a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y f146363b;

    public v(y yVar, Resources resources) {
        this.f146363b = yVar;
        this.f146362a = resources;
    }

    @Override // tw4.n4
    public void a(g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo) throws JSONException {
        y yVar = this.f146363b;
        g4Var.c(0, 0, 0, yVar.f146373i.f146374a.getString(R.string.f46330sr), R.raw.icons_filled_copy);
        if (!com.tencent.mm.app.plugin.k.a() || yVar.f146368d == null) {
            return;
        }
        if (!yVar.f146369e) {
            g4Var.c(0, 2, 0, yVar.f146373i.f146374a.getString(R.string.b46), R.raw.translate_off_filled);
            g4Var.c(0, 4, 0, yVar.f146373i.f146374a.getString(R.string.lsg), R.raw.language_transfer_filled);
            g4Var.c(0, 3, 0, yVar.f146373i.f146374a.getString(R.string.b3s), R.raw.icons_filled_feedback_error);
        } else if (yVar.f146370f.f319688e != 2) {
            g4Var.c(0, 1, 0, yVar.f146373i.f146374a.getString(R.string.b4a), R.raw.icons_filled_translate);
        } else {
            g4Var.c(0, 2, 0, yVar.f146373i.f146374a.getString(R.string.b46), R.raw.translate_off_filled);
        }
        z zVar = yVar.f146373i;
        g0.a(zVar.f146378e, g4Var, this.f146362a, yVar.f146371g.f345980a.f416081f, zVar.f146377d.V0(), x8.u1(yVar.f146373i.f146377d.Y1(), yVar.f146373i.f146377d.V0()), yVar.f146373i.f146377d.P0(), 2);
    }
}
