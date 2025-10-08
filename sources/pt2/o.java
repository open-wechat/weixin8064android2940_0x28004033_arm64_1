package pt2;

import android.view.View;
import com.tencent.mm.plugin.gallery.picker.view.ImageCropUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class o implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ImageCropUI f330676d;

    public o(ImageCropUI imageCropUI) {
        this.f330676d = imageCropUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/picker/view/ImageCropUI$initMMView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("ImageCropReport", "inc: 9", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1361L, (long) 9, 1L);
        this.f330676d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/picker/view/ImageCropUI$initMMView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
