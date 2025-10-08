package jv1;

import android.view.View;
import com.tencent.mm.plugin.emojicapture.ui.preview.StickerPreviewView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StickerPreviewView f284342d;

    public i(StickerPreviewView stickerPreviewView) {
        this.f284342d = stickerPreviewView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emojicapture/ui/preview/StickerPreviewView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f284342d.D.m(false);
        ie0.a.h(this, "com/tencent/mm/plugin/emojicapture/ui/preview/StickerPreviewView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
