package xw3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import iw1.d0;
import rg0.j1;

/* loaded from: classes4.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f427986a = new d();

    /* renamed from: b, reason: collision with root package name */
    public static boolean f427987b;

    public final boolean a() {
        SnsMethodCalculate.markStartTimeMs("enableNewAlbumRecord", "com.tencent.mm.plugin.sns.model.config.SnsAlbumRecordConfig");
        f427987b = pg.a.a(d0.clicfg_sns_cancel_camera_sheet, 0) == 2;
        int iR = j1.u().d().r(y2.USERINFO_SNS_NEW_ALBUM_RECORD_INT, 0);
        if (iR == 0) {
            boolean z16 = f427987b;
            SnsMethodCalculate.markEndTimeMs("enableNewAlbumRecord", "com.tencent.mm.plugin.sns.model.config.SnsAlbumRecordConfig");
            return z16;
        }
        if (iR != 2) {
            if (f427987b) {
                m2.j("MicroMsg.SnsAlbumRecordConfig", "enableNewAlbumRecordFlag change to false", null);
                f427987b = false;
            }
            SnsMethodCalculate.markEndTimeMs("enableNewAlbumRecord", "com.tencent.mm.plugin.sns.model.config.SnsAlbumRecordConfig");
            return false;
        }
        if (!f427987b) {
            m2.j("MicroMsg.SnsAlbumRecordConfig", "enableNewAlbumRecordFlag change to true", null);
            f427987b = true;
        }
        SnsMethodCalculate.markEndTimeMs("enableNewAlbumRecord", "com.tencent.mm.plugin.sns.model.config.SnsAlbumRecordConfig");
        return true;
    }
}
