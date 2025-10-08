package ne;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.skyline.jni.ISkylineLibraryLoader;

/* loaded from: classes8.dex */
public final class g0 implements ISkylineLibraryLoader {
    @Override // com.tencent.skyline.jni.ISkylineLibraryLoader
    public boolean afterLoad() {
        return false;
    }

    @Override // com.tencent.skyline.jni.ISkylineLibraryLoader
    public boolean beforeLoad() {
        return false;
    }

    @Override // com.tencent.skyline.jni.ISkylineLibraryLoader
    public boolean load(String str) {
        m2.j("Luggage.SkylineBoot", "load libName:" + str, null);
        if (str == null) {
            return false;
        }
        try {
            eo.d0.n(str);
            return true;
        } catch (Error e16) {
            m2.e("Luggage.SkylineBoot", "load fail: " + str + ", e: " + e16, null);
            return true;
        }
    }
}
