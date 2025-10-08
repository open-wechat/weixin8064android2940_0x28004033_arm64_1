package qt2;

import android.view.KeyEvent;
import android.widget.TextView;
import com.tencent.mm.plugin.gallery.ui.SmartGalleryUI;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class i5 implements TextView.OnEditorActionListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SmartGalleryUI f339873d;

    public i5(SmartGalleryUI smartGalleryUI) {
        this.f339873d = smartGalleryUI;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) throws Throwable {
        if (3 != i16) {
            return false;
        }
        String string = textView.getText().toString();
        if (x8.K0(string)) {
            return false;
        }
        SmartGalleryUI.K6(this.f339873d, string, true);
        return true;
    }
}
