package jz4;

import android.os.Bundle;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.m2;
import eo.r0;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.util.Map;
import wk5.h0;
import wk5.n0;

/* loaded from: classes.dex */
public final class c extends a63.n {
    @Override // a63.n
    public String a() {
        return "link_ecs_jump_info";
    }

    @Override // a63.n
    public CharSequence b(Map values, String head, Bundle bundle, WeakReference weakReference, WeakReference weakReference2) throws UnsupportedEncodingException {
        Integer numG;
        Integer numG2;
        kotlin.jvm.internal.o.g(values, "values");
        kotlin.jvm.internal.o.g(head, "head");
        String str = (String) values.get(head.concat(".action"));
        int iIntValue = 0;
        int iIntValue2 = (str == null || (numG2 = h0.g(str)) == null) ? 0 : numG2.intValue();
        String str2 = (String) values.get(head.concat(".scene"));
        if (str2 != null && (numG = h0.g(str2)) != null) {
            iIntValue = numG.intValue();
        }
        String str3 = (String) values.get(head.concat(".ecsjumpinfo"));
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        String str5 = (String) values.get(head.concat(".content"));
        String str6 = (String) values.get(head.concat(".color"));
        String str7 = (String) values.get(head.concat(".reportextradata"));
        if (str7 != null) {
            if (!(!n0.K(str7))) {
                str7 = null;
            }
            if (str7 != null) {
                str4 = str7;
            }
        }
        String strB = r0.b(str4, rv.f32703b);
        String str8 = "<_wc_custom_link_ color= \"" + str6 + "\" href=\"weixin://ecsnewxmljump?jumpinfo=" + r0.b(str3, rv.f32703b) + "&scene=" + iIntValue + "&action=" + iIntValue2 + "&reportextradata=" + strB + "\">" + str5 + "</_wc_custom_link_>";
        m2.j("MicroMsg.SysMsgTemplateLinkHandlerEcsJumpInfo", str8, null);
        return str8;
    }
}
