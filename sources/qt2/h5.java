package qt2;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.gallery.ui.SmartGalleryUI;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class h5 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SmartGalleryUI f339856d;

    public h5(SmartGalleryUI smartGalleryUI) {
        this.f339856d = smartGalleryUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/ui/SmartGalleryUI$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        SmartGalleryUI smartGalleryUI = this.f339856d;
        if (!smartGalleryUI.f130232u) {
            smartGalleryUI.f130232u = true;
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/gallery/ui/SmartGalleryUI$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
