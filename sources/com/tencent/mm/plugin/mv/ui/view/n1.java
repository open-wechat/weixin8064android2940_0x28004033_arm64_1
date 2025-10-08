package com.tencent.mm.plugin.mv.ui.view;

import android.view.View;
import java.util.ArrayList;
import wq4.gh4;

/* loaded from: classes7.dex */
public final class n1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m1 f143089d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MusicMvCommentView f143090e;

    public n1(m1 m1Var, MusicMvCommentView musicMvCommentView) {
        this.f143089d = m1Var;
        this.f143090e = musicMvCommentView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/view/MusicMvCommentView$MusicCommentConverter$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        gh4 gh4Var = this.f143089d.f143080d.f143102a;
        long j16 = gh4Var.f399914o;
        String str = gh4Var.f399915p;
        if (str == null) {
            str = "";
        }
        jb3.a aVar = this.f143090e.f142849g;
        if (aVar != null) {
            aVar.c(j16, str);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/view/MusicMvCommentView$MusicCommentConverter$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
