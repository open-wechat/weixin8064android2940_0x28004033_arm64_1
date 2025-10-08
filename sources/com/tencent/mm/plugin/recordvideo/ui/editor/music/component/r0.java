package com.tencent.mm.plugin.recordvideo.ui.editor.music.component;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;
import java.util.ArrayList;
import java.util.Collections;
import wq4.ks;

/* loaded from: classes12.dex */
public final class r0 implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ a1 f146974d;

    public r0(a1 a1Var) {
        this.f146974d = a1Var;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) {
        EditorAudioView.a aVar;
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        yj3.d dVar = (yj3.d) holder.f20435i;
        String str = dVar.f437391d.f403403e;
        a1 a1Var = this.f146974d;
        TextView textView = a1Var.f146912x;
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = a1Var.f146912x;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        View view2 = a1Var.f146909u;
        if (view2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicSearchInputComponent", "showSearchCategoryTitle", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicSearchInputComponent", "showSearchCategoryTitle", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ks ksVar = dVar.f437391d;
        a1Var.f146914z = ksVar.f403403e;
        b1 b1Var = b1.f146919e;
        a1Var.f146898J = b1Var;
        a1Var.i(false, b1Var, ksVar);
        pj3.d dVar2 = a1Var.F;
        if (dVar2 == null || (aVar = ((e) dVar2).f146936a.f146947o) == null) {
            return;
        }
        aVar.h(ksVar, view, true);
    }
}
