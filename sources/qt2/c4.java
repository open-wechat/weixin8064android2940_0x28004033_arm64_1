package qt2;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.ui.ImagePreviewUI;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class c4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f339771d;

    /* renamed from: e */
    public final /* synthetic */ d4 f339772e;

    public c4(d4 d4Var, String str) {
        this.f339772e = d4Var;
        this.f339771d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        ImagePreviewUI imagePreviewUI = this.f339772e.f339783f;
        int i16 = ImagePreviewUI.S1;
        if (imagePreviewUI.isDestroyed() || imagePreviewUI.isFinishing()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImagePreviewUI", "refreshSumRawSize abort, AlbumPreviewUI isDestroyed||isFinishing", null);
            return;
        }
        TextView textView = imagePreviewUI.f130204y;
        String str = this.f339771d;
        textView.setVisibility(x8.K0(str) ? 8 : 0);
        imagePreviewUI.f130204y.setText(imagePreviewUI.getString(R.string.fi0, str));
    }
}
