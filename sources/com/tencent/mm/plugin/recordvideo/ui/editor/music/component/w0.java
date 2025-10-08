package com.tencent.mm.plugin.recordvideo.ui.editor.music.component;

import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class w0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a1 f147000d;

    public w0(a1 a1Var) {
        this.f147000d = a1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        EditText editText;
        Editable text;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicSearchInputComponent$initSearchInputViews$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a1 a1Var = this.f147000d;
        EditText editText2 = a1Var.f146904p;
        boolean z16 = false;
        if (editText2 != null && (text = editText2.getText()) != null) {
            if (!(text.length() == 0)) {
                z16 = true;
            }
        }
        if (z16 && (editText = a1Var.f146904p) != null) {
            editText.setText((CharSequence) null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicSearchInputComponent$initSearchInputViews$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
