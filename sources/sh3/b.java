package sh3;

import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.mmsight.SightParams;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.sdk.platformtools.m2;
import ei3.t;
import kotlin.jvm.internal.o;
import ph5.c0;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f356476a = new b();

    public final void a(RecordConfigProvider configProvider) {
        o.g(configProvider, "configProvider");
        boolean zContains = c0.i(1, 2, 4).contains(Integer.valueOf(configProvider.F));
        t tVar = t.f221688a;
        if (zContains) {
            if (configProvider.f146462n == null) {
                configProvider.f146462n = new SightParams(configProvider.F, 0).f140016f;
            }
            boolean z16 = configProvider.M.getBoolean("key_record_keep_ratio", false);
            VideoTransPara videoTransPara = configProvider.f146462n;
            if (videoTransPara != null) {
                m2.j("MicroMsg.RecordConfig", "initLogic init SightRecordConfig ", null);
                if (z16) {
                    tVar.c(videoTransPara, configProvider.F, false);
                } else {
                    int i16 = configProvider.F;
                    if (i16 == 2) {
                        tVar.c(videoTransPara, configProvider.F, !gw3.a.f256635a.a());
                    } else {
                        tVar.c(videoTransPara, i16, true);
                    }
                }
            }
        }
        Boolean boolValueOf = t.f221692e ? Boolean.valueOf(tVar.b()) : configProvider.f146456e;
        tl0.a aVar = tl0.a.f365394a;
        boolean z17 = !boolValueOf.booleanValue();
        tl0.a.f365395b = z17;
        m2.j("MicroMsg.Camera.CameraKitConfig", "setTexturePreview:" + z17, null);
        configProvider.f146465q = 3;
    }
}
