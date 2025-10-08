package com.tencent.mm.plugin.mv.ui.shake;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class q implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ t f142144d;

    /* renamed from: e */
    public final /* synthetic */ r f142145e;

    public q(t tVar, r rVar) {
        this.f142144d = tVar;
        this.f142145e = rVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/shake/MusicShakeLyricAdapter$MusicLyricViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        s sVar = this.f142144d.f142147d;
        this.f142145e.getAdapterPosition();
        sVar.getClass();
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/shake/MusicShakeLyricAdapter$MusicLyricViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
