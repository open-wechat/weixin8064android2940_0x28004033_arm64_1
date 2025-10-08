package rv2;

import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.plugin.game.media.GameVideoDownloadUI;

/* loaded from: classes10.dex */
public class r3 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameVideoDownloadUI f349942d;

    public r3(GameVideoDownloadUI gameVideoDownloadUI) {
        this.f349942d = gameVideoDownloadUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        GameVideoDownloadUI gameVideoDownloadUI = this.f349942d;
        int i17 = gameVideoDownloadUI.f131646i;
        if (i17 == 3) {
            ((cs.s0) ((ds.r0) bv4.n0.c(ds.r0.class))).da(gameVideoDownloadUI.f131647m, "video download cancel", gameVideoDownloadUI.f131648n, -2, "video download cancel");
        } else if (i17 == 5) {
            gameVideoDownloadUI.setResult(-1, new Intent().putExtra("webview_callback_err", 1));
        }
        gameVideoDownloadUI.finish();
    }
}
