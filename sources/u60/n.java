package u60;

import android.content.Context;
import bv4.n0;
import bv4.w;
import com.tencent.mm.autogen.events.ExDeviceHaveBindNetworkDeviceEvent;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.plugin.appbrand.openmaterial.model.MaterialModel;
import com.tencent.mm.plugin.appbrand.service.m4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import dl.d6;
import iw1.c0;
import iw1.e0;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import ra1.p;

@cv4.b
/* loaded from: classes6.dex */
public final class n extends w implements t60.k {

    /* renamed from: e */
    public t60.j f370212e;

    /* renamed from: d */
    public final HashMap f370211d = new HashMap();

    /* renamed from: f */
    public final ConcurrentHashMap f370213f = new ConcurrentHashMap();

    public void aa(Context context, di5.a block) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(block, "block");
        w60.e.f389116a.a(context, block);
    }

    public boolean da(i8 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        if (!isEnable() || d3.i4(msg.V0())) {
            return false;
        }
        m4 m4Var = (m4) n0.c(m4.class);
        MaterialModel materialModelB = r60.g.f342738a.b(msg);
        if (materialModelB == null) {
            return false;
        }
        AppBrandOpenMaterialCollection appBrandOpenMaterialCollectionSa = ((p) m4Var).sa(materialModelB);
        if (appBrandOpenMaterialCollectionSa == null) {
            int i16 = sa1.a.f354215a;
            sa1.p.f354237b.b(materialModelB, null);
        } else {
            List list = appBrandOpenMaterialCollectionSa.f81210g;
            Objects.toString(list);
            if (list.size() > 0) {
                return true;
            }
        }
        ExDeviceHaveBindNetworkDeviceEvent exDeviceHaveBindNetworkDeviceEvent = new ExDeviceHaveBindNetworkDeviceEvent();
        long msgId = msg.getMsgId();
        d6 d6Var = exDeviceHaveBindNetworkDeviceEvent.f51489g;
        d6Var.f212577a = msgId;
        d6Var.f212578b = msg.V0();
        d6Var.f212580d = -1;
        exDeviceHaveBindNetworkDeviceEvent.e();
        return exDeviceHaveBindNetworkDeviceEvent.f51490h.f212685a;
    }

    public boolean isEnable() {
        String str = z.f182616a;
        Boolean bool = r60.f.f342736a;
        if (bool != null) {
            return bool.booleanValue();
        }
        r60.f.f342736a = Boolean.valueOf(((oy1.e) ((e0) n0.c(e0.class))).sa(c0.clicfg_android_wxa_material_open_msg, 0) == 1);
        m2.j("MicroMsg.OpenMsgABTest", "enableOpenABTest:" + r60.f.f342736a, null);
        Boolean bool2 = r60.f.f342736a;
        kotlin.jvm.internal.o.d(bool2);
        return bool2.booleanValue();
    }
}
