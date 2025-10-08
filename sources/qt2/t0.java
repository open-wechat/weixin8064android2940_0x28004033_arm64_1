package qt2;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class t0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f340033d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u0 f340034e;

    public t0(u0 u0Var, String str) {
        this.f340034e = u0Var;
        this.f340033d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        AlbumPreviewUI albumPreviewUI = this.f340034e.f340047e;
        int i16 = AlbumPreviewUI.f130122b2;
        if (albumPreviewUI.isDestroyed() || albumPreviewUI.isFinishing()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AlbumPreviewUI", "refreshSumRawSize abort, AlbumPreviewUI isDestroyed||isFinishing", null);
            return;
        }
        TextView textView = albumPreviewUI.f130143u;
        String str = this.f340033d;
        textView.setVisibility(x8.K0(str) ? 8 : 0);
        albumPreviewUI.f130143u.setText(albumPreviewUI.getString(R.string.f48026fi0, str));
    }
}
