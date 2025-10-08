package com.tencent.mm.plugin.recordvideo.ui.editor.music.component;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class v0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a1 f146997d;

    public v0(a1 a1Var) {
        this.f146997d = a1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicSearchInputComponent$initSearchInputViews$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        qj3.c.a(this.f146997d.f337608d, y.f147012f, null, 2, null);
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicSearchInputComponent$initSearchInputViews$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
