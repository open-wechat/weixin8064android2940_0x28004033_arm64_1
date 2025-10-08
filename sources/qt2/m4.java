package qt2;

import android.graphics.Rect;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.ui.ImagePreviewUI;

/* loaded from: classes3.dex */
public class m4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImagePreviewUI f339931d;

    public m4(ImagePreviewUI imagePreviewUI) {
        this.f339931d = imagePreviewUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        ImagePreviewUI imagePreviewUI = this.f339931d;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imagePreviewUI.U.getLayoutParams();
        imagePreviewUI.getWindow().getDecorView().getWindowVisibleDisplayFrame(new Rect());
        marginLayoutParams.topMargin = (int) (r2.top + imagePreviewUI.getResources().getDimension(R.dimen.f36438ay));
        imagePreviewUI.U.setLayoutParams(marginLayoutParams);
    }
}
