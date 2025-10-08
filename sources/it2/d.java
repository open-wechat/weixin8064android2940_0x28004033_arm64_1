package it2;

import android.view.View;
import com.tencent.mm.plugin.gallery.picker.GalleryPickerFragment;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ GalleryPickerFragment f272378d;

    public d(GalleryPickerFragment galleryPickerFragment) {
        this.f272378d = galleryPickerFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/picker/GalleryPickerFragment$initPreviewContainer$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f272378d.getClass();
        o.o("appBarLayout");
        throw null;
    }
}
