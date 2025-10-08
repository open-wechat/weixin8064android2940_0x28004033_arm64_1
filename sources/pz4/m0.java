package pz4;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public final class m0 {
    public m0(kotlin.jvm.internal.i iVar) {
    }

    public final String a(String str, String tag, String key, String newValue) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(newValue, "newValue");
        int I = str != null ? wk5.n0.I(str, "<".concat(tag), 0, false, 6, null) : -1;
        if (I < 0) {
            m2.e("MircoMsg.ServiceNotifyChattingUtils", "can not find the tag <%s>", tag);
            return null;
        }
        if (I > 0) {
            kotlin.jvm.internal.o.d(str);
            str = str.substring(I);
            kotlin.jvm.internal.o.f(str, "substring(...)");
        }
        try {
            return new n0(str).a(key, newValue);
        } catch (Exception e16) {
            StringBuilder sb6 = new StringBuilder("change value fail, xml: ");
            sb6.append(str);
            sb6.append(", err: ");
            boolean z16 = x8.f182599a;
            sb6.append(c4.c(e16));
            m2.e("MircoMsg.ServiceNotifyChattingUtils", sb6.toString(), null);
            return null;
        }
    }
}
