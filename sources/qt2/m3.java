package qt2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.ui.ImagePreviewUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class m3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImagePreviewUI f339930d;

    public m3(ImagePreviewUI imagePreviewUI) {
        this.f339930d = imagePreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/ui/ImagePreviewUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ImagePreviewUI imagePreviewUI = this.f339930d;
        imagePreviewUI.E.performClick();
        if (imagePreviewUI.F) {
            imagePreviewUI.G.setContentDescription(imagePreviewUI.getResources().getString(R.string.fhk));
        } else {
            imagePreviewUI.G.setContentDescription(imagePreviewUI.getResources().getString(R.string.fhm));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/ImagePreviewUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
