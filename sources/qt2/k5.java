package qt2;

import android.view.View;
import com.tencent.mm.plugin.gallery.ui.SmartGalleryUI;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class k5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SmartGalleryUI f339915d;

    public k5(SmartGalleryUI smartGalleryUI) {
        this.f339915d = smartGalleryUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/ui/SmartGalleryUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = SmartGalleryUI.f130218x;
        SmartGalleryUI smartGalleryUI = this.f339915d;
        smartGalleryUI.setResult(1);
        smartGalleryUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/SmartGalleryUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
