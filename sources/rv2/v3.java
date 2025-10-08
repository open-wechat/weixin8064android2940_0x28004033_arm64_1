package rv2;

import android.text.TextUtils;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.media.GameVideoDownloadUI;
import com.tencent.mm.vfs.r6;
import tw4.u7;

/* loaded from: classes10.dex */
public class v3 implements dm.m {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f349997d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f349998e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ vt2.u1 f349999f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ GameVideoDownloadUI f350000g;

    public v3(GameVideoDownloadUI gameVideoDownloadUI, long j16, String str, vt2.u1 u1Var) {
        this.f350000g = gameVideoDownloadUI;
        this.f349997d = j16;
        this.f349998e = str;
        this.f349999f = u1Var;
    }

    @Override // dm.m
    public void e(String str, int i16, dm.g gVar) {
        GameVideoDownloadUI gameVideoDownloadUI = this.f350000g;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameVideoDownloadUI", "download video mediaId:%s, rawMediaId:%s", str, gameVideoDownloadUI.f131645h);
        if (gameVideoDownloadUI.f131645h.equals(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameVideoDownloadUI", "download video cost time:%d", Long.valueOf(System.currentTimeMillis() - this.f349997d));
            String str2 = this.f349998e;
            if (i16 == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameVideoDownloadUI", "download video[%s] success", str2);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameVideoDownloadUI", "download video[%s] fail, ret:%d", str2, Integer.valueOf(i16));
            }
            vt2.u1 u1Var = this.f349999f;
            if (i16 == 0 && !TextUtils.isEmpty(gameVideoDownloadUI.f131649o)) {
                r6 r6Var = new r6(gameVideoDownloadUI.f131649o);
                if (r6Var.m()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameVideoDownloadUI", "download file size:%d", Long.valueOf(r6Var.z()));
                    ((t3) u1Var).a(gameVideoDownloadUI.f131649o, 0, 0);
                    return;
                }
            }
            u7.makeText(gameVideoDownloadUI.f131644g, R.string.fpt, 1).show();
            if (u1Var != null) {
                ((t3) u1Var).a(gameVideoDownloadUI.f131649o, 2, i16);
            }
        }
    }

    @Override // dm.m
    public void f(String str, long j16, long j17) {
        if (!this.f350000g.f131645h.equals(str) || j17 == 0) {
            return;
        }
        com.tencent.mm.sdk.platformtools.x3.h(new u3(this, j16, j17));
    }

    @Override // dm.m
    public void onDataAvailable(String str, long j16, long j17) {
    }

    @Override // dm.m
    public void onM3U8Ready(String str, String str2) {
    }

    @Override // dm.m
    public void onMoovReady(String str, long j16, long j17, CdnLogic.VideoInfo videoInfo) {
    }
}
