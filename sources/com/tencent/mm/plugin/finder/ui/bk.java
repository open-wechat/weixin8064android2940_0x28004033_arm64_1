package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes10.dex */
public final class bk implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ck f121290d;

    public bk(ck ckVar) {
        this.f121290d = ckVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/MaasAlbumTemplateHelper$setupClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((ps0.i) ((fs0.g) bv4.n0.c(fs0.g.class))).getClass();
        gs0.g gVar = gs0.g.f255585a;
        boolean zA = gVar.a("scene_finder_v2");
        ck ckVar = this.f121290d;
        if (zA) {
            FinderAlbumUI finderAlbumUI = ckVar.f121323a;
            finderAlbumUI.getClass();
            ArrayList arrayList2 = new ArrayList(finderAlbumUI.f130129m.f339701g);
            if (!arrayList2.isEmpty()) {
                gi3.e.f247261c.f247262a = finderAlbumUI;
                finderAlbumUI.H7(arrayList2);
            }
            ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/MaasAlbumTemplateHelper$setupClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        ((ps0.i) ((fs0.g) bv4.n0.c(fs0.g.class))).getClass();
        boolean z16 = gVar.b().getBoolean("scene_finder_v2".concat("_requested"), false);
        com.tencent.mm.sdk.platformtools.m2.j("MaasPermissionCheckHelp", "hasRequested for scene_finder_v2, hasRequestes: " + z16, null);
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MaasAlbumTemplateHelper", "requested maas permission and denied", null);
            ck.a(ckVar, true);
        } else {
            ck.b(ckVar);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/MaasAlbumTemplateHelper$setupClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
