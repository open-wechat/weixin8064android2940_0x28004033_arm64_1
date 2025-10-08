package it2;

import android.view.View;
import com.tencent.mm.plugin.gallery.picker.GalleryPickerFragment;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ GalleryPickerFragment f272377d;

    public b(GalleryPickerFragment galleryPickerFragment) {
        this.f272377d = galleryPickerFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/picker/GalleryPickerFragment$initGalleryView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f272377d.f130070g = !r7.f130070g;
        throw null;
    }
}
