package ne;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class h1 implements ze.d {
    @Override // ze.d
    public void setPluginTextureScale(String str, int i16, float f16, float f17) {
        Integer num = (Integer) s1.f310636o.get(str + '_' + i16);
        m2.j("SkylineViewRenderEngine", "setTextureScale engineId:" + num + " type:" + str + " id:" + i16 + " scaleX:" + f16 + " scaleY:" + f17, null);
        if (num != null) {
            num.intValue();
            zs4.b.g(new g1(num, i16, f16, f17));
        }
    }

    @Override // ze.d
    public void takePluginScreenshot(String str, int i16) {
    }
}
