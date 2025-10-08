package com.tencent.mm.plugin.finder.view;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class fj implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f124201d;

    /* renamed from: e */
    public final /* synthetic */ gj f124202e;

    /* renamed from: f */
    public final /* synthetic */ iq f124203f;

    /* renamed from: g */
    public final /* synthetic */ ij f124204g;

    public fj(int i16, gj gjVar, iq iqVar, ij ijVar) {
        this.f124201d = i16;
        this.f124202e = gjVar;
        this.f124203f = iqVar;
        this.f124204g = ijVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        iq iqVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderSubtitleSettingBottomSheet$RecycleViewAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        gj gjVar = this.f124202e;
        int i16 = gjVar.f124254d;
        int i17 = this.f124201d;
        if (i17 != i16) {
            List list = gjVar.f124255e;
            if (list != null && (iqVar = (iq) ph5.n0.Y(list, i16)) != null) {
                iqVar.f124410c = false;
                gjVar.notifyItemChanged(gjVar.f124254d);
            }
            iq iqVar2 = this.f124203f;
            iqVar2.f124410c = true;
            gjVar.notifyItemChanged(i17);
            gjVar.f124254d = i17;
            hq hqVar = gjVar.f124256f;
            ij ijVar = this.f124204g;
            if (hqVar != null) {
                hqVar.a(iqVar2, ijVar.f124360a);
            }
            ((com.tencent.mm.ui.widget.dialog.x3) ((oh5.n) ijVar.f124361b).getValue()).dismiss();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderSubtitleSettingBottomSheet$RecycleViewAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
