package qt2;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.livephoto.ui.GalleryLivePhotoTagLayout;
import com.tencent.mm.plugin.gallery.ui.ImagePreviewUI;

/* loaded from: classes10.dex */
public class b4 implements tt2.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImagePreviewUI f339739a;

    public b4(ImagePreviewUI imagePreviewUI) {
        this.f339739a = imagePreviewUI;
    }

    public void a(MotionEvent motionEvent) {
        ImagePreviewUI imagePreviewUI = this.f339739a;
        View viewFindViewById = imagePreviewUI.findViewById(R.id.to5);
        int i16 = GalleryLivePhotoTagLayout.f130019n;
        boolean z16 = false;
        if (motionEvent != null && viewFindViewById != null) {
            int rawX = (int) motionEvent.getRawX();
            int rawY = (int) motionEvent.getRawY();
            Rect rect = new Rect();
            viewFindViewById.getGlobalVisibleRect(rect);
            if (viewFindViewById.getVisibility() == 0 && viewFindViewById.isEnabled() && rect.contains(rawX, rawY)) {
                z16 = true;
            }
        }
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImagePreviewUI", "onSingleClick hit live tag button", null);
        } else {
            int i17 = ImagePreviewUI.S1;
            imagePreviewUI.N6();
        }
    }
}
