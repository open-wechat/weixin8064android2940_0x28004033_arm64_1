package a63;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class q {
    public void Nd(String str, Map map, Bundle bundle, WeakReference weakReference, WeakReference weakReference2) {
        if (map == null) {
            m2.s("MicroMsg.SysMsgTemp.SysMsgTemplateReceivedHandlerBase", "hy: non map!!", null);
        } else {
            m2.j("MicroMsg.SysMsgTemp.SysMsgTemplateReceivedHandlerBase", "onClickLink linkType:%s", str);
            f(str, map, bundle, weakReference, weakReference2);
        }
    }

    public String b(Map map, String str) {
        int i16 = 0;
        while (true) {
            String str2 = ".sysmsg.sysmsgtemplate.content_template.link_list.link";
            if (i16 != 0) {
                str2 = ".sysmsg.sysmsgtemplate.content_template.link_list.link" + i16;
            }
            if (x8.K0((String) map.get(str2))) {
                return null;
            }
            if (x8.D0((String) map.get(str2 + ".$type"), str)) {
                return str2;
            }
            i16++;
        }
    }

    public abstract void f(String str, Map map, Bundle bundle, WeakReference weakReference, WeakReference weakReference2);
}
