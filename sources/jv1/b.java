package jv1;

import android.view.View;
import com.tencent.mm.plugin.emojicapture.ui.preview.StickerPreviewChangeMode;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StickerPreviewChangeMode f284332d;

    public b(StickerPreviewChangeMode stickerPreviewChangeMode) {
        this.f284332d = stickerPreviewChangeMode;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emojicapture/ui/preview/StickerPreviewChangeMode$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.l onModeSelected = this.f284332d.getOnModeSelected();
        if (onModeSelected != null) {
            onModeSelected.invoke(1);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/emojicapture/ui/preview/StickerPreviewChangeMode$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
