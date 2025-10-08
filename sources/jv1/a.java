package jv1;

import android.view.View;
import com.tencent.mm.plugin.emojicapture.ui.preview.StickerPreviewChangeMode;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ StickerPreviewChangeMode f284331d;

    public a(StickerPreviewChangeMode stickerPreviewChangeMode) {
        this.f284331d = stickerPreviewChangeMode;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emojicapture/ui/preview/StickerPreviewChangeMode$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.l onModeSelected = this.f284331d.getOnModeSelected();
        if (onModeSelected != null) {
            onModeSelected.invoke(0);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/emojicapture/ui/preview/StickerPreviewChangeMode$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
