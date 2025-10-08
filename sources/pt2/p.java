package pt2;

import android.view.View;
import com.tencent.mm.plugin.gallery.picker.view.ImageCropUI;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ImageCropUI f330678d;

    public p(ImageCropUI imageCropUI) {
        this.f330678d = imageCropUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/picker/view/ImageCropUI$initMMView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ImageCropUI.K6(this.f330678d);
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/picker/view/ImageCropUI$initMMView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
