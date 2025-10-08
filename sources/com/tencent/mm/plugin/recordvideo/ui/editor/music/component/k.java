package com.tencent.mm.plugin.recordvideo.ui.editor.music.component;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ u f146959d;

    public k(u uVar) {
        this.f146959d = uVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicOptionComponent$initLyrics$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        u uVar = this.f146959d;
        boolean z16 = !uVar.g(3);
        u.p(uVar, z16, false, true, 2, null);
        if (z16 && !uVar.g(1)) {
            uVar.m();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicOptionComponent$initLyrics$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
