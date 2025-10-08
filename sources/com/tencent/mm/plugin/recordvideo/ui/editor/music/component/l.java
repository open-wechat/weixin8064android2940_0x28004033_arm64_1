package com.tencent.mm.plugin.recordvideo.ui.editor.music.component;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f146960d;

    public l(u uVar) {
        this.f146960d = uVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicOptionComponent$initMuteMusic$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f146960d.m();
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicOptionComponent$initMuteMusic$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
