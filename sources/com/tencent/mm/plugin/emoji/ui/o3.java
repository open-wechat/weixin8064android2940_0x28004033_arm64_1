package com.tencent.mm.plugin.emoji.ui;

import android.graphics.Rect;
import android.util.Size;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class o3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmoticonEditorActivityDirectFinder f92662d;

    public o3(EmoticonEditorActivityDirectFinder emoticonEditorActivityDirectFinder) {
        this.f92662d = emoticonEditorActivityDirectFinder;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/EmoticonEditorActivityDirectFinder$setupButtons$$inlined$onClicked$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EmoticonEditorActivityDirectFinder emoticonEditorActivityDirectFinder = this.f92662d;
        emoticonEditorActivityDirectFinder.f92390w = true;
        Size size = (Size) ((kotlinx.coroutines.flow.g3) emoticonEditorActivityDirectFinder.P6().f386020d).getValue();
        Rect videoClipBounds = emoticonEditorActivityDirectFinder.O6().getVideoClipBounds();
        if (videoClipBounds == null) {
            videoClipBounds = new Rect(0, 0, size.getWidth(), size.getHeight());
        }
        emoticonEditorActivityDirectFinder.N6(videoClipBounds);
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/EmoticonEditorActivityDirectFinder$setupButtons$$inlined$onClicked$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
