package com.tencent.mm.plugin.mv.ui.uic;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class m6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ n6 f142478d;

    /* renamed from: e */
    public final /* synthetic */ int f142479e;

    public m6(n6 n6Var, int i16) {
        this.f142478d = n6Var;
        this.f142479e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/uic/MusicMvPreviewTrackUIC$TrackItemConvert$onBindViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f8 f8Var = this.f142478d.f142515e;
        if (f8Var != null) {
            f8Var.select(this.f142479e);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/uic/MusicMvPreviewTrackUIC$TrackItemConvert$onBindViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
