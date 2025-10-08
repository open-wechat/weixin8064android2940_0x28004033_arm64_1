package com.tencent.mm.plugin.fav.ui.gallery;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class d1 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f95344d;

    public d1(e1 e1Var) {
        this.f95344d = e1Var;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/gallery/MediaHistoryGalleryAdapter$ViewHolder$4", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        e1 e1Var = this.f95344d;
        o55.r rVar = new o55.r(e1Var.f95354n.f95356d, e1Var.f95347d);
        rVar.C = true;
        rVar.f316751y = new b1(this);
        rVar.f316750x = new c1(this, view);
        int[] iArr = new int[2];
        e1Var.f95347d.getLocationInWindow(iArr);
        int i16 = iArr[0];
        int i17 = iArr[1];
        int width = e1Var.f95347d.getWidth();
        m2.j("MicroMsg.MediaHistoryGalleryAdapter", "onLongClick view x = " + i16 + ", width = " + width + ", view y = " + i17, null);
        rVar.n(i16 + (width / 2), i17);
        ie0.a.i(true, this, "com/tencent/mm/plugin/fav/ui/gallery/MediaHistoryGalleryAdapter$ViewHolder$4", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
