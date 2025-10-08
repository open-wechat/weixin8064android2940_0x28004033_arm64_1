package sv2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class i implements xh3.f {
    /* JADX WARN: Removed duplicated region for block: B:176:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x014e  */
    @Override // xh3.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.lang.String r10, boolean r11, com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel r12) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 454
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sv2.i.a(java.lang.String, boolean, com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel):void");
    }

    @Override // xh3.f
    public void b(String str) {
        m2.j("MicroMsg.Haowan.VideoMixCallback", "onInit, taskId:%s", str);
    }

    @Override // xh3.f
    public void c(String str) {
        m2.j("MicroMsg.Haowan.VideoMixCallback", "onWait, taskId:%s", str);
    }

    @Override // xh3.f
    public void d(String str, int i16) {
        m2.j("MicroMsg.Haowan.VideoMixCallback", "onRun, taskId:%s, runNum:%d", str, Integer.valueOf(i16));
    }
}
