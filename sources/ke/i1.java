package ke;

import com.tencent.skyline.jni.SkylineReporterInterface;

/* loaded from: classes8.dex */
public class i1 implements SkylineReporterInterface {
    @Override // com.tencent.skyline.jni.SkylineReporterInterface
    public void idKeyReport(int i16, int i17, int i18) {
        ql3.f.INSTANCE.t(i16, i17, i18);
    }

    @Override // com.tencent.skyline.jni.SkylineReporterInterface
    public void kvReport(int i16, String str) {
        ql3.f.INSTANCE.kvStat(i16, str);
    }
}
