package pt2;

import android.view.View;
import com.tencent.mm.plugin.gallery.picker.view.ImageCropUI;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class q implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ImageCropUI f330680d;

    public q(ImageCropUI imageCropUI) {
        this.f330680d = imageCropUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/picker/view/ImageCropUI$initMMView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = ImageCropUI.E;
        this.f330680d.M6().i();
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/picker/view/ImageCropUI$initMMView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
