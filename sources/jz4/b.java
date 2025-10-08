package jz4;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.Map;
import wk5.h0;

/* loaded from: classes.dex */
public final class b extends a63.n {
    @Override // a63.n
    public String a() {
        return "link_ecs_img";
    }

    @Override // a63.n
    public CharSequence b(Map values, String head, Bundle bundle, WeakReference weakReference, WeakReference weakReference2) {
        int iIntValue;
        Integer numG;
        Integer numG2;
        kotlin.jvm.internal.o.g(values, "values");
        kotlin.jvm.internal.o.g(head, "head");
        String str = (String) values.get(head.concat(".type"));
        if (str == null || (numG2 = h0.g(str)) == null) {
            int i16 = vy.b.f387151a;
            iIntValue = 1;
        } else {
            iIntValue = numG2.intValue();
        }
        int i17 = vy.b.f387151a;
        String str2 = "";
        if (iIntValue == 1) {
            String str3 = (String) values.get(head.concat(".res_enum"));
            int iIntValue2 = (str3 == null || (numG = h0.g(str3)) == null) ? 0 : numG.intValue();
            int i18 = vy.a.f387150a;
            if (iIntValue2 != 1 && iIntValue2 == 2) {
                str2 = "<img src=\"systemmessages_ecsgifticon.png\"/>";
            }
            m2.j("MicroMsg.SysMsgTemplateLinkHandlerEcsImg", "handleImp local, enum: " + iIntValue2 + ", src: " + str2, null);
        }
        return str2;
    }
}
