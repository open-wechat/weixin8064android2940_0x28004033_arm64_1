package qt2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.ui.ImagePreviewUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class q4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImagePreviewUI f339986d;

    public q4(ImagePreviewUI imagePreviewUI) {
        this.f339986d = imagePreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/ui/ImagePreviewUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ImagePreviewUI imagePreviewUI = this.f339986d;
        imagePreviewUI.f130199w.performClick();
        if (imagePreviewUI.f130189r) {
            imagePreviewUI.f130201x.setContentDescription(imagePreviewUI.getResources().getString(R.string.fhk));
        } else {
            imagePreviewUI.f130201x.setContentDescription(imagePreviewUI.getResources().getString(R.string.fhm));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/ImagePreviewUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
