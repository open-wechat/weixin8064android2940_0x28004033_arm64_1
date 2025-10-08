package op0;

import com.tencent.maas.material.MJMaterialInfo;
import kotlin.jvm.internal.o;
import wk5.i0;
import wk5.n0;

/* loaded from: classes6.dex */
public abstract class f {
    public static final String a(MJMaterialInfo mJMaterialInfo) {
        o.g(mJMaterialInfo, "<this>");
        boolean zB = b(mJMaterialInfo);
        String str = mJMaterialInfo.f29674b;
        if (zB) {
            o.f(str, "getMaterialID(...)");
            a aVar = a.f321267e;
            return n0.q0(i0.r(str, "publisher_tts_", "", false)).toString();
        }
        o.f(str, "getMaterialID(...)");
        a aVar2 = a.f321267e;
        if (!i0.w(str, "publisher_speech_enhance_", false)) {
            return "";
        }
        o.f(str, "getMaterialID(...)");
        return n0.q0(i0.r(str, "publisher_speech_enhance_", "", false)).toString();
    }

    public static final boolean b(MJMaterialInfo mJMaterialInfo) {
        o.g(mJMaterialInfo, "<this>");
        String str = mJMaterialInfo.f29674b;
        o.f(str, "getMaterialID(...)");
        a aVar = a.f321267e;
        return i0.w(str, "publisher_tts_", false);
    }
}
