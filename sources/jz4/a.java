package jz4;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.Map;

/* loaded from: classes.dex */
public final class a extends a63.n {
    @Override // a63.n
    public String a() {
        return "link_ecs_gift";
    }

    @Override // a63.n
    public CharSequence b(Map values, String head, Bundle bundle, WeakReference weakReference, WeakReference weakReference2) {
        kotlin.jvm.internal.o.g(values, "values");
        kotlin.jvm.internal.o.g(head, "head");
        String string = a3.f181960a.getString(R.string.nch);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String strConcat = head.concat(".ecsgift.orderid");
        if (values.get(strConcat) == null) {
            m2.s("MicroMsg.SysMsgTemplateLinkHandlerEcsGift", "handleImp, get orderId failed", null);
            return string;
        }
        String str = (String) values.get(strConcat);
        Object obj = (String) values.get(head.concat(".ecsgift.scene"));
        if (obj == null) {
            obj = 1;
        }
        return "<_wc_custom_link_ color=\"#CCAB64\" href=\"weixin://ecsgift/orderid/" + str + "?scene=" + obj + "\">" + string + "</_wc_custom_link_>";
    }
}
