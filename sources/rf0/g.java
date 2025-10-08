package rf0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class g implements wv4.i {
    public g(h hVar) {
    }

    @Override // wv4.i
    public void a(int i16, int i17, String str, String str2, int i18) {
        m2.e("Kara.DiscoveryReddotPredict", "download fail. projectId:%s, name:%s, version:%s, errNo:%d, errCode:%d", str, str2, Integer.valueOf(i18), Integer.valueOf(i16), Integer.valueOf(i17));
    }

    @Override // wv4.i
    public void c(String str, String str2, int i16) {
        m2.j("Kara.DiscoveryReddotPredict", "download success. projectId:%s, name:%s, version:%s", str, str2, Integer.valueOf(i16));
    }
}
