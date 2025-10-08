package rv2;

import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.platformtools.ExportFileUtil;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.vfs.r6;

/* loaded from: classes10.dex */
public class k3 implements dm.m {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f349875d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f349876e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m3 f349877f;

    public k3(m3 m3Var, long j16, String str) {
        this.f349877f = m3Var;
        this.f349875d = j16;
        this.f349876e = str;
    }

    @Override // dm.m
    public void e(String str, int i16, dm.g gVar) {
        m3 m3Var = this.f349877f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameVideoDownloadPerform", "download video mediaId:%s, rawMediaId:%s", str, m3Var.f349900b);
        if (m3Var.f349900b.equals(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameVideoDownloadPerform", "download video cost time:%d", Long.valueOf(System.currentTimeMillis() - this.f349875d));
            String str2 = this.f349876e;
            if (i16 == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameVideoDownloadPerform", "download video[%s] success", str2);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameVideoDownloadPerform", "download video[%s] fail, ret:%d", str2, Integer.valueOf(i16));
            }
            MMActivity mMActivity = m3Var.f349899a;
            if (i16 == 0 && !TextUtils.isEmpty(m3Var.f349901c)) {
                r6 r6Var = new r6(m3Var.f349901c);
                if (r6Var.m()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameVideoDownloadPerform", "download file size:%d", Long.valueOf(r6Var.z()));
                    n70.b0 b0Var = (n70.b0) bv4.n0.c(n70.b0.class);
                    String str3 = m3Var.f349901c;
                    ((m70.g) b0Var).getClass();
                    String strD = ExportFileUtil.d(com.tencent.mm.sdk.platformtools.a3.f181960a, str3, null, null);
                    if (strD != null) {
                        mt4.c.f(strD, com.tencent.mm.sdk.platformtools.a3.f181960a);
                    }
                    mMActivity.setResult(-1, new Intent().putExtra("ret_info", String.valueOf(0)));
                    mMActivity.finish();
                    return;
                }
            }
            mMActivity.setResult(-1, new Intent().putExtra("ret_info", String.valueOf(i16)));
            mMActivity.finish();
        }
    }

    @Override // dm.m
    public void f(String str, long j16, long j17) {
        if (!this.f349877f.f349900b.equals(str) || j17 == 0) {
            return;
        }
        com.tencent.mm.sdk.platformtools.x3.h(new j3(this, j16, j17));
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
