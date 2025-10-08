package com.tencent.mm.plugin.textstatus.ui;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class q2 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StatusAlbumUI f164254d;

    public q2(StatusAlbumUI statusAlbumUI) {
        this.f164254d = statusAlbumUI;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/StatusAlbumUI$longClickListener$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        Object tag = view.getTag(R.id.ipp);
        u54.a aVar = tag instanceof u54.a ? (u54.a) tag : null;
        if (aVar == null) {
            ie0.a.i(true, this, "com/tencent/mm/plugin/textstatus/ui/StatusAlbumUI$longClickListener$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            return true;
        }
        StatusAlbumUI statusAlbumUI = this.f164254d;
        Activity context = statusAlbumUI.getContext();
        if (context == null) {
            ie0.a.i(true, this, "com/tencent/mm/plugin/textstatus/ui/StatusAlbumUI$longClickListener$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            return true;
        }
        LayoutInflater.from(context);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) context, 1, false);
        tw4.g4 g4Var = new tw4.g4(context);
        new tw4.g4(context);
        o2 o2Var = o2.f164210d;
        b64.f fVar = aVar.f370157e;
        String str = fVar != null ? fVar.field_StatusID : null;
        if (str == null) {
            ie0.a.i(true, this, "com/tencent/mm/plugin/textstatus/ui/StatusAlbumUI$longClickListener$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            return true;
        }
        p2 p2Var = new p2(statusAlbumUI, context, str);
        g4Var.clear();
        tw4.g4 g4Var2 = new tw4.g4(context);
        o2Var.onCreateMMMenu(g4Var2);
        if (g4Var2.z()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMSubMenuHelper", "show, menu empty", null);
        } else {
            i1Var.f198461i = o2Var;
            i1Var.f198469q = p2Var;
            i1Var.f198453d = null;
            i1Var.E = null;
            i1Var.u();
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/textstatus/ui/StatusAlbumUI$longClickListener$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
