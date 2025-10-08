package qt2;

import android.view.View;
import com.tencent.mm.plugin.gallery.ui.SmartGalleryUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class g5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SmartGalleryUI f339826d;

    public g5(SmartGalleryUI smartGalleryUI) {
        this.f339826d = smartGalleryUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/ui/SmartGalleryUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SmartGalleryUI smartGalleryUI = this.f339826d;
        if (x8.J0(smartGalleryUI.f130220f.getText())) {
            smartGalleryUI.setResult(-2, smartGalleryUI.getIntent().putExtra("send_raw_img", smartGalleryUI.f130234w));
            smartGalleryUI.finish();
        } else {
            smartGalleryUI.f130220f.setText("");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/SmartGalleryUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
