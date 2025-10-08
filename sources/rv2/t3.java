package rv2;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.game.media.GameVideoDownloadUI;
import com.tencent.mm.vfs.w6;

/* loaded from: classes10.dex */
public class t3 implements vt2.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f349975a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ GameVideoDownloadUI f349976b;

    public t3(GameVideoDownloadUI gameVideoDownloadUI, View view) {
        this.f349976b = gameVideoDownloadUI;
        this.f349975a = view;
    }

    public void a(String str, int i16, int i17) {
        if (str != null && str.endsWith(".temp")) {
            String strReplace = str.replace(".temp", "");
            w6.x(str, strReplace);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameVideoDownloadUI", "download videoPath:%s", strReplace);
            str = strReplace;
        }
        GameVideoDownloadUI gameVideoDownloadUI = this.f349976b;
        if (i16 == 0) {
            com.tencent.mm.game.report.l.f(gameVideoDownloadUI.f131644g, 87, 8760, 0, 48, gameVideoDownloadUI.f131648n, gameVideoDownloadUI.f131653s, vd0.a.a(gameVideoDownloadUI.f131646i, gameVideoDownloadUI.M6(0)));
            com.tencent.mm.sdk.platformtools.x3.h(new s3(this));
            Intent intent = new Intent();
            intent.putExtras(gameVideoDownloadUI.getIntent().getExtras());
            intent.putExtra("video_path", str);
            oq4.l.n(gameVideoDownloadUI.f131644g, "game", ".media.GameVideoEditorProxyUI", intent, 223);
            return;
        }
        if (i16 != 2) {
            return;
        }
        com.tencent.mm.game.report.l.f(gameVideoDownloadUI.f131644g, 87, 8760, 0, 56, gameVideoDownloadUI.f131648n, gameVideoDownloadUI.f131653s, vd0.a.a(gameVideoDownloadUI.f131646i, gameVideoDownloadUI.M6(i17)));
        int i18 = gameVideoDownloadUI.f131646i;
        if (i18 == 3) {
            ds.r0 r0Var = (ds.r0) bv4.n0.c(ds.r0.class);
            ((cs.s0) r0Var).da(gameVideoDownloadUI.f131647m, "video download err:" + i17, gameVideoDownloadUI.f131648n, -3, "video download err:" + i17);
        } else if (i18 == 5) {
            gameVideoDownloadUI.setResult(-1, new Intent().putExtra("webview_callback_err", 2));
        }
        gameVideoDownloadUI.finish();
    }
}
